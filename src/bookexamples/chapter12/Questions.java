package bookexamples.chapter9.mypack;

import bookexamples.chapter12.Answers;
import java.util.Random;

public class Questions {
    private final Random rand = new Random();

    public Answers ask() {
        int prob = (int) (100 * rand.nextDouble());
        if (prob < 15) return Answers.MAYBE;
        else if (prob < 40) return Answers.NO;
        else if (prob < 65) return Answers.YES;
        else if (prob < 80) return Answers.LATER;
        else if (prob < 95) return Answers.SOON;
        else return Answers.NEVER;
    }
}