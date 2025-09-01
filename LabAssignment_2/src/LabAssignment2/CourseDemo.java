/*
This program will define three course objects.
Construct them using information for courses you are currently taking, have previously taken, or plans taking.
Display each of the courses to standard output

- Written by: An Nguyen
- Date: 02/17/2025
 */
public class CourseDemo
{
    public static void main(String[] args)
    {
        // Create 3 Course objects: currently taking, previously taken, and plan on taking
        // Course currently taking
        Course course1 = new Course("Calculus 1", "Limits, Derivatives, Integrals", "MATH 2413");
        // Course previously taken:
        Course course2 = new Course("Programming Fundamentals 1", "Introduction to basic programming in C", "COSC 1436");
        // Course planned to take:
        Course course3 = new Course("Introduction to Python Programming", "Fundamental programming concept using Python", "ITSE 1370");

        // Display first course
        System.out.println("COURSE 1");
        System.out.println("Course Name: " + course1.getTitle());
        System.out.println("Course Description: " + course1.getDescription());
        System.out.println("Course Number: " + course1.getNumber());
        System.out.println("============================");

        // Display second course
        System.out.println("COURSE 2");
        System.out.println("Course Name: " + course2.getTitle());
        System.out.println("Course Description: " + course2.getDescription());
        System.out.println("Course Number: " + course2.getNumber());
        System.out.println("============================");

        // Display third course
        System.out.println("COURSE 3");
        System.out.println("Course Name: " + course3.getTitle());
        System.out.println("Course Description: " + course3.getDescription());
        System.out.println("Course Number: " + course3.getNumber());
        System.out.println("============================");

    }

}
