package javabeanwithoutserializable;

public class Test {
    public static void main(String[] args)
    {
        Beans obj=new Beans();
        obj.setA(10);
        obj.setB(20);
        System.out.println("First value is:"+obj.getA());
        System.out.println("Second value is:"+obj.getB());
        int add=obj.add();
        System.out.println(add);
        int max=obj.max();
        System.out.println(max);
    }
}
