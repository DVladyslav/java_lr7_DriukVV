package ht_lr7.lambdaworkshop_master.src.workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {
    public static long factorial(long i) {
        // implement function body in order all test to complete successfully
        return LongStream.iterate(1, n -> n + 1)
                .limit(i)
                .reduce(1, (a, b) -> a * b);
    }
//    public static long factorial(long i) {
//        return LongStream.rangeClosed(1, i)
//                .reduce(1, (a, b) -> a * b);
//    }

}
