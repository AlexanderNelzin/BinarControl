package com.ddinform.advers.dialogs.modal.bluetooth.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class NoBleHeaterSerialNumberDialog extends BottomSheetDialogFragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.dialogs.modal.bluetooth.service.NoBleHeaterSerialNumberDialog";
    private static final String TAG = "NoBleHeaterSerialNumberDialog";
    private BlurLayout blurLayout;
    BroadcastReceiver br;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_ble_heater_serial_number, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        ((Button) viewInflate.findViewById(R.id.modal_dialog_ble_no_heater_serial_number_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.bluetooth.service.NoBleHeaterSerialNumberDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m690x3fcf40e6(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-bluetooth-service-NoBleHeaterSerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m690x3fcf40e6(View view) {
        SharedPreferences.Editor editorEdit = requireActivity().getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
        editorEdit.apply();
        SharedPreferences.Editor editorEdit2 = requireActivity().getSharedPreferences(requireActivity().getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
        editorEdit2.putBoolean(Preferences.KEY_TOKEN_IS_SERVICE, true);
        editorEdit2.apply();
        new HelperHttp(requireActivity(), Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_SERVICE_HEATER_FORM, true);
        if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            requireActivity().sendBroadcast(intent);
        }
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
        return R.style.DefaultBackgroundDialogTheme;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.bluetooth.service.NoBleHeaterSerialNumberDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.getBoolean(Intents.INTENT_USER_SERVICE_BLE_ACCEPT, false) || NoBleHeaterSerialNumberDialog.this.getActivity() == null || NoBleHeaterSerialNumberDialog.this.getActivity().isFinishing() || NoBleHeaterSerialNumberDialog.this.getActivity().isDestroyed()) {
                    return;
                }
                NoBleHeaterSerialNumberDialog.this.dismissAllowingStateLoss();
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_USER_SERVICE_BLE_ACCEPT_DIALOG);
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
