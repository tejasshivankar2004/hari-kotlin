class User (val name:String ,
            val number:String ,
            val address:String) {

    fun ramu() {
        println(name)
        println(number)
        println(address)

    }
}
    fun main () {

        val number1: Int = 36
        val number2: Byte = 12
        val number3: Short = 56
        val number4: Long = 3544465
        val mask: Float = 32.23f
        val masksInComputer: Double = 1524.5451
        val ch: Char = 'T'
        val isAction: Boolean = false
        val userName: String = "Vishal"
        val message: String = "I love kotlin"
        val favActivities: Array<String> = arrayOf("cricket", "chess", "music", "programming")

        println(favActivities[2])
        favActivities[1] = "ludo"
        println(favActivities[1])
        println("number 1 is $number1 ")

        val User1: User = User("harsh", "153545", "surat")

        /* println(User1.name)
        println(User1.number)
        println(User1.address)*/
        User1.ramu()
    }
