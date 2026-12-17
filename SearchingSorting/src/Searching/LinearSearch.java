package Searching;

public class LinearSearch {

    static int linearSearch(int arr[],int target){
        for(int i =0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;
    }

    public static  void main(String[] args){
        int [] arr = new int[]{ 3,2,2 ,1,25,55,56};
        int target =25;
        int ans = linearSearch(arr, target);

        System.out.println(ans);
    }
}
