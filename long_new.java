public class long_new {
    public static int longestsub(int[] array,long k){
        int left =0,right=0;
        int n= array.length;
        long sum = array[0];
        int maxlen =0;
        while(right<n){
            while(left<=right && sum>k){
                sum -=array[left];
                left++;
            }
            if(sum==k){
                maxlen= Math.max(maxlen,right-left+1);
            }
            right++;
            if(right<n) sum+=array[right];
        }
        return maxlen;
    }
    public static void main(String[] args){
        int[] array={2,3,5,1,9};
        long k=10;
        int len =longestsub(array,k);
        System.out.println("The longest is :" +len);
    }
}
