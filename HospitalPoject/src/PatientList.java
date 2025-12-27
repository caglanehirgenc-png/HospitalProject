import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class PatientList {   //this class keeps patients in a linked list structure
    //i used a linked list because patients are added dynamically
    private PatientNode head;
    public PatientList(){   //constructor starts the list as empty
        head = null;

    }
    public void addPatient(Patient p){   //adds a new patient to the end of the list
        PatientNode newNode = new PatientNode(p);
        //if the list is empty head becomes the new patient
        if (head == null){
            head = newNode;
            return;
        }
        PatientNode current = head;
        while (current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }
    public void printList(){    //prints all patients starting from the head node
        PatientNode current = head;
        if(current == null){
            System.out.println("list is empty");
            return;
        }
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }

    }
    public void sortBySeverity() {
        ArrayList<Patient> tempList = new ArrayList<>();
        PatientNode current = head;
        while (current != null) {
            tempList.add(current.data);
            current = current.next;
        }
        Collections.sort(tempList, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return p2.severity - p1.severity;
            }
        });
        head = null;
        for (Patient p : tempList) {
            addPatient(p);
        }
    }
    public Patient findPatient(int id){  //finding patient
        PatientNode current = head;
        while(current!=null){
            if(current.data.id == id){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    public void removePatient(int id){
        if(head == null){
            return;
        }
        if(head.data.id == id){
            head = head.next;
            return;
        }
        PatientNode current = head;
        while(current.next != null){
            if(current.next.data.id == id){
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

}
