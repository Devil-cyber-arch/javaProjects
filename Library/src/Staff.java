import java.util.Scanner;
public class Staff extends person{
    Scanner sc=new Scanner(System.in);
    int stf_id;
    String role;
    boolean isPresent=false;
    String attend;
    Staff(){
        stf_id = 0;
        role="not specified";
    }
    Staff(String name,int age,String phn_no,int stf_id,String role){
        super(name,age,phn_no);
        this.stf_id=stf_id;
        this.role=role;
    }
    @Override
    public String toString(){
        return "name: "+this.name+"\n"+"age: "+this.age+"\n"+"Phone no.: "+this.phn_no+"\n"+"USN: "+this.stf_id+"\n"+"Role: "+this.role;
    }
    int attendance(){
        System.out.print("Mr/Ms "+name+" Are you present(Y/N): ");
        attend = sc.next().toUpperCase();
        if(attend.equals("Y")){
            System.out.print("Enter your staff_id: ");
            int temp = sc.nextInt();
            System.out.println();
            if(temp==stf_id){
                isPresent = true;
            }
            else {
                isPresent = false;
            }
        }
        else {
            isPresent = false;
        }
        sc.close();
        return 0;
    }
    void Sshow(int a){
        System.out.println("-----------------------------");
        System.out.println("welcome to Staff section 🤓🥸");
        System.out.println("-----------------------------");
        System.out.println("name: "+name+"\n"+"age: "+age+"\n"+"Phone no.: "+phn_no);
        System.out.println("stf_id: "+stf_id+"\n"+"Role: "+role);
        if(isPresent) {
            System.out.println(this.name + " is present");
        }
        else {
            System.out.println(this.name +" is absent");
        }
        System.out.println("Thank___🙏🏻___you");
    }
}
