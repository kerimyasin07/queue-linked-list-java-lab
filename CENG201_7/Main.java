package CENG201_7;

public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");

        Student graded1 = waitingQueue.dequeue();
        if (graded1 != null) {
            studentList.updateGrade(graded1.studentId, 80);
            System.out.println(graded1.name + " graded: 80");
        }

        Student graded2 = waitingQueue.dequeue();
        if (graded2 != null) {
            studentList.updateGrade(graded2.studentId, 95);
            System.out.println(graded2.name + " graded: 95");
        }

        Student graded3 = waitingQueue.dequeue();
        if (graded3 != null) {
            studentList.updateGrade(graded3.studentId, 65);
            System.out.println(graded3.name + " graded: 65");
        }

        waitingQueue.display();

        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }

        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student 24444005 not found.");
        }

        studentList.displayForward();

        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();

        System.out.println("\n--- Insertion Sort Result ---");
        studentList.insertionSort();
        studentList.displayForward();
    }
/*
Data structure Type	    Operation	                Best Case	Worst Case
Queue	                Enqueue (with rear)	            ?           ?
Queue	                Dequeue	                        ?           ?
Doubly Linked List	    Insert at end (with tail)	    ?           ?
Doubly Linked List	    Search by ID	                ?           ?
Doubly Linked List	    Delete by ID	                ?           ?
Selection Sort	        sorting	                        ?           ?
Insertion Sort	        sorting	                        ?           ?


Why do the sorting algorithms have different complexities?
Selection Sort
______ in all cases



Insertion Sort
Best case:_________
                                    ==== ANSWERS ====
Queue → Enqueue (with rear)

Queue → Dequeue

Doubly Linked List → Insert at end (with tail)

Doubly Linked List → Search by ID

Doubly Linked List → Delete by ID

Selection Sort → sorting

Insertion Sort → sorting



Selection Sort: ______ in all cases  =  O(n^2)
Insertion Sort: Best case:_________ = O(n)
 */


}
