package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.TecnicoEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TecnicoDTO extends PessoaDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<ChamadoDTO> chamados = new ArrayList<>();

    public TecnicoDTO() {
        super();
    }

    public TecnicoDTO(TecnicoEntity tecnico) {
        super(tecnico);
        this.chamados = tecnico.getChamados().stream()
                .map(ChamadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<ChamadoDTO> getChamados() {
        return chamados;
    }

    public void setChamados(List<ChamadoDTO> chamados) {
        this.chamados = chamados;
    }
}