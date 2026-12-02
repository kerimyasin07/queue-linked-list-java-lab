package CENG201_7;

public class StudentQueue {
    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    public boolean isEmpty() {
        if (front == null && rear == null){
            return true;
        }
        return false;
    }

    public void enqueue(Student s) {
        Node newNode = new Node(s);
        if (isEmpty()){
            front = newNode;
            rear = newNode;
            System.out.println("Enqueued student : "+"<"+s.name+">");
            return;
        }

        rear.next = newNode;
        rear = newNode;
        System.out.println("Enqueued student : "+"<"+s.name+">");
    }

    public Student dequeue(){
        if (isEmpty()){
            System.out.println("Student Queue is empty.");
            return null;
        }

        Student removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        System.out.println("Dequeued student : "+"<"+removed.name+">");
        return removed;
    }

    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
