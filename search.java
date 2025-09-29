import java.util.ArrayList;

public class search {
    public static int[] Reaarange(int[] A, int n){
        ArrayList<Integer> posi = new ArrayList<>();
        ArrayList<Integer> negative= new ArrayList<>();
        for(int i=0;i<n;i++){
            if(A[i]<0){
                negative.add(A[i]);
            }
            else{
                posi.add(A[i]);
            }
            for(i=0;i<n/2;i++){
                A[i*2]= posi.get(i);
                A[i*2+1]=negative.get(i);
            }
        }
        return A;
    }
    public static void main(String[] args) {
        int n=4;
        int[] A ={1,2,-4,-5};
        int[] ans = Reaarange(A,n);
        for(int i=0;i<n;i++){
            System.out.print(ans[i]+ " ");
        }
    }
}
