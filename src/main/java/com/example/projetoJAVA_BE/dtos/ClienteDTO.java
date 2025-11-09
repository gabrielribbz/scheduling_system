package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.ClienteEntity;
import java.io.Serializable;

public class ClienteDTO extends PessoaDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    public ClienteDTO() {
        super();
    }

    public ClienteDTO(ClienteEntity obj) {
        // Passa a entidade e seus perfis específicos para o construtor pai
        super(obj, obj.getPerfis());
    }
}