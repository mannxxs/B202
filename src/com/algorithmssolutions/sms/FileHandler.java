package com.algorithmssolutions.sms;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/** Persists records as UTF-8 text. Base64 fields safely preserve delimiters. */
public final class FileHandler {
    private FileHandler() {}

    public static void save(Path file, List<Student> students) throws IOException {
        Path absolute = file.toAbsolutePath();
        Path parent = absolute.getParent();
        if (parent != null) Files.createDirectories(parent);
        Path temp = absolute.resolveSibling(absolute.getFileName() + ".tmp");

        try (BufferedWriter writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            writer.write("# Student Management System data v1");
            writer.newLine();
            for (Student s : students) {
                String marks = s.getMarks().stream()
                    .map(String::valueOf)
                    .reduce((a, b) -> a + "," + b).orElse("");
                writer.write(enc(s.getId()) + "|" + enc(s.getName()) + "|" +
                    enc(s.getEmail()) + "|" + enc(s.getCourse()) + "|" + marks);
                writer.newLine();
            }
        }

        try {
            Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING,
                       StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(temp, absolute, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public static List<Student> load(Path file) throws IOException {
        List<Student> result = new ArrayList<>();
        if (!Files.exists(file)) return result;

        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank() || line.startsWith("#")) continue;
                try {
                    String[] fields = line.split("\\\\|", -1);
                    if (fields.length != 5) throw new IllegalArgumentException("Expected 5 fields");
                    Student student = new Student(dec(fields[0]), dec(fields[1]),
                                                   dec(fields[2]), dec(fields[3]));
                    if (!fields[4].isBlank()) {
                        for (String mark : fields[4].split(",")) {
                            student.addMark(Double.parseDouble(mark));
                        }
                    }
                    result.add(student);
                } catch (RuntimeException ex) {
                    System.err.println("Skipping invalid data at line " + lineNumber +
                                       ": " + ex.getMessage());
                }
            }
        }
        return result;
    }

    private static String enc(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }
    private static String dec(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
