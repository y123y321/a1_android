package com.bilibili.boxing;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {

    private static int add = 3;

    private static int bg[] = {111,222};
    private static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("---" + bg[random.nextInt(bg.length)]);
    }



    private void testAd(){
        List<Integer> mList = new ArrayList<>();
        mList.add(2);
        mList.add(4);
        mList.add(6);
        mList.add(7);

        int latest = -1;//上次循环的position
        for (int i = 0;i < mList.size();i++){
            int pos = mList.get(i);
            if (add > pos){
                latest = i;
            }else if (add < pos){
                mList.add(add,i);
            }
        }
        System.out.println(mList.toString()+"");
    }
}