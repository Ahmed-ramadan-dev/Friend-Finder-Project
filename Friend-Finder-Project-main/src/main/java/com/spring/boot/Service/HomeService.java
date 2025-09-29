package com.spring.boot.Service;

import com.spring.boot.Dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface HomeService {
    public ResponseSearchDto searchUsers( String key);
    public List<ResponsePostDto>getAllPostCCureentUser();
    public ResponseEntity<List<ResponseAlbumDto>> getAllAlbum() ;
    public ResponseEntity<List<ResponseDetailsDto>> getUserDetails();
}
