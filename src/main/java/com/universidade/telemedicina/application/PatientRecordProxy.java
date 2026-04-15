package com.universidade.telemedicina.application;

import com.universidade.telemedicina.infrastructure.repositories.RealPatientRecord;

public class PatientRecordProxy implements IPatientRecord {
    private RealPatientRecord realRecord;
    private String patientId;
    private String userRoleToken;

    public PatientRecordProxy(String id, String roleToken) {
        this.patientId = id;
        this.userRoleToken = roleToken;
    }

    @Override
    public byte[] loadExamImage() {
        if (!"MEDICO".equals(userRoleToken)) {
            throw new SecurityException("Acesso Negado: Credencial inválida.");
        }

        if (realRecord == null) {
            realRecord = new RealPatientRecord(patientId);
        }
        return realRecord.loadExamImage();
    }
}