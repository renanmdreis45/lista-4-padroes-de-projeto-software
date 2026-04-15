package com.universidade.telemedicina.domain;

import com.universidade.telemedicina.application.IPatientRecord;
import com.universidade.telemedicina.application.IRenderingEngine;

public abstract class MedicalExam {
    protected IRenderingEngine engine;
    protected IPatientRecord patientRecord;

    public MedicalExam(IRenderingEngine engine, IPatientRecord patientRecord) {
        this.engine = engine;
        this.patientRecord = patientRecord;
    }

    public abstract void displayDiagnosis();
}