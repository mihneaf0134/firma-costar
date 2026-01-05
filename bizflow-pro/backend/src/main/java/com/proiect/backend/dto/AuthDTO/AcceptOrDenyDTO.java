package com.proiect.backend.dto.AuthDTO;


import lombok.Data;

@Data
public class AcceptOrDenyDTO {

    private String email;

    private boolean ok;

}
