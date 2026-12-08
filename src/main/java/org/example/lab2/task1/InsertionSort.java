package org.example.lab2.task1;

import java.util.List;

public class InsertionSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        // начинаем со второго элемента так как по первому (от него) сортируем
        for (int i = 1; i < nums.size(); i++) {
            // запоминание числа которое будем ставить на место
            int current = nums.get(i);

            // смотрим на предыдущий элемент
            int j = i - 1;

            // большие числа двигаются вправо
            while (j >= 0 && nums.get(j) > current) {
                nums.set(j + 1, nums.get(j));
                j--;
            }

            // число ставится на его правильное место
            nums.set(j + 1, current);
        }
    }
}
