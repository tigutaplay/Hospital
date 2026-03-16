package com.hospital.Hospital.hospital.controller;

import com.hospital.Hospital.hospital.dto.HospitalDto;
import com.hospital.Hospital.hospital.model.Hospital;
import com.hospital.Hospital.hospital.service.HospitalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/hospital")
@RestController
public class HospitalController {

    HospitalService hospitalService;

    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @PostMapping("/criar")
    public Hospital criar(@RequestBody Hospital hospital) {
        return hospitalService.criar(hospital);
    }

    @PutMapping("/atualizar/{hospitalId}")
    public Hospital atualizar(@RequestBody HospitalDto hospitalDto, @PathVariable Long hospitalId) {
        return hospitalService.atualizar(hospitalDto, hospitalId);
    }

    @GetMapping("/todos")
    public List<Hospital> listarTodos() {
        return hospitalService.listarTodos();
    }

    @GetMapping("/pegar/{hospitalId}")
    public Hospital pegar(@PathVariable Long hospitalId) {
        return hospitalService.pegarId(hospitalId);
    }

    @GetMapping("/ativos")
    public List<Hospital> listarAtivos() {
        return hospitalService.listarAtivos();
    }

    @DeleteMapping("/deletar")
    public void deletar(@RequestParam Long hospitalId) {
        hospitalService.deletar(hospitalId);
    }
}
