package bookexamples.chapter14;

class GenArrays_Gen<T extends Number> {
    T ob;
    T vals[];

    GenArrays_Gen(T o, T[] nums) {
        ob = o;
        vals = nums;
    }
}

class GenArrays {
    public static void main(String args[]) {
        Integer n[] = {1, 2, 3, 4, 5};
        GenArrays_Gen<Integer> iOb = new GenArrays_Gen<Integer>(50, n);
        GenArrays_Gen<?> gens[] = new GenArrays_Gen<?>[10];
    }
}
