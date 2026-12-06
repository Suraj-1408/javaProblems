import java.util.Arrays;
public class findMinLengthOfSubarraySum{
    public static int minSubArrayLen(int target, int[] nums) {
            int minLen = Integer.MAX_VALUE;
            //using sliding window pattern.
            //keep adding element to currSum
            //shrink subarrray window until currSum <= target & SIMULTAINEOUSLY ALSO UPDATE THE MINLEN

            int start = 0;
            int currSum = 0;
            for(int end = 0; end < nums.length;end++){
                currSum = currSum + nums[end];

                while(currSum >= target){
                    minLen = (end-start+1 < minLen) ? (end-start+1) : minLen;
                    currSum = currSum - nums[start];
                    start++;
                }

                // if(currSum >= target){
                //     minLen = (end-start+1 < minLen) ? (end-start+1) : minLen;
                // }
            }

            return  (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }


    //main
    public static void main(String[] args){
        int[] nums = {1,4,4};
        int target = 4;
        System.out.println("Give Array:"+Arrays.toString(nums));
        System.out.println("Give Target:"+target);

        int minimumLength = minSubArrayLen(target,nums);
        System.out.println("Minimum Length of Subarray with sum >= given target value "+target+" is:"+minimumLength);
    }
}