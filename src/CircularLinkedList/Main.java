package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> list=new CircularLinkedList<Integer>();
        list.addFirst(7);
        list.addFirst(0);
        list.addFirst(99);
        list.addLast(5);
        list.addLast(43);//7 5
        list.addLast(32);
        list.removeFirst();
        list.removeFirst();
        list.removeLast();
        list.removeLast();
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        list.display();
        list.rotate();
        list.display();

    }
}
