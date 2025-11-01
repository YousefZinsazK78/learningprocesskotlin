package org.example

fun main() {
    //loops and ranges

    //for loop
    for (numbers in 1..15){
        println(numbers)
    }

    val cakes = listOf<String>("carrot", "cheese", "chocolate")

    for (cake in cakes){
        println(cake)
    }

    for (numbers in 1..100){
        if (numbers % 3 == 0){
            println("fizz")
        } else if (numbers % 5 == 0){
            println("buzz")
        } else if (numbers % 3 == 0 && numbers % 5 == 0){
            println("fizzbuzz")
        } else {
            println(numbers)
        }
    }

    val words = listOf("dinosaur", "limousine", "magazine", "language")

    for (word in words){
        if(word.startsWith("l")){
            println(word)
        }
    }

    var cakes_count = 0
    while(cakes_count < 3){
        println(cakes_count)
        cakes_count++
    }

    var cakes_baked = 0
    do{
        println(cakes_baked)
        cakes_baked++
    } while (cakes_baked < 3)
}