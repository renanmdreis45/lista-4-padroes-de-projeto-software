package com.universidade.telemedicina.presentation.factories;

import com.universidade.telemedicina.application.IRenderingEngine;
import com.universidade.telemedicina.infrastructure.renderers.WebGLRenderer;
import com.universidade.telemedicina.presentation.ui.IExamViewerUI;
import com.universidade.telemedicina.presentation.ui.WebViewerUI;

public class WebTelemedicineFactory implements ITelemedicineFactory {
    @Override
    public IRenderingEngine createRenderingEngine() {
        return new WebGLRenderer();
    }

    @Override
    public IExamViewerUI createViewerUI() {
        return new WebViewerUI();
    }
}