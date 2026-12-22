package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class DialogAddManualDragonflySerialNumberBinding implements ViewBinding {
    public final TextView btnEnterDragonflySerialNumberCancel;
    public final Button btnEnterDragonflySerialNumberDone;
    public final ImageView dialogChevronBack;
    public final EditText editDragonflySerialNumber;
    public final LinearLayout enterDragonflySerialNumberCard;
    public final LinearLayout linearEnterDragonflySerialNumber;
    private final RelativeLayout rootView;

    private DialogAddManualDragonflySerialNumberBinding(RelativeLayout relativeLayout, TextView textView, Button button, ImageView imageView, EditText editText, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = relativeLayout;
        this.btnEnterDragonflySerialNumberCancel = textView;
        this.btnEnterDragonflySerialNumberDone = button;
        this.dialogChevronBack = imageView;
        this.editDragonflySerialNumber = editText;
        this.enterDragonflySerialNumberCard = linearLayout;
        this.linearEnterDragonflySerialNumber = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DialogAddManualDragonflySerialNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogAddManualDragonflySerialNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_add_manual_dragonfly_serial_number, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogAddManualDragonflySerialNumberBinding bind(View view) {
        int i = R.id.btn_enter_dragonfly_serial_number_cancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_enter_dragonfly_serial_number_done;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.dialog_chevron_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.edit_dragonfly_serial_number;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.enter_dragonfly_serial_number_card;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.linear_enter_dragonfly_serial_number;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                return new DialogAddManualDragonflySerialNumberBinding((RelativeLayout) view, textView, button, imageView, editText, linearLayout, linearLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
