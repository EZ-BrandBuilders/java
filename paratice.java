import java.sql.Array;
import java.util.*;

//class Main {
//    public static void main(String[] args) {
//
//        String name = "helo";
//
//        String rev = "";
//
//        for(int i=0; i<name.length(); i++){
//                rev = name.charAt(i) + rev;
//        }
//
//        System.out.println(rev);
//
//    }
//}

//-------------------------------------------------------------------------------------------
//-------------------------------------------------------------------------------------------


//class Main {
//    public static void main(String[] args) {
//
//       int[] num1 = {1,2,3,4,5,6};
//
//       int[] rev = new int[num1.length];
//
//       int j =0;
//       for(int i =num1.length-1; i >= 0; i--){
//           rev[j] = num1[i];
//           j++;
//       }
//
//        for(int i =0; i< num1.length; i++){
//            System.out.println(rev[i]);
//        }
//
//
//    }
//}

//-------------------------------------------------------------------------------------------
//-------------------------------------------------------------------------------------------


//class Main {
//    public static void main(String[] args) {
//
//        int[] num1 = {1,2,3,4,5,6};
//        int[] num2 = {1,2,3,4,5,6};
//
//        for(int i =0; i< num1.length; i++){
//            System.out.println(num1[i] * num2[i]);
//        }
//
//    }
//}

//-------------------------------------------------------------------------------------------
//-------------------------------------------------------------------------------------------


//class Main {
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter The Number you want to print fr the Table: ");
//        int num = scanner.nextInt();
//
//        System.out.print("Enter The Number where you want the Table Value: ");
//        int TableEnd = scanner.nextInt();
//
//        for (int i = 1; i <= TableEnd; i++){
//            System.out.println(num + " X " + i + " = " + (num * i));
//        }
//
//    }
//}

//-------------------------------------------------------------------------------------------
//-------------------------------------------------------------------------------------------

class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter The Number you want to print fr the Table: ");
        int num = scanner.nextInt();

        System.out.print("Enter The Number where you want the Table Value: ");
        int TableEnd = scanner.nextInt();

        for (int i = 1; i <= TableEnd; i++){
            System.out.println(num + " X " + i + " = " + (num * i));
        }

    }
}
