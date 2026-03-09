package javabeanwithoutserializable;

public class Beans {
    public Beans(){}
        private int a;
        private int b;

        public void setA(int a)
        {
            this.a=a;
        }
        public void setB(int b)
        {
            this.b=b;
        }

        public int getA()
        {
            return a;
        }
        public int getB()
        {
            return b;
        }
        public int add()
        {
            return a+b;
        }
        public int max()
        {
            return a>b?a:b;
        }

}
