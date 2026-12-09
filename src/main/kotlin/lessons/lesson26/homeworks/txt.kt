package lessons.lesson26.homeworks

import java.io.File

//Задача 1.
//Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте,
//существует ли файл. Реши задачу с использованием scope функции без создания переменной.
fun main() {
    fun writeAndCheckFile() {
        File("workspace/task1/example.txt").apply {
            parentFile?.mkdirs()
            createNewFile()
            writeText("Hello, Kotlin")
            if (exists()) {
                println("Файл существует")
            } else {
                println("Файл не найден")
            }

        }
    }

//Задача 2.
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.
    fun createDirCheck() {
        File("workspace/task2/testDir").apply {
            mkdirs()
            if (isDirectory){
                println("Directory")
            }
            else {
                println("Not directory")
            }
            println(absoluteFile)
        }
    }
//Задача 3.
//Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с двумя вложенными
//поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории. Используй scope
//функции для минимизации создания переменных, а так же метод file.resolve("myDir") для создания нового объекта File
//путём добавления к существующему пути ещё одной секции. И так же для других директорий.
    fun makeDirInDir(){
    with(File("workspace/task3/structure")) {
        mkdirs()
        resolve("myDir")
    }.apply {
        mkdir()
        resolve("subDir1").mkdir()
        resolve("subDir2").mkdir()
        val files = list()
        if (files?.toList()?.containsAll(listOf("subDir1", "subDir2")) == true) {
            println("Found")
        } else {
            println("404")
        }
    }
}
        }

//Задача 4.
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
//Удалите директорию workspace/task4 со всем содержимым
    fun createDelete(){
    with(File("workspace/task4/temp")){
        mkdirs()
        resolve("toDelete").createNewFile()
        resolve("andThis").createNewFile()
        resolve("DirDel").mkdir()
        if (parentFile.deleteRecursively()) {
            println("Директория и всё её содержимое удалено")
        } else {
            println("Не удалось удалить директорию")
        }

    }
}

//Задача 5.
//Создайте файл workspace/task5/config/config.txt. Запишите в него список параметров (в формате ключ=значение),
//а затем прочитайте файл и выведите только значения.
fun createMap() {
    File("workspace/task5/config/config.txt").apply {
        parentFile?.mkdirs()
        createNewFile()
        listOf("one = 1", "two = 2").also {
            writeText(it.joinToString("\n"))
        }
        readLines().mapNotNull { line ->
            line.split("=")
                .getOrNull(1)
                ?.trim()
        }.also {
            println(it.joinToString())
        }
    }
}
//Задача 6.
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
    fun walkDirFiles(){
        File("workspace").apply {
            walk().groupBy { if (it.isDirectory) "dir" else "file" }
                .also {
                    println(it["dir"]?.joinToString("\n"))
                    println(it["file"]?.joinToString("\n"))
                }
        }
}

//Задача 7.
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет, создайте его
//и запишите текст "This is a README file.". Проверьте текст в файле.
    fun createReadMe(){
        val text = "This is a README file."
        File("workspace/task7/docs/readme.md").apply {
        parentFile?.mkdirs()
        if (!this.exists()) {
            createNewFile()
            writeText(text)
        }
        check(readText() == text)
    }
}

//Задача 8.
//Создайте файлы
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру
//директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй
//relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative фрагмент
//можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования, например
//workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
fun backup() {
    listOf(
        "workspace/task8/data/1/4/prod/data14.mysql",
        "workspace/task8/data/2/3/prod/data23.mysql",
        "workspace/task8/data/5/2/prod/data52.mysql",
    ).forEach {
        File(it).apply {
            parentFile?.mkdirs()
        }.createNewFile()
    }

    val backup = File("workspace/task8/backup").also { it.mkdirs() }

    File("workspace/task8/data").apply {
        walk().filter { it.isFile }
            .forEach {
                val relative = it.relativeTo(this)
                it.copyTo(backup.resolve(relative), overwrite = true)
            }
    }
}



//Задача "Шифровальщик"
//Цель задания:
//Практика работы с файлами в Kotlin.
//Использование интерфейсов и реализация классов в Kotlin.
//Задача:
//Вам необходимо создать простую систему шифрования файлов. Система должна уметь находить файлы по указанному расширению,
//шифровать содержимое найденных файлов и записывать зашифрованные данные в новые файлы. Оригинальные файлы нужно
//переместить в директорию backup с сохранением их относительных путей.
//Шаги реализации:
//Определите два интерфейса:
//FileProcessor с методами:
//findFilesByExtension(extension: String, directory: File): List<File>
//encryptFiles(files: List<File>, encryptor: Encryptor)
//moveToBackup(files: List<File>, backupDir: File, base: File)
//Encryptor с методом:
//encrypt(content: String): String
//Реализуйте два класса:
//FileProcessorImpl, реализующий FileProcessor.
//EncryptorImpl, реализующий Encryptor.
//Создайте класс EncryptionManager, который:
//Принимает объекты FileProcessor и Encryptor в своём конструкторе.
//Имеет метод encryptFilesInDirectory(directory: File, backupDir: File, extension: String),
//который инициирует процесс поиска, шифрования и перемещения файлов.
//Условия выполнения:
//Используйте простой алгоритм шифрования, например, сдвиг символов на фиксированное число позиций в алфавите.
//При перемещении файлов в директорию backup сохраняйте относительные пути файлов относительно исходной директории.
//Для тестирования создайте несколько тестовых файлов разных типов и выполните шифрование.
//Тестирование:
//Проверьте работу системы шифрования на разных директориях и файлах.
//Убедитесь, что зашифрованные файлы корректно создаются, а оригинальные файлы переносятся в директорию backup.
//Протестируйте систему на различных типах файлов и разных уровнях вложенности директорий.
