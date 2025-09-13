package com.codewithnes.kotlinlessons

fun main(){
    var myString: String = "15"
    var myInt = myString.toInt()
    println(myInt * 5)

    var myInt2 = 45
    var myDouble = myInt2.toDouble()
    var myDouble2 = 45.65
    var myInt3 = myDouble2.toInt()
    println(myDouble)
    println(myInt3)

    // Double > Float > Long > Int

    var myLong: Long = 56
    var myFloat: Float = 45.25f
    var number1 = myLong.toFloat()
    println(number1)
    var number2 = myFloat.toLong()
    println(number2)

}