package org.example.lab3.task1;

import java.util.List;

public class CountingSort implements Sorting<Integer> {// создаём класс CountingSort, который реализует интерфейс Sorting для чисел типа Integer
    @Override
    public void sort(List<Integer> nums) {
        int[] count = new int[128];// массив для подсчёта количества повторений каждого числа


        for (int number : nums) {// перебор чисел в списке

            count[number]++;// увеличиваем счётчик на 1 для числа которое встретили
        }

        // начинаем записывать числа обратно в список
        int index = 0;

        for (int i = 0; i < count.length; i++) {// перебираем все ячейки массива(count от 0 до 127)
            // добавляем число столько раз сколько оно встречалось
            while (count[i] > 0) {// пока счётчик числа больше нуля продолжаем записывать его в список
                nums.set(index, i);

                index++;
                count[i]--;
            }
        }
    }
}
