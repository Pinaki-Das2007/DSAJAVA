package day1;
public class q3 {
    public static void main(String[] args){
        int arr[] = {1,2,4,5,3,6};
        int target = 5;

        for ( int i = 0 ; i < arr.length; i++){
            if (arr[i] == target) {
                System.out.println("Target found at index:" + i);
            }

        }

    }
}
