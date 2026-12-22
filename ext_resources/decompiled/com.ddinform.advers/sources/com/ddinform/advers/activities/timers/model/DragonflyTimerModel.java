package com.ddinform.advers.activities.timers.model;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyTimerModel {
    private String[] days;
    private int id;
    private boolean is_active;
    private int time;
    private String type;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String[] getDays() {
        return this.days;
    }

    public void setDays(String[] strArr) {
        this.days = strArr;
    }

    public int getTime() {
        return this.time;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public boolean timerIsActive() {
        return this.is_active;
    }

    public void setIs_active(boolean z) {
        this.is_active = z;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
