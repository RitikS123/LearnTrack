package com.airtribe.learntrack.services;

import com.airtribe.learntrack.entities.Enrollment;

import java.util.ArrayList;

public class EnrollmentService {
    ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollMent(Enrollment enrollment)
    {
        if(enrollment==null)
        {
            System.out.println("EnrollMent is null!!!");
            return;
        }
        enrollments.add(enrollment);
        System.out.println("EnrollMent addedd!!!");
    }

    public void viewEnrollMents()
    {
        for(Enrollment enrollment:enrollments)
        {
            System.out.println(enrollment.getCourseId() + " " + enrollment.getStudentId());
        }
    }

    public void enrollmentStatus(Enrollment enrollment,String status)
    {
        enrollment.setStatus(status);
        System.out.println("Status updated Successfully!!!");
    }
}
