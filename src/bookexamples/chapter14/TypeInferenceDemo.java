package bookexamples.chapter14;

class TypeInferenceDemo_MyClass<T, V> {
    T ob1;
    V ob2;

    TypeInferenceDemo_MyClass(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }

    boolean isSame(TypeInferenceDemo_MyClass<T, V> o) {
        if (ob1 == o.ob1 && ob2 == o.ob2)
            return true;
        else
            return false;
    }
}

class TypeInferenceDemo {
    public static void main(String args[]) {
        TypeInferenceDemo_MyClass<Integer, String> mcOb =
            new TypeInferenceDemo_MyClass<>(98, "A String");

        if (mcOb.isSame(new TypeInferenceDemo_MyClass<>(1, "test")))
            System.out.println("Same");
    }
}
