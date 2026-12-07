package org.example.lab1;

import java.util.Stack;

public class Main {
    public static boolean isValid(String str) { // проверка правильности скобок в строке
        Stack<Character> stack = new Stack<>(); // создание пустого стека в котором будут храненится открывающиеся скобоки

        for (char c : str.toCharArray()) { // Переборка каждого символа строки по очереди

            if (c == '(' || c == '[' || c == '{') { // Проверяка является ли символ открывающей скобкой
                stack.push(c); // То добавляем открывающую скобку в стек
            } else { // Если символ не открывающая скобка

                if (stack.empty()) return false; // Если стек пустой закрывающаяй скобка не соответствует открывающая

                char x = stack.pop(); // удаление последний открывающейся скобки из стека и сохраняем её в x

                if (c == ')' && x != '(') return false; // Проверка соответствия ) скобке (
                if (c == ']' && x != '[') return false; // Проверка соответствия ] скобке [
                if (c == '}' && x != '{') return false; // Проверка соответствия } скобке {
            }
        }

        return stack.empty(); // Возвращаем true (если стек пуст) или будет false
    }

    public static void main(String[] args) {
        System.out.println(isValid("[](){}"));  // Проверка строки на результат true
        System.out.println(isValid("[({})]"));  // проверка строки на true
        System.out.println(isValid("[(])"));    // Проверка на false
        System.out.println(isValid("({}"));     // Ппроверка на false
    }
}