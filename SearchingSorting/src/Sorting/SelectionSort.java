package Sorting;



public class SelectionSort {

    void selectionSort(int []arr){
        int n = arr.length;

        for(int i=0;i<n;i++){
            int minIdx = i;

            for(int j =i+1;j<n;j++){
                if(arr[j]<arr[minIdx]){
                    minIdx=j;
                }

                int temp = arr[i];
                arr[i]= arr[minIdx];
                arr[minIdx] = temp;
            }
        }


    }


    void display(int []arr){
        int n = arr.length;

        for(int i: arr){
            System.out.print(i);
        }

        System.out.println();
    }

    public static  void main(String args[]){
        int [] arr = new int[]{3,2,5,1,6,8};

        SelectionSort ss = new SelectionSort();
        ss.display(arr);
        ss.selectionSort(arr);
        ss.display(arr);
    }
}
