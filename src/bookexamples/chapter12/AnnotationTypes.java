package bookexamples.chapter12;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

public class AnnotationTypes {
    @Target(ElementType.TYPE_USE)
    @interface TypeAnno {
    }

    @Target(ElementType.TYPE_USE)
    @interface NotZeroLen {
    }

    @Target(ElementType.TYPE_USE)
    @interface Unique {
    }

    @Target(ElementType.TYPE_USE)
    @interface MaxLen {
        int value();
    }

    @Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
    @interface What {
        String description();
    }

    @Target(ElementType.TYPE_USE)
    @interface EmptyOk {
    }

    @Target(ElementType.TYPE_USE)
    @interface Recommended {
    }

    class TypeAnnoDemo<@What(description = "Generic data type") T> {
        public @Unique TypeAnnoDemo() {
        }

        @TypeAnno
        String str;

        @EmptyOk
        String test;

        public int f(@TypeAnno TypeAnnoDemo<T> this, int x) {
            return 10;
        }

        public @TypeAnno Integer f2(int j, int k) {
            return j + k;
        }

        public @Recommended Integer f3(String str) {
            return str.length() / 2;
        }

        public void f4() throws @TypeAnno NullPointerException {
        }

        String @MaxLen(10) [] @NotZeroLen [] w;

        @TypeAnno
        Integer[] vec;
    }

    @Unique TypeAnnoDemo<Integer> ob2 = new @Unique TypeAnnoDemo<Integer>();

    Object x = Integer.valueOf(10);
    Integer y;

    public static void myMeth(int i) {
        AnnotationTypes outer = new AnnotationTypes();
        TypeAnnoDemo<@TypeAnno Integer> ob = outer.new TypeAnnoDemo<@TypeAnno Integer>();
        outer.y = (@TypeAnno Integer) outer.x;
        System.out.println("myMeth called with: " + i + ", y = " + outer.y);
    }

    public static void main(String[] args) {
        myMeth(10);
    }
}