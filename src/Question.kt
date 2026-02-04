//class FillInTheBlackQuestion(
//    val questionText: String,
//    val answer: String,
//    val difficilty: String
//)
//class TrueOrFalseQuestion(
//    val questionText: String,
//    val answer: Boolean,
//    val difficilty: String
//)
//class NumericQuestion(
//    val questionText: String,
//    val answer: Int,
//    val difficilty: String
//)
enum class Difficulty{
    EASY,
    MEDIUM,
    HARD
}
data class Question<T>(
    val questionText: String,
    val answer: T,
    val difficulty: Difficulty
)

fun main(){
    val question1= Question<String>(
        "Речка спятика с ума - По домам пошла сама. ___",
        "водопровод",
        Difficulty.MEDIUM
    )
    val question2 = Question<Boolean>(
        "Небо зеленое. Правда или ложь",
        false,
        Difficulty.EASY
    )
    val question3 = Question<Int>(
        "Сколько дней между полнолуниями?",
        28,
        Difficulty.HARD
    )
    println(question1.toString())
    println(question2.answer)
    println(question3.answer)
}