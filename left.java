public class left {
    static void solve(int[] array, int n){
        int temp=array[0];
        for (int i=0;i<n-1;i++){
            array[i]=array[i+1];
        }
        array[n-1]=temp;
        for (int i=0;i<n;i++){
            System.out.println(array[i]+" ");
        }
    }
    public static void main(String[] args) {
        int n=5;
        int[] array ={1,2,3,4,5};
        solve(array,n);
    }
}
