public class person extends BOOKS {
    String name;
    int age;
    String phn_no;
    person(){
        name = "Guest";
        age = 0;
        phn_no = "not provided";
    }
    person(String name,int age,String phn_no){
        this.name = name;
        this.age = age;
        this.phn_no = phn_no;
    }
    void show(){
        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("phn_no: "+phn_no);
    }

}
