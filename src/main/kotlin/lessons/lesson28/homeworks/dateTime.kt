package lessons.lesson28.homeworks

import java.text.DateFormat
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

fun main() {


//Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val currentTime = Instant.now()
    println(currentTime)

//Создай дату своего дня рождения.
    val myBirthday = LocalDate.of(1987, 7, 2)
//Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val myAge = Period.between(myBirthday, LocalDate.now())
    println(myAge.years)

    //Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того, содержит ли
//аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени. В форматированном значении
//нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте. Обработай в методе все
//типы дат, которые знаешь. Реализуй два варианта функции - с собственным форматированием и с форматами из ISO коллекции.
//Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй
//в них метод now()
    fun formatedDate(arg: Temporal) {
        when (arg) {
            is LocalDate -> "dd-MMM-YYYY"
            is LocalTime -> "HH часов mm минут ss секунд"
            is LocalDateTime -> "dd-MM-YYYY HH-mm-ss"
            is ZonedDateTime -> "dd MMM YYYY HH:mm:ss:SSS z"
            is OffsetDateTime -> "dd MMM YYYY HH:mm:ss ZZZ"
            else -> throw IllegalArgumentException("404")
        }.let {
            DateTimeFormatter.ofPattern(it).format(arg)
        }.also { println(it) }
    }
    formatedDate(LocalTime.of(15, 0, 0))
    formatedDate(LocalDateTime.of(2000, 12, 20, 12, 0, 0))
    formatedDate(LocalDate.of(2011, 1, 11))
    formatedDate(
        ZonedDateTime.of(
            1999, 11, 1, 12, 0, 0,
            0, ZoneId.of("America/New_York")
        )
    )
    formatedDate(OffsetDateTime.of(2222, 12, 1, 12, 11, 59, 11, ZoneOffset.of("+05:00")))


    //Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому
//поколению принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно,
//и "Зумер" для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих
//диапазонов, функция должна печатать "Не определено". Для сравнения дат используй методы isAfter(otherDate) и i
//sBefore(otherDate) или проверку вхождения в диапазон. Объекты с эталонными датами вынеси в приватные поля файла с
//методом identifyGeneration.
    fun LocalDate.identifyGeneration(){
        when (year){
            in 1946..1964 -> println("Бумер")
            in 1997 .. 2012 -> println("Зумер")
            else -> println("Не определено")
    }
    }
//Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату
//в месяц и день.
//Выведи первую отформатированную дату, прибавив к ней 10 дней.
//Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    val date1 = LocalDate.of(2023, 2, 25)
    val date2 = LocalDate.of(2024, 2,25)
    println(date1.plusDays(10).format(DateTimeFormatter.ISO_DATE))
    println(date2.plusDays(10).format(DateTimeFormatter.ISO_DATE))
}