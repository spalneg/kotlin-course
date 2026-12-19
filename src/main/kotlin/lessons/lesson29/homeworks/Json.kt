package lessons.lesson29.homeworks
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

//Задание 1.
//Создай дата класс сотрудника компании Employee, содержащий:
//имя
//статус трудоустройства (булево)
//дата рождения (строка)
//должность CharacterTypes
//список подчинённых с типом Employee
enum class CharacterTypes {
   CTO,
   UX_UI,
   CRM, // Customer Relationship Manager
   FRONTEND_DEV,
   TEAM_LEAD,
   BACKEND_DEV,
   PM,
   SYSADMIN,
   QA
}
data class Employee(
    val name: String,
    val employed: Boolean,
    val birthday: String,
    val position: CharacterTypes,
    val subordinate: List<Employee> = emptyList()
)

//Задание 2.
//Создай объекты рабочей группы так, чтобы у CTO был PM и CRM, у PM было два тим-лида (на фронт и бэк) и у каждого было
//по группе сотрудников подходящего для его стека профиля.
val sysadmin = Employee(
    "Вася",
    true,
    "01.01.2000",
    CharacterTypes.SYSADMIN
)

val backendDev = Employee(
    "Юлия",
    true,
    "01.01.2001",
    CharacterTypes.BACKEND_DEV
)

val frontendDev = Employee(
    "Кузя",
    true,
    "01.01.2003",
    CharacterTypes.FRONTEND_DEV
)

val uxUi = Employee(
    "Джонни",
    true,
    "01.01.2004",
    CharacterTypes.UX_UI
)

val QA = Employee(
    "Мася",
    true,
    "01.01.2005",
    CharacterTypes.QA
)

val teamLeadF = Employee(
    "Фроня",
    true,
    "01.01.2006",
    CharacterTypes.TEAM_LEAD,
    listOf(frontendDev, uxUi)
)

val teamLeadB = Employee(
    "Бэка",
    true,
    "01.01.2007",
    CharacterTypes.TEAM_LEAD,
    listOf(backendDev, sysadmin,QA)
)

val pm = Employee(
    "Женя",
    true,
    "01.01.2008",
    CharacterTypes.PM,
    listOf(teamLeadB, teamLeadF)
)

val crm = Employee(
    "Саша",
    true,
    "01.01.2009",
    CharacterTypes.CRM
)

val cto = Employee(
    "Кот",
    true,
    "01.01.2010",
    CharacterTypes.CTO,
    listOf(crm, pm)
)
//Задание 3.
//Создай функцию в которой:
//сериализуй CTO в текст с настройкой prettyPrinting
//текст запиши в файл в корне проекта.
fun main() {
    val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()
    val json = gson.toJson(cto)
    val file = File("sto.json")
    file.writeText(json)

//Задание 4.
//Создай функцию в которой:
//прочитай текст из файла
//десериализуй его в объект класса Employee
//распечатай в консоль

    fun readPrintJson(file: String) {
        val json = File(file).readText()
        val gson = Gson()
        println(gson.fromJson(json, Employee::class.java))
    }

    readPrintJson("sto.json")
}

