package Sorting;



public class QuickSort {

  public  static void quickSort(int [] arr, int start , int end){
        if(start>=end){
            return;
        }

        int pivot= partition(arr,start,end);

        quickSort(arr,start, pivot-1);
        quickSort(arr, pivot+1,end);
        

    }

    private static int partition(int[] arr, int start, int end) {

        int pivot = arr[end];
        int i = start-1;
        for(int j = start;j<end;j++){
            if(arr[j]<pivot){
                i++;
                int temp = arr[i];
                arr[i]= arr[j];
                arr[j]= temp;
            }
        }


        i++;
        int temp = arr[i];
        arr[i]= arr[end];
        arr[end]= temp;


        return i;
    }

  static  void  display(int []arr){
        for(int i : arr){
            System.out.print(i+" ");
        }
        System.out.println();
    }

    public  static  void main(String[] args){
      int [] arr = new int[]{33,22,55,23,66,77,44};
      display(arr);
      quickSort(arr,0,arr.length-1);
      display(arr);

    }
}
