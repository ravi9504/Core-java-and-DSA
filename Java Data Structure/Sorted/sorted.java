import java.util.*;
// package Java Data Structure.Sorted;

public class sorted {
    public static void selectionSort(int arr[]){
        for(int i=0;i<arr.length-2;i++){
            for(int j=i;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp= arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("Write the number of the element in an array: ");
        int n= s.nextInt();
        int arr[]= new int [n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        selectionSort(arr);
    }
}
