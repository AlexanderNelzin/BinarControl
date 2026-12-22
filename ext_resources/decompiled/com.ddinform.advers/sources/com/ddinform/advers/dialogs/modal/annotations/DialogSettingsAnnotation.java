package com.ddinform.advers.dialogs.modal.annotations;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DialogSettingsAnnotation extends BottomSheetDialogFragment {
    TextView annotationDescription;
    TextView annotationText;
    private BlurLayout blurLayout;
    BroadcastReceiver br;
    Button modalButton;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_settings_annotation, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(true);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.settings_bg_blur_view);
        this.annotationText = (TextView) viewInflate.findViewById(R.id.modal_dialog_annotation_text);
        this.annotationDescription = (TextView) viewInflate.findViewById(R.id.modal_dialog_annotation_description);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_annotation_btn);
        this.modalButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.annotations.DialogSettingsAnnotation$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m680x9b507e2(view);
            }
        });
        this.annotationText.setText(Control.annotationText);
        this.annotationDescription.setText(Control.annotationDescription);
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-annotations-DialogSettingsAnnotation, reason: not valid java name */
    /* synthetic */ void m680x9b507e2(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setBroadcast();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BlurLayout blurLayout = this.blurLayout;
        if (blurLayout != null) {
            blurLayout.setVisibility(8);
        }
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.annotations.DialogSettingsAnnotation.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString(Intents.INTENT_SETTINGS_ANNOTATION_TEXT, Control.annotationText);
                    String string2 = extras.getString(Intents.INTENT_SETTINGS_ANNOTATION_DESCRIPTION, Control.annotationDescription);
                    if (string != null) {
                        DialogSettingsAnnotation.this.annotationText.setText(string);
                    }
                    if (string2 != null) {
                        DialogSettingsAnnotation.this.annotationDescription.setText(string2);
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_SETTINGS_ANNOTATION_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
