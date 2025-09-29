import java.util.HashMap;
import java.util.Map;

public class high {
    static void Frequency(int[] array,int n){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<n;i++){
            if(map.containsKey(array[i])){
                map.put(array[i],map.get(array[i])+1);
            }
            else{
                map.put(array[i],1 );
            }
        }
        int maxFreq=0,minFreq=n;
        int maxEle =0,minEle=0;
        for (Map.Entry<Integer,Integer> entry: map.entrySet()){
            int count = entry.getKey();
            int element = entry.getValue();
            if (count > maxFreq) {
                maxEle = element;
                maxFreq = count;
            }
            if (count < minFreq) {
                minEle = element;
                minFreq = count;
            }
        }
        System.out.println("The highest frequency element is: " + maxEle);
        System.out.println("The lowest frequency element is: " + minEle);
    }
    public static void main(String[] args) {
        int[] array = {12,6,12,5,12,5,6};
        int n = array.length;
        Frequency(array,n);
    }
}
