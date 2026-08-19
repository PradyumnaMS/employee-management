package com.luv2code.demo.rest;

import com.luv2code.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

//    we create the list for every request, which is not good. for "getStudents" method
//    So, Define a field
//    Load the field with data
//    Do it only once

    private List<Student> theStudents;

//    @PostConstruct is called only once after the given bean is created
    @PostConstruct
    public void loadData(){
        theStudents = new ArrayList<>();

        theStudents.add(new Student("Poornima", "Patel"));
        theStudents.add(new Student("Mario", "Rossi"));
        theStudents.add(new Student("Mary", "Smith"));
    }

//    meaning to say that, this particular method will be cllad once as its marked
//    with @PostConstruct


//    define endpoint for "/students" - return a list of students

    @GetMapping("/students")
    public List<Student> getStudents(){

//        List<Student> theStudents = new ArrayList<>();
//
//        theStudents.add(new Student("Poornima", "Patel"));
//        theStudents.add(new Student("Mario", "Rossi"));
//        theStudents.add(new Student("Mary", "Smith"));

        return theStudents;
    }

//    define endpoint or "/student/{studentId}" - return student at index
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {
//        just index into the list... keep it simple for now

//        check the studentId against the list size
        if(studentId < 0 || studentId >= theStudents.size()) {
            throw new StudentNotFoundException("Student id not found -  " + studentId);
        }
        return theStudents.get(studentId);
    }

//    Add an exception handler using @ExceptionHandler
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc) {
        StudentErrorResponse error = new StudentErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception exc) {
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(exc.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}
