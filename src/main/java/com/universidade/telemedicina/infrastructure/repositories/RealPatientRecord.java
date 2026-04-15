package com.universidade.telemedicina.infrastructure.repositories;

import com.universidade.telemedicina.application.IPatientRecord;

public class RealPatientRecord implements IPatientRecord {
    private String patientId;
    private byte[] massiveImageArray;

    public RealPatientRecord(String patientId) {
        this.patientId = patientId;
        System.out.println(">> Baixando 4.5 GB de dados reais do paciente " + patientId);
        this.massiveImageArray = new byte[1024];
    }

    @Override
    public byte[] loadExamImage() {
        return massiveImageArray;
    }
}