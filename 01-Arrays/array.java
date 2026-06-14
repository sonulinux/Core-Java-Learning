// Array is the collection of same datatypes;
// Array size is always fixed

public class array{
    public static void main(String[] args){
        int[] arr = new int[5];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;


        // question 1
        // traverse an array


//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }


        // using enhanced for-each loop

//        for(int i : arr){
//            System.out.println(i);
//        }


        // Question 2  find the max element in the array



//        int max = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i] > max){
//                max = arr[i];
//            }
//        }


//        for(int i : arr){
//            if(i > max){
//                max = i;
//            }
//        }
//
//        System.out.println(max);


        // Question 3 Find the sum of the array

        int sum = 0;
        for(int i : arr){
            sum += i;
        }
        System.out.println(sum);

    }
}