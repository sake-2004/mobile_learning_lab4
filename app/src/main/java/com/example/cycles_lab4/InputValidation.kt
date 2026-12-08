package com.example.cycles_lab4

/** Верхняя граница n: цикл выполняется в UI-потоке, поэтому ограничиваем время работы. */
const val MAX_N = 10_000_000

/** Возвращает сообщение об ошибке или null, если text - допустимое натуральное n. */
fun validateN(text: String): String? {
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return "Введите n"
    val n = trimmed.toIntOrNull() ?: return "Введите целое число"
    if (n < 1) return "n должно быть натуральным (n ≥ 1)"
    if (n > MAX_N) return "n слишком большое (максимум $MAX_N)"
    return null
}