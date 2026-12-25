package Arrays;

import java.util.Scanner;

public class Arrayss {
    Scanner input = new Scanner(System.in);

    public void Traversal(int [] a){
        System.out.println("The Element Array :");
        for (int i = 0; i < a.length; i++) {
            System.out.println("Index ["+i+"] ="+a[i]);
        }
    }
    public void Traversal2(int [] a) {
        System.out.println("The Element Array :");
        for (int e:a) {
            System.out.println(e);
        }
    }
    public void ReverseTraversal(int [] a){
        System.out.println("The Element Array :");
        for (int i =a.length -1; i >=0; i--) {
            System.out.println("Index ["+i+"] ="+a[i]);
        }
    }
    public void input(int [] a) {
        System.out.println("Enter "+a.length+" nums :");
        for (int i = 0; i < a.length; i++) {
            a[i]=input.nextInt();
        }
    }
    public void update(int []a,int index ,int nelement){
        if(index<0 || index>=a.length){
            System.out.println("Error");
        }
        else{
        a[index]=nelement;
        }
    }
    public void delete(int []a,int index ){
        if(index<0 || index>=a.length){
            System.out.println("Error");
        }
        else{
            a[index]=0;
        }
    }
    public int LinearSearch(int[] a,int svalue){
        for (int i = 0; i < a.length; i++) {
            if(svalue==a[i])
                return i;
        }
    return -1;
    }
    public int BinarySearch(int[] a,int findex,int lindex,int svalue){
        while ( findex<=  lindex){
            int mid = (findex+lindex)/2;
            if(svalue==a[mid])
                return mid;
            if(svalue>a[mid])
                findex=mid+1;
            if(svalue<a[mid])
                lindex=mid-1;
        }
        return -1;
    }


}

