package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.ClientEntity;
import java.io.Serializable;

public class ClientDTO extends UserDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    public ClientDTO() {
        super();
    }

    public ClientDTO(ClientEntity obj) {
        super(obj);
    }
}