package day1;
public class q5 {
    public static void main(String[] args){
        int arr[] = {1,2,4,5,3,8,-7,-2,-1,-9};
        int pos_sum =0;
        int neg_sum = 0;
        for (int i = 0 ; i < arr.length; i++){
            if(arr[i] > 0){
                pos_sum += arr[i];
            }
            else{
                neg_sum += arr[i];
            }
        }

        System.out.println("Sum of positive elements in the array is:" + pos_sum);
        System.out.println("Sum of negative elements in the array is:"+ neg_sum);

    }
}
