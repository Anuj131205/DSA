/* class Solution {
    public int[] sortedSquares(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int[] res = new int[nums.length];
        for(int i = nums.length-1; i>=0;i--){
            if(Math.abs(nums[l]) > Math.abs(nums[r])){
                res[i] = nums[l] * nums[l];
                l++;
            }
            else{
                res[i] = nums[r] * nums[r];
                r--;
            }
        }
        return res;
    }
}
*/

class Solution {
    public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        int[] result = new int[nums.length];

        int pos = nums.length - 1;

        while(left <= right){
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if(leftSquare > rightSquare){
                result[pos] = leftSquare;
                left++;
            }
            else{
                result[pos] = rightSquare;
                right--;
            }
            pos--;
        }
        return result;
    }
}