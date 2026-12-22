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
public final class DialogNoDragonfyHeaterSerialNumberBinding implements ViewBinding {
    public final Button modalDialogDragonflyNoHeaterSerialNumberBtn;
    public final TextView modalDialogDragonflyNoSerialNumberText;
    private final LinearLayout rootView;

    private DialogNoDragonfyHeaterSerialNumberBinding(LinearLayout linearLayout, Button button, TextView textView) {
        this.rootView = linearLayout;
        this.modalDialogDragonflyNoHeaterSerialNumberBtn = button;
        this.modalDialogDragonflyNoSerialNumberText = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogNoDragonfyHeaterSerialNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogNoDragonfyHeaterSerialNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_dragonfy_heater_serial_number, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogNoDragonfyHeaterSerialNumberBinding bind(View view) {
        int i = R.id.modal_dialog_dragonfly_no_heater_serial_number_btn;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.modal_dialog_dragonfly_no_serial_number_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new DialogNoDragonfyHeaterSerialNumberBinding((LinearLayout) view, button, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
