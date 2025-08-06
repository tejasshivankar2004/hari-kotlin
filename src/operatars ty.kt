fun main () {

    //Arithmetic

    val a = 4
    val b = 10

    println(a + b)
    println(a - b)
    println(a * b)
    println(a / b)
    println(a % b)
    var temp = 50
    val inc = temp.inc()
    println("Increment : " + inc)

    println(a.plus(b))
    println(a.minus(b))


    //Assignment Operators
    var name = "Substring Technologies "
    name = "Learn code with Tejas"
    println(name)


    // Arithmetic Assignment operators

    var temp1 = 30
    var temp2 = 40

    println("Arithmetic Assignment operators ")
    temp1 += temp2
    println(temp1)
    temp1 -= temp2
    println(temp1)
    temp1 *= temp2
    println(temp1)
    temp1 /= temp2
    println(temp1)
    temp1 %= temp2
    println(temp1)


    // comparison operator
    var dabaa1 = 45
    var dabaa2 = 45

    println(dabaa1 == dabaa2)
    println(dabaa1 != dabaa2)
    println(dabaa1 > dabaa2)
    println(dabaa1 < dabaa2)
    println(dabaa1 >= dabaa2)
    println(dabaa1 != dabaa2)

    var dabaa3 = 60
    var dabaa4 = 46
    if (dabaa3 > dabaa4) {
        println("dabaa3 is greater than dabaa4")
    }else{
        println("dabaa4 is greater than dabaa3 ")

    }

    // logical operators
    val paper1 = 50
    val paper2 = 80

    if (paper1 > 60 && paper2 >60){
        println("I will bike")
    }else{
        println("I will chata")
    }

    //2 EX.
    println(" 2 ex.")
    val paper3 =78
    val paper4 =15

    if (paper3 >60 || paper4 >60){
        println("Bike")
    }else{
        println("chate")
    }

    //println(!true)

    var isPassed =true
    if (isPassed) {
        println("You are pass ")
    }else {
        println("You are  not pass")
    }








}