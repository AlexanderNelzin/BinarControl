package com.ddinform.advers.activities.installation.model;

/* JADX INFO: loaded from: classes.dex */
public class CarModel {
    private String label;
    private int value;

    public CarModel(int i, String str) {
        this.value = i;
        this.label = str;
    }

    public int getValue() {
        return this.value;
    }

    public String getLabel() {
        return this.label;
    }

    public String toString() {
        return this.label;
    }
}
