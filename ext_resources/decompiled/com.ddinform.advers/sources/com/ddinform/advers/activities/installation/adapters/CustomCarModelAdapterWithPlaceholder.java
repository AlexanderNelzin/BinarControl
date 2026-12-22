package com.ddinform.advers.activities.installation.adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public class CustomCarModelAdapterWithPlaceholder extends Spinner {
    private String placeholder;
    private TextView placeholderView;
    private boolean showPlaceholder;

    public CustomCarModelAdapterWithPlaceholder(Context context) {
        super(context);
        this.showPlaceholder = true;
        init();
    }

    public CustomCarModelAdapterWithPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.showPlaceholder = true;
        init();
    }

    public CustomCarModelAdapterWithPlaceholder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.showPlaceholder = true;
        init();
    }

    private void init() {
        setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.ddinform.advers.activities.installation.adapters.CustomCarModelAdapterWithPlaceholder.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                if (i > 0) {
                    Log.i("TAG", "CHECK CAR MODEL INIT: " + i);
                }
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
                Log.i("TAG", "CHECK CAR MODEL onNothingSelected");
            }
        });
    }

    public void setPlaceholder(String str) {
        this.placeholder = str;
        updatePlaceholder();
    }

    public void setShowPlaceholder(boolean z) {
        this.showPlaceholder = z;
        updatePlaceholder();
    }

    private void updatePlaceholder() {
        String str;
        TextView textView = this.placeholderView;
        if (textView != null) {
            if (this.showPlaceholder && (str = this.placeholder) != null) {
                textView.setHint(str);
                this.placeholderView.setText("");
                this.placeholderView.setHintTextColor(ColorStateList.valueOf(ContextCompat.getColor(MyApplication.getAppContext(), R.color.hint_color)));
                return;
            }
            textView.setHint("");
        }
    }

    @Override // android.widget.AbsSpinner, android.widget.AdapterView
    public void setSelection(int i) {
        super.setSelection(i);
    }

    @Override // android.widget.AbsSpinner
    public void setSelection(int i, boolean z) {
        super.setSelection(i, z);
    }

    public void setupPlaceholderView() {
        View selectedView = getSelectedView();
        if (selectedView instanceof TextView) {
            this.placeholderView = (TextView) selectedView;
            updatePlaceholder();
        }
    }
}
