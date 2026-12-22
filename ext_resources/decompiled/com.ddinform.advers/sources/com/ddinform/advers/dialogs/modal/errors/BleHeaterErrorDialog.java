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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class BleHeaterErrorDialog extends BottomSheetDialogFragment {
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
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.errors.BleHeaterErrorDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m692x575dd2bb(view);
            }
        });
        viewRecommendation();
        int i = Control.faultCode;
        String str = Control.faultName;
        String str2 = Control.faultRecommendation;
        this.errorNameText.setText("Код " + i + ": " + str);
        this.errorNameRecommendation.setText(str2);
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-errors-BleHeaterErrorDialog, reason: not valid java name */
    /* synthetic */ void m692x575dd2bb(View view) {
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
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
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.errors.BleHeaterErrorDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int i = extras.getInt(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                    String string = extras.getString(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                    BleHeaterErrorDialog.this.errorNameText.setText("Код " + i + ": " + string);
                    BleHeaterErrorDialog.this.errorNameRecommendation.setText(Control.faultRecommendation);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_BLE_HEATER_ERROR_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    private void viewRecommendation() {
        int i = Control.faultCode;
        if (i == 9) {
            Control.faultRecommendation = getResources().getString(R.string.faultText_9);
            return;
        }
        if (i == 10) {
            Control.faultRecommendation = getResources().getString(R.string.faultText_10);
            return;
        }
        if (i == 37) {
            Control.faultRecommendation = getResources().getString(R.string.faultText_37);
            return;
        }
        if (i == 50) {
            Control.faultRecommendation = getResources().getString(R.string.faultText_50);
            return;
        }
        if (i != 78) {
            switch (i) {
                case 1:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_1);
                    break;
                case 2:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_2);
                    break;
                case 3:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_3);
                    break;
                case 4:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_4);
                    break;
                case 5:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_5);
                    break;
                case 6:
                    Control.faultRecommendation = getResources().getString(R.string.faultText_6);
                    break;
                default:
                    switch (i) {
                        case 12:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_12);
                            break;
                        case 13:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_13);
                            break;
                        case 14:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_14);
                            break;
                        case 15:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_15);
                            break;
                        case 16:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_16);
                            break;
                        case 17:
                            Control.faultRecommendation = getResources().getString(R.string.faultText_17);
                            break;
                        default:
                            switch (i) {
                                case 20:
                                    Control.faultRecommendation = getResources().getString(R.string.faultText_20);
                                    break;
                                case 21:
                                    Control.faultRecommendation = getResources().getString(R.string.faultText_21);
                                    break;
                                case 22:
                                    Control.faultRecommendation = getResources().getString(R.string.faultText_22);
                                    break;
                                default:
                                    switch (i) {
                                        case 24:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_24);
                                            break;
                                        case 25:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_25);
                                            break;
                                        case 26:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_26);
                                            break;
                                        case 27:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_27);
                                            break;
                                        case 28:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_28);
                                            break;
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_29);
                                            break;
                                        case 30:
                                            Control.faultRecommendation = getResources().getString(R.string.faultText_30);
                                            break;
                                        default:
                                            Control.faultRecommendation = "";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        Control.faultRecommendation = getResources().getString(R.string.faultText_78);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
