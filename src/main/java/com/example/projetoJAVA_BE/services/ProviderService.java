package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ProviderEntity;
import com.example.projetoJAVA_BE.dtos.ProviderDTO;
import com.example.projetoJAVA_BE.repositories.ProviderRepository;
import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProviderService {

    @Autowired
    private ProviderRepository providerRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public ProviderEntity findById(Integer id) {
        Optional<ProviderEntity> obj = providerRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Provedor não encontrado! ID: " + id));
    }

    public List<ProviderEntity> findAll() {
        return providerRepository.findAll();
    }

    public ProviderEntity create(ProviderDTO objDTO) {
        objDTO.setId(null);
        validaPorCpfEEmail(objDTO);

        ProviderEntity newObj = new ProviderEntity();
        newObj.setId(null);
        newObj.setNome(objDTO.getNome());
        newObj.setCpf(objDTO.getCpf());
        newObj.setEmail(objDTO.getEmail());
        newObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));

        return providerRepository.save(newObj);
    }

    public ProviderEntity update(Integer id, ProviderDTO objDTO) {
        objDTO.setId(id);

        ProviderEntity oldObj = findById(id);

        validaPorCpfEEmail(objDTO);

        oldObj.setNome(objDTO.getNome());
        oldObj.setCpf(objDTO.getCpf());
        oldObj.setEmail(objDTO.getEmail());
        oldObj.setSenha(passwordEncoder.encode(objDTO.getSenha()));

        return providerRepository.save(oldObj);
    }

    @Transactional
    public void delete(Integer id) {
        ProviderEntity obj = findById(id);

        if (obj.getAppointments().size() > 0) {
            throw new DataIntegrityViolationException("Não é possível deletar um provedor que possui agendamentos!");
        }

        providerRepository.deleteById(id);
    }

    private void validaPorCpfEEmail(ProviderDTO objDTO) {
        Optional<ProviderEntity> tec = providerRepository.findByCpf(objDTO.getCpf());
        if (tec.isPresent() && !tec.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("CPF já cadastrado para um Provedor!");
        }

        tec = providerRepository.findByEmail(objDTO.getEmail());
        if (tec.isPresent() && !tec.get().getId().equals(objDTO.getId())) {
            throw new DataIntegrityViolationException("E-mail já cadastrado para um Provedor!");
        }
    }
}