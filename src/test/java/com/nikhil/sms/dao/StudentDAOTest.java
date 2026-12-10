package com.nikhil.sms.dao;

import com.nikhil.sms.model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class StudentDAOTest {
    @TempDir
    Path tempDir;

    @Test
    void addsAndFindsStudent() throws IOException {
        StudentDAO dao = new StudentDAO(tempDir.resolve("students.txt"));
        Student student = new Student("Nikhil", "nikhil@example.com", "CSE", 20);

        assertTrue(dao.addStudent(student));
        assertTrue(student.getId() > 0);
        assertEquals("Nikhil", dao.findById(student.getId()).getName());
    }

    @Test
    void preventsDuplicateEmailsIgnoringCase() throws IOException {
        StudentDAO dao = new StudentDAO(tempDir.resolve("students.txt"));
        assertTrue(dao.addStudent(new Student("Nikhil", "nikhil@example.com", "CSE", 20)));
        assertFalse(dao.addStudent(new Student("Rahul", "NIKHIL@example.com", "ISE", 21)));
    }

    @Test
    void updatesAndDeletesStudent() throws IOException {
        StudentDAO dao = new StudentDAO(tempDir.resolve("students.txt"));
        Student student = new Student("Nikhil", "nikhil@example.com", "CSE", 20);
        dao.addStudent(student);

        Student updated = new Student(student.getId(), "Nikhil M", "nikhil@example.com", "CSE", 21);
        assertTrue(dao.updateStudent(updated));
        assertEquals(21, dao.findById(student.getId()).getAge());

        assertTrue(dao.deleteStudent(student.getId()));
        assertNull(dao.findById(student.getId()));
    }

    @Test
    void dataPersistsWhenDaoIsRecreated() throws IOException {
        Path file = tempDir.resolve("students.txt");
        StudentDAO firstRun = new StudentDAO(file);
        firstRun.addStudent(new Student("Nikhil", "nikhil@example.com", "CSE", 20));

        StudentDAO secondRun = new StudentDAO(file);
        assertEquals(1, secondRun.findAll().size());
    }
}
