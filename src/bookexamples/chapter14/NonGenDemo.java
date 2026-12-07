package bookexamples.chapter14;

class NonGenDemo_NonGen {
    Object ob;

    NonGenDemo_NonGen(Object o) {
        ob = o;
    }

    Object getob() {
        return ob;
    }

    void showType() {
        System.out.println("Type of ob is " + ob.getClass().getName());
    }
}

class NonGenDemo {
    public static void main(String args[]) {
        NonGenDemo_NonGen iOb = new NonGenDemo_NonGen(88);
        iOb.showType();
        int v = (Integer) iOb.getob();
        System.out.println("value: " + v);

        System.out.println();

        NonGenDemo_NonGen strOb = new NonGenDemo_NonGen("Non-Generics Test");
        strOb.showType();
        String str = (String) strOb.getob();
        System.out.println("value: " + str);

        iOb = strOb;
        v = (Integer) iOb.getob();
    }
}
