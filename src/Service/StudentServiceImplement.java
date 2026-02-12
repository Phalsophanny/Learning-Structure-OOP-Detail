package Service;

import Model.Student;
import Repository.StudentRepository;

public class StudentServiceImplement implements StudentService{

    StudentRepository repo = new StudentRepository();

    @Override
    public void addStudent(Student s){
        repo.add(s);
    }

    @Override
    public boolean validationName(String name){
        for(Student s: repo.studentList()){
            if(s.getName().trim().equalsIgnoreCase(name)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean validationId(int id){
        for(Student s : repo.studentList()){
            if(s.getId() == id){
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateStudent(int id,Student s){
        repo.update(id,s);
    }

    @Override
    public void viewStudent(){
        for(Student s : repo.studentList()){
            System.out.println(s);
        }
    }


    @Override
    public boolean validationGender(String gender){
        return !gender.trim().equalsIgnoreCase("f") && !gender.trim().equalsIgnoreCase("female");
    }

    @Override
    public char checkGradeStudent(double score){
        if(score >= 90){
            return 'A';
        }else if(score >= 80 ){
            return 'B';
        }else if(score >= 70 ){
            return 'C';
        }else if(score >= 60 ){
            return 'D';
        }else if(score >= 50 ){
            return 'E';
        }else{
            return 'F';
        }
    }

    @Override
    public Student SearchByName(String name){
        for(Student s: repo.studentList()){
            if(s.getName().trim().equalsIgnoreCase(name)){
                return s;
            }
        }
        return null;
    }

    @Override
    public Student SearchById(int id){
        for(Student s : repo.studentList()){
            if(s.getId() == id){
                return s;
            }
        }
        return null;
    }



}
