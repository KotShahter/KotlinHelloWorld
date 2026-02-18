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

    when (x.toString()) //switch case
    {
        "r" -> println("r")
        "q" -> println("q")
        else -> println("whatever")
    }

    changeable = when (changeable.toString())
    {
        "r" -> "r"
        "q" -> "q"
        else -> "hahaha"
    }

    println(changeable)

    val myArray = arrayOf(1, 2, 3, 4, 5)
    val myArray2 = arrayOf(1, 2, 3, 4, 5)
    println(myArray == myArray2)

    val myArrayInt = intArrayOf(1, 2, 3, 4, 5)
    println(myArrayInt.size)

    val myString = "123"
    val myString2 = String("123".toCharArray())

    //println(myArray.equals(myArray2))
    println(myString == myString2)
    println(myString.equals(myString2))
    println(myString === myString2)

    println("Kat stuff")
    val kat = "kat"
    val kart = String("kat".toCharArray())

    println(kat === kart)
    kart.intern() //Вписываем в стринг ПУЛ, а ссылка то остается та, что была, поэтому карт показывает на карт
    kat.intern()
    println(kat.intern() === kart.intern())

    var age = 10;
    val myAge = "My age is $age"

    println(myAge)
    println(sum(1, 2))
    println(sum1(1, 3))
    println()

    sum2(2, 3, 1, 2, 3, 4, 5, 123)

    val aray = intArrayOf(1, 2, 3, 4, 5, 6)
    sum2(*aray)
}

fun myFunction(p1: Int, p2: String) : Nothing
{
    println(123)
    throw Exception()
}

fun sum (S1: Int, S2: Int) : Int =  (S1 + S2)
fun sum1 (S1: Int, S2: Int) : Int
{
    return S1 + S2
}

fun sum2 (vararg S2: Int)
{
    for (x in S2) println("S2 = $x")
}
