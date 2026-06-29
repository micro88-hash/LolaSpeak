package com.lolaspeak.lolaspeak.networking.model.firstlaunch



class HowsItem {
    private var xi: ,
    private val image: String
    private val position: Int
    private val published: Boolean
    private val selected: Boolean
    private val title: String
    fun HowsItem(i: Int, title: String, i2: Int, str: String, z: Boolean, bool: Boolean): public {
        id = i
        title = title
        position = i2
        image = str
        published = z
        selected = bool
    }
    fun getId(): Int {
        return id
    }
    fun getTitle(): String {
        return title
    }
    fun getPosition(): Int {
        return position
    }
    fun getImage(): String {
        return image
    }
    fun getPublished(): Boolean {
        return published
    }
    fun getSelected(): Boolean {
        return selected
    }
}
