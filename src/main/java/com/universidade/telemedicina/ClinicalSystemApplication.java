package com.universidade.telemedicina;

import com.universidade.telemedicina.application.IPatientRecord;
import com.universidade.telemedicina.application.IRenderingEngine;
import com.universidade.telemedicina.application.PatientRecordProxy;
import com.universidade.telemedicina.domain.MRIExam;
import com.universidade.telemedicina.domain.MedicalExam;
import com.universidade.telemedicina.presentation.factories.ITelemedicineFactory;
import com.universidade.telemedicina.presentation.factories.WebTelemedicineFactory;
import com.universidade.telemedicina.presentation.ui.IExamViewerUI;

public class ClinicalSystemApplication {
    public static void main(String[] args) {
        ITelemedicineFactory factory = new WebTelemedicineFactory();

        IPatientRecord pacienteProxy = new PatientRecordProxy("P-123", "MEDICO");

        IExamViewerUI ui = factory.createViewerUI();
        ui.buildUI();

        IRenderingEngine engine = factory.createRenderingEngine();
        MedicalExam mriExam = new MRIExam(engine, pacienteProxy);

        mriExam.displayDiagnosis();
    }
}