package day1;
public class q6 {
    public static void main(String[] args){
        int arr[] = {0,1,1,0,1,0,0,1};
        int one_count = 0;
        int zero_count = 0;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == 1){
                one_count++;
            }
            else{
                zero_count++;
            }


    }
    System.out.println("Number of 1's in the array is: " + one_count);
    System.out.println("Number of 0's in the array is: " + zero_count);
}
}