package org.example

const val version = 1.0;

fun main() {
    println(version)

    val name = "Final"
    var changeable = "CHANGE"

    changeable = "awe"
    println(name)
    println(changeable)

    val unsigned_byte : UByte = 9u
    println(unsigned_byte)

    val signed_byte : Byte = 9
    println(signed_byte)

    if (name is String)
    {
        println("$name is string. Its length is ${name.length}") //Smart casting
    }

}