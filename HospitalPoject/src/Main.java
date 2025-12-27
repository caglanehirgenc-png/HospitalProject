public class Main {
    public static void main(String[] args) {
        //TASK1 main
        PatientList list = new PatientList();
        Patient p1 = new Patient(1, "cagla genc", 2, 20);
        Patient p2 = new Patient(2, "ahmet yilmaz", 4, 30);
        Patient p3 = new Patient(3, "ayse can", 6, 37);
        Patient p4 = new Patient(4, "mehmet pek", 8, 25);
        Patient p5 = new Patient(5, "uygar sonmez", 7, 17);
        list.addPatient(p1);
        list.addPatient(p2);
        list.addPatient(p3);
        list.addPatient(p4);
        list.addPatient(p5);
        list.printList();
        System.out.println("---- find patient ----");
        Patient found = list.findPatient(3);
        if(found != null){
            System.out.println(found);
        }
        System.out.println("---- remove patient ----");
        list.removePatient(2);
        System.out.println("----final list ----");
        list.printList();
        //TASK2 main
        System.out.println("---- treatment queue test ----");
        TreatmentQueue queue = new TreatmentQueue();

        queue.enqueue(new TreatmentRequest(1, false));
        queue.enqueue(new TreatmentRequest(2, false));
        queue.enqueue(new TreatmentRequest(3, false));
        queue.enqueue(new TreatmentRequest(4, false));
        queue.enqueue(new TreatmentRequest(5, false));
        queue.enqueue(new TreatmentRequest(6, false));
        queue.enqueue(new TreatmentRequest(7, false));
        queue.enqueue(new TreatmentRequest(8, false));

        System.out.println("initial queue:");
        queue.printQueue();

        queue.dequeue();
        queue.dequeue();
        queue.dequeue();

        System.out.println("after processing 3 requests:");
        queue.printQueue();

        //TASK3 main
        System.out.println("---- discharge stack test ----");
        DischargeStack stack = new DischargeStack();
        stack.push(new DischargeRecord(1));
        stack.push(new DischargeRecord(2));
        stack.push(new DischargeRecord(3));
        stack.push(new DischargeRecord(4));
        stack.push(new DischargeRecord(5));
        System.out.println("initial Stack:");
        stack.printStack();
        stack.pop();
        stack.pop();
        System.out.println("After popping 2 records:");
        stack.printStack();
        //TASK4 main
        System.out.println("---- Hospital System Full Test ----");
        HospitalSystem system = new HospitalSystem();
        system.addPatient(new Patient(1, "cagla", 5, 40));
        system.addPatient(new Patient(2, "Veli", 9, 60));
        system.addPatient(new Patient(3, "Ayse", 3, 22));
        system.addPatient(new Patient(4, "Mehmet", 7, 35));
        system.addPatient(new Patient(5, "Zeynep", 8, 28));
        system.addPatient(new Patient(6, "Can", 4, 19));
        system.addPatient(new Patient(7, "Ece", 6, 50));
        system.addPatient(new Patient(8, "Burak", 2, 33));
        system.addPatient(new Patient(9, "Deniz", 10, 70));
        system.addPatient(new Patient(10, "Mert", 1, 18));
        system.addTreatmentRequest(1, false);
        system.addTreatmentRequest(2, true);
        system.addTreatmentRequest(3, false);
        system.addTreatmentRequest(4, true);
        system.addTreatmentRequest(5, false);
        system.addTreatmentRequest(6, true);
        system.addTreatmentRequest(7, false);
        system.addTreatmentRequest(8, false);
        system.processTreatment();
        system.processTreatment();
        system.processTreatment();
        system.processTreatment();
        system.printSystemStatus();

    }
}