import java.util.HashMap;
import java.util.Map;

public class longets {
    public static int getlongestsubaaray(int[] a,long k){
        int n =a.length;
        Map<Long,Integer> presummap = new HashMap<>();
        long sum=0;
        long Maxlen=0;
        for(int i=0;i<n;i++){
            sum += a[i];
            if(sum==k){
                Maxlen=Math.max(Maxlen,i+1);
            }
            long rem =sum-k;
            if(presummap.containsKey(rem)){
                int len=i - presummap.get(rem);
                Maxlen=Math.max(Maxlen,len);
            }
            if(!presummap.containsKey(sum)) {
                presummap.put(sum, i);
            }
        }
        return (int) Maxlen;
    }
    public static void main (String[] args){
        int[] a={1,4,5,1,6};
        int k=10;
        int len =getlongestsubaaray(a,k);
        System.out.println("The length of the longest subarray is: " + len);
    }
}
