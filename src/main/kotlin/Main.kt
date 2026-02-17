package org.example

const val version = 1.0;

fun main() {
    println(version)

    val stringVar = "string"
    val intVar = 5
    val name = "Final"

    val unsigned_byte : UByte = 9u
    val signed_byte : Byte = 9

    println(unsigned_byte)
    println(signed_byte)

    var changeable = "CHANGE"
    changeable = "awe"

    println(name)
    println(changeable)

    if (name is String)
    {
        println("$name is string. Its length is ${name.length}") //Smart casting
    }

    println(intVar.toString().length)

    for (x in 1 .. 4)
    {
        println("Doing some thing $x")
    }

    for (x in 1 until 4)
    {
        println("Doing some thingies $x")
    }

    for (x in 3 downTo  1)
    {
        println("Doing some thingies reverse $x")
    }

    for (x in arrayOf("e", "D", "vC"))
    {
        println(x)
    }

    for ((x,y) in arrayOf("e", "D", "vC").withIndex()) // I like this one
    {
        println(x)
        println(y)
    }

    var x = 2;
    while (x < 6)
    {
        println(x)
        x++
    }

    repeat(5)
    {
        println(x)
    }
}