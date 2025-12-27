import java.util.HashMap;


public class HospitalSystem {    //this class connects all structures in one system and it manages patients,treatment request,discharge operations
    private PatientList patientList;
    private TreatmentQueue normalQueue;
    private TreatmentQueue priorityQueue;
    private DischargeStack dischargeStack;
    private HashMap<Integer, Patient> patientMap; //i added hashmap
    public HospitalSystem(){   //constructor starts patient list,treatment queue,discharge stack
        patientList = new PatientList();
        normalQueue = new TreatmentQueue();
        priorityQueue = new TreatmentQueue();
        dischargeStack = new DischargeStack();
        patientMap = new HashMap<>(); //hashmap started
    }
    public void addPatient(Patient p){  //adds patient to the system
        patientList.addPatient(p);
        patientMap.put(p.id, p); //adding patient in hashmap
    }
    public void addTreatmentRequest(int patientId, boolean priority) {
        if (patientMap.containsKey(patientId)) {
            TreatmentRequest request = new TreatmentRequest(patientId, priority);
            if (priority) {
                priorityQueue.enqueue(request);
            } else {
                normalQueue.enqueue(request);
            }
        }
    }
    public void processTreatment() {
        TreatmentRequest request;
        if (priorityQueue.size() > 0) {
            request = priorityQueue.dequeue();
        } else {
            request = normalQueue.dequeue();
        }
        if (request != null) {
            DischargeRecord record = new DischargeRecord(request.getPatientId());
            dischargeStack.push(record);
        }
    }
    public void printSystemStatus(){   //prints the current system
        System.out.println("---- Patients (sorted by severity) ----");
        patientList.sortBySeverity();
        patientList.printList();
        System.out.println("---- Priority Treatment Queue ----");
        priorityQueue.printQueue();
        System.out.println("---- Normal Treatment Queue ----");
        normalQueue.printQueue();
        System.out.println("---- Discharge Stack ----");
        dischargeStack.printStack();
    }

}
