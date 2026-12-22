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
public final class DialogDragonflySingleSessionFinishedBinding implements ViewBinding {
    public final TextView modalDialogHeaterErrorName;
    public final Button modalDialogSessionFinishedBtn;
    private final LinearLayout rootView;

    private DialogDragonflySingleSessionFinishedBinding(LinearLayout linearLayout, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.modalDialogHeaterErrorName = textView;
        this.modalDialogSessionFinishedBtn = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDragonflySingleSessionFinishedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDragonflySingleSessionFinishedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_single_session_finished, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogDragonflySingleSessionFinishedBinding bind(View view) {
        int i = R.id.modal_dialog_heater_error_name;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.modal_dialog_session_finished_btn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                return new DialogDragonflySingleSessionFinishedBinding((LinearLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
