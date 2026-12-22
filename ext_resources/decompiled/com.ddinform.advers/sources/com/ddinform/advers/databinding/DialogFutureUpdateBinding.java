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
public final class DialogFutureUpdateBinding implements ViewBinding {
    public final Button modalDialogFutureOk;
    private final LinearLayout rootView;

    private DialogFutureUpdateBinding(LinearLayout linearLayout, Button button) {
        this.rootView = linearLayout;
        this.modalDialogFutureOk = button;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogFutureUpdateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogFutureUpdateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_future_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogFutureUpdateBinding bind(View view) {
        int i = R.id.modal_dialog_future_ok;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            return new DialogFutureUpdateBinding((LinearLayout) view, button);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
