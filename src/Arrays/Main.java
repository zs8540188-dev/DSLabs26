package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int [] a ={1,2,44,8,99,0,77,543,123,987,9876,3,4,5,6};

     //   int [] a2 = new int [5];
        Arrayss arr = new Arrayss();

        //arr.input(a2);
        //arr.update(a,2,44);
        //arr.delete(a,2);
        //System.out.println(arr.LinearSearch(a,4));
        //arr.Traversal2(a);
        //arr.ReverseTraversal(a);

        Arrays.sort(a);
        arr.Traversal(a);

        //int res = arr.LinearSearch(a,11);
        //if (res!=-1){
        //    System.out.println("value found at index : "+res);
        //}
        //else
        //   System.out.println("value not found");


        int ress = arr.BinarySearch(a,0,5,3);
        System.out.println(ress);
    }
}





