//fun main() {
//
//    println("Enter length ")
//    val length = readln().toIntOrNull() ?: 0
//
//    println("Enter width ")
//    val width = readln().toIntOrNull() ?: 0
//
//    if (length < 0 || width < 0) {
//        println("Error: length and width cannot be negative.")
//        return
//
//    println("p = ${(length + width) * 2}")
//    println("s = ${length * width}")
//
//    }
//}

//fun main(){ //точка входа
//    println("Enter your point: ") //метод, который используется для вывода данных на консоль
//    val score = readln().toInt() //val - только чтение, readln - считывает строку введенную пользователем, toInt - преобразует строку в целое число
//
//    when (score) { //работа с условиями
//        in 90 .. 100 -> println("Your mark A") //условия
//        in 75 .. 89 -> println("Your mark B") //условия
//        in 50 .. 74 -> println("Your mark C") //условия
//        in 30 .. 49 -> println("Your mark D") //условия
//        in 0 .. 29 -> println("Your mark F") //условия
//        else -> println("Invalid input!") //условный оператор, выполняерт условие кода если true
//
//
//    }

//fun main(){
//    println("Enter your number: ")
//    val n = readln().toInt()
//
//    for (i in 1..10){
//    println ("$n * $i = ${n * i}")
//
//    }
//
//
//
//    }

//fun main() {
//    print("Введите строку: ")
//    val input = readlnOrNull().orEmpty()
//    println("Результат: ${reverseWords(input)}")
//}
//
//fun reverseWords(input: String): String {
//    val result = StringBuilder()
//    var i = input.length - 1
//    while (i >= 0) {
//
//        while (i >= 0 && input[i] == ' ') i--
//        if (i < 0) break
//        val end = i
//        while (i >= 0 && input[i] != ' ') i--
//        val start = i + 1
//
//        if (result.isNotEmpty()) result.append(' ')
//        result.append(input, start, end + 1)
//    }
//    return result.toString()
//}

fun main() {
    val n = readInt("Введите n: ")

    if (n < 0) {
        println("Ошибка: n должно быть >= 0")
        return
    }

    println("F($n) = ${fibonacci(n)}")
}

fun readInt(prompt: String): Int {
    while (true) {
        print(prompt)
        val input = readlnOrNull()?.trim()
        input?.toIntOrNull()?.let { return it }
        println("Ошибка: введите целое число")
    }
}

fun fibonacci(n: Int): Long {
    var prev = 0L
    var curr = 1L
    repeat(n) {
        val next = prev + curr
        prev = curr
        curr = next
    }
    return prev
}
