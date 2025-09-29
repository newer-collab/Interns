public class largest {
    static int find(int[] array){
        int largest=array[0];
        for (int i=0;i< array.length;i++){
            if (array[i]>largest) {
                largest = array[i];
            }
        }
        return largest;

    }
    public static void main(String[] args) {
        int[] array={2,1,5,3};
        System.out.println("Largest element is :"+ find(array));
    }
}
