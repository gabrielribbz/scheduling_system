package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ChamadoEntity;
import com.example.projetoJAVA_BE.domain.ClienteEntity;
import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import com.example.projetoJAVA_BE.domain.enums.Prioridade;
import com.example.projetoJAVA_BE.domain.enums.Status;
import com.example.projetoJAVA_BE.dtos.ChamadoDTO;
import com.example.projetoJAVA_BE.repositories.ChamadoRepository;
import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository chamadoRepository;
    @Autowired
    private TecnicoService tecnicoService; // Precisa do TecnicoService
    @Autowired
    private ClienteService clienteService; // Precisa do ClienteService

    public ChamadoEntity findById(Integer id) {
        Optional<ChamadoEntity> obj = chamadoRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Chamado não encontrado! ID: " + id));
    }

    public List<ChamadoEntity> findAll() {
        return chamadoRepository.findAll();
    }

    public ChamadoEntity create(@Valid ChamadoDTO objDTO) {
        return chamadoRepository.save(newChamado(objDTO));
    }

    public ChamadoEntity update(Integer id, @Valid ChamadoDTO objDTO) {
        objDTO.setId(id);
        ChamadoEntity oldObj = findById(id);
        oldObj = newChamado(objDTO);
        return chamadoRepository.save(oldObj);
    }

    /**
     * MÉTODO DELETE ADAPTADO PARA CHAMADOS.
     *
     * A regra de negócio aqui é que não podemos deletar um chamado
     * que não esteja com o status "ENCERRADO".
     */
    public void delete(Integer id) {
        ChamadoEntity obj = findById(id);

        // Lógica adaptada:
        if(obj.getStatus() != Status.ENCERRADO) {
            throw new DataIntegrityViolationException("Não é possível deletar um chamado que não está encerrado!");
        }

        chamadoRepository.deleteById(id);
    }

    /**
     * Método utilitário para criar ou atualizar um chamado.
     */
    private ChamadoEntity newChamado(ChamadoDTO obj) {
        TecnicoEntity tec = tecnicoService.findById(obj.getTecnico());
        ClienteEntity cli = clienteService.findById(obj.getCliente());

        ChamadoEntity chamado = new ChamadoEntity();
        if (obj.getId() != null) {
            chamado.setId(obj.getId());
        }

        // Se for um update de um chamado fechado, não pode reabrir
        if(obj.getStatus().equals(2)) { // 2 = ENCERRADO
            chamado.setDataFechamento(LocalDate.now());
        }

        chamado.setTecnico(tec);
        chamado.setCliente(cli);
        chamado.setPrioridade(Prioridade.toEnum(obj.getPrioridade()));
        chamado.setStatus(Status.toEnum(obj.getStatus()));
        chamado.setTitulo(obj.getTitulo());
        chamado.setObservacoes(obj.getObservacoes());
        return chamado;
    }
}