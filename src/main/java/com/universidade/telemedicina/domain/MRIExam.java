package com.universidade.telemedicina.domain;

import com.universidade.telemedicina.application.IPatientRecord;
import com.universidade.telemedicina.application.IRenderingEngine;

public class MRIExam extends MedicalExam {
    public MRIExam(IRenderingEngine engine, IPatientRecord patientRecord) {
        super(engine, patientRecord);
    }

    @Override
    public void displayDiagnosis() {
        System.out.println("\n--- Iniciando RM ---");
        byte[] image = patientRecord.loadExamImage();
        engine.applyContrastFilter(0.85f);
        engine.drawVoxelMatrix(image);
    }
}