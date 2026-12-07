package bookexamples.chapter14;

class WildcardDemo_Stats<T extends Number> {
    T[] nums;

    WildcardDemo_Stats(T[] o) {
        nums = o;
    }

    double average() {
        double sum = 0.0;
        for (int i = 0; i < nums.length; i++)
            sum += nums[i].doubleValue();
        return sum / nums.length;
    }

    boolean sameAvg(WildcardDemo_Stats<?> ob) {
        return average() == ob.average();
    }
}

class WildcardDemo {
    public static void main(String args[]) {
        Integer inums[] = {1, 2, 3, 4, 5};
        WildcardDemo_Stats<Integer> iob = new WildcardDemo_Stats<Integer>(inums);
        double v = iob.average();
        System.out.println("iob average is " + v);

        Double dnums[] = {1.1, 2.2, 3.3, 4.4, 5.5};
        WildcardDemo_Stats<Double> dob = new WildcardDemo_Stats<Double>(dnums);
        double w = dob.average();
        System.out.println("dob average is " + w);

        if (iob.sameAvg(dob))
            System.out.println("Averages are the same.");
        else
            System.out.println("Averages differ.");
    }
}
