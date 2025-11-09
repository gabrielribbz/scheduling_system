package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ClienteEntity;
import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import com.example.projetoJAVA_BE.dtos.TecnicoDTO;
import com.example.projetoJAVA_BE.repositories.ClienteRepository;
import com.example.projetoJAVA_BE.repositories.TecnicoRepository;
import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // IMPORTADO
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class TecnicoService {

    @Autowired
    private TecnicoRepository tecnicoRepository;

    // REMOVIDO o PessoaRepository

    @Autowired
    private ClienteRepository clienteRepository; // ADICIONADO

    @Autowired
    private BCryptPasswordEncoder passwordEncoder; // ADICIONADO (CORREÇÃO DE BUG)

    public TecnicoEntity findById(Integer id) {
        Optional<TecnicoEntity> obj = tecnicoRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Técnico não encontrado! ID: " + id));
    }

    public List<TecnicoEntity> findAll() {
        return tecnicoRepository.findAll();
    }

    public TecnicoEntity create(TecnicoDTO objDTO) {
        objDTO.setId(null); // Garante que é um objeto novo
        validaPorCpfEEmail(objDTO);

        TecnicoEntity newObj = new TecnicoEntity();
        newObj.setId(null);
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(passwordEncoder.encode(objDTO.getSenha())); // CORRIGIDO

        // O construtor do TecnicoEntity já adiciona o perfil TECNICO
        return tecnicoRepository.save(newObj);
    }

    public TecnicoEntity update(Integer id, TecnicoDTO objDTO) {
        objDTO.setId(id);

        TecnicoEntity oldObj = findById(id);

        validaPorCpfEEmail(objDTO);

        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.setSenha(passwordEncoder.encode(objDTO.getSenha())); // CORRIGIDO

        return tecnicoRepository.save(oldObj);
    }
    @Transactional
    public void delete(Integer id) {
        TecnicoEntity obj = findById(id);

        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Não é possível deletar um técnico que possui chamados!");
        }

        tecnicoRepository.deleteById(id);
    }

    /**
     * MÉTODO DE VALIDAÇÃO ATUALIZADO
     */
    private void validaPorCpfEEmail(TecnicoDTO objDTO) {
        // 1. Verifica se o CPF já existe em OUTRO técnico
        Optional<TecnicoEntity> tec = tecnicoRepository.findByCpf(objDTO.getCpf());
        if (tec.isPresent() && !tec.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("CPF já cadastrado para um Técnico!");
        }

        // 2. Verifica se o CPF já existe em QUALQUER cliente
        Optional<ClienteEntity> cli = clienteRepository.findByCpf(objDTO.getCpf());
        if (cli.isPresent()) {
            throw new DataIntegrityViolationException("CPF já cadastrado para um Cliente!");
        }

        // 3. Verifica se o Email já existe em OUTRO técnico
        tec = tecnicoRepository.findByEmail(objDTO.getEmail());
        if (tec.isPresent() && !tec.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Técnico!");
        }

        // 4. Verifica se o Email já existe em QUALQUER cliente
        cli = clienteRepository.findByEmail(objDTO.getEmail());
        if (cli.isPresent()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Cliente!");
        }
    }
}