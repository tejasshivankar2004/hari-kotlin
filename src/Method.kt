fun test()
{
    println("out side function")
}
class MethodExample
{
    fun test()
    {
        println("Method call")
    }
}

fun main (){
    test()
    val ex =MethodExample()
    ex.test()

}