//in this ques u take normal array but on leetcode it will be infinite so sometime here ans will not come correct
// bcoz it shows index out of bound error when the chunk become large that is greater then the length

public class InfiniteArray {

    //In this ques we assume that we do not know the length of array bcoz array is infinte;
    public static void main(String[] args) {
        int[] arr ={2,4,6,8,9,20,30,47,57,63,72,79,80,86,98,99,140};
        int ans=findRange(arr,57);
        System.out.println(ans);
        
    }

    static int findRange(int[] arr,int target){
        int start=0;
        int end=1;
        //we will search in chunks of 1 to doubling it till array length
        //result will be in then logN comparison

        while(target>arr[end]){
            //we will double the size of chunks
            int newStart = end+1;
            //end= previous end +size of box*2
            end =end +(end-start+1)*2;
            start =newStart;
        }
        return search(arr,target,start,end);

    }

    static int search(int[] arr,int target,int start,int end){
     
        while(start<=end){
            int mid=(start+end)/2;

            if(target>arr[mid]){
                start=mid+1;
            }else if(target<arr[mid]){
                end=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
    
}
