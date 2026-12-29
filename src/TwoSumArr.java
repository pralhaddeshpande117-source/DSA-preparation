/* You are given an array of integers arr and an integer target, return indices of the two numbers such that they add up to target. */


public class TwoSumArr {
   public static void main(String[] args) {
        int []arr = {2,3,1,5,6,7};
        int target = 9;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+","+arr[j]);
                    return;
                }

            }

        }
       System.out.println("Pair not found");

    }
}
