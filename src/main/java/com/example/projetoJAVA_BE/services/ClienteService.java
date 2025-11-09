package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ClienteEntity;
import com.example.projetoJAVA_BE.domain.TecnicoEntity; // Importado
import com.example.projetoJAVA_BE.dtos.ClienteDTO;
import com.example.projetoJAVA_BE.repositories.ClienteRepository;
import com.example.projetoJAVA_BE.repositories.TecnicoRepository; // Importado
import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // REMOVIDO o PessoaRepository

    @Autowired
    private TecnicoRepository tecnicoRepository; // ADICIONADO

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public ClienteEntity findById(Integer id) {
        Optional<ClienteEntity> obj = clienteRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado! ID: " + id));
    }

    public List<ClienteEntity> findAll() {
        return clienteRepository.findAll();
    }

    public ClienteEntity create(ClienteDTO objDTO) {
        objDTO.setId(null); // Garante que é um objeto novo
        validaPorCpfEEmail(objDTO);
        ClienteEntity newObj = new ClienteEntity();
        newObj.setId(null);
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));
        return clienteRepository.save(newObj);
    }

    public ClienteEntity update(Integer id, ClienteDTO objDTO) {
        objDTO.setId(id);
        ClienteEntity oldObj = findById(id);
        validaPorCpfEEmail(objDTO);
        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));
        return clienteRepository.save(oldObj);
    }
    @Transactional
    public void delete(Integer id) {
        ClienteEntity obj = findById(id);
        if (obj.getChamados().size() > 0) {
            throw new DataIntegrityViolationException("Não é possível deletar um cliente que possui chamados!");
        }
        clienteRepository.deleteById(id);
    }

    /**
     * MÉTODO DE VALIDAÇÃO ATUALIZADO
     */
    private void validaPorCpfEEmail(ClienteDTO objDTO) {
        // 1. Verifica se o CPF já existe em OUTRO cliente
        Optional<ClienteEntity> cli = clienteRepository.findByCpf(objDTO.getCpf());
        if (cli.isPresent() && !cli.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("CPF já cadastrado para um Cliente!");
        }

        // 2. Verifica se o CPF já existe em QUALQUER técnico
        Optional<TecnicoEntity> tec = tecnicoRepository.findByCpf(objDTO.getCpf());
        if (tec.isPresent()) {
            // Se tec.isPresent(), significa que um técnico já tem esse CPF.
            // Não precisamos checar o ID, pois um Cliente NUNCA terá o mesmo ID de um Técnico.
            throw new DataIntegrityViolationException("CPF já cadastrado para um Técnico!");
        }

        // 3. Verifica se o Email já existe em OUTRO cliente
        cli = clienteRepository.findByEmail(objDTO.getEmail());
        if (cli.isPresent() && !cli.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Cliente!");
        }

        // 4. Verifica se o Email já existe em QUALQUER técnico
        tec = tecnicoRepository.findByEmail(objDTO.getEmail());
        if (tec.isPresent()) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Técnico!");
        }
    }
}