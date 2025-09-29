package com.spring.boot.Mapper;

import com.spring.boot.Dto.ResponseCommentsDto;
import com.spring.boot.Model.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CommentMapper {

    CommentMapper COMMENT_MAPPER = Mappers.getMapper(CommentMapper.class);
    @Mapping(target = "photo", expression = "java(comment.getUser().getPhotoProfile())")
    @Mapping(target = "userName", expression = "java(comment.getUser().getName())")
    ResponseCommentsDto toResponseCommentsDto(Comment comment);
    List<ResponseCommentsDto> toResponseCommentsDtoList(List<Comment> comments);
    }
