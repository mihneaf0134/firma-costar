package com.proiect.backend.services.AuthService;

import com.proiect.backend.dto.AuthDTO.*;

import java.util.List;

public interface AuthService {

    String register(UserRegistrationDTO userRegistrationDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    List<PendingRequestUserDTO> pendingRequestsFetch();
    void AcceptDeny(AcceptOrDenyDTO acceptOrDenyDTO);

}
