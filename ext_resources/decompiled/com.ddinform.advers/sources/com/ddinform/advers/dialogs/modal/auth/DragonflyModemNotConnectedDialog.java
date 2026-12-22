package com.ddinform.advers.dialogs.modal.auth;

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
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyModemNotConnectedDialog extends BottomSheetDialogFragment {
    private BlurLayout blurLayout;
    BroadcastReceiver br;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_modem_connected, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.scan_bg_blur_view);
        ((Button) viewInflate.findViewById(R.id.modal_dialog_modem_not_connected_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.auth.DragonflyModemNotConnectedDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m686x4794c6ee(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-auth-DragonflyModemNotConnectedDialog, reason: not valid java name */
    /* synthetic */ void m686x4794c6ee(View view) {
        sendStartSuccessActivity();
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
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.auth.DragonflyModemNotConnectedDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.getBoolean(Intents.INTENT_MODEM_CLOSE_NOT_CONNECTED_MODEM_DIALOG, false) || DragonflyModemNotConnectedDialog.this.getActivity() == null || DragonflyModemNotConnectedDialog.this.getActivity().isFinishing() || DragonflyModemNotConnectedDialog.this.getActivity().isDestroyed()) {
                    return;
                }
                DragonflyModemNotConnectedDialog.this.dismissAllowingStateLoss();
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_MODEM_NOT_CONNECTED_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    private void sendStartSuccessActivity() {
        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        intent.putExtra(Intents.INTENT_BACK_TO_SELECTION, true);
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
