package org.example.lab2.task2;

import java.util.ArrayList;
import java.util.List;

public class MergeSort implements Sorting<Integer> {
    private void slice(List<Integer> nums, int start, int end) {
        // если остался один элемент, дальше делить не надо
        if (start >= end) return;

        // находим середину списка
        int middle = start + (end - start) / 2;

        // отдельно сортируем левую часть
        slice(nums, start, middle);

        // отдельно сортируем правую часть
        slice(nums, middle + 1, end);

        // соединяем две отсортированные части
        merge(nums, start, middle, end);
    }

    // соединяем две части в правильном порядке
    private void merge(List<Integer> nums, int start, int middle, int end) {
        // копируем левую часть
        List<Integer> left = new ArrayList<>(
                nums.subList(start, middle + 1)
        );

        // копируем правую часть
        List<Integer> right = new ArrayList<>(
                nums.subList(middle + 1, end + 1)
        );

        // эти переменные нужны для перебора списков
        int i = 0;
        int j = 0;
        int k = start;

        // сравниваем числа из двух частей
        while (i < left.size() && j < right.size()) {

            // если слева число меньше или равно, ставим его первым
            if (left.get(i) <= right.get(j)) {
                nums.set(k, left.get(i));
                i++;
            } else {
                // иначе ставим число из правой части
                nums.set(k, right.get(j));
                j++;
            }

            k++;
        }

        // если в левой части что-то осталось, добавляем это
        while (i < left.size()) {
            nums.set(k, left.get(i));
            i++;
            k++;
        }

        // если в правой части что-то осталось, тоже добавляем
        while (j < right.size()) {
            nums.set(k, right.get(j));
            j++;
            k++;
        }
    }

    @Override
    public void sort(List<Integer> nums) {
        slice(nums, 0, nums.size() - 1);
    }
}
