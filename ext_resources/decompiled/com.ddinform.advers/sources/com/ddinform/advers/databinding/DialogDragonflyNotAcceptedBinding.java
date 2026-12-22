package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class DialogDragonflyNotAcceptedBinding implements ViewBinding {
    public final Button modalDialogNotAcceptedBtn;
    private final LinearLayout rootView;

    private DialogDragonflyNotAcceptedBinding(LinearLayout linearLayout, Button button) {
        this.rootView = linearLayout;
        this.modalDialogNotAcceptedBtn = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogDragonflyNotAcceptedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogDragonflyNotAcceptedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_not_accepted, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogDragonflyNotAcceptedBinding bind(View view) {
        int i = R.id.modal_dialog_not_accepted_btn;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            return new DialogDragonflyNotAcceptedBinding((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
