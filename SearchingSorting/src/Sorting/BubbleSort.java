package Sorting;






public class BubbleSort {


    public void bubbleSort(int[]arr){
        int n = arr.length;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                }
            }

        }
    }

    void display(int []arr){
        int n = arr.length;

        for(int i: arr){
            System.out.print(i+" ");
        }

        System.out.println();

    }

    public  static  void main(String args[]) {

        int[] arr = new int[]{2, 4, 1, 5, 6, 3};

        BubbleSort bb = new BubbleSort();


        bb.display(arr);
        bb.bubbleSort(arr);
        bb.display(arr);
    }
}
