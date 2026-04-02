
/*
 * this code will demonstrate the deadlock situation in threading
 * thread 1 will reserve the one instant of Resource class and
 * thread 2 will reserve the second instant of Resouce class
 * after completing the reservation of each resoruce they will wait for
 * each others resources - hence lead to deadlock situation
 */

class Resource {
}

class Thread1 extends Thread {
    Resource r1, r2;

    public Thread1(Resource r1, Resource r2) {
        this.r1 = r1;
        this.r2 = r2;
    }

    public void run() {
        try {
            System.out.println("I am thread 1 my id=" + this.getId());
            synchronized (r1) {
                System.out.println(
                        "I am thread 1 and I got the lock on one resource, I will try to get the lock on both the resources");
                Thread.sleep(1000);
                System.out.println();
                synchronized (r2) {
                    System.out.println("I am thread 1 and I got the lock on both thre resources");
                }
            }
        } catch (Exception e) {

        }
    }
}

class Thread2 extends Thread {
    Resource r1, r2;

    public Thread2(Resource r1, Resource r2) {
        this.r1 = r1;
        this.r2 = r2;
    }

    public void run() {
        try {
            System.out.println("I am thread 2 my id=" + this.getId());
            synchronized (r1) {
                System.out.println(
                        "I am thread 2 and I got the lock on one resource, I will try to get the lock on second resource");
                Thread.sleep(1000);
                System.out.println();
                synchronized (r2) {
                    System.out.println("I am thread 2 and I got the lock on both thre resources");
                }
            }
        } catch (Exception e) {

        }
    }
}

public class Thr3 {
    public static void main(String[] args) {
        Resource r1 = new Resource();
        Resource r2 = new Resource();
        Thread1 t1 = new Thread1(r1, r2);
        Thread2 t2 = new Thread2(r2, r1);// passing r2 first and r1 second

        t1.start();
        t2.start();
    }
}
