
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long a[]= new long[nums.length];
        long b[]= new long[nums.length];
        a[0]=nums[0];
        b[nums.length-1]= nums[nums.length-1];
        for(int i=1;i<nums.length;i++){
            a[i]=nums[i]+a[i-1];
        }
        for(int i=nums.length-2;i>=0;i--){
            b[i]=nums[i]+b[i+1];
        }
        long min = Long.MAX_VALUE;
        int ans=0;

        for(int i=0;i<nums.length;i++){
            long x = a[i]/(i+1);
            long y=0L;
            if(i+1<nums.length){
                y=b[i+1]/(nums.length-1-i);
            }
            long diff=Math.abs(x-y);
            if(diff<min){
                min=diff;
                ans=i;
            }
        }
        return ans;
    }
}
