package org.example.lab3.task1;

import java.util.List;

public class CountingSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        int[] count = new int[128];

        for (int number : nums) {
            count[number]++;
        }

        // начинаем записывать числа обратно в список
        int index = 0;

        for (int i = 0; i < count.length; i++) {
            // добавляем число столько раз, сколько оно встречалось
            while (count[i] > 0) {
                nums.set(index, i);

                index++;
                count[i]--;
            }
        }
    }
}
