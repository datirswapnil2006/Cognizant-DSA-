import java.util.*;
public class max{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int maximum = Integer.MIN_VALUE;
        for(int i = 0 ; i<arr.length;i++){
            maximum = Math.max(maximum,arr[i]);
        }
        System.out.println("The largest element in a array is: " + maximum);
}
}
