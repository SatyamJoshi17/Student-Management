
package com.example.student_management_api.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.student_management_api.model.Student;

@Service
public class StudentService {

    private final Map<Integer, Student> students = new HashMap<>();

    private int nextId = 1;

    public Student addStudent(Student student) {

        student.setId(nextId++);

        students.put(student.getId(), student);

        return student;
    }

    public Map<Integer, Student> getAllStudents() {

        return students;
    }

    public Student getStudentById(int id) {

        return students.get(id);
    }

    public Student updateStudent(int id, Student newStudent) {

        if (!students.containsKey(id)) {
            return null;
        }

        newStudent.setId(id);

        students.put(id, newStudent);

        return newStudent;
    }

    public boolean deleteStudent(int id) {

        return students.remove(id) != null;
    }
}
