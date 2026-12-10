package com.nikhil.sms.dao;

import com.nikhil.sms.model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

/**
 * Stores student records in a local text file.
 * Text fields are Base64-encoded so commas, tabs and special characters are safe.
 */
public class StudentDAO {
    private final Path dataFile;

    public StudentDAO() {
        this(Path.of("data", "students.txt"));
    }

    // Package-independent constructor makes file storage easy to test.
    public StudentDAO(Path dataFile) {
        this.dataFile = dataFile;
    }

    public boolean addStudent(Student student) throws IOException {
        List<Student> students = findAll();
        if (emailAlreadyExists(students, student.getEmail(), 0)) {
            return false;
        }

        int nextId = students.stream()
                .mapToInt(Student::getId)
                .max()
                .orElse(0) + 1;
        student.setId(nextId);
        students.add(student);
        saveAll(students);
        return true;
    }

    public boolean updateStudent(Student updatedStudent) throws IOException {
        List<Student> students = findAll();
        if (emailAlreadyExists(students, updatedStudent.getEmail(), updatedStudent.getId())) {
            return false;
        }

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == updatedStudent.getId()) {
                students.set(i, updatedStudent);
                saveAll(students);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(int id) throws IOException {
        List<Student> students = findAll();
        boolean removed = students.removeIf(student -> student.getId() == id);
        if (removed) {
            saveAll(students);
        }
        return removed;
    }

    public Student findById(int id) throws IOException {
        return findAll().stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Student> findAll() throws IOException {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(dataFile)) {
            return students;
        }

        List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }
            String[] fields = line.split("\\t", -1);
            if (fields.length != 5) {
                throw new IOException("Invalid student record at line " + (i + 1));
            }
            try {
                students.add(new Student(
                        Integer.parseInt(fields[0]),
                        decode(fields[1]),
                        decode(fields[2]),
                        decode(fields[3]),
                        Integer.parseInt(fields[4])
                ));
            } catch (IllegalArgumentException exception) {
                throw new IOException("Could not read student record at line " + (i + 1), exception);
            }
        }
        return students;
    }

    private boolean emailAlreadyExists(List<Student> students, String email, int excludedId) {
        return students.stream().anyMatch(student ->
                student.getId() != excludedId
                        && student.getEmail().equalsIgnoreCase(email));
    }

    private void saveAll(List<Student> students) throws IOException {
        Path parent = dataFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        List<String> lines = students.stream()
                .map(student -> student.getId() + "\t"
                        + encode(student.getName()) + "\t"
                        + encode(student.getEmail()) + "\t"
                        + encode(student.getCourse()) + "\t"
                        + student.getAge())
                .toList();

        Path temporaryFile = dataFile.resolveSibling(dataFile.getFileName() + ".tmp");
        Files.write(temporaryFile, lines, StandardCharsets.UTF_8);
        try {
            Files.move(temporaryFile, dataFile,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(temporaryFile, dataFile, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private String encode(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String decode(String value) {
        return new String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8);
    }
}
