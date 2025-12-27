public class PatientNode {  //this class is used for the linked list
    //each node holds one patient and a reference to the next node
    Patient data;
    PatientNode next;

    public PatientNode(Patient p) {  //constructor starts the node with data
        this.data = p;
        this.next = null;
    }
}
