package hello.upload;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * 이전 시간에 서블릿이 제공했던 part 관련 기능을 스프링은 MultiPart라는 인터페이스로
 * 훨씬 쉽게 사용할 수가 있다.
 */

@Slf4j
@Controller
public class SpringUploadController {

    @Value("${file.dir}") // Lombok이 제공하는 것이 아닌 스프링이 제공하는 애노테이션을 임포트해야 함
    private String fileDir;

    @GetMapping("/upload")
    public String newFile() {
        return "/upload-form";
    }

    @PostMapping("/upload")
    public String saveFile(@RequestParam String itemName,
                           @RequestParam MultipartFile file) throws ServletException, IOException {

        log.info("itemName={}",itemName);
        log.info("multipartFile={}",file);

        // 파일 저장
        if(!file.isEmpty()) {
            String fullPath = fileDir + file.getOriginalFilename();
            log.info("fullPath={}",fullPath);
            file.transferTo(new File(fullPath));
        }
        return "/upload-form";
    }
}
