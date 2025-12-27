public class TreatmentQueue {   // This queue stores treatment requests in FIFO and patients are treated based on arrival time
    private class TreatmentRequestNode{   //inner node for the queue structure
        TreatmentRequest data;
        TreatmentRequestNode next;
        TreatmentRequestNode(TreatmentRequest r){   //constructor starts the queue as empty
            this.data = r;
            this.next = null;
        }
    }
    private TreatmentRequestNode front;
    private TreatmentRequestNode rear;
    private int size;
    public TreatmentQueue(){
        front = null;
        rear = null;
        size = 0;
    }
    public void enqueue(TreatmentRequest r){   // adds new treatment request to the end

        TreatmentRequestNode newNode = new TreatmentRequestNode(r);
        if(front == null){
            front = newNode;
            rear = newNode;
        }
        else{
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    public TreatmentRequest dequeue(){   // removes the first treatment request returns null if the queue is empty


        if(front == null){
            return null;
        }
        TreatmentRequestNode temp = front;
        front = front.next;
        if(front == null){
            rear = null;
        }
        size--;
        return temp.data;


    }
    public void printQueue(){   //prints treatment requests
        TreatmentRequestNode current = front;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    public int size(){   //returns the current size
        return size;
    }

}
