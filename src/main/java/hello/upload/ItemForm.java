package hello.upload;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 상품 저장용 DTO
 */
@Data
public class ItemForm {

    private Long id;
    private String itemName;
    private List<MultipartFile> imageFiles;
    private MultipartFile attachFile;

}
