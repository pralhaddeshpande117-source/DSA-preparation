public class Main {
    static void main(String[] args) {
        int []arr = {10,20,30,40,50};
        //dipslay array
        System.out.println("Given Array is : ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] +" ");
        }
        //sum of elements in array
        System.out.println();
        int sum=0;
        for (int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        System.out.println("Sum of all elements from array is : ");
        System.out.println(sum);

        //largest number in array
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("Largest element is : "+max);

        //smallest element
        int [] arr1={34,1,45,2,90};
        int min=arr1[0];
        for(int i=0;i<arr1.length;i++){
            if(arr1[i]<min){
                min=arr1[i];
            }
        }
        System.out.println("Smallest element : "+min);

        //count even and odd numbers in an array
        int [] arr2 = {1,2,3,4,5,6,7,8,9,10};
        int even=0;
        int odd=0;
        for(int i =0;i<arr2.length;i++){
            if(arr2[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Number of even numbers : "+even);
        System.out.println("Number of odd numbers : "+odd);

        //reverse an array
        System.out.println();
        int [] arr3 = {1,2,3,4,5};
        int start=0;
        int end=arr3.length-1;
        while(start<end){
            int temp=arr3[start];
            arr3[start]=arr3[end];
            arr3[end]=temp;
            start++;
            end--;
        }
        System.out.println("Reversed array is : ");
        for(int i=0;i<arr3.length;i++){
            System.out.print(arr3[i]+" ");
        }
        System.out.println();

//        //Second largest element without sorting
//        int [] secarr = {2,4,7,1,9};
//        int max=secarr[0];
//        for(int i=0;i<secarr.length;i++){
//            if(arr[i]>max){
//                max=arr[i];
//            }
//            if()
//        }

        //linear search
        int[]seararr={2,4,5,7,8,9};
        int key=5;
        int flag=0;
        for(int i=0;i<seararr.length;i++){
            if(seararr[i]==key){
                System.out.println("Element found at index : "+i);
                flag=1;
            }
            if(flag==0){
                System.out.println("Element not found.");
            }
        }


    }
}
