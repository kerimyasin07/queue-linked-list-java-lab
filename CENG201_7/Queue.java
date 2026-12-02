package CENG201_7;

public class Queue {
    private Node front;
    private Node rear;
    public Queue() {
        front = null;
        rear = null;
    }

    Boolean isEmpty(){
        return front == null;
    }

    public void enqueue(int x){
        Node newNode = new Node(x);
        if (isEmpty()){
            front = newNode;
            rear = newNode;
            System.out.println("Enqueued : "+x);
            return;
        }

        rear.next = newNode;
        rear = newNode;

        System.out.println("Enqueued : "+x);
        return;
    }

    public int dequeue(){
        if (isEmpty()){
            System.out.println("Queue is empty.");
            return 0;
        }

        Node temp = front;
        front = front.next;
        if (front == null){
            rear = null;
        }

        System.out.println("Dequeued : "+temp.data);

        return temp.data;
    }

    public void display(){
        if (isEmpty()){
            System.out.println("Queue is empty.");
            return;
        }

        Node temp = front;

        while(temp != null){
            System.out.print(temp.data);
            if (temp.next != null){
                System.out.print(" --> ");
            }

            temp = temp.next;
        }
        System.out.println();
    }
}
