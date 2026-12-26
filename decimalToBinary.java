import java.lang.StringBuilder;
import java.util.Scanner;
import java.util.Arrays;

public class decimalToBinary{
    public static long makeBinary(long num){
        StringBuilder binary = new StringBuilder();

        while(num > 0){
            long rem = num%2;
            binary.append(rem);
            num = num/2;
        }

        binary.reverse();
        long result = Long.parseLong(binary.toString());
        //return result;
        System.out.println("Binary of given decimal integer is:"+result);

        
        //problem 2: given a binary number , find its compliment and return it into decimal
        //currently the binary value is in string 
        //therefore converting it into array.
        int[] binaryArr = new int[binary.length()];     //creating an array of same length

        //populating each bit into the array
        for(int i = 0; i < binary.length();i++){
            binaryArr[i] = binary.charAt(i) - '0';

            if(binaryArr[i] == 0){
                binaryArr[i] = 1;
            }else{
                binaryArr[i] = 0;
            }
        }
        System.out.println("Complement of formed binary is:"+Arrays.toString(binaryArr));
        //now converting binary into decimal
        long powerResult = 1;
        long sum = 0;
        for(int i = binaryArr.length-1; i >= 0;i--){
            
            binaryArr[i] = binaryArr[i] * (int)powerResult;
            //pow = pow+1;
            sum = sum + (long)binaryArr[i];
            powerResult = powerResult * 2;      //strictly needs to be after above two statement. because
                                                // 2 ^0 = 1 is considered, then 2^1 = 2 will be executed by this statment
        }
        return sum;
    }

    //main
    public static void main(String[] args){
        long num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any decimal Integer value:");
        num = sc.nextInt();

        long binary = makeBinary(num);
        System.out.println("Decimal of formed binary complement:"+binary);
    }
}