import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random rand = new Random();
        int min = 0;
        int max = 16;
        int r = rand.nextInt(max - min) + min;
        System.out.println(r);
    }
}
