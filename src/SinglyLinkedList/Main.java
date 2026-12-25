package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> List=new SinglyLinkedList<Integer>();
        List.addFirst(10);//20 10
        List.addFirst(20);
        List.addFirst(90);
        List.removeFirst();
        List.addAtPosotion(24,2);
        List.display();
    }
}
