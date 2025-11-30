package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.ProviderEntity;
import java.io.Serializable;

public class ProviderDTO extends UserDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    public ProviderDTO() {
        super();
    }

    public ProviderDTO(ProviderEntity obj) {
        super(obj);
    }
}