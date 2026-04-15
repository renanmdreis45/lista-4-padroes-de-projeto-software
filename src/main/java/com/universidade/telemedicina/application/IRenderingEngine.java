package com.universidade.telemedicina.application;

public interface IRenderingEngine {
    void drawVoxelMatrix(byte[] data);
    void applyContrastFilter(float intensity);
}