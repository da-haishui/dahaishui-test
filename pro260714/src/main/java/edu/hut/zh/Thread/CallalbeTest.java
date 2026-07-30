package edu.hut.zh.Thread;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class CallalbeTest implements Callable<Integer> {
    public static void main(String[] args) throws Exception {

        CallalbeTest callalbeTest = new CallalbeTest();
        FutureTask ft = new FutureTask<>(callalbeTest);
        new Thread(ft).start();
        System.out.println(ft.get());
        System.out.println("exit");
    }

    @Override
    public Integer call() throws Exception {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += i;
        }
        return sum;
    }
}
