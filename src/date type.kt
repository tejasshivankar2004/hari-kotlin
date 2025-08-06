import jdk.jfr.BooleanFlag

fun   main (){

    //constants
    val number: Int = 11           //Int :stores integers
    val pi: Double = 2.52424       //Double :stores decimals
    val k: Float = 5.54644043F
    val j: String = "hello"


    //variable
    var personAge:Int =77
    var namePerson: String = "john"

    var boilingPoint: Float =2.48585645F


    // Type of conversion

    var x: Int = 9
    var y:Double = 2.33

    //x = y //Error
    //y = x // accepter

    //x = y // conversion of type :  integer =deciml.toInt()
    x = y.toInt()

    //Numbers
    val  s:Short = 12
    val  b:Byte = 121
    val i:Int = -12345
    val l:Long = 93937473838287
    val f:Float =323.2123445f
    val d:Double = 2732647.25432432

    // Char
    val letter:Char = 'T'
    //println(letter)
    

    // Booleans: Have 2 possible values: either ture of false
    val flag:Boolean = false
    //println( flag)

    // Strings
    val stringA:String = " JNS " //string litera
    //print(stringA)

     // Concatenation
    val stringB:String = "hi "
    val stringC :String = "friends"
    val stringD:String = stringB +stringC
    //println(stringD)

    // string template
    val stringN:String = "Tejas"
    val stringK:String = "Hello my name is $stringN"
    //println(stringK)

    // Pair and Triples

    // (x,y) (x,y,z)

    val coordinates: Pair<Int,Int> = Pair(2,3)
    val coordinates2 = Pair(2,3)
    val coordinates3 =2 to 3

    val coordinates4 =Pair(4.2,3)

    println("The x coordinates: ${coordinates.first}")

    val  coordinates3D:Triple<Int,Int,Int> =Triple(1,2,3)
    val coordinates3D_2 =Triple(4,5,6)  // using type interfa

    println("The 3D coordinates :$coordinates3D")

    val X = coordinates3D.first
    val Y = coordinates3D.second
    val Z = coordinates3D.third
     println("z of coordinates :" +coordinates3D.third)
}