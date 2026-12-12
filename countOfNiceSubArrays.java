public class countOfNiceSubArrays{
    public static int numberOfSubarrays(int[] nums, int k){
        return atMost(nums,k) - atMost(nums,k-1);
    }
    public static int atMost(int[] nums, int k) {
        int subArrCount = 0;
        int start = 0;
        int oddCount = 0;
        for(int end = 0 ;end < nums.length;end++){
            if((nums[end]%2) != 0){
                oddCount = oddCount + 1;
            }

            //condition to shrink the valid window.
            while(oddCount > k){
                if((nums[start]%2) != 0){
                    oddCount--;
                    start++;
                }else{
                    start++;
                }
            }

            //check if oddCount matches k, if true! count the subarray as one!
            // if(oddCount == k){
            //     //subArrCount = ((end-start+1) > subArrCount) ? (end-start+1) : subArrCount; 
            //     subArrCount = subArrCount + 1;
            // }

            subArrCount = subArrCount + (end-start+1);
        }
        return subArrCount;
    }

    //main
    public static void main(String[] args){
        //int[] nums = {1,1,2,1,1};
        int[] nums = {2,2,2,1,2,2,1,2,2,2};
        int k = 2;
        int subarrayCount = numberOfSubarrays(nums,k);

        System.out.println("The count of Subarray with "+k+" odd number is:"+subarrayCount);
    }
}