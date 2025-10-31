package org.example

fun main() {
    //assign variable (var and val)
    //var you can assign and reassign at any time
    //but val you can just assign it and you can't reassign it again
    //and it's read only variable in kotlin
    var fullname = "yousef zinsaz"
    var fullnameWithType: String = "Yousef Zinsaz"
    var str = ""

    //reassign variable
    str = "sina zinsaz"

    //define val variable
    val fullnameReadonly = "yousef zinsaz kashani"
    //    fullnameReadonly = "yousef zinsaz kashani" we have compile time error ! you can't reassign it !!


}