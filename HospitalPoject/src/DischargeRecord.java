public class DischargeRecord {  //this class represents discharge record and stores id and time
    private int patientId;
    private long dischargeTime;
    public DischargeRecord(int patientId){  //constructor sets the id and records discharge time
        this.patientId = patientId;
        this.dischargeTime = System.currentTimeMillis();
    }
    public String toString(){   //i used this method to display discharge info
        return "Patient ID: " + patientId + ", Discharge Time: " + dischargeTime;
    }
}
