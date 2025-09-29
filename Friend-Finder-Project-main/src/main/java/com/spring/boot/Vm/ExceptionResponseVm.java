package com.spring.boot.Vm;

import com.spring.boot.BundleMessage.BundleMessage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class ExceptionResponseVm {

    private List<BundleMessage> messages;
    private HttpStatus httpStatus;
    private LocalDate localDate;

    public ExceptionResponseVm(List<BundleMessage> messages, HttpStatus httpStatus) {
        this.messages = messages;
        this.httpStatus = httpStatus;
        this.localDate = LocalDate.now();

    }

}
