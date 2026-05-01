package com.airtribe.learntrack.services;

import com.airtribe.learntrack.entities.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;

public class StudentService {
    ArrayList<Student> studentLists = new ArrayList<>();
    public void addStudent(Student student)
    {
        if(student==null)
        {
            System.out.println("Student is null!!!");
        }
        studentLists.add(student);
        System.out.println("Student added Successfully!!!");
    }
    public void removeStudent(int studentIdd)
    {
        boolean isStudentPresent = false;
        for(Student stud:studentLists)
        {
            if(stud.getId()==studentIdd)
            {
                isStudentPresent = true;
                studentLists.remove(stud);
            }
        }

        if(!isStudentPresent)
        {
            System.out.println("Student with this studentId is not present!!!");
        }
        else
        {
            System.out.println("Student removed successfully!!!");
        }

    }

    public void removeStudent(String email)
    {
        boolean isStudentPresent = false;
        for(Student stud:studentLists)
        {
            if(stud.getEmail()==email)
            {
                isStudentPresent = true;
                studentLists.remove(stud);
            }
        }

        if(!isStudentPresent)
        {
            System.out.println("Student with this studentEmail is not present!!!");
        }
        else
        {
            System.out.println("Student removed successfully!!!");
        }
    }
    public EntityNotFoundException updateStudent(Student student)
    {
//        Student stud = new Student(student.getId(),student.getFirstName(),student.getLastName(),student.getEmail(),student.getBatch(),student.isActive());
        boolean isStudentPresent = false;
        for(Student stud:studentLists)
        {
            if(stud==student)
            {
                stud.setId(student.getId());
                stud.setFirstName(student.getFirstName());
                stud.setLastName(student.getLastName());
                stud.setEmail(student.getEmail());
                stud.setBatch(student.getBatch());
                stud.setActive(student.isActive());
                isStudentPresent = true;
                break;
            }
        }

        if(!isStudentPresent)
        {
            return new EntityNotFoundException("Student",student.getId());
        }
        System.out.println("Student updated successfully!!!");
        return null;
    }
    public void listStudents()
    {
        for(Student stud:studentLists)
        {
            System.out.println(stud.getFirstName() + " " + stud.getLastName());
        }
    }

    public void ChangeStatus(Student student)
    {
        student.setActive(!student.isActive());
    }
}
