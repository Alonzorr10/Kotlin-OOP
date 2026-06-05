class Mouse(_name:String="The mouse"): Animal(_name){
    private var CheeseAmount = 0

    override fun makeASound(){
        squeak()
    }
    private fun squeak() {
        println("$animalName said squeak!")
    }
    fun StealCheese(x: Int): Int {
        return CheeseAmount + x
    }
    fun EatCheese(): Int{
        val newCheese = CheeseAmount--
        return newCheese
    }
}
