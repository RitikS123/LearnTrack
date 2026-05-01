package com.airtribe.learntrack.services;

import com.airtribe.learntrack.entities.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();
    public void addCourse(Course course)
    {
        if(course==null)
        {
            System.out.println("Course is null!!!");
            return;
        }
        courses.add(course);
        System.out.println("Course added successfully!!!");
    }
    public void viewAllCourses()
    {
        for(Course cour:courses)
        {
            System.out.println(cour.getCourseName() + " " + cour.getId());
        }
    }

    public EntityNotFoundException activateOrDeactivate(Course course)
    {
        boolean isCoursePresent = false;
        for(Course course1:courses)
        {
            if(course1==course)
            {
                isCoursePresent = true;
                break;
            }
        }

        if(!isCoursePresent)
        {
            return new EntityNotFoundException("Course",course.getId());
        }
        course.setActive(!course.getActive());

        return null;
    }

}
