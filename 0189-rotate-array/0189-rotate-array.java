class Solution {
    public void rotate(int[] nums, int k) {
         int n = nums.length;
         int[] arr = new int[n];
          k = k % n;
         int  j = k-1;
         for(int i = n-1 ; i >= n - k  ; i--) //6 -> 4
         {
            arr[j--]=nums[i];
         }
         for(int i = 0 ; i < n-k ; i++) //
         {
            arr[i+k]=nums[i];
         }
         for(int i = 0; i < n; i++)
        {
            nums[i] = arr[i];
        }

    }
}