package com.ddinform.advers.dialogs.modal.bluetooth.service;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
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
public class NoActualBleVersionDialog extends BottomSheetDialogFragment {
    private BlurLayout blurLayout;
    TextView noActualBleText;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_no_actual_ble_version, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        TextView textView = (TextView) viewInflate.findViewById(R.id.modal_dialog_no_actual_ble_version);
        this.noActualBleText = textView;
        textView.setText(requireActivity().getResources().getString(R.string.no_actual_ble_version_short) + " " + Control.globalVersionPanel);
        ((Button) viewInflate.findViewById(R.id.modal_dialog_no_actual_ble_version_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.bluetooth.service.NoActualBleVersionDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m689x8706e1ca(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-bluetooth-service-NoActualBleVersionDialog, reason: not valid java name */
    /* synthetic */ void m689x8706e1ca(View view) {
        new HelperHttp(requireActivity(), Intents.MAIN_BROADCAST_ACTION, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, null).headTokenWithVersionOnlyRequest(URL.HEAD_TOKEN);
        closeDialog();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.DefaultBackgroundDialogTheme;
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

    public void closeDialog() {
        Control.isUserApprovedNoActualBleVersion = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra("USER_APPROVED_NO_ACTUAL_BLE_VERSION", true);
        intent.putExtra(Intents.INTENT_SERVICE_HEATER_FORM, true);
        SharedPreferences sharedPreferences = requireActivity().getSharedPreferences("user", 0);
        SharedPreferences.Editor editorEdit = requireActivity().getSharedPreferences(requireActivity().getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
        editorEdit.putBoolean(Preferences.KEY_TOKEN_IS_SERVICE, true);
        editorEdit.putBoolean("USER_APPROVED_NO_ACTUAL_BLE_VERSION", true);
        editorEdit.apply();
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
        editorEdit2.apply();
        if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            requireActivity().sendBroadcast(intent);
        }
        if (getActivity() == null || getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
