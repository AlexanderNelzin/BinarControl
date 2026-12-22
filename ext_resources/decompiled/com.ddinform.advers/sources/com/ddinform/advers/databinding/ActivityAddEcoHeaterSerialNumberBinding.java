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
public final class ActivityAddEcoHeaterSerialNumberBinding implements ViewBinding {
    public final TextView btnEnterSerialNumberCancel;
    public final Button btnEnterSerialNumberDone;
    public final ImageView chevronBack;
    public final EditText editSerialNumber;
    public final LinearLayout enterSerialNumberCard;
    public final LinearLayout linearEnterSerialNumber;
    private final RelativeLayout rootView;

    private ActivityAddEcoHeaterSerialNumberBinding(RelativeLayout relativeLayout, TextView textView, Button button, ImageView imageView, EditText editText, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = relativeLayout;
        this.btnEnterSerialNumberCancel = textView;
        this.btnEnterSerialNumberDone = button;
        this.chevronBack = imageView;
        this.editSerialNumber = editText;
        this.enterSerialNumberCard = linearLayout;
        this.linearEnterSerialNumber = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAddEcoHeaterSerialNumberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityAddEcoHeaterSerialNumberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_add_eco_heater_serial_number, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityAddEcoHeaterSerialNumberBinding bind(View view) {
        int i = R.id.btn_enter_serial_number_cancel;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_enter_serial_number_done;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.chevron_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.edit_serial_number;
                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText != null) {
                        i = R.id.enter_serial_number_card;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.linear_enter_serial_number;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                return new ActivityAddEcoHeaterSerialNumberBinding((RelativeLayout) view, textView, button, imageView, editText, linearLayout, linearLayout2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
