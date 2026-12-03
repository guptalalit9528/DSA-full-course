package dsa_with_java.Array;

public class CopyingOperation {
    public static void main(String[] args) {
        int arr[]= {10,20,30,40,50};
        int copy[] =new int[arr.length];
        System.out.println("----------------Copying Operation------------");
        for (int i = 0; i< arr.length; i++){
            copy[i] = arr[i];
            System.out.println(copy[i]);
        }
    }
}
