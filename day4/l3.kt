package com.example.day4

// lists

fun main(){
    //Immutable list (cannot change)

    //val shoppingList=ListOf("Processor","Ram","gcard","SSD")

    //mutable list

    val shoppingList= mutableListOf("Processor","Ram","gcard","SSD")
    //adding items to list

    shoppingList.add("boob")
    shoppingList.remove("SSD")

    println(shoppingList)


}