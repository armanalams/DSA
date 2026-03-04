class Solution {

    public static int maxSubArray(int[] nums) {
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++)
        {
            sum=sum+nums[i];
            if(sum>max)
                {
                    max=sum;
                }
            if(sum<0)
            {
                sum=0;
            }
        }

    

        
        return max;
    }


    public static void main(String[]args)
    {

        int nums[]={1,2,3,4,5,-5,0};


        int result = maxSubArray(nums);
        
        System.out.println(result);



    }
}