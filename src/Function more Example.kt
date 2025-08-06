import javax.annotation.processing.Messager

fun countDigit1(number:Int):Int{
    var count =0
    var n =number
    while (n>0){
        val r = n % 10
        count++
        n /= 10
    }
    return count
}
fun sayHello(messager: String ="how are you ?"){
    println("hello $messager")
} 

fun main(){
    val resultCount=countDigit1(1213)
    println("Number of digit is $resultCount")
    println("number of digit is ${countDigit1(12546)}")
    sayHello("i an fine")
    sayHello()


}