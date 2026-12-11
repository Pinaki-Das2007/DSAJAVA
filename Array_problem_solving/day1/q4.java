package day1;
public class q4 {
    public static void main(String[] args){
        int arr[] = {1,2,4,5,3,6};
        int max = arr[0];
        for (int i = 0; i < arr.length; i++){
            if (arr[i] > max){
                max = arr[i];
            }
        }
        System.out.println("The maximun element in the array is: " + max);
    }
}
