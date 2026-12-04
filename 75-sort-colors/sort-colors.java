class Solution {
    
    public void sortColors(int[] arr) {
        int low=0;
        int high=arr.length-1;
        int mid=0;
        int t;
        while(mid<=high)
        {
            if(arr[mid]==0)
            {
                t=arr[mid];
                arr[mid]=arr[low];
                arr[low]=t;
                mid++;
                low++;
            }
             else if(arr[mid]==1)
            {
                mid++;
            }
            else if(arr[mid]==2)
            {
                t=arr[high];
                arr[high]=arr[mid];
                arr[mid]=t;
                // no mid plus plus 
                high--;
              
            }
            
        }

    }
}