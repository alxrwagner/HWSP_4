//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        int age = 15;
        System.out.print("Если возраст человека равен " + age + ", то он ");
        if (age >= 18){
            System.out.println("совершеннолетний");
        }else {
            System.out.println("несовершеннолетний");
        }

        //Задача 2
        int temperature = 3;
        System.out.print("На улице " + temperature + ", ");
        if (temperature <= 5){
            System.out.println("нужно надеть шапку");
        }else {
            System.out.println("можно идти без шапки");
        }

        //Задача 3
        int speed = 90;
        System.out.print("Скорость " + speed + ", ");
        if (speed <= 60){
            System.out.println("можно ездить спокойно");
        }else {
            System.out.println("придется заплатить штраф");
        }

        //Задача 4
        int yearsOld = 23;
        System.out.print("Возраст человека " + yearsOld + ", ему нужно ");
        if (yearsOld >= 2 && yearsOld <= 6){
            System.out.println("ходить в детский сад");
        } else if (yearsOld >= 7 && yearsOld <= 17) {
            System.out.println("ходить в школу");
        } else if (yearsOld >= 18 && yearsOld <= 24) {
            System.out.println("ходить в университет");
        } else if (yearsOld > 24) {
            System.out.println("ходить на работу");
        }

        //Задача 5
        int ageOfChild = 17;
        System.out.print("Возраст ребенка " + ageOfChild + ", ему ");
        if (ageOfChild < 5){
            System.out.println("нельзя кататься на аттракционе");
        } else if (ageOfChild >= 5 && ageOfChild <= 14) {
            System.out.println("можно кататься на аттракционе в сопровождении");
        } else {
            System.out.println("можно кататься на аттракционе без сопровождения взрослого");
        }

        //Задача 6
        int passengerCapacity = 102;
        int seatingCapacity = 60;
        int standingCapacity = passengerCapacity - seatingCapacity;

        int passengerCount = 105;

        System.out.println("В вагоне находится " + passengerCount + " человек");
        if (passengerCount < 60){
            System.out.println(" осталось " + (passengerCapacity - passengerCount) + " мест. " +
                    "Из них " + (seatingCapacity - passengerCount) + " сидячих мест и " + standingCapacity + " стоячих мест");
        } else if (passengerCount >= 60 && passengerCount < passengerCapacity) {
            System.out.println(" осталось " + (passengerCapacity - passengerCount) + " стоячих мест.");
        } else {
            System.out.println(", вагон забит и мест нет");
        }

        //Задача 7
        int one = 1;
        int two = 2;
        int three = 3;

        System.out.print("Самое больше число ");
        if (one > two && one > three){
            System.out.println(" ONE");
        } else if (two > one && two > three) {
            System.out.println(" TWO");
        } else System.out.println(" THREE");
    }
}