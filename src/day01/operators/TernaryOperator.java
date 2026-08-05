package day01.operators;

public class TernaryOperator {
    public static void main(String [] args){
//        //Ternary operator(1)
//        int t = 20;
//        int e = 10;
//        int g = 30;
//
//        int result;
//
//        if (t > e && t > g) {
//            result = t;
//        }else if (e > t && e > g) {
//            result = e;
//        }else {
//            result = g;
//        }
//        System.out.println("Max of three numbers = " + result);
//
//
//        //        (2)
//        int n = 20;
//        int k = 10;
//        int l = 30;
//
//        int maxAB = (n > k) ? n : k;
//        int rsult = ( maxAB > l) ? maxAB : l;
//
//        System.out.println("max of three numbers = "+ rsult);

        int i = 20;
        int q = 10;
        int w = 30, result;

        result = ((i > q) ? ( i > w) ? i : w : ( q > w) ? q : w);
        System.out.println("Max of three numbers = " + result);
    }
}
