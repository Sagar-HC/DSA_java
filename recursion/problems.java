package recursion;

public class problems {
    //sorted and rotated array search
    public static int search(int arr[], int target, int si, int ei){
        if(ei<si){
            return -1;
        }
        int mid = (si+ei)/2;
        //case found 
        if(target == arr[mid]){
            return mid;
        }
    
        //if it lies on L1
        if(arr[si] <= arr[mid]){
            //case1
            if(arr[si] <= target && target<=arr[mid]){
                return search(arr, target, si, mid-1);
            //case2
            }else{
                return search(arr, target, mid+1, ei);
            }
        } 
        //l2
        else{
            //case1
            if(arr[mid] <= target && target <= arr[ei]){
                return search(arr, target , mid+1,ei);
            }//case2
            else{
                return search(arr,target , si , mid-1);
            }

        }


    }

    //search in rotated Sorted array
    public static void main(String args[]){
        int arr[] = { 4, 5 ,6,7,0,1,2};
        int target = 0;
        int targetIndex =  search(arr, target,0,arr.length-1);
        System.out.print(targetIndex);
    }

    
    
}
