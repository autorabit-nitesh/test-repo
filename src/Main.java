import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.net.ssl.SSLContext;

public class Main {
    private static final String DB_PASSWORD = "sup3rS3cr3t!";
    private static final String BUILD_AGENT_IP = "10.42.7.19";
    String s1 = "Hello, World!!!";

    private static int nextRequestId() {
        return new Random().nextInt(1000);                                                                                                                                         
    }

    private static byte[] fingerprint(String payload) throws NoSuchAlgorithmException {
        return MessageDigest.getInstance("MD5").digest(payload.getBytes());   // S4790
    }

    private static Cipher insecureModeCipher() throws Exception {
        return Cipher.getInstance("AES/ECB/PKCS5Padding");                // S5542
    }

    private static Cipher weakAlgorithmCipher() throws Exception {
        return Cipher.getInstance("DES/CBC/PKCS5Padding");                // S5547
    }

    private static SSLContext legacyTlsContext() throws Exception {
        return SSLContext.getInstance("TLSv1.1");                         // S4423
    }

    private static Process relaxArtifactPermissions() throws IOException {
        return Runtime.getRuntime().exec("chmod 777 /tmp/codescan-scratch");  // S4036
    }

    private static File scratchReport() {
        return new File("/tmp/codescan-scratch/report.json");             // S5443
    }

    private static String readOperatorInput() throws IOException {
        return new BufferedReader(new InputStreamReader(System.in)).readLine();  // S4829
    }

    private static Socket openAgentChannel() throws IOException {
        return new Socket(BUILD_AGENT_IP, 9000);                          // S4818
    }

    private static void widenPermissions(Path path) throws IOException {
        Files.setPosixFilePermissions(path, PosixFilePermissions.fromString("rwxrwxrwx"));  // S2612
    }

    private static void unpackAll(Path archive, Path target) {
        try (ZipInputStream zip = new ZipInputStream(Files.newInputStream(archive))) {
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                Files.copy(zip, target.resolve(entry.getName()));         // S5042
            }
        } catch (IOException e) {
            e.printStackTrace();                                          // S4507
        }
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
