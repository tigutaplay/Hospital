package com.hospital.Hospital.hospital.model;

import com.hospital.Hospital.hospital.dto.HospitalDto;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_hospital")
    private String nomeHospital;

    @Column(name = "capacidade_pacientes")
    private int capacidadePacientes;

    @Column(name = "ativo")
    private boolean ativo;

    public void atualizarHospital(HospitalDto hospitalDto) {
        this.nomeHospital = hospitalDto.getNomeHospital();
        this.capacidadePacientes = hospitalDto.getCapacidadePacientes();
        this.ativo = hospitalDto.isAtivo();
    }

    public boolean getAtivo() {
        return ativo;
    }

    public String getNomeHospital() {
        return nomeHospital;
    }

    public Long getId() {
        return id;
    }

    public int getCapacidadePacientes() {
        return capacidadePacientes;
    }
}
