public class Patients {
    String name;
    int age;
    String Disease;
    int pat_Id;

    Patients(String name,int age,String disease,Medical_record m_record){
        this.name=name;
        this.age=age;
        this.Disease=disease;

        m_record.patients_mRecord.add(this);
        pat_Id=m_record.patients_mRecord.size();
    }
    void display(Medical_record m_record){
        System.out.println("_______________________________________");
        System.out.println(this.name+" of age "+this.age+" has "+this.Disease);
        System.out.println("The patient ID is :"+pat_Id);
    }
    @Override
    public String toString(){
        return this.pat_Id+"   | "+this.name+" | "+this.age+" | "+this.Disease;
    }
    int getPat_id(){
        return this.pat_Id;
    }
    String getName(){
        return this.name;
    }
    int getAge(){
        return this.age;
    }
    String getDisease(){
        return this.Disease;
    }
}
