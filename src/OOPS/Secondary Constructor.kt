package OOPS


class  Car {
    var price:Double;
    var carModel:String;
    var carColor:String;

    constructor(model:String, color:String) : this(  model,color,0.0) {
        println(" first constructor")
//         this. carModel =model
//         this .carColor =color
//        this .price=0.0
//
//
//        println("Creating car object with $carModel, $carColor")
    }

    constructor(model:String,color: String,price:Double)

    { this.carColor=color
       this.carModel=model
        this.price=price
        println("second constructor")

    }
    fun displayDetails()
    {
        println(carModel)
        println(carColor)
        println(price)

    }
}


fun main (){
    val car1= Car ("CAR ABC","Blue")
    car1.displayDetails()
//    println(car1.carModel)
//    println(car1.carColor)
//    println(car1.price)



     var car2=Car ("TATA ABC","WHITE",0.1)
    car2.displayDetails()

}





