package com.Human_cat_Ai.YoloV8.Dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Alert {

    private String label;
    private String message;
    private String imageBase64;

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getImageBase64() { return imageBase64; }
    public void setImageBase64(String imageBase64) {
        this.imageBase64 = imageBase64;
    }
}