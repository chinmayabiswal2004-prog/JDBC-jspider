package amit;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class StudentDriver {
    public static void main(String[] args) throws SQLException {
        Service service=new Service();
        boolean flag=true;
        while(flag) {
            System.out.println("Welcome to my school");
            System.out.println("Enter 1 to save data");
            System.out.println("Enter 2 to update data");
            System.out.println("Enter 3 to fetchAll data");
            System.out.println("Enter 4 to delete data");
            System.out.println("Enter 5 to fetch data by id");
            System.out.println("Enter 6 to exit");

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your choice");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter student id: ");
                    int id = sc.nextInt();
                    System.out.println("Enter student name");
                    String name = sc.next();
                    System.out.println("Enter student age");
                    int age = sc.nextInt();

                    Student st = new Student();
                    st.setId(id);
                    st.setName(name);
                    st.setAge(age);

                    int res = service.save(st);
                    if (res != 0) {
                        System.out.println("data saved");
                    }
                    break;

                case 2:
                    System.out.println("Enter student id to update:");
                    int uid = sc.nextInt();

                    System.out.println("Enter new student name:");
                    String uname = sc.next();

                    System.out.println("Enter new student age:");
                    int uage = sc.nextInt();

                    Student ust = new Student();
                    ust.setId(uid);
                    ust.setName(uname);
                    ust.setAge(uage);

                    int ures = service.update(ust);
                    if (ures != 0) {
                        System.out.println("data updated successfully");
                    } else {
                        System.out.println("student not found");
                    }
                    break;

                case 5:
                    System.out.println("Enter the student id to fetch:");
                    int fid = sc.nextInt();

                    Student fetched = service.fetchById(fid);

                    if (fetched != null) {
                        System.out.println("ID   : " + fetched.getId());
                        System.out.println("Name : " + fetched.getName());
                        System.out.println("Age  : " + fetched.getAge());
                    } else {
                        System.out.println("Student not found");
                    }
                    break;

                case 4:
                    System.out.println("Enter student id to delete:");
                    int delid = sc.nextInt();

                    Student did = new Student();
                    did.setId(delid);


                    int dres = service.delete(did);
                    if (dres != 0) {
                        System.out.println("data updated successfully");
                    } else {
                        System.out.println("student not found");
                    }
                    break;


                case 3:
                    List<Student> sts = service.fetchAll();
//             for(Student student:sts){
//                 System.out.println(student);
//             }
                    break;
                case 6:
                    if(service.exitss()){
                        flag=false;
                    }

                    break;


                default:
                    System.out.println("wrong choice ");


            }
        }




    }
}