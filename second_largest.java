public class second_largest {
    static int secondLargest(int []array,int n){
        int largest=array[0];
        int slargest=-1;
        for(int i=0;i<n;i++){
            if(array[i]>largest){
                slargest=largest;
                largest=array[i];
            } else if (array[i]<largest && array[i]>slargest) {
                slargest=array[i];
            }
        }
       return slargest;
    }
    static int secondSmallest(int[] array,int n){
        int smallest=array[0];
        int ssmallest=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if (array[i]<smallest){
                ssmallest=smallest;
                ssmallest=array[i];
            } else if (array[i]!=smallest && array[i]<ssmallest) {
                ssmallest=array[i];
            }
        }
        return ssmallest;
    }
    public static void main(String[] args) {
        int[] array={8,2,7,4,6,3};
        int n= array.length;
        System.out.println("Second Largest element:"+secondLargest(array,n));
        System.out.println("Second Smallest element:"+secondSmallest(array,n));
    }
}
