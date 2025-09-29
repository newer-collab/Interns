public class majority {
    public static int majority_ele(int[] array){
        int n = array.length;
        int count=0;
        int ele=0;
        for(int i=0;i<n;i++){
            if(count ==0){
                count=1;
                ele=array[i];
            }
            else if(ele==array[i]){
                count++;
            }
            else {
                count--;
            }
            int count1=0;
            for( i=0;i<n;i++){
                if(array[i]==ele){
                    count1++;
                }
                if(count1>(n/2)){
                    return ele;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] array ={6,5,5};
        int ans =majority_ele(array);
        System.out.println("The majority element is: " + ans);
    }
}
