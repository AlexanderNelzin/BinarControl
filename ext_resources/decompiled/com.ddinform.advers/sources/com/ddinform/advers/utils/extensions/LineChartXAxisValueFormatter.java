package com.ddinform.advers.utils.extensions;

import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

/* JADX INFO: loaded from: classes.dex */
public class LineChartXAxisValueFormatter extends IndexAxisValueFormatter {
    @Override // com.github.mikephil.charting.formatter.IndexAxisValueFormatter, com.github.mikephil.charting.formatter.ValueFormatter
    public String getFormattedValue(float f) {
        return timeToString((int) f, (int) ((f % 1.0f) * 60.0f));
    }

    private String timeToString(int i, int i2) {
        return "";
    }
}
