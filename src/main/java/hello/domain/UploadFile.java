package hello.domain;


import lombok.Data;

@Data
public class UploadFile {

    // 사용자가 업로드한 진짜 파일명
    // -> 사용자가 지정한 파일명
    private String uploadFileName;

    // 파일명이 겹치는 것을 방지하기 위해서 파일값을 UUID등을 통해서 안 겹치게 만든 것!
    // => 서버 내부에서 관리하는 파일명
    private String storeFileName;

    public UploadFile(String uploadFileName, String storeFileName) {
        this.uploadFileName = uploadFileName;
        this.storeFileName = storeFileName;
    }
}
