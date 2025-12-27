public class DischargeStack {    //this stack keeps track of discharged patients (in LIFO)
    private class DischargeNode{  //inner node used for stack implementation
        DischargeRecord data;
        DischargeNode next;

        DischargeNode(DischargeRecord r){   //constructor starts the stack as empty
            this.data = r;
            this.next = null;
        }
    }
    private DischargeNode top;
    private int size;
    public DischargeStack(){
        top = null;
        size = 0;
    }
    public void push(DischargeRecord r){  //push add discharge record(dr) to the top
        DischargeNode newNode = new DischargeNode(r);
        newNode.next = top;
        top = newNode;
        size++;
    }
    public DischargeRecord pop(){   //pop removes and returns the most recent dr
        if(top == null){
            return null;
        }
        DischargeNode temp = top;
        top = top.next;
        size--;
        return temp.data;
    }
    public DischargeRecord peek(){   //peek returns the top dr
        if(top == null){
            return null;
        }
        return top.data;
    }
    public void printStack(){   //prints dr from top to bottom
        DischargeNode current = top;
        while(current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    public int size(){   //returns current size
        return size;
    }
}
