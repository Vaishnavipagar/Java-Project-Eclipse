package pratice2;

public class multitasking {
	public static void singing() {
        System.out.println("I love soft singing bollywood song");
    }

    public static void reading() {
        System.out.println("I love reading book");
    }

    public static void bgmi() {
        System.out.println("I love bgmi");
    }

    public static void main(String[] args) {
        Runnable r1 = new Runnable() {
            public void run() {
                singing();
            }
        };
        Thread t1 = new Thread(r1);

        Runnable r2 = new Runnable() {
            public void run() {
                reading();
            }
        };
        Thread t2 = new Thread(r2);

        Runnable r3 = new Runnable() {
            public void run() {
                bgmi();
            }
        };
        Thread t3 = new Thread(r3);

        // Start the threads
        t1.start();
        t2.start();
        t3.start();
    }
}
