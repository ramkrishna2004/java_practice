public class Stack {
    int max;
    int[] StackArr;
    int top;
    Stack(int max){
        this.max = max;
        StackArr = new int[max];
        top = -1;
    }
    public void push(int ele){
        StackArr[++top] = ele;
    }
    public int pop(){
        return StackArr[top--];
    }
    public int size(){
        return top;
    }
    public int peek(){
        return StackArr[top];
    }
    public boolean isEmpty(){
        if(top == -1){
            return true;
        }
        else{
            return false;
        }
    }
    public boolean isFull(){
        if(top==max){
            return true;
        }
        else{
            return false;
        }
    }
    void dispalay(){
        for(int i=0;i<=top;i++){
            System.out.println(i+"---"+StackArr[i]);
        }
    }
    public static void main(String[] args) {
        Stack stack= new Stack(20);
        for(int i=0;i<20;i++) {
            int ele=(int)(java.lang.Math.random()*(30));
            stack.push(ele);
            
        } 
        stack.dispalay();
        stack.isFull();
        stack.pop();
        stack.dispalay();
        stack.isEmpty();
        System.out.println(stack.top);
        System.out.println(stack.peek());

    }
}
