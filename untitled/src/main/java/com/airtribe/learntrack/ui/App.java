package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entities.Student;
import com.airtribe.learntrack.services.StudentService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        StudentService studentService = new StudentService();
        Student s1 = new Student(1,"Ritik","Sharma","ritik@123","JAVA",true);

        Student s2 = new Student(2,"Ritik2","Sharma2","ritik@1234","PYTHON",true);

        studentService.addStudent(s1);
        studentService.addStudent(s2);

        studentService.listStudents();
//        System.out.println( "Hello World!" );
    }
}
