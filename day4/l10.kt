package com.example.day4

class BankAccount(var accountHolder:String , var balance:Double){

    // manualy we have say datatype of list
    private val transactionHistory= mutableListOf<String>()

    fun deposit(amount: Double){
        balance +=amount
        transactionHistory.add("$accountHolder deposited $ $amount")
    }
    fun withdraw(amount:Double){
        if(amount<= balance){
            balance -=amount
            transactionHistory.add("$accountHolder deposited $ $amount")
        }else{
        println("cant withdraw")
        }

    }
    fun displayTransactionHistory(){
        println("Transcation history of person")
        for(transaction in transactionHistory){
            println(transaction)
        }

    }

}