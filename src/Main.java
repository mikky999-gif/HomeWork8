//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        /*Задача 1
С помощью цикла for выведите в консоль все целые числа от 1 до 10.*/
        System.out.println("Задание 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Целое число " + i);
        }
        /*Задача 2
С помощью цикла for выведите в консоль все целые числа от 10 до 1.*/
        System.out.println("Задание 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println("Целое число " + i);
        }
        /* Задача 3
Выведите в консоль все четные числа от 0 до 17.*/
        System.out.println("Задание 3");
        for (int i = 0; i < 17; i = i + 2) {
            System.out.println("Четное число " + i);
        }
        /*Задача 4
Выведите в консоль все числа от 10 до −10 от бо́льшего числа к меньшему.*/
        System.out.println("Задание 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }
        /*Задача 5
Напишите программу, которая выводит в консоль все високосные года, начиная с 1904 года до 2096.
В консоль результат должен выводиться в формате: «… год является високосным».*/
        System.out.println("Задание 5");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println("Год " + i + " является високосным.");
        }
        /*Задача 6
Напишите программу, которая выводит в консоль последовательность чисел:
7 14 21 28 35 42 49 56 63 70 77 84 91 98*/
        System.out.println("Задание 6");
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println(i);
        }
        /*Задача 7
Напишите программу, которая выводит в консоль последовательность чисел:
1 2 4 8 16 32 64 128 256 512*/
        System.out.println("Задание 7");
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println(i);
        }
        /*Задача 8
Посчитайте с помощью цикла for сумму годовых накоплений, если каждый месяц вы будете откладывать по 29 000 рублей «в банку».
Выведите сумму накоплений за каждый месяц в консоль в формате: «Месяц …, сумма накоплений равна … рублей».*/
        System.out.println("Задание 8");
        int savings = 29000;
        int total = 0;
        for (int i = 0; i < 12; i++) {
            total = total + savings;
            System.out.println(i + "-й месяц сумма накоплений равна " + total + " рублей.");
        }
        System.out.println("Общая сумма накоплений составляет " + total + " рублей.");
        /*Задача 9
Перепишите решение задачи выше при условии, что деньги вы откладывать будете не «в банку»,
а в банк под проценты — 12% годовых. Выведите сумму накоплений за каждый месяц в консоль в формате:
«Месяц …, сумма накоплений равна … рублей».*/
        System.out.println("Задание 9");
        int savings1 = 29000;
        int total1 = 0;
        for (int i = 0; i < 12; i++) {
            total1 = total1 + total1/100;
            total1 = total1 + savings;
            System.out.println(i + "-й месяц сумма накоплений равна " + total1 + " рублей.");
        }
        System.out.println("Общая сумма накоплений составляет " + total1 + " рублей.");
        /*Напишите программу, которая выводит в консоль таблицу умножения на 2:
2*1=2 2*2=4 2*3=6 2*4=8 2*5=10 2*6=12 2*7=14 2*8=16 2*9=18 2*10=20*/
        System.out.println("Задание 10");
        int a = 2;
        int b = 2;
        for (int i = 1; i <= 10; i++) {
            b = a * i;
            System.out.println(a + " * " + i + " = " + b);
        }
    }
}