package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.ClienteEntity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ClienteDTO extends PessoaDTO implements Serializable {
    private static final long serialVersionUID = 1L;

   private List<ChamadoDTO> chamados = new ArrayList<>();

   public ClienteDTO() {
        super();
    }

    public ClienteDTO(ClienteEntity cliente) {
        super(cliente);

        this.chamados = cliente.getChamados().stream()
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