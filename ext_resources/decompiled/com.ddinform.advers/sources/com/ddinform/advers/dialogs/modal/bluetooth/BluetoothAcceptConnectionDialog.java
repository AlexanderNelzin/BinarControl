package com.ddinform.advers.dialogs.modal.bluetooth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothAcceptConnectionDialog extends BottomSheetDialogFragment {
    private long TIMER_START_ACCEPT_LEFT = 6000000;
    private BlurLayout blurLayout;
    BroadcastReceiver br;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning;
    TextView leftSecondsText;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_accept_ble_connection, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        startCountDownTimer();
        return viewInflate;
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
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.DefaultBackgroundDialogTheme;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.bluetooth.BluetoothAcceptConnectionDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !extras.getBoolean(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, false) || BluetoothAcceptConnectionDialog.this.getActivity() == null || BluetoothAcceptConnectionDialog.this.getActivity().isFinishing() || BluetoothAcceptConnectionDialog.this.getActivity().isDestroyed()) {
                    return;
                }
                BluetoothAcceptConnectionDialog.this.dismissAllowingStateLoss();
                Control.isPairingBle = true;
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ddinform.advers.dialogs.modal.bluetooth.BluetoothAcceptConnectionDialog$2] */
    public void startCountDownTimer() {
        this.countDownTimer = new CountDownTimer(this.TIMER_START_ACCEPT_LEFT, 1000L) { // from class: com.ddinform.advers.dialogs.modal.bluetooth.BluetoothAcceptConnectionDialog.2
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                BluetoothAcceptConnectionDialog.this.TIMER_START_ACCEPT_LEFT = j;
                BluetoothAcceptConnectionDialog.this.updatePinTimer();
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                BluetoothAcceptConnectionDialog.this.isTimerRunning = false;
                if (BluetoothAcceptConnectionDialog.this.isAdded() && BluetoothAcceptConnectionDialog.this.getDialog() != null && BluetoothAcceptConnectionDialog.this.getDialog().isShowing()) {
                    BluetoothAcceptConnectionDialog.this.dismiss();
                    SharedPreferences.Editor editorEdit = BluetoothAcceptConnectionDialog.this.requireActivity().getSharedPreferences("user", 0).edit();
                    editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = BluetoothAcceptConnectionDialog.this.requireActivity().getSharedPreferences(BluetoothAcceptConnectionDialog.this.requireActivity().getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                    editorEdit2.putLong(Preferences.KEY_FK_HEATER, 0L);
                    editorEdit2.apply();
                    Control.isSearchingBleDevices = true;
                    BluetoothAcceptConnectionDialog.this.startActivity(new Intent(BluetoothAcceptConnectionDialog.this.getActivity(), (Class<?>) SelectionDeviceActivity.class));
                }
            }
        }.start();
        this.isTimerRunning = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePinTimer() {
        long j = this.TIMER_START_ACCEPT_LEFT;
        int i = ((int) (j / 1000)) / 3600;
        int i2 = ((int) ((j / 1000) % 3600)) / 60;
        int i3 = ((int) (j / 1000)) % 60;
        if (i > 0) {
            String.format(Locale.getDefault(), "%d:%02d:%02d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        } else {
            String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.countDownTimer = null;
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        cancelTimer();
    }

    private void cancelTimer() {
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.countDownTimer = null;
        }
    }
}
