package com.lolaspeak.lolaspeak.networking;

import com.lolaspeak.lolaspeak.BuildConfig;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: NetworkApi.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/NetworkApi;", "", "<init>", "()V", "onConnectionError", "Lkotlin/Function0;", "", "getOnConnectionError", "()Lkotlin/jvm/functions/Function0;", "setOnConnectionError", "(Lkotlin/jvm/functions/Function0;)V", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "service", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "getService", "()Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "service$delegate", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NetworkApi {
    public static final NetworkApi INSTANCE = new NetworkApi();
    private static Function0<Unit> onConnectionError = new Function0() { // from class: com.lolaspeak.lolaspeak.networking.NetworkApi$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Unit.INSTANCE;
        }
    };

    /* renamed from: httpClient$delegate, reason: from kotlin metadata */
    private static final Lazy httpClient = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.networking.NetworkApi$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new OkHttpClient.Builder().eventListener(
                            new EventListener() { // from class: com.lolaspeak.lolaspeak.networking.NetworkApi$httpClient$2$1
                                @Override // okhttp3.EventListener
                                public void callFailed(Call call, IOException ioe) {
                                    Intrinsics.checkNotNullParameter(call, "call");
                                    Intrinsics.checkNotNullParameter(ioe, "ioe");
                                    super.callFailed(call, ioe);
                                    if (call.isCanceled()) {
                                        return;
                                    }
                                    NetworkApi.INSTANCE.getOnConnectionError().invoke();
                                }
                            })
                    .connectTimeout(2L, TimeUnit.MINUTES)
                    .readTimeout(2L, TimeUnit.MINUTES)
                    .writeTimeout(2L, TimeUnit.MINUTES)
                    .addInterceptor(new TokenInterceptor()).authenticator(new TokenAuthenticator())
                    .build();
        }
    });

    /* renamed from: retrofit$delegate, reason: from kotlin metadata */
    private static final Lazy retrofit = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.networking.NetworkApi$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new Retrofit.Builder()
                    .baseUrl(BuildConfig.SERVER_URL)
                    .client(INSTANCE.getHttpClient())
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
    });

    /* renamed from: service$delegate, reason: from kotlin metadata */
    private static final Lazy service = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.networking.NetworkApi$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return INSTANCE.getRetrofit().create(NetworkApiService.class);
        }
    });

    private NetworkApi() {
    }

    public final Function0<Unit> getOnConnectionError() {
        return onConnectionError;
    }

    public final void setOnConnectionError(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        onConnectionError = function0;
    }

    private final OkHttpClient getHttpClient() {
        return (OkHttpClient) httpClient.getValue();
    }

    private final Retrofit getRetrofit() {
        return (Retrofit) retrofit.getValue();
    }

    public final NetworkApiService getService() {
        return (NetworkApiService) service.getValue();
    }
}
