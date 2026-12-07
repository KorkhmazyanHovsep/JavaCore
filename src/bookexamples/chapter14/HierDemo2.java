package bookexamples.chapter14;

class HierDemo2_NonGen {
    int num;

    HierDemo2_NonGen(int i) {
        num = i;
    }

    int getnum() {
        return num;
    }
}

class HierDemo2_Gen<T> extends HierDemo2_NonGen {
    T ob;

    HierDemo2_Gen(T o, int i) {
        super(i);
        ob = o;
    }

    T getob() {
        return ob;
    }
}

class HierDemo2 {
    public static void main(String args[]) {
        HierDemo2_Gen<String> w = new HierDemo2_Gen<String>("Hello", 47);
        System.out.print(w.getob() + " ");
        System.out.println(w.getnum());
    }
}
