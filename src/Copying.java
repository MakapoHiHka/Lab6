import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Copying {
     public static void parallelCopy(Path source1, Path target1 ,Path source2, Path target2){
        long start = System.nanoTime();
        Copy(source1, target1);
        Copy(source2, target2);
        long end = System.nanoTime();
        System.out.println("Время паралельного копирования " +(end - start));
    }
    public static void syncCopy(Path source1, Path target1 ,Path source2, Path target2){
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                Copy(source1, target1);
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                Copy(source2, target2);
            }
        });
        long start = System.nanoTime();
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Ошибка ожидания завершения " + e.getMessage());
        }

        long end = System.nanoTime();
        System.out.println("Время синхронного копирования " + (end - start));
    }
    private static void Copy(Path source, Path target){
        try {
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Ошибка ввода/вывода " + e.getMessage());
        }
    }
}
