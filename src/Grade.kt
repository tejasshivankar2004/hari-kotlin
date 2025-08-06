fun main (){
    println("Enter marks:")
    val marks = readln().toInt()

//    if (marks in 90..100){
//        println("Grade A ")
//    }else if ( marks in 81 ..90){
//        println( "Grade B")
//    }else if (marks in 70..80) {
//        println("grade C")
//    }else{
//        println("FAIL")
//    }

   val grade : Char = if (marks in 91 .. 100) {
        'A'
    } else if (marks in  81 ..90){
        'B'
    }else if (marks in  70 ..80) {
        'C'
    }else{'F'
    }
    println("Grade is $grade")


    /*val grade : Char = when (marks) {
        in 91 ..100 -> 'A'
        in 81 ..90 -> 'B'
        in 71 ..80 -> 'C'
        else -> 'F'

    }
    println(" Grade is $grade")*/
}