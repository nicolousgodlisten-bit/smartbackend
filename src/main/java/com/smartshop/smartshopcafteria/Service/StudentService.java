package com.smartshop.smartshopcafteria.Service;

import com.smartshop.smartshopcafteria.Entity.Students;
import com.smartshop.smartshopcafteria.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor

public class StudentService {
    private final StudentRepository studentRepository;

    //post
    public Students addStudent(Students students){
        return studentRepository.save(students);
    }
    //get
    public Students getStudents(String studentsName){
        return (Students) studentRepository.findByStudentName(studentsName)
                .orElseThrow(()-> new RuntimeException("Mtoto mwenye hilo jina hajapatikan" + studentsName));

    }
    public List<Students> getStudents(){
        return studentRepository.findAll();
    }
    //put
    public Students updateStudents(String studentName, Students update){
        Students students = getStudents(studentName);

        students.setStudentName(update.getStudentName());
        students.setStudentClass(update.getStudentClass());
        students.setStudentBalance(update.getStudentBalance());
        students.setRegistrationNumber(update.getRegistrationNumber());
        students.setParent(update.getParent());

        return studentRepository.save(students);
    }
    //patch
    public Students patchStudent(String studentName, Map<String, Object> update){
        Students students = getStudents(studentName);

        update.forEach((key, value) ->{
            switch (key){
                case "studentName":
                    students.setStudentName((String) value);

                case "studentClass":
                    students.setStudentClass((String) value);

                case "studentBalance":
                    students.setStudentBalance((Double) value);

                case "studentRegistrationNo":
                    students.setRegistrationNumber((String) value);

            }
    });
        return studentRepository.save(students);
   }
   //delete
   public void deleteStudent(String studentName){
        Students students = getStudents(studentName);
        studentRepository.delete(students);
   }

}
