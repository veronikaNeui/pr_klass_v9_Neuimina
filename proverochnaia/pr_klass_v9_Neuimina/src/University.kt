class University(val name:String, var studentsCount:Int, var averageScore:Double) {
    //функция 1, вычисление общего балла всех студентов
    fun calculateTotalScore():Double{
        return studentsCount*averageScore
    }

    //функция 2, проверка аккредитации
    fun isAccredited():Boolean{
        return averageScore>=4.0
    }

    //функция 3, вывод информации
    fun displayInfo(){
        println("Университет: $name, Студентов: $studentsCount, Средний балл: $averageScore")
        if (isAccredited())
        {
            println("Статус: Аккредитован")
        }
        else {
            println("Статус: Не аккредитован")
        }
    }
}