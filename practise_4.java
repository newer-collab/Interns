public class practise_4 {
    static int remove(int[] array){
        int i=0;
        for (int j=1;j< array.length;j++) {
            if (array[i]!=array[j]){
                i++;
                array[i]=array[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args) {

        int[] array={1,1,2,2,2,3,3,4};
        int k= remove(array);
        System.out.println("The array after removing duplicate elements is ");
        for (int i = 0; i < k; i++){
            System.out.print(array[i] + " ");
        }
    }
}
