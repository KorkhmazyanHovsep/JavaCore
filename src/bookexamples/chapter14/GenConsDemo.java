package bookexamples.chapter14;

class GenConsDemo_GenCons {
    private double val;

    <T extends Number> GenConsDemo_GenCons(T arg) {
        val = arg.doubleValue();
    }

    void showval() {
        System.out.println("val: " + val);
    }
}

class GenConsDemo {
    public static void main(String args[]) {
        GenConsDemo_GenCons test = new GenConsDemo_GenCons(100);
        GenConsDemo_GenCons test2 = new GenConsDemo_GenCons(123.5F);
        test.showval();
        test2.showval();
    }
}
