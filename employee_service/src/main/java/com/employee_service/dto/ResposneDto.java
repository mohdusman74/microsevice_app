package com.employee_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResposneDto {
    private Object data;
    private String status;

   public static ResposneDto getResponse(Object data, String status) {
        ResposneDto resposneDto = new ResposneDto(data, status);
        return resposneDto;
    }
}
