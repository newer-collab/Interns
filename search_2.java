import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class search_2 {
    public static ArrayList<Integer> Read(ArrayList<Integer> A){
        int n=A.size();
        ArrayList<Integer> ans = new ArrayList<>(Collections.nCopies(n,0));
        int posi=0,negi=1;
        for(int i=0;i<n;i++){
            if(A.get(i)<0){
                ans.set(negi,A.get(i));
                negi+=2;
            }
            else{
                ans.set(posi,A.get(i));
                posi+=2;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        ArrayList<Integer> A= new ArrayList<>(Arrays.asList(1,2,-4,-5));
        ArrayList<Integer> ans= Read(A);
        for(int i=0;i<ans.size(); i++){
            System.out.println(ans.get(i)+ " ");
        }
    }
}
