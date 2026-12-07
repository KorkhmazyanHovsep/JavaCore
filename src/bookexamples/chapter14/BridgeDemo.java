package bookexamples.chapter14;

class BridgeDemo_Gen<T> {
    T ob;

    BridgeDemo_Gen(T o) {
        ob = o;
    }

    T getob() {
        return ob;
    }
}

class BridgeDemo_Gen2 extends BridgeDemo_Gen<String> {
    BridgeDemo_Gen2(String o) {
        super(o);
    }

    String getob() {
        System.out.print("You called String getob(): ");
        return ob;
    }
}

class BridgeDemo {
    public static void main(String args[]) {
        BridgeDemo_Gen2 strOb2 = new BridgeDemo_Gen2("Generics Test");
        System.out.println(strOb2.getob());
    }
}
