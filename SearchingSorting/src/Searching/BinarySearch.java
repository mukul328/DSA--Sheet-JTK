package Searching;

public class BinarySearch {

    static int binSearch(int [] arr, int target){
        int n = arr.length;

        int i =0;
        int j = n-1;

        while(i<=j){
            int mid = i+(j-i)/2;

            if(arr[mid]== target){
                return mid;
            } else if (arr[mid]>target) {
                j= mid-1;
            }
            else {
                i = mid+1;
            }
        }

        return -1;
    }

    public static  void main(String[] args){
        int [] arr = new int[]{3,33,65,77,143};

        int target = 77;
        int ans = binSearch(arr,target);
        System.out.print(ans);
    }
}
