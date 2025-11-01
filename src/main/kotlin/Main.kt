package org.example

fun main() {
    //collections
    //lists , sets , maps

    //read only list
    val readonlyList = listOf<String>("yousef","john","terry")
    println(readonlyList)

    //mutable list
    val mutableList = mutableListOf("yousef","john","terry")
    println(mutableList)

    //read only sets
    val readonlySets = setOf<String>("yousef","john","terry")
    println(readonlySets)

    //mutable set
    val mutableSet = mutableSetOf("yousef","john","terry")
    println(mutableSet)

    //read only map
    val readonlyMap = mapOf<String, String>("key1" to "value1","key2" to "value2")
    println(readonlyMap)

    val mutableMap = mutableMapOf<String, String>("key1" to "value1","key2" to "value2")
    println(mutableMap)
}