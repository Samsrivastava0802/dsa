package easy.blind75.leetcode242

fun main() {
    val a = "Screen-three"
    println(a.addRouteArgument("name").addRouteArgument("age").addRouteArgument("lite"))
}

fun String.addRouteArgument(argName: String) =
    this.plus("?").plus(argName).plus("={").plus(argName).plus("}")

// "Screen-three"
// addRouteArgument("name") - "Screen-three?name={name}"
// addRouteArgument("age") - "Screen-three?name={name}?age={age}"
// addRouteArgument("lite") - "Screen-three?name={name}?age={age}?lite={lite}"



