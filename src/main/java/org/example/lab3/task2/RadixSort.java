package org.example.lab3.task2;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class RadixSort implements Sorting<BigInteger> {
    @Override
    public void sort(List<BigInteger> nums) {
        if (nums.isEmpty()) return;

        // находим самое большое число
        BigInteger max = nums.get(0);

        for (BigInteger number : nums) {
            if (number.compareTo(max) > 0) {
                max = number;
            }
        }

        List<List<BigInteger>> buckets = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            buckets.add(new ArrayList<>());
        }

        BigInteger exp = BigInteger.ONE;

        // повторяем сортировку, пока не проверим все разряды
        while (max.divide(exp).compareTo(BigInteger.ZERO) > 0) {
            // раскладываем числа по корзинам
            for (BigInteger number : nums) {

                // достаём цифру нужного разряда
                int digit = number.divide(exp)
                        .mod(BigInteger.TEN)
                        .intValue();

                // кладём число в корзину с нужной цифрой
                buckets.get(digit).add(number);
            }

            nums.clear();

            // собираем числа обратно по порядку корзин
            for (List<BigInteger> bucket : buckets) {
                nums.addAll(bucket);

                // очищаем корзину для следующего круга
                bucket.clear();
            }

            // переходим к следующему разряду
            exp = exp.multiply(BigInteger.TEN);
        }
    }
}