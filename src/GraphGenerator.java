import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.Random;

public class GraphGenerator {
    public static void main(String[] args) {
        int vCount = 5;
        String fileName = "graph.txt";

        // Генерируем случайные координаты для 50 городов
        int[] x = new int[vCount];
        int[] y = new int[vCount];
        Random rand = new Random(42); // Seed для воспроизводимости результатов

        for (int i = 0; i < vCount; i++) {
            x[i] = rand.nextInt(1000); // Координаты от 0 до 1000
            y[i] = rand.nextInt(1000);
        }

        try (PrintWriter writer = new PrintWriter(fileName)) {
            // Используем Locale.US, чтобы double записывался через точку (как требует Scanner)
            writer.printf(Locale.US, "%d\n", vCount);

            // Создаем ребра между всеми парами вершин (полный граф)
            for (int i = 0; i < vCount; i++) {
                for (int j = 0; j < vCount; j++) {
                    if (i != j) {
                        // Считаем Евклидово расстояние
                        double dx = x[i] - x[j];
                        double dy = y[i] - y[j];
                        double weight = Math.sqrt(dx * dx + dy * dy);

                        // Округлим до 1 знака после запятой для красоты
                        weight = Math.round(weight * 10.0) / 10.0;

                        writer.printf(Locale.US, "%d %d %.1f\n", i, j, weight);
                    }
                }
            }
            System.out.println("Файл " + fileName + " успешно сгенерирован на 50 вершин!");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}