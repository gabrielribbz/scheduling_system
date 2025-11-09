package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import java.io.Serializable;

public class TecnicoDTO extends PessoaDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    public TecnicoDTO() {
        super();
    }

    public TecnicoDTO(TecnicoEntity obj) {
        // Passa a entidade e seus perfis específicos para o construtor pai
        super(obj, obj.getPerfis());
    }
}