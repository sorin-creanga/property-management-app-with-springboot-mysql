package com.company.property_management.Exception;

import lombok.*;

import java.util.List;


@Getter @Setter
@RequiredArgsConstructor
public class BusinessException extends RuntimeException{
    @NonNull
    private List<ErrorModel> errors;
}


