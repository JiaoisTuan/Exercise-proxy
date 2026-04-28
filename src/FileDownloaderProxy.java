public class FileDownloaderProxy implements Downloader{
    private FileDownloader realDownloader;
    @Override
    public void download(String url, String destination) {
        // Khởi tạo đối tượng thực (Lazy initialization - khi nào cần tải mới tạo)
        // và gán cứng User-Agent của Firefox
        if (realDownloader == null) {
            String firefoxUserAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/110.0";
            realDownloader = new FileDownloader(firefoxUserAgent);
        }

        System.out.println("[Proxy] Đã nhận yêu cầu tải file. Đang chuyển tiếp cho FileDownloader...");

        // Chuyển lời gọi hàm (delegate) cho đối tượng thực
        realDownloader.download(url, destination);
    }
}


