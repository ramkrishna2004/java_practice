public class Queue {
    int[] queue;
    int max;
    int front = 0;
    int rear= -1;
    Queue(int size){
        this.max = size;
        this.queue = new int[max];
    }
    void insert(int ele){
        if(rear == max)
            rear=-1;
        queue[++rear]=ele;
    }
    void delete(){
        
    }
    public static void main(String[] args) {
         

    }
}
