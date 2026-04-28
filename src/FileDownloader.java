import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class FileDownloader implements Downloader {
    private String userAgent;

    // Constructor bắt buộc truyền vào User-Agent
    public FileDownloader(String userAgent) {
        this.userAgent = userAgent;
    }

    @Override
    public void download(String fileUrl, String destination) {
        try {
            URL url = new URL(fileUrl);
            URLConnection connection = url.openConnection();


            connection.setRequestProperty("User-Agent", this.userAgent);

            System.out.println("Đang kết nối tới server với User-Agent: " + this.userAgent);


            try (InputStream in = connection.getInputStream()) {
                Files.copy(in, Paths.get(destination), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Tải file thành công, lưu tại: " + destination);
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi tải file: " + e.getMessage());
        }
    }
}