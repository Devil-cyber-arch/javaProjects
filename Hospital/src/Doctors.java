public class Doctors {
    String name;
    String Specialist;
    Patients[] patients;

    Doctors(String name,String specialist,Patients[] patient){
        this.name=name;
        this.Specialist=specialist;
        this.patients=patient;
    }
    void display(){
        System.out.println("___________________________________");
        System.out.println(this.name+" *"+this.Specialist+"*");
        if(patients==null){
            System.out.println("no patients");
        }
        else {
            System.out.println();
            System.out.println("PATIENT NAME | PATIENT'S ID.NO");
            for (Patients patient:patients){
                System.out.println(patient.name+" -------> "+patient.pat_Id);
            }
        }
    }

}
