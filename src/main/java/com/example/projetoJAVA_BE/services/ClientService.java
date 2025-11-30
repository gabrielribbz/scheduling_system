package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ClientEntity;
import com.example.projetoJAVA_BE.dtos.ClientDTO;
import com.example.projetoJAVA_BE.repositories.ClientRepository;
import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public ClientEntity findById(Integer id) {
        Optional<ClientEntity> obj = clientRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Cliente não encontrado! ID: " + id));
    }

    public List<ClientEntity> findAll() {
        return clientRepository.findAll();
    }

    public ClientEntity create(ClientDTO objDTO) {
        objDTO.setId(null); 
        validaPorCpfEEmail(objDTO);
        ClientEntity newObj = new ClientEntity();
        newObj.setId(null);
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));
        return clientRepository.save(newObj);
    }

    public ClientEntity update(Integer id, ClientDTO objDTO) {
        objDTO.setId(id);
        ClientEntity oldObj = findById(id);
        validaPorCpfEEmail(objDTO);
        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));
        return clientRepository.save(oldObj);
    }

    @Transactional
    public void delete(Integer id) {
        ClientEntity obj = findById(id);
        if (obj.getAppointments().size() > 0) {
            throw new DataIntegrityViolationException("Não é possível deletar um cliente que possui agendamentos!");
        }
        clientRepository.deleteById(id);
    }

    private void validaPorCpfEEmail(ClientDTO objDTO) {
        Optional<ClientEntity> cli = clientRepository.findByCpf(objDTO.getCpf());
        if (cli.isPresent() && !cli.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("CPF já cadastrado para um Cliente!");
        }

        cli = clientRepository.findByEmail(objDTO.getEmail());
        if (cli.isPresent() && !cli.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Cliente!");
        }
    }
}