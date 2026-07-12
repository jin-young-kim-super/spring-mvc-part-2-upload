package hello.file;

import hello.domain.UploadFile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class FileStore {

    @Value("${file.dir}")
    private String fileDir;

    public String getFullPath(String filename) {
        return fileDir + filename;
    }
    // 하나의 파일을 등록
    public UploadFile storeFile(MultipartFile multipartFile) throws IOException {
        if(multipartFile.isEmpty()) {
            return null;
        }

        // 서버 관리 파일명을 생성
        // 주의점 1. 파일명의 확장자 추출 : 서버에서 uuid만 있으면 이게 텍스트 파일인지 이미지 파일인지 구분이 안 되기 떄문!
        String originalFilename = multipartFile.getOriginalFilename();
        String storeFileName = createStoreFileName(originalFilename);
        multipartFile.transferTo(new File(getFullPath(storeFileName)));
        return new UploadFile(originalFilename,storeFileName);
    }

    // 여러 개의 파일 등록
    public List<UploadFile> storeFiles(List<MultipartFile> multipartFiles) throws IOException {
        List<UploadFile> storeFileResulst = new ArrayList<>();
        for (MultipartFile multipartFile : multipartFiles) {
            if(!multipartFile.isEmpty()) {
                UploadFile uploadFile = storeFile(multipartFile);
                storeFileResulst.add(uploadFile);
            }
        }
        return storeFileResulst;
    }



    private String createStoreFileName(String originalFilename) {
        String ext = extracExt(originalFilename); // ext : txt, png.,,
        String uuid = UUID.randomUUID().toString();
        return uuid + "." + ext;
    }

    private String  extracExt(String originalFilename) {
        int index = originalFilename.lastIndexOf(".");
        String ext = originalFilename.substring(index + 1); // ext : txt, png.,,
        return ext;
    }
}
