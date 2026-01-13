import java.util.Scanner;
public class DoubleLL {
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
        void insertHead(int data){
            Node newNode = new Node(data);
            if(head==null && tail==null) {
                head = newNode;
                tail = newNode;
            }
            else{
                head.prev = newNode;
                newNode.next = head;
                head = newNode;
            }
         }
        void insertTail(int data){
            Node newNode = new Node(data);
            if(tail==null && head==null){
                head = newNode;
                tail = newNode;
            }
            else{
                tail.next = newNode;
                newNode.prev = tail;
                tail =newNode;
            }
        }
        void deleteHead(){
            if(head == null){
                System.out.println("Double linked list is empty");
        }
        else{
            head = head.next;
            head.prev = null;
        }
    }
        void deleteTail(){
            if(tail == null){
                System.out.println("double linke list is empty");
            }
            else{
                tail = tail.prev;
                tail.next = null;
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
        public static void main(String[] args) {
            System.out.println("enter numbers to insert ");
            System.out.println("enter q to quit inserting ");
            char ch='i';
            DoubleLL dll=new DoubleLL();
            Scanner in = new Scanner(System.in);
            while(ch != 'q'){
                int n=in.nextInt();
                dll.insertTail(n);
                ch =in.next().charAt(0);
            }
            dll.display();
            dll.deleteHead();
            dll.display();
            dll.deleteTail();
            dll.display();
            in.close();
        }

}
