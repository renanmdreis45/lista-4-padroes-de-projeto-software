package com.universidade.telemedicina.presentation.factories;

import com.universidade.telemedicina.application.IRenderingEngine;
import com.universidade.telemedicina.presentation.ui.IExamViewerUI;

public interface ITelemedicineFactory {
    IRenderingEngine createRenderingEngine();
    IExamViewerUI createViewerUI();
}