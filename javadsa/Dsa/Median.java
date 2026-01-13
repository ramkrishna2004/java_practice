
 
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;
        int s=m+n;
        int[] ma=new int[s];
        int i=0,j=0,k=0;
        double res;
        while(m!=0&& n!=0){
             if(nums1[j]<nums2[k]){
                 ma[i]=nums1[j];
                 j++;
                 m--;
             }
             else {
                 ma[i]=nums2[k];
                 k++;
                 n--;
             }
              
             i++;
        }
        for(int p=0;p<s;p++){
            System.out.println(ma[p]);
        }
        System.out.println();
        System.out.println(nums2.length);
        System.out.println(n);
        System.out.println(m);
        System.out.println();
        if(m==0){
            n=nums2.length-n;
            System.out.println(n);

            for(int l=n;l<nums2.length;l++,i++){
                ma[i]=nums2[l];
            }  
        }
        if(n==0){
            m=nums1.length-m;
            for(int l=m;l<nums1.length;l++,i++)
            {
                ma[i]=nums1[l];
                
            }  
        }
        System.out.println();
        for(int p=0;p<s;p++){
            System.out.println(ma[p]);
        }
        if((s)%2==0){
            int r= (s)/2;
            System.out.println();
            System.out.println(r);
            System.out.println();
             
            double re = (double)((ma[r-1]+ma[r])/2);
             
            System.out.println(re);
            res=re;
        }
        else{
            int r=(s)/2;
            System.out.println();
            System.out.println(r);
            System.out.println();
            res = ma[r];
        }
        return res;
    }
}
public class Median {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums1 = {1,2};
        int[] nums2 = {3,4};
        double res=s.findMedianSortedArrays(nums1,nums2);
        System.out.println(res);

    }
}
