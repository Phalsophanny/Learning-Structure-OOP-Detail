package Model;

// inheritance use Extends
public class Student extends Person{
    private double score;
    private final char grade;

    public Student(int id, String name,boolean gender,String phone,String gmail,int age,double Score,char grade){
        super(id,name,gender,phone,gmail,age);
        this.score = score;
        this.grade = grade;
    }

    @Override
    public String toString(){
        return id + "\t" + name + "\t" + gender + "\t" + phone + "\t" + gmail + "\t" + age + "\t" + score + "\t" + grade;
    }



}
