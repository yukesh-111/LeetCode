class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        int evenCount = 0;

        for(int i=0;i<nums.length;i++){
            int num = nums[i];

            while(num>0){
                num/=10;
                count++;
            }

            if(count%2==0){
                evenCount++;
            }
            count=0;
        }
        
        return evenCount;
    }
}