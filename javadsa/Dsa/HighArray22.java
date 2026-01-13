
public class HighArray22 {
    
    int getMaxValue(int[] arr,int size) {
       int max=arr[1];
       for(int i=0;i<size;i++){
           if(arr[i]>max)
           {
               max=arr[i];
           }
       }
       
       return max;
   }
   int findIndex(int ele,int[] arr,int size){
        int i;
        for(i=0;i<size;i++)
            if (arr[i]==ele)
                break;
        return i;  
   }
    boolean removeMax(int[] arr,int max,int size){
         
        int j=findIndex(max,arr,size);
        for(int k=j;k<size;k++){
            arr[k]=arr[k+1];
        }
        
        return true;
   }
   void display(int[] arr,int size){
    for(int i=0;i<size;i++)
        System.out.println(i+"  "+arr[i]);
   }
   public static void main(String[] args) {
       int[] arr={1,2,3,4,5,6,7,8,9};
       int size=8;
       System.out.println(size);
       HighArray22 a=new HighArray22();
       a.display(arr,size);
       int maxVal=a.getMaxValue(arr,size);
       System.out.println(maxVal);
       boolean res=a.removeMax(arr,maxVal,size);
        size--;
       a.display(arr, size);
       System.out.println(res);

       boolean res2=a.removeMax(arr,maxVal,size); size--;
       a.display(arr, size);
       System.out.println(res2);
   }
}
