package Sorting;

public class InsertionSort {

    void insertionSort(int  []arr){
        int n = arr.length;

        for(int i =0;i<n; i++){
            int key= arr[i];
            int j = i-1;

            while(j>=0 && arr[j]<key){
                arr[j+1]= arr[j];
                j--;
            }
            arr[j+1]= key;
        }
    }

    void display(int [] arr){
        for(int i: arr){
            System.out.print(i);
        }

        System.out.println();
    }

    public static void main(String args[]){
        int [] arr = new int[]{3,1,2,5,4};

        InsertionSort ii = new InsertionSort();

        ii.display(arr);
        ii.insertionSort(arr);
        ii.display(arr);
    }
}
