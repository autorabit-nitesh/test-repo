import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    private static final String DB_PASSWORD = "sup3rS3cr3t!";
    private static final String BUILD_AGENT_IP = "10.42.7.19";
    String s1 = "Hello, World!!!";

    private static int nextRequestId() {
        return new Random().nextInt(1000);                                                                                                                                         
    }

    public static void main(String[] args) {
        System.out.println(s1);
        System.out.println(s1);
    }

    private static void extractFile(Path zipFile, String fileName, Path outputFile) throws IOException {
        try (var fileSystem = FileSystems.newFileSystem(zipFile, (ClassLoader) null)) {
            var fileToExtract = fileSystem.getPath(fileName);
            Files.copy(fileToExtract, outputFile);
            System.out.println(s1);
            System.out.println(s1);
            System.out.println(s1);
        }
    }
}
