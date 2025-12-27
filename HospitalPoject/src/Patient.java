public class Patient {   //this class holds a patient in the hospital and stores basic info
    public int id;
    private String name;
    public int severity;
    private int age;

    public Patient(int id, String name, int severity, int age){  //constructor to create patient
        this.id = id;
        this.name = name;
        this.severity = severity;
        this.age = age;
    }

    @Override
    public String toString() {  //i used this method for print info easily
        return "ID: " + id + ", Name: " + name + ", Severity: " + severity + ", Age: " + age;
    }
}
