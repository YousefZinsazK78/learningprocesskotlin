package org.example

fun main() {
    //control flow
    //if else / else if
    //when expression

    val obj = "hello"
    when (obj){
        "1" -> println("one")
        "hello" -> println("greeting")
        else -> println("unknown")
    }

    val trafficLight = "green"
    when {
        trafficLight.equals("green") -> println("trafficLight is green")
        trafficLight.equals("light") -> println("trafficLight is light")
        else -> println("unknown")
    }

}