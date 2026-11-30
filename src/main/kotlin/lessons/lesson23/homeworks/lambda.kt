package lessons.lesson23.homeworks


//Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
//С помощью require проверь, что список не пустой.
fun countEvenListF(list: List<Int>): Double {
    require(list.isNotEmpty()) { "list is empty" }

    val evens = list.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "no even numbers" }

    return evens.average()
}

//Создай аналогичную анонимную функцию.
val countEvenList = fun (list: List<Int>): Double {
    require(list.isNotEmpty()) { "list is empty" }

    val evens = list.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "no even numbers" }

    return evens.average()
}
//Создай аналогичное лямбда выражение с указанием типа.
val countEvenListL: (List<Int>)->  Double = {list -> require(list.isNotEmpty()) { "list is empty" }
    val evens = list.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "no even numbers" }
    evens.average()
}
//Создай лямбда выражение без указания типа.
val countEvenListL2 = { list: List<Int> ->
    require(list.isNotEmpty()) { "list is empty" }
    val evens = list.filter { it % 2 == 0 }
    require(evens.isNotEmpty()) { "no even numbers" }
    evens.average()
}
//Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа. Сделай проверку, что входящее
//число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
fun sumOfNumF(num: Long): Int{
    require(num > 0){"must be more then zero"}
    return num.toString().sumOf {it.digitToInt()}
}
//Создай аналогичную анонимную функцию.
val sumOfNum = fun(num: Long): Int
{
    require(num > 0) { "must be more then zero" }
    return num.toString().sumOf { it.digitToInt() }
}
//Создай аналогичное лямбда выражение с указанием типа.
val sumOfNumL: (num: Long) -> Int = {
    require(it > 0) { "must be more then zero" }
    it.toString().sumOf { it.digitToInt() }
}
//Создай лямбда выражение без указания типа.
val sumOfNumShort = { num: Int ->
    require(num > 0) { "must be more then zero" }
    num.toString().sumOf {
        it.digitToInt()
    }
}
//Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел (встречающихся
//в списке более одного раза).
fun List<Int>.findDuplicates(): Set<Int> {
    val seen = mutableSetOf<Int>()
    return this.filterTo(mutableSetOf()) { !seen.add(it) }
}
//Создай аналогичную анонимную функцию.
val findDuplicates = fun List<Int>.(): Set<Int> {
    val seen = mutableSetOf<Int>()
    return this.filterTo(mutableSetOf()) { !seen.add(it) }
}
//Создай аналогичное лямбда выражение с указанием типа.
val findDuplicatesL:  (List<Int>) -> Set<Int> = {
    val seen = mutableSetOf<Int>()
    it.filterTo(mutableSetOf()) { !seen.add(it) }
    }

fun main() {
    //Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).
    println(countEvenListL2(listOf(1,6,1,8,4,2)))
    //println(countEvenListL2(listOf(1,1,5,7)))
    //println(countEvenListL2(listOf()))
    //Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
    println(sumOfNumShort(689937770))
    //println(sumOfNumShort(-1666))
    //Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
    println(findDuplicatesL(listOf(1,2,2,3,4,4,5)))
    println(findDuplicatesL(listOf()))
}