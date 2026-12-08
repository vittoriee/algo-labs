package org.example.lab3.task3;

import java.util.List;

public class InsertionSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        for (int i = 1; i < nums.size(); i++) {// перебираем список начиная со второго элемента
            var current = nums.get(i);// сохраняем текущий элемент его нужно поставить на правильное место


            int j = i - 1;

            while (j >= 0 && current.compareTo(nums.get(j)) < 0) {// пока не дошли до начала списка и текущий элемент меньше предыдущего
                nums.set(j + 1, nums.get(j));// сдвигаем предыдущий элемент на одну позицию вправо
                j--;
            }

            nums.set(j + 1, current);//текущий элемент идет  на освободившееся правильное место
        }
    }
}