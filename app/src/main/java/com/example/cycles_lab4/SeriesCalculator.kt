package com.example.cycles_lab4

import kotlin.math.sin

fun calculateSum(n: Int): Double {
    require( n>=1 ) { "n должно быть натуральным (n >= 1" }
    var sum = 0.0
    var denominator = 0.0
    for (k in 1..n) {
        denominator += sin(k.toDouble())
        sum += 1.0 / denominator
    }
    return sum
}