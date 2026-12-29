package com.company.property_management.Exception;


import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
public class ErrorModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1905122041950251207L;

    private String code;
    private String message;

}
