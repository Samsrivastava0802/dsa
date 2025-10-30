package easy.blind75.pratice

fun main() {
    val a = intArrayOf(1, 2)
    val b = intArrayOf(3, 4)
    println(findMedianSortedArrays3(a, b))
}

fun findMedianSortedArrays3(nums1: IntArray, nums2: IntArray): Double {
    var n = nums1.size + nums2.size
    val a = n / 2
    val b = (n / 2) - 1
    if (n % 2 == 0) {
        return isEven(a, b, nums1, nums2)
    } else {
        return isOdd(a, nums1, nums2)
    }
}

fun isOdd(a: Int, nums1: IntArray, nums2: IntArray): Double {
    var i = 0
    var j = 0
    var k = 0

    while (i < nums1.size && j < nums2.size) {
        if (nums1[i] < nums2[j]) {
            if (k == a) {
                return nums1[i].toDouble()
            }
            k++
            i++
        } else {
            if (k == a) {
                return nums2[j].toDouble()
            }
            k++
            j++
        }
    }
    while (i < nums1.size) {
        if (k == a) {
            return nums1[i].toDouble()
        }
        k++
        i++
    }
    while (j < nums2.size) {
        if (k == a) {
            return nums2[j].toDouble()
        }
        k++
        j++
    }
    return 0.0
}

fun isEven(a: Int, b: Int, nums1: IntArray, nums2: IntArray): Double {
    var i = 0
    var j = 0
    var k = 0
    var actualAValue = 0
    var actualBValue = 0
    while (i < nums1.size && j < nums2.size) {
        if (nums1[i] < nums2[j]) {
            if (k == a) {
                actualAValue = nums1[i]
            }
            if (k == b) {
                actualBValue = nums1[i]
            }
            k++
            i++
        } else {
            if (k == a) {
                actualAValue = nums2[j]
            } else if (k == b) {
                actualBValue = nums2[j]
            }
            k++
            j++
        }
    }
    while (i < nums1.size) {
        if (k == a) {
            actualAValue = nums1[i]
        }
        if (k == b) {
            actualBValue = nums1[i]
        }
        k++
        i++
    }

    while (j < nums2.size) {
        if (k == a) {
            actualAValue = nums2[j]
        }
        if (k == b) {
            actualBValue = nums2[j]
        }
        k++
        j++
    }

    return (actualAValue + actualBValue) / 2.0
}