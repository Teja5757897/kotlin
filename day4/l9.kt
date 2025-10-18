package com.example.day4

fun main(){
    //Immutable list (cannot change)

    //val shoppingList=ListOf("Processor","Ram","gcard","SSD")

    //mutable list

    val shoppingList= mutableListOf("Processor","Ram","gcard","SSD")
    //adding items to list

    shoppingList.add("boob")
    shoppingList.remove("SSD")

    //modifying list
    shoppingList[3]=" AMD card"

    //set used to replace at paticular index
    shoppingList.set(4,"water")

    println(shoppingList)

    //acessing list
    println(shoppingList[4])

    //item is used to list in for loop
    //we get index from below loop also items
    for(index in 0 until shoppingList.size){
        println("shooping list iteams ${shoppingList[index]} is at index ${index}")

    }

    // or

    for(index in 0 until 3){
        println(index)
    }
    //or

    for(index in 0..3){
        println(index)
    }




}