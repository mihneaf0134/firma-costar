package com.proiect.backend.services;

import com.proiect.backend.dto.*;

import java.util.List;

public interface AuthService {



    String register(UserRegistrationDTO userRegistrationDTO);
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    List<PendingRequestUserDTO> pendingRequestsFetch();
    void AcceptDeny(AcceptOrDenyDTO acceptOrDenyDTO);

}
