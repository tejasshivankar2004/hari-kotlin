fun main (){

    val square ={ x: Int -> x * x}

    val addition = {x : Int, y:Int -> x + y }


    val  myVar={
        println("hi i an lambda")
        println("sun of a and b is ${245+25}")
    }
    myVar()
    println(square(3))
    println("Addition Using lambda function ${addition(45,25)}")

    
}


// lambda , hard keywords