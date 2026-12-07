package bookexamples.chapter14;

interface GenIFDemo_MinMax<T extends Comparable<T>> {
    T min();
    T max();
}

class GenIFDemo_MyClass<T extends Comparable<T>> implements GenIFDemo_MinMax<T> {
    T[] vals;

    GenIFDemo_MyClass(T[] o) {
        vals = o;
    }

    public T min() {
        T v = vals[0];
        for (int i = 1; i < vals.length; i++)
            if (vals[i].compareTo(v) < 0)
                v = vals[i];
        return v;
    }

    public T max() {
        T v = vals[0];
        for (int i = 1; i < vals.length; i++)
            if (vals[i].compareTo(v) > 0)
                v = vals[i];
        return v;
    }
}

class GenIFDemo {
    public static void main(String args[]) {
        Integer inums[] = {3, 6, 2, 8, 6};
        Character chs[] = {'b', 'r', 'p', 'w'};

        GenIFDemo_MyClass<Integer> iob = new GenIFDemo_MyClass<Integer>(inums);
        GenIFDemo_MyClass<Character> cob = new GenIFDemo_MyClass<Character>(chs);

        System.out.println("Max value in inums: " + iob.max());
        System.out.println("Min value in inums: " + iob.min());
        System.out.println("Max value in chs: " + cob.max());
        System.out.println("Min value in chs: " + cob.min());
    }
}
