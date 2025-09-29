import java.util.HashMap;
import java.util.Map;

public class jali {
    static void Free(int[] arri, int n){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<n;i++){
            if (map.containsKey(arri[i])){
                map.put(arri[i],map.get(arri[i]) +1 );
        }
            else{
                map.put(arri[i],1 );
            }
        }
        for (Map.Entry<Integer,Integer> entry : map.entrySet()){
            System.out.println(entry.getKey()+ " "+ entry.getValue());
        }
    }
    public static void main(String[] args) {
        int[] arri = {10,5,15,10,5,15};
        int n= arri.length;
        Free(arri,n);
    }
}
