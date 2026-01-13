public class LinkedList {
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public Node head=null;
    public Node tail=null;
    void insert(int data) {
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
            tail=newNode;
        }
        else{
            tail.next=newNode;
            tail=newNode;
        }
    }
    void insertHead(int data) {
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
            tail=newNode;
        }
        else{
            newNode.next=head;
            head=newNode;
        }
    }
    boolean removehead() {
        boolean res=false;
        if(head==null){
            return res;
        }
        else{
            head=head.next;
        }
        return res=true;
    }
    boolean removetail(){
        boolean res=false;
        Node curr=head; 
        if(tail==null)return res;
        while (curr.next!=tail){
             
            curr=curr.next;
        }
        System.out.println();
        System.out.println(curr.data);
        tail=curr;
        tail.next=null;
        return res=true;
    }
    void removeN(int index){
        Node curr=head;
        Node prevcurr = curr;
        for(int i=0;i<index;i++,curr=curr.next) prevcurr=curr;
        prevcurr.next=curr.next;
    }
    void display(){
        Node current=head;
        while (current!=null){
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println();
        System.out.println();
        System.out.println();
    }
    public static void main(String[] args){
        LinkedList list=new LinkedList();
        list.insert(4);
        list.insert(7);
        list.insert(2);
        list.insert(5);
        list.insertHead(9);
        list.insertHead(9);
        list.insertHead(9);
        list.insert(9);
        list.display();
        System.out.println(list.removehead());
        list.display();
        System.out.println(list.removetail());
        list.display();
        list.removeN(3);
        list.display();
    }
}


