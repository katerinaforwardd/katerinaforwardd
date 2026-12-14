package org.example

fun main() {
    val array = intArrayOf(1, 3, 2, 5, 4)
    bubbleSort(array,true)

}

fun bubbleSort(array: IntArray) {
    for (i in 0  until  array.size - 1) {
        var swapped = false
        for (j in 0 until array.size - 1 - i) {
            if (array[j] > array[j + 1]) {
                swap(array, i = j, j + 1)
                swapped = true
            }
        }
        println("Проход $i: ${array.contentToString()}")
        if (!swapped) break


    }
}

fun swap(array: IntArray, i: Int, j: Int) {
    val temp = array[i]
    array[i] = array[j]
    array[j] = temp
}

fun bubbleSort(array: IntArray, asc: Boolean) {
    for (i in 0 until array.size - 1) {
        var swapped = false
        for (j in 0 until array.size - 1 - i) {
            if (asc) {
                if (array[j] > array[j + 1]) {
                    swap(array, i = j, j + 1)
                    swapped = true
                }

            } else {
                if (array[j] < array[j + 1]) {
                    swap(array, i = j, j + 1)
                    swapped = true
                }

            }
        }
        println("Проход $i: ${array.contentToString()}")
        if (!swapped) break


    }


}
