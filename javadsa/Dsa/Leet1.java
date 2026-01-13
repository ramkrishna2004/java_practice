class Solution {
    public int[] sortedSquares(int[] nums) {
        
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
            System.out.println();
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] <nums[i]) {  // Find the largest element after i
                    int temp = nums[j];
                    nums[j]=nums[i];
                    nums[i]=temp;
                }
            }
            
        }
        
        
        
        return nums;
    }
}
public class Leet1 {
    public static void main(String[] args) {
        Solution o=new Solution();
        int[] arr={-4,-1,0,3,10};
        int[] res=o.sortedSquares(arr);
        for(int i=0;i<res.length;i++){
            System.out.println(res[i]);
            System.out.println();
        }
    }
}

//or
/*class Solution{
    int[] sortedSquares(int[] nums) {
    for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
    Arrays.sort(nums);
} */
