package com.spring.boot.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.Model.Post;
import com.spring.boot.Model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseSearchDto {
    private  List<UserSearchDto> userSearchDtos;
    private List<PostSearchDto> postSearchDtos;
}
