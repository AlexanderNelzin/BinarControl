package com.ddinform.advers.activities.installation.model;

/* JADX INFO: loaded from: classes.dex */
public class HeaterInfo {
    public String heaterType;
    public InstallationType installation;
    public String product;
    public String productType;
    public String serialNumber;
    public String vehicleMark;
    public String vehicleModel;

    public enum InstallationType {
        CAR,
        SPACE,
        BOAT,
        NULL
    }

    public String getVehicleMark() {
        return this.vehicleMark;
    }

    public String getVehicleModel() {
        return this.vehicleModel;
    }
}
