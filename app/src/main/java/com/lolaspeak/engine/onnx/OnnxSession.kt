package com.lolaspeak.engine.onnx

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import java.nio.FloatBuffer
import java.nio.LongBuffer

/** A dense tensor: either int64 or float32 data in row-major order. */
class Tensor private constructor(val shape: LongArray, val longs: LongArray?, val floats: FloatArray?) {
    companion object {
        fun ofLongs(data: LongArray, vararg shape: Long) = Tensor(shape, data, null)
        fun ofFloats(data: FloatArray, vararg shape: Long) = Tensor(shape, null, data)
    }
}

/**
 * One loaded ONNX model, run with ONNX Runtime's Java API (onnxruntime-android in LolaSpeak).
 * Not thread-safe: callers serialize access.
 */
interface OnnxSession : AutoCloseable {
    val inputNames: Set<String>

    /** Runs the model and returns its first output, which must be float32. */
    fun run(inputs: Map<String, Tensor>): Tensor
}

private class JvmOnnxSession(private val env: OrtEnvironment, private val session: OrtSession) : OnnxSession {
    override val inputNames: Set<String> = session.inputNames

    override fun run(inputs: Map<String, Tensor>): Tensor {
        val tensors = HashMap<String, OnnxTensor>()
        try {
            for ((name, t) in inputs) {
                tensors[name] = when {
                    t.longs != null -> OnnxTensor.createTensor(env, LongBuffer.wrap(t.longs), t.shape)
                    else -> OnnxTensor.createTensor(env, FloatBuffer.wrap(t.floats!!), t.shape)
                }
            }
            session.run(tensors).use { result ->
                val out = result.get(0) as OnnxTensor
                val buffer = out.floatBuffer
                val data = FloatArray(buffer.remaining()).also { buffer.get(it) }
                return Tensor.ofFloats(data, *out.info.shape)
            }
        } finally {
            tensors.values.forEach { it.close() }
        }
    }

    override fun close() = session.close()
}

/** Opens [path] with full graph optimization and [threads] intra-op threads. */
fun openOnnxSession(path: String, threads: Int): OnnxSession {
    val env = OrtEnvironment.getEnvironment()
    val options = OrtSession.SessionOptions().apply {
        setOptimizationLevel(OrtSession.SessionOptions.OptLevel.ALL_OPT)
        setIntraOpNumThreads(threads)
        setInterOpNumThreads(1)
    }
    return JvmOnnxSession(env, env.createSession(path, options))
}
