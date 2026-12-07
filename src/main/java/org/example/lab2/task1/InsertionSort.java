package org.example.lab2.task1;

import java.util.List;

public class InsertionSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        // начинаем со второго элемента
        for (int i = 1; i < nums.size(); i++) {
            // запоминаем число, которое будем ставить на место
            int current = nums.get(i);

            // смотрим на предыдущий элемент
            int j = i - 1;

            // двигаем большие числа вправо
            while (j >= 0 && nums.get(j) > current) {
                nums.set(j + 1, nums.get(j));
                j--;
            }

            // ставим число на его правильное место
            nums.set(j + 1, current);
        }
    }
}
