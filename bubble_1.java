import java.util.*;
public class bubble_1 {
    static void bubble_sort(int[] array,int n){
        for(int i=n-1;i>=0;i--){
            for (int j=0;j<i;j++){
                if (array[j]>array[j+1]){
                    int temp= array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }
        }
            System.out.println("Array after sorting: ");
        for (int i=0;i<n;i++){
            System.out.print(array[i] + " ");
        }
    }
    public static void main(String[] args) {
        int[] array={13,5,28,9,54,30};
        int n= array.length;
        System.out.println("array before sorting:");
        for (int j : array) {
            System.out.print(j + " ");
        }
        System.out.println();
        bubble_sort(array,n);
    }
}
