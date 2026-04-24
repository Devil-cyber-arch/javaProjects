import java.util.ArrayList;

public class Medical_record {

    ArrayList<Patients> patients_mRecord = new ArrayList<>();

    void displayRecord(){
        int x=1;
        System.out.println("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("ID.no| Patient name | Patient age | Disease");
        for (Patients patients:patients_mRecord){
            System.out.println(" "+x+"   | "+patients.name+" | "+patients.age+" | "+patients.Disease);
            x++;
        }
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
    }


}
