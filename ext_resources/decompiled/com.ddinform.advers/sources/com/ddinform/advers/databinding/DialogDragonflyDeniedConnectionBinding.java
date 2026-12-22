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
public final class DialogDragonflyDeniedConnectionBinding implements ViewBinding {
    public final TextView modalDialogModemDeniedConnection;
    public final Button modalDialogModemDeniedConnectionBtn;
    private final LinearLayout rootView;

    private DialogDragonflyDeniedConnectionBinding(LinearLayout linearLayout, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.modalDialogModemDeniedConnection = textView;
        this.modalDialogModemDeniedConnectionBtn = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDragonflyDeniedConnectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDragonflyDeniedConnectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_denied_connection, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogDragonflyDeniedConnectionBinding bind(View view) {
        int i = R.id.modal_dialog_modem_denied_connection;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.modal_dialog_modem_denied_connection_btn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                return new DialogDragonflyDeniedConnectionBinding((LinearLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
