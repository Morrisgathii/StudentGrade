/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentgrade;

/**
 *
 * @author Admin
 */
public class StudentGrade {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Student s = new Student("kinuthia");
        s.setStudentGrade(Float.parseFloat("23"));
        s.getStudentGrade();
        System.out.println(s.getStudentName());
        
    }
    
}
