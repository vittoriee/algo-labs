package org.example.lab2.task3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentSort implements Sorting<Student> {
    // сортируем список по выбранному правилу
    private void mergeSort(List<Student> students, int start, int end, Comparator<Student> comparator) {
        // если остался один элемент, он уже на месте
        if (start >= end) {
            return;
        }

        // находим середину
        int middle = start + (end - start) / 2;

        // сортируем левую часть
        mergeSort(students, start, middle, comparator);

        // сортируем правую часть
        mergeSort(students, middle + 1, end, comparator);

        // соединяем обе части
        merge(students, start, middle, end, comparator);
    }

    // соединяем две отсортированные части
    private void merge(
            List<Student> students,
            int start,
            int middle,
            int end,
            Comparator<Student> comparator
    ) {

        // копируем обе части, чтобы не потерять элементы
        List<Student> left = new ArrayList<>(
                students.subList(start, middle + 1)
        );

        List<Student> right = new ArrayList<>(
                students.subList(middle + 1, end + 1)
        );

        int i = 0;
        int j = 0;
        int k = start;

        // сравниваем студентов и ставим их по порядку
        while (i < left.size() && j < right.size()) {

            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                students.set(k, left.get(i));
                i++;
            } else {
                students.set(k, right.get(j));
                j++;
            }

            k++;
        }

        // добавляем то, что осталось слева
        while (i < left.size()) {
            students.set(k, left.get(i));
            i++;
            k++;
        }

        // добавляем то, что осталось справа
        while (j < right.size()) {
            students.set(k, right.get(j));
            j++;
            k++;
        }
    }

    @Override
    public void sort(List<Student> students) {

        // сначала сортируем студентов по возрасту
        mergeSort(
                students,
                0,
                students.size() - 1,
                Comparator.comparingInt(Student::getAge)
        );

        // потом сортируем по имени, сохраняя порядок одинаковых имён
        mergeSort(
                students,
                0,
                students.size() - 1,
                Comparator.comparing(Student::getName)
        );
    }}