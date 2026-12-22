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
public final class DialogDragonflyMultipleConnectionsSessionFinishedBinding implements ViewBinding {
    public final TextView modalDialogHeaterErrorName;
    public final Button modalDialogMultipleSessionFinishedBtn;
    private final LinearLayout rootView;

    private DialogDragonflyMultipleConnectionsSessionFinishedBinding(LinearLayout linearLayout, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.modalDialogHeaterErrorName = textView;
        this.modalDialogMultipleSessionFinishedBtn = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDragonflyMultipleConnectionsSessionFinishedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDragonflyMultipleConnectionsSessionFinishedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_multiple_connections_session_finished, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogDragonflyMultipleConnectionsSessionFinishedBinding bind(View view) {
        int i = R.id.modal_dialog_heater_error_name;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.modal_dialog_multiple_session_finished_btn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                return new DialogDragonflyMultipleConnectionsSessionFinishedBinding((LinearLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
