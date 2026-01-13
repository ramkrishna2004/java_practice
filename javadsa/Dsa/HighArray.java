
public class HighArray {
    int[] arr;
    int n;
    HighArray(int size) {
        arr=new int[size];
        n=0;
    }
    void dispalay() {
        for(int i=0; i<n;i++) {
            System.out.println(i+" "+arr[i]);
    }
    }
    void insert(int ele){
        arr[n]=ele;
        n++;
        return ;
    }
    int find(int ele){
        int i=0;
        boolean found = false;
        for(i=0;i<n;i++)
            if(arr[i]==ele)
            {   found = true;
                break;
            }
        if(found==false) return -1;
        else return i;
    }
    boolean delete(int ele){
        int i=0;
        boolean res=true;
        boolean found=false;
        for(i=0;i<n;i++)
        {
            if(arr[i]==ele)
            {
                found=true;
             break;
            }
        }
        if(found==true)
        {
        for(int k=i;k<n;k++) {
            arr[k]=arr[k+1];
        }
        n--;
        return res;
        }   else return false;
    }
    int getMax(){
        int max=arr[0];
        for(int i=0;i<n;i++) {
            if(arr[i]>max)
              max=arr[i];
        }
        return max;
    }
    boolean removeMax(){
        int max=getMax();
        int ind=find(max);
        if(ind==-1)
            return false;
        else{
        for(int i=ind;i<n;i++) {
            arr[i]=arr[i+1];
        }
        n--;
        return true;
        }
    }
     
    public static void main(String[] args) {
        HighArray arrob;
        arrob=new HighArray(30);
         for(int i=0;i<10;i++) {
            int num= (int)(java.lang.Math.random()*(50));
            arrob.insert(num);
         } 
        arrob.dispalay();
        int max=arrob.getMax();
        System.out.println(max);
        //BubbleSort ob= new BubbleSort(arrob.arr,arrob.n);
        //arrob.arr=ob.bubbleSort();
        SelectionSort ob=new SelectionSort(arrob.arr,arrob.n);
        arrob.arr = ob.selectionSort();
        arrob.dispalay();
    }
}
