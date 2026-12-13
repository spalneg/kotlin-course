package lessons.lesson27.homeworks

//Задание 1.
//Создай Enum со статусами прохождения теста (passed, broken, failed).
enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED;
}

//Создай Enum с типами жилой недвижимости для сайта аренды, включая человеко понятные названия этих типов.
enum class PropertyType(val translation: String) {
    APARTMENT("Апарты"),
    STUDIO("Конура"),
    PENTHOUSE("Пентхаус"),
    TOWNHOUSE("Таунхаус"),
    MANSION("Поместье");
}

//Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.
enum class SolarSystemPlanets(val distanceFromSun: Double, val mass: Double) {
    MERCURY(distanceFromSun = 0.39, mass = 3.30e23),
    VENUS(distanceFromSun = 0.72, mass = 4.87e24),
    EARTH(distanceFromSun = 1.00, mass = 5.97e24),
    MARS(distanceFromSun = 1.52, mass = 6.42e23),
    JUPITER(distanceFromSun = 5.20, mass = 1.898e27),
    SATURN(distanceFromSun = 9.54, mass = 5.68e26),
    URANUS(distanceFromSun = 19.2, mass = 8.68e25),
    NEPTUNE(distanceFromSun = 30.06, mass = 1.02e26)
}

//Задание 2.
//Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке
//возрастания длины названия enum.
fun printPropertyNames() {
    PropertyType.entries.sortedBy { it.name.length }.forEach {
        println(it.translation)
    }
}

//Задание 3.
//Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum со статусом
//прохождения теста в зависимости от того как выполнится принятая лямбда:
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения - BROKEN
fun testResults(arg: ()-> Unit): TestStatus{
    try {
        arg()
    } catch (e: Throwable){
        return when (e){
            is AssertionError -> TestStatus.FAILED
            else -> TestStatus.BROKEN

        }
    }
    return TestStatus.PASSED
}

//Задание 4.
//Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать
//булево значение. Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по
//какому-либо признаку (расстояние или вес). Вернуть нужно первый элемент из отфильтрованного списка или выкинуть
//исключение если список пустой.
fun filterReturnFirst(arg: (SolarSystemPlanets) -> Boolean): SolarSystemPlanets{
    return SolarSystemPlanets.entries
        .firstOrNull(arg)
        ?: throw RuntimeException("404")
}

//Дополнительные задачи за дополнительные баллы

//Дополнительное задание 1 Светофор
//Заготовка для задачи:

enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

//// Функция для отображения сигнала
fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value) // Выводим сигнал с возвратом каретки
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}
//Создай enum с перечислением для светофора. Enum должен включать цвет из класса Colors, длительность сигнала duration
//и количество миганий blinkTimes (может быть null). Мигание нужно установить только для зелёного сигнала.
enum class TrafficLightSignal(val color: Colors, val duration: Long, val blinkTimes: Int? = null,){
        RED(Colors.RED_COLOR, 4000L),
        YELLOW(Colors.YELLOW_COLOR, 2000L),
        GREEN(Colors.GREEN_COLOR, 3000L),
        GREEN_BLINK(Colors.GREEN_COLOR, 0L, 4)
}
//Реализовать функцию с бесконечным циклом, которая будет выводить сигналы светофора в порядке: красный (например 4 сек),
//жёлтый (например 2 сек), зелёный (например 3 сек), зелёный мигающий (например 4 раза).
fun cycle(){
    while (true){
        TrafficLightSignal.entries.forEach { signal ->
            if (signal.blinkTimes == null) {
                showSignal(signal)
                clear()
            } else {
                repeat(signal.blinkTimes) {
                    showSignal(signal, 300L)
                    clear()
                }
            }
        }
    }
}

//Отображение сигнала выполняется через showSignal(), после чего clear(), чтобы было видимое переключение.

//Мигание выполняется через попеременный вызов showSignal() с переопределением задержки в 300мс (второй аргумент)
//и clear().

//Дополнительное задание 2
//Заготовки для задачи

//enum class CoffeeType(
//    val cost: Double,
//    val coffeeBase: String,
//    val recommendedSugar: Int,
//    val hasMilk: Boolean = false
//) {
//    ESPRESSO(2.50, "Espresso", 0),
//    LATTE(3.00, "Latte", 2, true),
//    CAPPUCCINO(2.75, "Cappuccino", 1, true),
//    AMERICANO(2.25, "Americano", 0);
//
//    fun description() =
//        "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
//}}}

//enum class CharacterTypes {
//    CTO,
//    UX_UI,
//    CRM, // Customer Relationship Manager
//    GAME_DEV,
//    TEAM_LEAD,
//    BACKEND_DEV,
//    PM,
//    SYSADMIN,
//    QA
//}
//Напиши функцию, которая определит, какой тип кофе предложить посетителю исходя из его функциональной принадлежности.

//Эспрессо - СТО или тимлид
//Латте - дизайнеры и геймдев
//Капучино - Менеджеры
//Американо - бэкендеры и сисадмины
//Для QA добавь в enum ещё один вид напитка: Nescafe classic

//Реши задачу через доработку enum CharacterTypes
fun main() {
    cycle()
}