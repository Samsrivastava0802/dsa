package easy.blind75.binarysearch
//altost

fun main() {
    val arr = intArrayOf(10 ,3 ,40 ,20 ,50, 80, 70)
    val target = 90
    val result = findTarget(arr, target)
    println(result)
}

fun findTarget(nums: IntArray, target: Int): Int {
    var start = 0
    var end = nums.size - 1
    while (start <= end) {
        var midIndex = (start + end) / 2

        when {
            nums[midIndex] == target || nums[midIndex - 1] == target || nums[midIndex + 1] == target -> {
                return when (target) {
                    nums[midIndex] -> {
                        midIndex
                    }

                    nums[midIndex - 1] -> {
                        midIndex - 1
                    }

                    else -> {
                        // nums[midIndex + 1] == target
                        midIndex + 1
                    }
                }
            }

            nums[midIndex] < target -> {
                start = midIndex + 2
            }

            else -> {
                end = midIndex - 2
            }
        }
    }
    return -1
}

//many apps using Kotlin like, Soulace, Dn20, LearnIt etc.