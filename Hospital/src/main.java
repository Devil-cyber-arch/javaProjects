import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedWriter;
void main() throws IOException{
        Scanner sc=new Scanner(System.in);
        Medical_record mr=new Medical_record();
        Patients patient1=new Patients("Akash",89,"Osteoporosis",mr);
        Patients patient2=new Patients("Ajay",23,"Osteopenia",mr);
        Patients patient3=new Patients("Arun",45,"Osteogenesis imperfecta(OI)",mr);
        Patients patient4=new Patients("Pavan",28,"Osteomalacia",mr);
        Patients patient5=new Patients("Pushpa",28,"Osteopetrosis",mr);
        Patients[] bone={patient1,patient2,patient3,patient4,patient5};
        Doctors Bone=new Doctors("Ashok","Orthopaedist",bone);
        //Bone.display();
        Patients patient6=new Patients("Basavaraj",32,"Coronary Artery disease(CAD)",mr);
        Patients patient7=new Patients("Bhavana",12,"Myocardial infarction",mr);
        Patients patient8=new Patients("Chetan",18,"Pericarditis",mr);
        Patients patient9=new Patients("Jenny",28,"Heart Valve disease",mr);
        Patients patient10=new Patients("Sudeep",48,"Cardiomyopathy",mr);
        Patients[] heart={patient6,patient7,patient8,patient9,patient10};
        Doctors Heart=new Doctors("Vikram","Cardiologist",heart);
//        Heart.display();
//        patient7.display(mr);
        Doctors[] docs={Bone,Heart};
        hospital hospital=new hospital("KLE",docs,mr.patients_mRecord);
//        hospital.display();
        String filepath="/Users/vikasbm/Library/Mobile Documents/com~apple~CloudDocs/text1.txt";
        try (PrintWriter writer=new PrintWriter(new BufferedWriter(new FileWriter(filepath,true)))){
//                writer.print("Patient ID:  | Name:  | Age:  | Disease\n");
               for (Patients patients:mr.patients_mRecord) {
                       writer.printf("\nPatient ID: %d\nName: %s\nAge: %d\nDisease: %s\n",
                               patients.getPat_id(),
                               patients.getName(),
                               patients.getAge(),
                               patients.getDisease());
                       writer.write("_____________________________\n");
               }
                System.out.println("file has been written");
        }catch (FileNotFoundException e){
                System.out.println("File not found");
        }catch (IOException e){
                System.out.println("something went wrong");
        }

}

