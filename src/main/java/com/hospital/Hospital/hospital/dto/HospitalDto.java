package com.hospital.Hospital.hospital.dto;

import lombok.Getter;


public class HospitalDto {
    private String nomeHospital;
    private int capacidadePacientes;
    private boolean ativo;

    public String getNomeHospital() {
        return nomeHospital;
    }

    public int getCapacidadePacientes() {
        return capacidadePacientes;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
