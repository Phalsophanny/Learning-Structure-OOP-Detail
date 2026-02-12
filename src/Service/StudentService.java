package Service;

import Model.Student;

public interface StudentService {
    void addStudent(Student s);
    boolean validationGender(String gender);
    char checkGradeStudent(double score);
    void viewStudent();
    Student SearchByName(String name);
    Student SearchById(int id);
    void updateStudent(int id,Student s);
    boolean validationName(String name);
    boolean validationId(int id);


}
