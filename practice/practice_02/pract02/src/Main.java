package pract02.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        Задание 1. Учёт времени за неделю (15 минут)
//        Создайте Java Compact File с именем StudyTime (файл StudyTime.java). Программа получает
//        количество дней от 1 до 7 и время занятий в минутах за каждый день (от 0 до 600). Она
//        должна вывести время по дням, сумму, среднее, максимум и количество дней с занятиями не
//        менее 60 минут.

        System.out.print("Количество дней: ");
        Scanner scanner = new Scanner(System.in);
        int day = 0;
        day = scanner.nextInt();
        int[] days = new int[day];
        int dayOfZero = 0;
        int dayCounter = 0;
        int dayOfSix = 0;
        int maxMin = 0;
        for (int min = 1; min < days.length + 1; ++min)
        {
            System.out.print("День " + min + ", минут: ");
            int minForDay = scanner.nextInt();
            days[min - 1] = minForDay;
            if (days[min - 1] == 0)
            {
                ++dayOfZero;
            }
            if (days[min - 1] >= 60)
            {
                ++dayOfSix;
            }
            if (maxMin < days[min - 1])
            {
                maxMin = days[min - 1];
            }
            dayCounter += days[min - 1];
        }
        double sred = (double) dayCounter / days.length;

        System.out.println("Всего минут: " + dayCounter);
        System.out.println("Среднее: " + sred);
        System.out.println("Максимум: " + maxMin);
        System.out.println("Дней больше 60: " + dayOfSix);

//        Создайте Java Compact File с именем BookSearch (файл BookSearch.java). Программа получает
//        размер списка от 1 до 10, затем целые номера книг от 1 до 9999. В списке могут быть
//        повторы. Пользователь вводит номер для поиска. Найдите первое совпадение и покажите
//        номер позиции (от 1), а также индекс (от 0). Если номера нет, выведите сообщение.

        System.out.print("\nКоличество книг: ");
        int bookCount = scanner.nextInt();
        int[] arrBook = new int[bookCount];
        System.out.print("Номера книг: ");
        for(int index = 0; index < bookCount; index++)
        {
            arrBook[index] = scanner.nextInt();
        }
        System.out.print("Список: ");
        for(int index = 0; index < bookCount; index++)
        {
            System.out.print(arrBook[index]);
            if (index < bookCount - 1)
            {
                System.out.print(", ");
            }
        }
        System.out.print("\nИскомый номер: ");
        int check = scanner.nextInt();
        for(int index = 0; index < bookCount; index++)
        {
            if (arrBook[index] == check)
            {
                System.out.println("Первое совпадение: позиция: " + (index + 1));
                System.out.print("Индекс: " + index);
                return;
            }
        }
        System.out.print("Книга не найдена");

    }
}