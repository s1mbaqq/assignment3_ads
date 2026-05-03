import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод данных
        System.out.print("Array size: ");
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int[] weights = new int[n];
        System.out.print("Weights: ");
        for (int i = 0; i < n; i++) {
            weights[i] = scanner.nextInt();
        }

        System.out.print("Days: ");
        int totalDays = scanner.nextInt();

        // Расчет результата
        int result = findMinimumCapacity(weights, totalDays);
        System.out.println("Minimum capacity: " + result);
    }

    /**
     * Метод бинарного поиска минимальной емкости корабля.
     */
    public static int findMinimumCapacity(int[] weights, int days) {
        // Нижняя граница: самый тяжелый груз (меньше этой емкости мы не сможем взять хотя бы один предмет)
        // Используем .orElse(0), чтобы избежать ошибки на пустом массиве
        int left = Arrays.stream(weights).max().orElse(0);

        // Верхняя граница: сумма всех грузов (перевозим всё за 1 день)
        int right = Arrays.stream(weights).sum();

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canShipWithinDays(weights, days, mid)) {
                right = mid - 1; // Пробуем уменьшить емкость
            } else {
                left = mid + 1;  // Текущей емкости мало, нужно увеличить
            }
        }

        return left;
    }

    /**
     * Вспомогательный метод для проверки возможности перевозки.
     */
    private static boolean canShipWithinDays(int[] weights, int daysLimit, int capacity) {
        if (capacity == 0) return false;

        int currentDays = 1;
        int currentLoad = 0;

        for (int weight : weights) {
            if (currentLoad + weight > capacity) {
                currentDays++;
                currentLoad = weight;
            } else {
                currentLoad += weight;
            }
        }

        return currentDays <= daysLimit;
    }
}