package Array;

import java.util.Arrays;

public class Main {


    public static void main(String[] args) {
        Arrayss arr=new Arrayss();
        int []numbers={1,2,3,4,5,74,2,6,36};

        arr.shift_left_delete(numbers,3);
        arr.shift_left_delete(numbers,3);

        arr.traverSal(numbers);
       System.out.println(Arrays.toString(numbers));







    }

}