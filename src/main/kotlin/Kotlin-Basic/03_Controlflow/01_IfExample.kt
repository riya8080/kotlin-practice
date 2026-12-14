package `Kotlin-Basic`.`03_Controlflow`

fun main (){
    //1.Simple if
    val age = 20
    if(age >= 18){
        println("Eligible")
    }

    //2.if and else
    val age1 = 15
    if(age1 >= 18){
        println("Eligible")
    }else{
        println("Not eligible")
    }

    //3. else-if
    val marks = 75

    if(marks >= 90){
        println("Grade A")
    }else if(marks >= 70){
        println("Grade B")
    }else{
        println("Grade C")
    }

}
