package demoooo.driverrr;

import java.util.List;
import java.util.Scanner;

import demoooo.entity.Student;
import demoooo.service.StudentService;

public class StudentDriverrr {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME to my school");
        boolean flag = true;

        while (flag) {

            System.out.println("enter 1 to save data");
            System.out.println("enter 2 to update data");
            System.out.println("enter 3 to fetch all data");
            System.out.println("enter 4 to delete data");
            System.out.println("enter 5 to exit");

            System.out.println("enter your choice");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("enter student id");
                int id = sc.nextInt();

                System.out.println("enter student name");
                String name = sc.next();

                System.out.println("enter student age");
                int age = sc.nextInt();

                Student st = new Student();
                st.setId(id);
                st.setName(name);
                st.setAge(age);

                int res = service.save(st);
                if (res != 0) {
                    System.out.println("Data saved!!!");
                }
                break;

            case 2:
                System.out.println("Enter student id to update");
                int uid = sc.nextInt();

                System.out.println("Enter new age");
                int newAge = sc.nextInt();
                System.out.println("enter new name");
                sc.nextLine();
                String name1=sc.nextLine();

                Student ust = new Student();
                ust.setId(uid);
                ust.setAge(newAge);
                ust.setName(name1);

                int ures = service.update(ust);
                if (ures != 0) {
                    System.out.println("Data Updated Successfully");
                } else {
                    System.out.println("No record found with given id");
                }
                break;
            case 3:
                List<Student> sts = service.fetchAll();
                for (Student student : sts) {
                    System.out.println(student);
                }
                break;

            case 4:
                System.out.println("Enter id to be deleted");
                int idd = sc.nextInt();

                int res1 = service.Delete(idd); // fixed method name
                if (res1 != 0) {
                    System.out.println("Data Deleted");
                }
                break;

            case 5:
                flag = false; // fixed invalid condition
                break;

            default:
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
