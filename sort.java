public class sort {
    static void selection_sort(int[] arr, int n){
        for(int i=0;i<n-1;i++){
            int mini =i;
            for(int j=i;j<n;j++){
                if (arr[j]<arr[mini]){
                    mini=j;
                }
            }
            int temp=arr[mini];
            arr[mini]=arr[i];
            arr[i]=temp;
        }
        System.out.println("After selection sort:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {3,4,32,11,10,2};
        int n = arr.length;
        System.out.println("Before selection sort:");
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
        selection_sort(arr, n);
    }
}
