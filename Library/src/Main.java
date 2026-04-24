import java.util.ArrayList;
import java.util.Scanner;
public class Main{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("************************");
        System.out.println("🙏🏻WELCOME TO LIBRARY🙏🏻");
        System.out.println("************************");
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Accounts> accounts = new ArrayList<>();
        ArrayList<Staff> staffs = new ArrayList<>();

        Staff admin = new Staff("Karibasappa",53,"80040008000",100001,"Admin");
        staffs.add(admin);
        Staff mentor1 = new Staff("Surendra",30,"800400040001",20222,"Mentor");
        staffs.add(mentor1);
        int z=0;
        double balance;
        do {
            System.out.println("1.Fresher" + "\n" + "2.Enrolled Student" + "\n" + "3.Staff" + "\n" + "4.Guest");
            System.out.print("confirm your identity: ");

            int temp = sc.nextInt();
            switch (temp) {
                case 1 -> {

                    System.out.println("Enter your details in order");
                    System.out.print("Name: ");
                    String Name = sc.next();
                    System.out.print("Age: ");
                    int Age = sc.nextInt();
                    System.out.print("Phn_no: ");
                    String phn_no = sc.next();
                    System.out.print("USN: ");
                    String USN = sc.next();
                    System.out.print("Department: ");
                    String Department = sc.next();
                    Student student = new Student(Name, Age, phn_no, USN, Department);
                    students.add(student);
                    System.out.println("Now you enrolled to library");
                    System.out.println("your Lib_id is: " + students.size());


                    System.out.print("Enter your Lib_id to create account: ");
                    int Lib_id = sc.nextInt() - 1;
                    int Lib_actNo = Lib_id + 100;
                    Student s = students.get(Lib_id);
                    System.out.println("Pay $200 as a minimum balance in your account");
                    System.out.print("Enter the amount your depositing: ");
                    balance = sc.nextDouble();
                    Accounts stu = new Accounts(s.name, s.age, s.phn_no, Lib_actNo, balance);
                    accounts.add(stu);
                    System.out.println("Your Lib account number is: " + Lib_actNo);
                    System.out.println("Your current balance is: " + balance);

                    System.out.print("Do you know your Library account Details?(Y/N): ");
                    String g = sc.next().toUpperCase();
                    if (g.equals("Y")) {
                        System.out.print("Enter your Lib_actNo: ");
                        sc.nextLine();
                        int temp2 = sc.nextInt();
                        stu.stu_acc(temp2);
                    } else if (g.equals("N")) {
                        System.out.println("Fetching your Library account!..");

                        System.out.println("Loading..............");
                        System.out.println("Process is completed..!");
                        System.out.println("Your Lib account number is: " + Lib_actNo);
                        System.out.println("Your current balance is: " + balance);

                    } else {
                        System.out.println("Enter a valid key😮‍💨");
                    }


                }
                case 2 -> {
                    System.out.print("Enter your Lib_id: ");
                    int Lib_id = sc.nextInt();
                    Accounts a = accounts.get(Lib_id-1);
                    sc.nextLine();
                    System.out.println("Your current balance is: " + a.Balance);
                    System.out.println("$200 is the minimum balance have to be in your account");
                    System.out.print("are you depositing now?(Y/N)");
                    String isDepositing = sc.next().toUpperCase();
                    sc.nextLine();
                    if(isDepositing.equals("Y")){
                        System.out.print("Enter the amount your depositing: ");
                        a.Balance += sc.nextDouble();
                    }else {
                        System.out.println("⚠  $200 is the minimum balance have to be in your account️");
                    }
                    System.out.print("Enter your Library account number: ");
                    int Lib_act = sc.nextInt();
                    a.stu_acc(Lib_act);
                    System.out.println("Your current balance is: " + a.Balance);
                }
                case 3 ->{
                    System.out.print("Enter Your Staff_id: ");
                    int stfid = sc.nextInt();

                }
                default -> {

                }
            }
            z++;
        }while (z!=5);


        Staff stf = new Staff("xyz",89,"98765",777,"attender");
        Accounts act= new Accounts("xyz",89,"98765",22223,900);



    }
}