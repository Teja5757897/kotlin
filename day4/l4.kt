package com.example.day4

//index in lists
fun main(){
    //Immutable list (cannot change)

    //val shoppingList=ListOf("Processor","Ram","gcard","SSD")

    //mutable list

    val shoppingList= mutableListOf("Processor","Ram","gcard","SSD")
    //adding items to list

    shoppingList.add("boob")
    shoppingList.remove("SSD")
    // at index remove
    shoppingList.removeAt(0)
    //add using index
    shoppingList.add(0,"newboob")

    println(shoppingList)


}