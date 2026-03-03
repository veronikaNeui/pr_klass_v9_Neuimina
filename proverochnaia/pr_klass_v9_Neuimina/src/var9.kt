fun main(){
    val universities= mutableListOf<University>()
    val numUniversity:Int
    print("Введите кол-во университетов: ")
    numUniversity= readln()!!.toInt()
    for (i in 1..numUniversity)
    {
        println("Введите данные для университета $i: ")
        print("Название: ")
        val name= readln().toString()
        print("Количество студентов: ")
        val studentsCount= readln()!!.toInt()
        print("Средний балл (например 4.2): ")
        val averageScore= readln()!!.toDouble()
        if (name.isNotEmpty()&&studentsCount>0&&averageScore>=0.0&&averageScore<=5.0)
        {
            val university=University(name,studentsCount,averageScore)
            universities.add(university)
            println("Университет $name успешно добавен")
        }
        else {
            println("Ошибка ввода данных. Университет не добавлен")
        }
    }
    println()
    println("Список университетов")
    println()
    for (university in universities){
        university.displayInfo()
        println("Общий балл: %.2f".format(university.calculateTotalScore()))
        println()
    }
}