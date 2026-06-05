
fun main() {
    val mouse0:Animal = Mouse("Jerry")
    moveAndMakeASound(mouse0)

}

fun moveAndMakeASound(animal:Animal){
    animal.move("forward")
    animal.makeASound()
}