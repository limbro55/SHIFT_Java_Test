package Shift;
import java.io.*;
import java.util.*;

public class Project {


    private static String outputPath = ".";
    private static String prefix = "";
    private static boolean append = false;
    private static boolean shortStats = false;
    private static boolean fullStats = false;

    private static BufferedWriter intWriter;
    private static BufferedWriter floatWriter;
    private static BufferedWriter stringWriter;

    private static long intCount = 0;
    private static long floatCount = 0;
    private static long stringCount = 0;

    private static long intMin = Long.MAX_VALUE;
    private static long intMax = Long.MIN_VALUE;
    private static long intSum = 0;

    private static double floatMin = Double.MAX_VALUE;
    private static double floatMax = -Double.MAX_VALUE;
    private static double floatSum = 0;

    private static int stringMinLen = Integer.MAX_VALUE;
    private static int stringMaxLen = 0;

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Не указаны входные файлы.");
            return;
        }

        List<String> inputFiles = parseArguments(args);
        if (inputFiles.isEmpty()) {
            System.err.println("Не указаны входные файлы.");
            return;
        }

        for (String file : inputFiles) {
            processFile(file);
        }

        closeWriters();
        printStatistics();
    }

    private static List<String> parseArguments(String[] args) {
        List<String> files = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-o":
                    if (i + 1 < args.length)
                        outputPath = args[++i];
                    break;
                case "-p":
                    if (i + 1 < args.length)
                        prefix = args[++i];
                    break;
                case "-a":
                    append = true;
                    break;
                case "-s":
                    shortStats = true;
                    break;
                case "-f":
                    fullStats = true;
                    break;
                default:
                    files.add(args[i]);
            }
        }

        if (shortStats && fullStats) {
            System.err.println("Нельзя использовать -s и -f одновременно.");
            System.exit(1);
        }

        return files;
    }

    // ======== ОБРАБОТКА ФАЙЛА ========
    private static void processFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                detectAndProcess(line);
            }

        } catch (IOException e) {
            System.err.println("Ошибка чтения файла " + fileName + ": " + e.getMessage());
        }
    }

    // ======== ОПРЕДЕЛЕНИЕ ТИПА ========
    private static void detectAndProcess(String line) {
        if (tryInteger(line)) return;
        if (tryFloat(line)) return;
        processString(line);
    }

    private static boolean tryInteger(String line) {
        try {
            long value = Long.parseLong(line);
            writeInteger(line);
            intCount++;
            intMin = Math.min(intMin, value);
            intMax = Math.max(intMax, value);
            intSum += value;
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static boolean tryFloat(String line) {
        try {
            double value = Double.parseDouble(line);
            writeFloat(line);
            floatCount++;
            floatMin = Math.min(floatMin, value);
            floatMax = Math.max(floatMax, value);
            floatSum += value;
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static void processString(String line) {
        writeString(line);
        stringCount++;
        int len = line.length();
        stringMinLen = Math.min(stringMinLen, len);
        stringMaxLen = Math.max(stringMaxLen, len);
    }

    // ======== ЗАПИСЬ В ФАЙЛЫ ========
    private static void writeInteger(String value) {
        try {
            if (intWriter == null)
                intWriter = createWriter("integers.txt");
            intWriter.write(value);
            intWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи integer: " + e.getMessage());
        }
    }

    private static void writeFloat(String value) {
        try {
            if (floatWriter == null)
                floatWriter = createWriter("floats.txt");
            floatWriter.write(value);
            floatWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи float: " + e.getMessage());
        }
    }

    private static void writeString(String value) {
        try {
            if (stringWriter == null)
                stringWriter = createWriter("strings.txt");
            stringWriter.write(value);
            stringWriter.newLine();
        } catch (IOException e) {
            System.err.println("Ошибка записи string: " + e.getMessage());
        }
    }

    private static BufferedWriter createWriter(String name) throws IOException {
        File dir = new File(outputPath);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("Не удалось создать директорию: " + outputPath);
        }
        return new BufferedWriter(
                new FileWriter(new File(dir, prefix + name), append));
    }

    private static void closeWriters() {
        try { if (intWriter != null) intWriter.close(); } catch (IOException ignored) {}
        try { if (floatWriter != null) floatWriter.close(); } catch (IOException ignored) {}
        try { if (stringWriter != null) stringWriter.close(); } catch (IOException ignored) {}
    }

    // ======== СТАТИСТИКА ========
    private static void printStatistics() {

        if (!shortStats && !fullStats) return;

        if (shortStats) {
            System.out.println("Integers count: " + intCount);
            System.out.println("Floats count: " + floatCount);
            System.out.println("Strings count: " + stringCount);
        }

        if (fullStats) {
            System.out.println("Integers:");
            System.out.println("Count: " + intCount);
            if (intCount > 0) {
                System.out.println("Min: " + intMin);
                System.out.println("Max: " + intMax);
                System.out.println("Sum: " + intSum);
                System.out.println("Average: " + (double) intSum / intCount);
            }

            System.out.println("\nFloats:");
            System.out.println("Count: " + floatCount);
            if (floatCount > 0) {
                System.out.println("Min: " + floatMin);
                System.out.println("Max: " + floatMax);
                System.out.println("Sum: " + floatSum);
                System.out.println("Average: " + floatSum / floatCount);
            }

            System.out.println("\nStrings:");
            System.out.println("Count: " + stringCount);
            if (stringCount > 0) {
                System.out.println("Shortest length: " + stringMinLen);
                System.out.println("Longest length: " + stringMaxLen);
            }
        }
    }
}