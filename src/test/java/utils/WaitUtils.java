package utils;

public class WaitUtils {

    public static void pause(int seconds) {
        try {
            Thread.sleep(seconds * 50);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}