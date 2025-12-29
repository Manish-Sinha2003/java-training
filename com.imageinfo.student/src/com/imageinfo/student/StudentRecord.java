package com.imageinfo.student;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents information about a student including name and marks.
 * <p>
 * Implements {@link Comparable} to allow sorting students
 * by their marks in ascending order.
 * </p>
 */
class StudentInfo implements Comparable<StudentInfo> {
    /** Student's name */
    private String name;

    /** Student's marks */
    private int marks;

    /**
     * Constructs a new StudentInfo object.
     *
     * @param name  the name of the student
     * @param marks the marks of the student
     */
    public StudentInfo(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    /**
     * Returns the student's name.
     *
     * @return the student's name
     */
    public String getStudentName() {
        return name;
    }

    /**
     * Returns the student's marks.
     *
     * @return the student's marks
     */
    public int getStudentMark() {
        return marks;
    }

    /**
     * Compares this student to another based on marks.
     *
     * @param s the other student to compare with
     * @return a negative integer, zero, or a positive integer
     *         if this student's marks are less than, equal to,
     *         or greater than the specified student's marks
     */
    @Override
    public int compareTo(StudentInfo s) {
        return Integer.compare(marks, s.getStudentMark());
    }

    /**
     * Returns a string representation of the student info.
     *
     * @return a string containing the student's name and marks
     */
    @Override
    public String toString() {
        return "StudentInfo [name=" + name + ", marks=" + marks + "]";
    }
}

/**
 * Demonstrates operations on student records such as:
 * <ul>
 *   <li>Sorting students by marks</li>
 *   <li>Filtering students based on a marks threshold</li>
 * </ul>
 */
public class StudentRecord {

    /**
     * Main method to demonstrate sorting and filtering student records.
     *
     * @param arg command-line arguments (not used)
     */
    public static void main(String arg[]) {

        // Create student list
        ArrayList<StudentInfo> students = new ArrayList<>();

        students.add(new StudentInfo("Manish", 90));
        students.add(new StudentInfo("Rahul", 85));
        students.add(new StudentInfo("Krishan", 91));
        students.add(new StudentInfo("Aman", 89));
        students.add(new StudentInfo("Ritesh", 59));
        students.add(new StudentInfo("Rupesh", 53));

        // 1. Sorting students by marks
        Collections.sort(students);
        System.out.println("======== Printing student information in increasing order ========");
        System.out.println(students);

        // 2. Filtering students with marks greater than 60
        ArrayList<StudentInfo> filteredStudent = new ArrayList<>();
        students.forEach(s -> {
            if (s.getStudentMark() > 60) {
                filteredStudent.add(s);
            }
        });

        System.out.println("======= Printing filtered students (marks > 60) ========");
        System.out.println(filteredStudent);
    }
}
