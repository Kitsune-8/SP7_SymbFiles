import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class LongestLSequence {
    public static void main(String[] args) {
        String filename = "C:\\Учёба\\Системное программирование\\3 курс\\SP7\\zadanie24_2.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int maxLength = 0;
            int currentLength = 0;

            while ((line = reader.readLine()) != null) {
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);

                    if (c == 'L') {
                        currentLength++;
                        if (currentLength > maxLength) {
                            maxLength = currentLength;
                        }
                    } else {
                        currentLength = 0;
                    }
                }
            }

            if (maxLength == 0) {
                System.out.println("В файле нет символов 'L'");
            } else {
                System.out.println("Длина самой длинной последовательности символов 'L': " + maxLength);
            }

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}