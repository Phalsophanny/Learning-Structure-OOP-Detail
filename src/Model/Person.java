package Model;

abstract class Person {
    protected int id;
    protected String name;
    protected boolean gender;
    protected String phone;
    protected String gmail;
    protected int age;

    public Person(int id, String name,boolean gender,String phone,String gmail,int age){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.gmail = gmail;
        this.age = age;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

}
