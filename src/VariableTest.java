public class VariableTest {
    //主入口
    public static void main(String[] args) {
        //一开始没有乘客
        int count0 = 0;
        //第一站上去一位乘客
        int count1 = count0 + 1;
        //第二站:上去两位乘客，下来一位乘客
        int count2 = count1 + 2 - 1;
        //第三站:上去两位乘客
        int count3  = count2 + 2;
        //第四站:下来一位乘客
        int count4 = count3 - 1;
        //第五站:上去一位乘客
        int count5 = count4 + 1;
        //请问:到了终点站，车上一共有几位乘客？
        System.out.println((count5));
        //
    }
}
