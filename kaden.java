public class kaden {
    public static long maxsub(int[] array, int n){
        long maxi= Integer.MIN_VALUE;
        long sum =0;
        for(int i=0;i<n;i++){
            sum+=array[i];
            if(sum>maxi){
                maxi=sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
        int[] array={-2,1,-3,4,-1,2,1,-5,4};
        int n= array.length;
        long maxsum=maxsub(array,n);
        System.out.println("the maximum subarray sum is :" +maxsum);
    }
}
