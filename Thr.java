
public class Thr {

    public static void main(String[] args) throws Exception {
        ThrDemo d = new ThrDemo();
        d.start();

        System.out.println("this is main method");

    }
}

class ThrDemo extends Thread {
    public ThrDemo() {

    }

    public void run() {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (int i = 0; i < 5; i++)
            System.out.println("run in ThrDemo");
    }
}
