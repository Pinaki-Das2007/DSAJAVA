public class q7 {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        int rev[] = new int[5];

        for (int i = arr.length -1 ; i >= 0; i--){
            rev[arr.length - 1 - i] = arr[i];
        }

        System.out.println("Reversed array is :" +java.util.Arrays.toString(rev));
    }
}
