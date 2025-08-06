fun sumNNumber (vararg nums:Int){
    var sum=0
    for (value in nums){
        println(value)
        sum+= value
    }
    println("sum is $sum")
}

fun SumTwoNumbers(
    number1 :Int,
    number2 :Int,
    callBack : ( ) ->Unit
) {
    println("Sumo of number is ${number1 + number2}")
    callBack( )

}

fun cube(number:Int, callBack: (message:String) -> Unit){
    println("cube is ${number * number * number}")
    callBack("cube calculated ")
}

fun main(){
//    val callBackFunction  ={
//        println("Sun completed")
//    }
//    SumTwoNumbers(12,35,callBackFunction)
//    SumTwoNumbers(12,13){
//        println("this is another method two call  lambda")
//    }
//    cube(2){ it: String ->
//    println(it)
//    }

    sumNNumber(12,45,65,63)

}

