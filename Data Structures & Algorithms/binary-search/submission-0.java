class Solution {
    public int search(int[] nums, int target) {
    int l= 0;
    int h= nums.length-1;
    while (l<=h) 
    {
        int mid=(l+h)/2;
        if (nums[mid]== target )
        {
        System.out.println("element found at index:"+ mid);
        return mid;
        }
        else if (nums[mid]<target )
        {
        l= mid+1;}

        else
        h=mid-1;
    }
        System.out.println("element not found ");
         return -1;
    }
}