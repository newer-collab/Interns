public class zor {
    public static int missingNumber(int []array,int n){
        int xor1 = 0, xor2 = 0;

        for (int i = 0; i < n - 1; i++) {
            xor2 = xor2 ^ array[i]; // XOR of array elements
            xor1 = xor1 ^ (i + 1); //XOR up to [1...N-1]
        }
        xor1 = xor1 ^ n; //XOR up to [1...N]

        return (xor1 ^ xor2); // the missing number
    }
    public static void main(String[] args) {
        int n=5;
        int []array ={1,3,4,5};
        int ans = missingNumber(array, n);
        System.out.println("The missing number is: " + ans);
    }
}
