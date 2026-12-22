
package com.alten.api.tienda.moviles.domain.model;

public class ProductSpecs {

    private final String screen;
    private final String resolution;
    private final String processor;
    private final String mainCamera;
    private final String selfieCamera;
    private final String battery;
    private final String os;
    private final String screenRefreshRate;

    public ProductSpecs(
            String screen,
            String resolution,
            String processor,
            String mainCamera,
            String selfieCamera,
            String battery,
            String os,
            String screenRefreshRate
    ) {
        this.screen = screen;
        this.resolution = resolution;
        this.processor = processor;
        this.mainCamera = mainCamera;
        this.selfieCamera = selfieCamera;
        this.battery = battery;
        this.os = os;
        this.screenRefreshRate = screenRefreshRate;
    }

    public String getScreen() { return screen; }
    public String getResolution() { return resolution; }
    public String getProcessor() { return processor; }
    public String getMainCamera() { return mainCamera; }
    public String getSelfieCamera() { return selfieCamera; }
    public String getBattery() { return battery; }
    public String getOs() { return os; }
    public String getScreenRefreshRate() { return screenRefreshRate; }
}
