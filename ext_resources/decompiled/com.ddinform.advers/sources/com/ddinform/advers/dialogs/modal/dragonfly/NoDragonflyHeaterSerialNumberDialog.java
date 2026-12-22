package com.ddinform.advers.dialogs.modal.dragonfly;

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
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class NoDragonflyHeaterSerialNumberDialog extends BottomSheetDialogFragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.dialogs.modal.service.NoDragonflyHeaterSerialNumberDialog";
    private BlurLayout blurLayout;
    BroadcastReceiver br;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_dragonfy_heater_serial_number, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.scan_bg_blur_view);
        ((Button) viewInflate.findViewById(R.id.modal_dialog_dragonfly_no_heater_serial_number_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.dragonfly.NoDragonflyHeaterSerialNumberDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m691x3bf8fa35(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-dragonfly-NoDragonflyHeaterSerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m691x3bf8fa35(View view) {
        Control.isGlobalHeadServiceApproved = true;
        new HelperHttp(requireActivity(), Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER, null).headSessionWithModemSerialNumberAndServiceRequest(URL.HEAD_SESSION);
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
        requireActivity().unregisterReceiver(this.br);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        setBroadcast();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.DefaultBackgroundDialogTheme;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.dragonfly.NoDragonflyHeaterSerialNumberDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.getBoolean(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT, false)) {
                    return;
                }
                NoDragonflyHeaterSerialNumberDialog.this.sendStartSuccessActivity();
                if (NoDragonflyHeaterSerialNumberDialog.this.getActivity() == null || NoDragonflyHeaterSerialNumberDialog.this.getActivity().isFinishing() || NoDragonflyHeaterSerialNumberDialog.this.getActivity().isDestroyed()) {
                    return;
                }
                NoDragonflyHeaterSerialNumberDialog.this.dismissAllowingStateLoss();
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendStartSuccessActivity() {
        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        intent.putExtra(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT_FROM_DIALOG, true);
        if (getActivity() == null || getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        requireActivity().sendBroadcast(intent);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
