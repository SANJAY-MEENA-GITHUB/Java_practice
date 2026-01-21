public class RotedSortedArray {

    public static int search(int arr[],int tar,int si,int ei){

        //base case
        if(si>ei){
                return -1;

        }

        //mid
        int mid=si+(ei-si)/2;

        //Target value found on mid index
        if(tar==arr[mid]){
            return mid;
        }

        //mid on L1
        if(arr[si]<=arr[mid]){
            //case A:target on L1 left
            if(arr[si]<=tar && tar <= arr[mid]){
                return search(arr,tar,si,mid-1);

            }
            // case B: target on L1 right
            else{
                return search(arr,tar,mid+1,ei);
            }
        }
        //mid on L2
        else{
            //case C:target on L2 right
            if(arr[mid]<=tar && tar<=arr[ei]){
                return search(arr,tar,mid+1,ei);
            }
            //case D:target on L2 left
            else{
                return search(arr,tar,si,mid-1);
            }


        }

    }
    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
        int idx_target=search(arr,target,0,arr.length-1);

        System.out.println("target value index: "+idx_target);
    }
    
}
