import java.util.ArrayList;
import java.util.Scanner;
class Student{
   int id ;
   String name;
   int marks;

   Student (int id,String name,int marks){
    this.id = id;
    this.name = name;
    this.marks = marks;
   }

 public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

     public void setName(String name) {
        this.name = name;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }


   static ArrayList<Student> arr = new ArrayList<>();

   public void add(Student s){
    arr.add(s);

   }

   public void View(){
    for(Student s : arr){
        System.out.println("Id : " + s.id + "Name : "+ s.name + "marks :"+ s.marks);
    }
   }

 public static  void update(int id,String newname,int newmarks)
 {

for(Student s : arr){
    if(s.getId()==id){
        s.setName(newname);
        s.setMarks(newmarks);
    }
}

}



public static boolean delete(int id){
    for(Student s  : arr){
        if(s.getId() == id){
            arr.remove(s);
            return true;

        }
    }
    return false;
}


}
class psp{
    public static void main(String args[]){

        
        Scanner sc = new Scanner(System.in);
        Student obj = new Student(0, "", 0);
        int choice;

        System.out.println("Welcome to Student Record Management System");

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    Student newStudent = new Student(id, name, marks);
                    obj.add(newStudent);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.println("\nAll Students:");
                    obj.View();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter new name: ");
                    String newname = sc.nextLine();
                    System.out.print("Enter new marks: ");
                    int newmarks = sc.nextInt();
                    Student.update(uid, newname, newmarks);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    if (Student.delete(did)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student with ID " + did + " not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();






    }
}