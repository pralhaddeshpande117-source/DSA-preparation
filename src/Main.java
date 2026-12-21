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
        int first=0;
        int last=arr.length-1;
//        System.out.println(last);
       while(first<last){
            int temp=arr2[first];
            arr2[first]=arr2[last];
            arr2[last]=temp;
            first++;
            last--;
        }
        System.out.println("Reversed array : ");
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i] + " ");
        }

    }
}
