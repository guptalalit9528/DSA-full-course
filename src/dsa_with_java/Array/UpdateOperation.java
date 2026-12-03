package dsa_with_java.Array;

public class UpdateOperation {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};

        System.out.println("Before updation : ");
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

        System.out.println("After updation : ");
        arr[2] = 15;
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
