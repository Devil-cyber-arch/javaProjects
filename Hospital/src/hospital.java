import java.util.ArrayList;

public class hospital {
    String Name;
    Doctors[] Docs;
    ArrayList<Patients> patients;

    hospital(String name,Doctors[] doctors, ArrayList<Patients> patients){
        this.Name=name;
        this.Docs=doctors;
        this.patients=patients;
    }
    void display(){
        System.out.println("Welcome to "+this.Name+" Hospital");
        if(Docs==null){
            System.out.println("! Doctors Not Available");
        }
        else {
            System.out.println("______________________________");
            System.out.println("NAME |  SPECIALIZATION");
            for (Doctors doc:Docs){
                System.out.println(doc.name+" | "+doc.Specialist);
            }
        }

        if(patients==null){
            System.out.println("currently no patients");
        }
        else {
            System.out.println("______________________________");
            System.out.println("ID.NO | PATIENT'S NAME");
            for (Patients patient:patients){
                System.out.println("  "+patient.pat_Id+"  | "+patient.name);
            }
        }
    }
}
