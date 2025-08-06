//package OOPS
//
//import kotlin.math.ln
//
//fun main() {
//
//    println( "program started")
//    val student1 =student()
//    student1.name= "TS"
//    student1.id = 124
//    student1.about ="Engineer"
////
//
//    student1.sayHello()
//    student1.printDetail()
//
//
//    val student2 =student()
//    student2.name= " suraj"
//    student2.id = 369
//    student2.about ="kotlin Expert"
//
//    student2.printDetail()
//
////    println(student2.name)
////    println(student2.id)
////    println(student2.about)
//
//}
//
////class object :
////how to create class
//
//class student  //class header
//{
//    //class body
//    var name:String =""
//    var id :Int = 0
//    var about:String =""
//
//    //add more properties
//
//    fun sayHello(){
//        println("Hello, i am $name")
//    }
//    fun printDetail()
//    {
//        println("_________")
//        println(name)
//        println(id)
//        println(about)
//    }
//
//}



     // constructors

fun main() {
    println("program started")

    val student1 = student( "TS",1432 ,"kotlin")
    student1.sayHello()
    student1.printDetail()

    val student2 = student("Suraj",369,"Android Developer")
    student2.printDetail()

}

class student constructor(
    var name:String,
    var id :Int,
    var about :String,

)
{
    init {
        println("Creating Object with $name, $id , $about")

    }

    fun sayHello() {
        println("hello , i am $name")
    }

    fun printDetail() {
        println("___________")
        println(name)
        println(id)
        println(about)
    }
}