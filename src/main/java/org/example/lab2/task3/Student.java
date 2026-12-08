package org.example.lab2.task3;

public class Student implements Comparable<Student> {
    private final String name;//приватное неизменяемое поле для хранения имен студентов
    private final int age;// для хранения возраста студента

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {// метод для получения имени студента
        return name;
    }

    public int getAge() {// метод для получения возраста студента
        return age;
    }

    @Override//переопределяем метод класса Object
    public String toString() {
        return name + " " + age;
    }

    @Override //переопределяем метод compareTo
    public int compareTo(Student o) {//сравнение данного студента с другим студентом
        return 0;
    }
}