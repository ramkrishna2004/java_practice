public class DoubleLinkedList {
    class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    public Node head=null;
    public Node tail=null;
    void insert(int data){
        Node newNode = new Node(data);
        if (head==null && tail==null){
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next=newNode;
            newNode.prev = tail;
            tail=newNode;
        }
    }
    void display(){
        Node curr=head;
        while(curr!= null){
            System.out.println(curr.data);
            curr=curr.next;
        }
        System.out.println();
        System.out.println();
    }
    void displayE(){
         for(Node curr=tail;curr!=null;curr=curr.prev)System.out.println(curr.data);
         System.out.println();
    }
    void removeTail(){
        tail=tail.prev;
        tail.next=null;

    }
    void removeHead(){
        head=head.next;
        head.prev=null;
    }
    public static void main(String[] args) {
        DoubleLinkedList dll=new DoubleLinkedList();
        dll.insert(5);
        dll.insert(75);
        dll.insert(75);
        dll.insert(78);
        dll.insert(71);
        dll.insert(70);
        dll.insert(74);
        dll.display();
        dll.removeTail();
        dll.display();
        dll.removeHead();
        dll.display();
        dll.displayE();
    }

}
