package com.spring.boot.config;


import com.spring.boot.BundleMessage.BundleMessage;
import com.spring.boot.BundleMessage.BundleTranslationService;
import com.spring.boot.Exception.SystemException;
import com.spring.boot.Vm.ExceptionResponseVm;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
public class ExceptionConfig {
    @ExceptionHandler(SystemException.class)
    public ResponseEntity<ExceptionResponseVm> handleSystemException(SystemException exception) {
        BundleMessage bundleMessage = BundleTranslationService.getBundleMessageInEnglishAndArabic(exception.getMessage());
        List<BundleMessage> bundleMessageList = List.of(bundleMessage);
        return ResponseEntity
                .status(exception.getStatus())
                .body(new ExceptionResponseVm(bundleMessageList,exception.getStatus()));
    }//دا بيستخدم مع @request Body
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponseVm> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();
        List<BundleMessage> errors = fieldErrors.stream().map(e->BundleTranslationService.getBundleMessageInEnglishAndArabic(e.getDefaultMessage()))
                .collect(Collectors.toList());
        ExceptionResponseVm responseVm = new ExceptionResponseVm(errors, HttpStatus.BAD_REQUEST);
        return ResponseEntity
                .badRequest()
                .body(responseVm);
    }//دا بيستخدم مع @request param
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponseVm> handleConstraintViolationException(ConstraintViolationException ex) {

        List<BundleMessage> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> {
                    String messageKey = violation.getMessage();  // رسالة المفتاح
                    // استدعاء خدمة الترجمة (مثال)
                    return BundleTranslationService.getBundleMessageInEnglishAndArabic(messageKey);
                })
                .collect(Collectors.toList());

        ExceptionResponseVm response = new ExceptionResponseVm(errors, HttpStatus.BAD_REQUEST);

        return ResponseEntity.badRequest().body(response);
    }

}
