package com.universidade.telemedicina.infrastructure.renderers;

import com.universidade.telemedicina.application.IRenderingEngine;

public class WebGLRenderer implements IRenderingEngine {
    @Override
    public void drawVoxelMatrix(byte[] data) {
        System.out.println("Renderizando Voxel via WebGL...");
    }

    @Override
    public void applyContrastFilter(float intensity) {
        System.out.println("Aplicando contraste no shader WebGL.");
    }
}