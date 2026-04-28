public class Main {
    public static void main(String[] args) {
        Downloader downloaderProxy = new FileDownloaderProxy();

        // Đổi sang một đường link thân thiện hơn (Ví dụ: ảnh bé Pokemon từ Github)
        String targetUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png";

        // Đổi tên file lưu lại thành .png cho đúng định dạng ảnh
        String saveLocation = "pokemon_tai_ve.png";

        downloaderProxy.download(targetUrl, saveLocation);
    }
}