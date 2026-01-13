public class CirularLinkedList {
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data; 
        }
    }
    public Node  head=null;
    public Node tail=null;
    void insertTail(int data) throws InterruptedException{
         
        Node newNode=new Node(data);
        if(head==null && tail==null){
            head = newNode;
            tail = newNode;
            newNode.next = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
            tail.next=head;
        }
        
    }
    void insertHead(int data) throws InterruptedException{
        Node newNode=new Node(data);
        if(head==null&&tail==null){
            head=newNode;
            tail=newNode;
            tail.next=newNode;
        }
        else{
            newNode.next = head;
            head=newNode;
            tail.next=head;
        }
    }
    void deleteHead(){
        head=head.next;
        tail.next=head;
    }
    void deletetail(){
        Node curr;
        Node precurr=head;
        for(curr=head;curr!=tail;curr=curr.next)precurr=curr;
        tail=precurr;
        tail.next=head;

    }
    
    void display() {
        Node curr=head; 
        do{
            System.out.println(curr.data);
            curr=curr.next;
         } while(curr!= head);
         System.out.println();
    }
    public static void main(String[] args)  {
        CirularLinkedList cll=new CirularLinkedList();
        try {
            cll.insertHead(3);
        } catch (InterruptedException e) { 
            e.printStackTrace();
        }
        
        try {
            cll.insertHead(35);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        try {
            cll.insertHead(36);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        try {
            cll.insertHead(38);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        try {
            cll.insertHead(39);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        cll.display();
        cll.deleteHead();
        cll.display();
        cll.deletetail();
        cll.display();
        
    }

}
