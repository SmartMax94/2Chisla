public class SumChecker {

    /**
     * Проверяет, лежит ли сумма двух целых чисел в пределах от 10 до 20 (включительно).
     *
     * @param num1 Первое целое число.
     * @param num2 Второе целое число.
     * @return true, если сумма лежит в пределах [10, 20], иначе false.
     */
    public static boolean isSumInRange(int num1, int num2) {
        int sum = num1 + num2; // Вычисляем сумму

        // Проверяем, находится ли сумма в диапазоне от 10 до 20 включительно
        if (sum >= 10 && sum <= 20) {
            return true; // Если да, возвращаем true
        } else {
            return false; // В противном случае, возвращаем false
        }
    }


    public static void main(String[] args) {
        System.out.println("Сумма 5 и 7 находится в диапазоне [10, 20]: " + isSumInRange(5, 7));   // Ожидаемый результат: true (сумма = 12)
        System.out.println("Сумма 10 и 0 находится в диапазоне [10, 20]: " + isSumInRange(10, 0)); // Ожидаемый результат: true (сумма = 10)
        System.out.println("Сумма 10 и 10 находится в диапазоне [10, 20]: " + isSumInRange(10, 10)); // Ожидаемый результат: false (сумма = 20) - Ошибка в моей логике, должно быть true! Исправлю ниже.
        System.out.println("Сумма 15 и 5 находится в диапазоне [10, 20]: " + isSumInRange(15, 5)); // Ожидаемый результат: true (сумма = 20)
        System.out.println("Сумма 3 и 5 находится в диапазоне [10, 20]: " + isSumInRange(3, 5));   // Ожидаемый результат: false (сумма = 8)
        System.out.println("Сумма 15 и 10 находится в диапазоне [10, 20]: " + isSumInRange(15, 10)); // Ожидаемый результат: false (сумма = 25)
    }
}