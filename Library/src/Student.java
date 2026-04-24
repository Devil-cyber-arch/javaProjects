import java.util.Scanner;
public class Student extends person{
    String std_id;
    String department;
    boolean isBookTaken = false;
    String[] bookT_id = new String[5]; int bookCount, bookR_count = 0;
    String[] tempArr=new String[bookT_id.length];


    Scanner sc = new Scanner(System.in);
    Student(){
        std_id= "null";
        department = "null";
    }
    Student(String name,int age,String phn_no,String std_id,String department){
        super(name,age,phn_no);
        this.std_id=std_id;
        this.department=department;
    }
    @Override
    public String toString(){
        return "name: "+this.name+"\n"+"age: "+this.age+"\n"+"Phone no.: "+this.phn_no+"\n"+"USN: "+this.std_id+"\n"+"Department: "+this.department;
    }
    void setBookTaken(){
        System.out.print("Do you want to take book/s?(Y/N) : ");
        String yn = sc.next().toUpperCase();
        String temp1;
       do {
           if (yn.equals("Y")) {
               super.section();
               System.out.print("how many books you want to take? : ");
               int n = sc.nextInt();
               System.out.println("-----------------------------------");
               if (n <= 5) {
                   int x = 0;
                   int temp=0;
                   do {
                       System.out.print("Enter Book id of book your taking from this section: ");
                       bookT_id[temp] = sc.next().toUpperCase();
                       temp++;
                       bookCount++;
                       x++;
                   } while (x != n);
               } else {
                   System.out.println("you can take only 5 books");
               }
           }
           System.out.print("Do you want to take book from other section?(Y/N): ");
           temp1 = sc.next().toUpperCase();
           System.out.println("-----------------------------------");
           System.out.println(name + " took " + bookCount + " books");
           System.out.println("-----------------------------------");

       }while (temp1.equals("Y"));
        System.out.println("-----------------------------------");
        System.out.println("   Thank you__🙏🏻__visit again🤗    ");
        System.out.println("-----------------------------------");
    }
    void setBookReturn(){

        System.out.print("Do you want to return  a book?(Y/N) : ");
        String yn =sc.next().toUpperCase();
        System.out.println("-----------------------------------");
        if (yn.equals("Y")) {
            System.out.println("ID's of books you taken");
            System.out.println("-----------------------------");
            for (String bookid : bookT_id){
                System.out.print(bookid+" ");
            }
            System.out.println("-----------------------------");
            System.out.println();
            System.out.print("how many books you want to return? : ");
            int n = sc.nextInt(),temp=0,x =0;
            if(n<=bookCount){
                do{
                    System.out.print("Enter the ID of the book you want to return: ");
                    tempArr[temp]=sc.next();
                    temp++;
                    bookR_count++;
                    x++;
                }while(n!=x);
                System.out.println(name+" has returned "+bookR_count+" books");
            }
            else {
                System.out.println("-----------------------------------------");
                System.out.println(name+" has returned "+bookR_count+" books");
                System.out.println("you can return upto "+ bookT_id.length+ " books and books you took" );
            }
        }else {
            System.out.println("....Thank You!🙏🏻....");
        }
    }
    Boolean verifyBook(){
        if(bookCount!=bookR_count){
            isBookTaken = true;
            System.out.println("-----------------------------------");
            System.out.println("books you have taken");
            for (String x:bookT_id){
                System.out.print(x+" ");
            }
            System.out.println();
            System.out.println("-----------------------------------");
            System.out.println("books you have returned");
            for (String x:tempArr){
                System.out.print(x+" ");
            }
            System.out.println();
        }
        else {
            isBookTaken = false;
        }
        return isBookTaken;
    }
    void show(){
        System.out.println("-----------------------------------");
        System.out.println("Welcome to Student section🥳🥳🥳🥳");
        System.out.println("-----------------------------------");
        System.out.println("name: "+name+"\n"+"age: "+age+"\n"+"Phone no.: "+phn_no);
        System.out.println("USN: "+std_id+"\n"+"Department: "+department);
    }
    void Sshow(boolean x){
        if(isBookTaken){
            System.out.println("-------------------------------------------");
            System.out.println(name + " has taken "+ (bookCount-bookR_count)+" books");
            System.out.println("-------------------------------------------");
        }
        else {
            System.out.println("-------------------------------------------");
            System.out.println(name + " has not taken any book from Library");
            System.out.println("-------------------------------------------");
        }

        System.out.println();
    }

}
