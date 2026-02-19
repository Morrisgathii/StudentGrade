/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentgrade;

/**
 *
 * @author Admin
 */
public class Student {

    private String studentName;
    private float studentGrade;
    public Student(String name){
        this.studentName=name;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public float getStudentGrade() {
        return studentGrade;
    }

    public void setStudentGrade(float studentGrade) {
        this.studentGrade = studentGrade;
    }

}
