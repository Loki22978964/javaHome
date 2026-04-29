public class Main {
    public static void main(String[] args) {
        System.out.println("=== Starting Multithreading Task ===");

        // Потік для цифри "1" (затримка 1 секунда)
        Thread thread1 = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000); // 1000 мілісекунд = 1 секунда
                    System.out.println("1");
                } catch (InterruptedException e) {
                    System.err.println("Thread 1 was interrupted");
                }
            }
        });

        // Потік для цифри "2" (затримка 2 секунди)
        Thread thread2 = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(2000); // 2000 мілісекунд = 2 секунди
                    System.out.println("2");
                } catch (InterruptedException e) {
                    System.err.println("Thread 2 was interrupted");
                }
            }
        });

        // Потік для цифри "3" (затримка 3 секунди)
        Thread thread3 = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(3000); // 3000 мілісекунд = 3 секунди
                    System.out.println("3");
                } catch (InterruptedException e) {
                    System.err.println("Thread 3 was interrupted");
                }
            }
        });

        // Запуск усіх потоків одночасно
        thread1.start();
        thread2.start();
        thread3.start();
    }
}