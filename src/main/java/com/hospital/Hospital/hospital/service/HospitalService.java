package com.hospital.Hospital.hospital.service;

import com.hospital.Hospital.hospital.dto.HospitalDto;
import com.hospital.Hospital.hospital.model.Hospital;
import com.hospital.Hospital.hospital.repository.HospitalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HospitalService {

    HospitalRepository hospitalRepository;

    public HospitalService(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    @Transactional
    public Hospital criar(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    @Transactional
    public Hospital atualizar(HospitalDto hospitalDto, Long hospitalId) {
        Hospital hospital = pegarId(hospitalId);
        hospital.atualizarHospital(hospitalDto);
        return hospitalRepository.save(hospital);
    }

    @Transactional(readOnly = true)
    public List<Hospital> listarTodos() {
        return hospitalRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Hospital pegarId(Long hospitalId) {
        return hospitalRepository.findById(hospitalId).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Hospital> listarAtivos() {
        return hospitalRepository.findAll().stream().filter(hospital -> hospital.getAtivo() == true).toList();
    }

    @Transactional
    public void deletar(Long hospitalId) {
        if (!hospitalExiste(hospitalId)) {
            throw new RuntimeException("Hospital não encontrado");
        }
        hospitalRepository.deleteById(hospitalId);
    }

    public boolean hospitalExiste(Long hospitalId) {
        return hospitalRepository.existsById(hospitalId);
    }
}
