package bookexamples.chapter14;

class BoundsDemo_Stats<T extends Number> {
    T[] nums;

    BoundsDemo_Stats(T[] o) {
        nums = o;
    }

    double average() {
        double sum = 0.0;
        for (int i = 0; i < nums.length; i++)
            sum += nums[i].doubleValue();
        return sum / nums.length;
    }
}

class BoundsDemo {
    public static void main(String args[]) {
        Integer inums[] = {1, 2, 3, 4, 5};
        BoundsDemo_Stats<Integer> iob = new BoundsDemo_Stats<Integer>(inums);
        double v = iob.average();
        System.out.println("iob average is " + v);

        Double dnums[] = {1.1, 2.2, 3.3, 4.4, 5.5};
        BoundsDemo_Stats<Double> dob = new BoundsDemo_Stats<Double>(dnums);
        double w = dob.average();
        System.out.println("dob average is " + w);
    }
}
