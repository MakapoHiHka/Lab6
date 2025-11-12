import java.io.IOException;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) {
        Path source = Paths.get("C:\\CopyThere\\From.txt");
        Path source2 = Paths.get("C:\\CopyThere\\From2.txt");
        Path target = Paths.get("C:\\CopyThere\\To.txt");
        Path target2 = Paths.get("C:\\CopyThere\\To2.txt");
        Path target3 = Paths.get("C:\\CopyThere\\To3.txt");
        Path target4 = Paths.get("C:\\CopyThere\\To4.txt");
        Copying.parallelCopy(source, target, source2, target2);
        Copying.syncCopy(source, target3, source2, target4);
    }
}