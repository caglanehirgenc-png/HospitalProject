public class TreatmentRequest { //this class holds a treatment request made for patient and stores the id and the arrival time
    private int patientId;
    private long arrivalTime;
    private boolean priority;
    public TreatmentRequest(int patientId, boolean priority) {  //constructor sets id and records the arrival time
        this.patientId = patientId;
        this.arrivalTime = System.currentTimeMillis();
        this.priority = priority;
    }
    public int getPatientId() {  //getter method
        return patientId;
    }
    public boolean isPriority(){
        return priority;
    }
    @Override
    public String toString(){
        return "patient ID:" + patientId + ",priority: " + priority;
    }
}
