public class Variable_Demo2 {
    public static void main(String[] args) {
        //1. 变量的基本用法
        //定义变量，在进行输出
        int a = 10;
        System.out.println(a);
        System.out.println(a);
        System.out.println(a);

        //2. 变量参与计算
        int c = 30;
        int b = 20;
        System.out.println(b+c);

        //3. 修改变量记录的值
        a = 50;
        System.out.println(a);

        //4. 在一条语句中，可以定义多个变量
        int g = 100, e =200, f = 300;
        System.out.println(g+e);

        //变量使用之前，必须要赋值
        System.out.println("变量使用之前，必须要赋值");
    }
}