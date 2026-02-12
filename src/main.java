import Model.Student;
import Service.StudentServiceImplement;
import Util.MenuUtil;

import java.util.Scanner;

public class main {
    public static void main(String[] args){
        StudentServiceImplement service = new StudentServiceImplement();
        Scanner sc = new Scanner(System.in);
        int option;
        int counter = 0;

        do{
            MenuUtil.Menu();
            System.out.print("Please Choose menu : ");
            option = Integer.parseInt(sc.next());


            switch(option){
                case 1:
                    while(true){
                        System.out.println("============ New Student ==========================================");
                        System.out.print("Enter Student Name : ");
                        String name = sc.next();
                        System.out.print("Enter Student Gender : ");
                        String gender = sc.next();
                        System.out.print("Enter Student Phone : ");
                        String phone = sc.next();
                        System.out.print("Enter Student Email : ");
                        String gmail = sc.next();
                        System.out.print("Enter Student Age : ");
                        int age = sc.nextInt();
                        System.out.print("Enter Student Score : ");
                        double score = sc.nextDouble();
                        service.addStudent(new Student(++counter,name,service.validationGender(gender),phone,gmail,age,score,service.checkGradeStudent(score)));
                        System.out.println("Completed ....");
                        System.out.print("Add more Student : ");
                        String add = sc.next();
                        if(add.trim().equalsIgnoreCase("yes") || add.trim().equalsIgnoreCase("y")){
                            continue;
                        }else{
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("===================== View Student ========================");
                    service.viewStudent();
                    break;
                case 3:
                    System.out.println("================== Search Student by (Name/ID ============================");
                    System.out.print("Ender (Name/ID) : ");
                    if(sc.hasNextInt()){
                        int id = sc.nextInt();
                        if(service.SearchById(id) != null){
                            System.out.println(service.SearchById(id));
                        }else{
                            System.out.println("Not Found!");
                        }
                    }else{
                        String searchName = sc.next();
                        if(service.SearchByName(searchName) != null){

                            System.out.println(service.SearchByName(searchName));
                        }else{
                            System.out.println("Not Found!");
                        }
                    }
                    break;
                case 4:
                    System.out.println("====================== Update Student by (Name/ID) ============================");
                    System.out.print("Ender Student (Name/ID) : ");
                    if(sc.hasNextInt()){
                        int id = sc.nextInt();
                        if(service.validationId(id)){
                            System.out.println("============ New Student ==========================================");
                            System.out.print("Enter Student New Name : ");
                            String uname = sc.next();
                            System.out.print("Enter Student New Gender : ");
                            String ugender = sc.next();
                            System.out.print("Enter Student New Phone : ");
                            String uphone = sc.next();
                            System.out.print("Enter Student New Email : ");
                            String ugmail = sc.next();
                            System.out.print("Enter Student New Age : ");
                            int uage = sc.nextInt();
                            System.out.print("Enter Student New Score : ");
                            double uscore = sc.nextDouble();
                            service.updateStudent(id, new Student(id,uname,service.validationGender(ugender),uphone,ugmail,uage,uscore,service.checkGradeStudent(uscore)));
                            System.out.println("Completed ....");
                        }else{
                            System.out.println("Not Found!!");
                        }
                    }else{
                        String name = sc.next();
                        if(service.validationName(name)){
                            System.out.println("============ New Student ==========================================");
                            System.out.print("Enter Student New Name : ");
                            String uname = sc.next();
                            System.out.print("Enter Student New Gender : ");
                            String ugender = sc.next();
                            System.out.print("Enter Student New Phone : ");
                            String uphone = sc.next();
                            System.out.print("Enter Student New Email : ");
                            String ugmail = sc.next();
                            System.out.print("Enter Student New Age : ");
                            int uage = sc.nextInt();
                            System.out.print("Enter Student New Score : ");
                            double uscore = sc.nextDouble();
                            service.updateStudent(service.SearchByName(name).getId(), new Student(service.SearchByName(name).getId(),uname,service.validationGender(ugender),uphone,ugmail,uage,uscore,service.checkGradeStudent(uscore)));
                            System.out.println("Completed ....");
                        }else{
                            System.out.println("Not Found!");
                        }
                    }
                    break;
                case 7:
                    System.out.println("Exit Program ....");
                    break;
                default:
                    System.out.println("Invalided Option input!!!");
                    break;
            }




        }while(option != 7);




    }
}
