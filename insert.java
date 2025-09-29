public class insert {
    static void insert_sort(int[] array,int n){
        for (int i=0;i<=n-1;i++){
            int j=i;
            while(j>0 && array[j-1]>array[j]){
                int temp=array[j-1];
                array[j-1]=array[j];
                array[j]=temp;
            }
        }
        System.out.println("After insertion sort: ");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] array={12,6,29,16,52,32};
        int n= array.length;
        System.out.println("Array before sorting: ");
        for (int j : array) {
            System.out.print(j + " ");
        }
        System.out.println();
        insert_sort(array,n);
    }
}
