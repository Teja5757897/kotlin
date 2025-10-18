package com.example.day4

fun main(){
    val tejaBankAccount=BankAccount("teja",6999.69)
    tejaBankAccount.deposit(200.9)
    tejaBankAccount.withdraw(17.9)
    tejaBankAccount.displayTransactionHistory()
    println("${tejaBankAccount.accountHolder} + balance is ${tejaBankAccount.balance}")
}