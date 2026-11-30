package linkedList;

public class linkedList {
    public static class Node{
        int data;
        Node next;
        
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }   
    public static Node head;
    public static Node tail;

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return ;
        }
        newNode.next = head; // current node wale head hai so we assign it to newNode.next wala pointer
        head = newNode;

    }
    public void addLast(int data){
        Node newNode = new Node(data);
        if(tail == null){
            head = tail =newNode;
            return ;
        }
        tail.next = newNode;
        tail =newNode;

    }
    //printing ll
    public void print(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+ " =>");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public static void main(String agrs[]){
        linkedList l1 = new linkedList();
        l1.print();
        l1.addFirst(1);
        l1.print();
        l1.addFirst(2);
        l1.print();
        l1.addLast(3);
        l1.print();
        l1.addLast(4);
        l1.print();
    } 
}
