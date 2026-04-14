package webthuedocuoi.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

import org.springframework.web.multipart.MultipartFile;

/**
 * Class tiện ích dùng để lưu trữ file (ví dụ: ảnh sản phẩm)
 * theo đúng phong cách code mẫu của bạn.
 */
public class Helper {
	
	/**
	 * Lưu file được upload vào thư mục chỉ định và trả về tên file mới ngẫu nhiên.
	 */
	public static String saveFile(String uploadDir, MultipartFile file, int len) throws 
	IOException { 
	    Path path = Paths.get(uploadDir); 
	    if(!Files.exists(path)) { 
	        Files.createDirectories(path); // Tạo thư mục nếu chưa tồn tại
	    } 
	    String name = file.getOriginalFilename(); 
	    String ext = name.substring(name.lastIndexOf('.')); // Lấy phần mở rộng (.jpg, .png)
	    String fileName = randomString(len - ext.length()) + ext; // Tạo tên ngẫu nhiên + extension
	    Path filePath = path.resolve(fileName); 
	    file.transferTo(filePath); // Lưu file
	    return fileName; 
	} 
	
	/**
	 * Tạo chuỗi ngẫu nhiên dùng làm tên file.
	 */
	public static String randomString(int len){ 
	    StringBuilder sb = new StringBuilder(len); 
	    String pattern = "1234567890qwertyuiopasdfghjklzxcvbnm"; 
	    Random random = new Random(); 
	    for(int i = 0; i < len; i++){ 
	        sb.append(pattern.charAt(random.nextInt(pattern.length()))); 
	    } 
	    return sb.toString(); 
	}
}