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
class Quiz {
    val question1 = Question<String>(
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

    companion object StudentProgress{
        var total: Int=10
        var answered: Int =3
    }
}
fun main(){


    println("${Quiz.answered} of ${Quiz.total} answered.")
}