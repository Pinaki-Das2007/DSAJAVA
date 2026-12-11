package day1;
public class q2 {
    public static void main(String[] args){
        int arr[] = {1,2,4,5,3,6};
        int arr2[] = new int[arr.length];


        for(int i = 0; i < arr.length; i++){
            arr2[i] = arr[i] * 10;
        }
        System.out.println("New array after multiplication is : "+ java.util.Arrays.toString(arr2));
    }
} 
