package Kotlin_5

import org.example.bubbleSort

fun sortDistinct(array: IntArray): IntArray {
    bubbleSort(array)
    val result = IntArray(array.size)
    for (i in 0 until array.size - 1) {
        if (array[i] != array[i - 1]) {
            result[j] = array[i]

        }
    }


}