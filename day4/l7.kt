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

    //if there then return 1 or else 0
    shoppingList.contains("water")

    println(shoppingList)

    //acessing list
    println(shoppingList[4])



}