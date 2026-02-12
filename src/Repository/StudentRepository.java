package Repository;

import Model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    List<Student> students = new ArrayList<>();

    public void add(Student s){
        students.add(s);
    }

    public void update(int id,Student s){
        for(int i = 0; i < students.size() ; i++) {
            if(students.get(i).getId() == id){
                students.set(i,s);
                return;
            }
        }
    }

    public List<Student> studentList(){
        return students;
    }
}
