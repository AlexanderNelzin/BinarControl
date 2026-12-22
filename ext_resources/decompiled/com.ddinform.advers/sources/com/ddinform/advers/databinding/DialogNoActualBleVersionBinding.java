package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class DialogNoActualBleVersionBinding implements ViewBinding {
    public final TextView modalDialogNoActualBleVersion;
    public final Button modalDialogNoActualBleVersionBtn;
    private final LinearLayout rootView;

    private DialogNoActualBleVersionBinding(LinearLayout linearLayout, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.modalDialogNoActualBleVersion = textView;
        this.modalDialogNoActualBleVersionBtn = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogNoActualBleVersionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogNoActualBleVersionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_actual_ble_version, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogNoActualBleVersionBinding bind(View view) {
        int i = R.id.modal_dialog_no_actual_ble_version;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.modal_dialog_no_actual_ble_version_btn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                return new DialogNoActualBleVersionBinding((LinearLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
