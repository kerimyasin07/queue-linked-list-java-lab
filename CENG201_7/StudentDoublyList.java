package CENG201_7;

public class StudentDoublyList {
    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
        return;
    }

    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean updateGrade(int studentId, int newGrade) {
        Student s = search(studentId);
        if (s != null) {
            s.grade = newGrade;
            return true;
        }
        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                } else if (current.next != null) {
                    current.next.prev = current.prev;
                }

                if (head == null) {
                    tail = null;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        if (head == null) {
            return;
        }

        for (Node i = head; i.next != null; i = i.next) {
            Node minNode = i;
            for (Node j = i.next; j != null; j = j.next) {
                if (j.data.grade < minNode.data.grade) {
                    minNode = j;
                }
            }
            if (minNode != i) {
                Student temp = i.data;
                i.data = minNode.data;
                minNode.data = temp;
            }
        }
    }

    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }

        Node current = head.next;
        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;

            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }

            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }

            current = current.next;
        }
    }
}
