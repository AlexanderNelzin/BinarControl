package com.ddinform.advers.dialogs.modal.errors;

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
public class DragonflyHeaterErrorDialog extends BottomSheetDialogFragment {
    private BlurLayout blurLayout;
    BroadcastReceiver br;
    TextView errorNameRecommendation;
    TextView errorNameText;
    Button modalButton;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_heater_error, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        this.errorNameText = (TextView) viewInflate.findViewById(R.id.modal_dialog_heater_error_name);
        this.errorNameRecommendation = (TextView) viewInflate.findViewById(R.id.modal_dialog_heater_error_recommendation);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_heater_error_btn);
        this.modalButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.errors.DragonflyHeaterErrorDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m693x37d14ef6(view);
            }
        });
        int i = Control.faultCode;
        String str = Control.faultName;
        String str2 = Control.faultRecommendation;
        this.errorNameText.setText("Код " + i + ": " + str);
        this.errorNameRecommendation.setText(str2);
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-errors-DragonflyHeaterErrorDialog, reason: not valid java name */
    /* synthetic */ void m693x37d14ef6(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setBroadcast();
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

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.errors.DragonflyHeaterErrorDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i = extras.getInt(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                    String string = extras.getString(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                    String string2 = extras.getString(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
                    DragonflyHeaterErrorDialog.this.errorNameText.setText("Код " + i + ": " + string);
                    DragonflyHeaterErrorDialog.this.errorNameRecommendation.setText(string2);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_DRAGONFLY_HEATER_ERROR_DIALOG);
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
