package lessons.lesson25.homeworks
//Задание 1. Функция высшего порядка.
//Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения.
//Функция timeTracker должна возвращать затраченное время в миллисекундах. Для измерения времени используйте
//System.currentTimeMillis() до и после выполнения переданной функции.
fun timeTracker(fn: () -> Unit): Long{
    val start = System.currentTimeMillis()
    fn()
    return System.currentTimeMillis() - start
}

//Для проверки результата можно выполнить в ней например такой ресурсоёмкий код:
    val myFunction = {
    val list = List(10000000) { (0..10000).random() }
    list.sorted()
}
//Задания для работы со scope функциями
//Давайте создадим два класса, которые будут использоваться в заданиях для демонстрации работы scope функций с
//преобразованием объектов и инициализацией или обновлением полей. Классы будут представлять собой Person и Employee,
//где Employee может быть создан на основе данных класса Person.
//Классы для выполнения заданий
class Person(val name: String, val age: Int) {
   var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
   var email: String = ""
   var department: String = "General"
}

//Задание 2: Использование apply для инициализации объекта Employee
//Создайте объект Employee и используйте apply для инициализации его полей email и department.

val man = Employee("Anatoly", 55, "QA").apply {
    email = "mail@mail.ru"
    department = "hz"
}
//Задание 3: Использование also для логирования.
//Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом, отформатированном
//виде. Используй with для создания контекста Person и возможности использовать поля объекта напрямую без обращения к
//переменной.
//Создайте объект Person и используйте also для добавления почты и печати данных в консоль с помощью метода который
//только что создали.
fun fn1(man: Person): Unit{
    with(man) {
        println("""имя: $name
            |возраст: $age
            |почта: $email
        """.trimMargin())
    }
}
//Задание 4: Использование with для преобразования Person в Employee.
//Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee, указав дополнительно
//должность. Возвращаемым значением должен быть новый объект Employee.
val human = Person("Алекс",300)
val workman = with(human) {
    Employee(name, age, "QA").also {
        it.email = email
        it.department = "hz2"
    }
}

//Задание 5: Использование run для преобразования и инициализации Employee.
//Перепиши предыдущую задачу на использование run вместо with.

val workman2 = human.run {
    Employee(name, age, "QA").also {
        it.email = email
        it.department = "hz2"
    }
}
//Задание 6: Использование let для безопасного преобразования Person в Employee.
//Создайте функцию toEmployee, которая расширяет класс Person, который может быть null. В функции используйте функцию
//let для создания Employee, только если объект Person не null. В противном случае возвращается null

fun Person?.toEmployee(position: String, depart: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
            department = depart
        }
    } }
fun main() {
    println(timeTracker { myFunction() })
}

val person = Person("Вася", 100500).also {
    it.email = "mail@mail.com"
    fn1(it)
}