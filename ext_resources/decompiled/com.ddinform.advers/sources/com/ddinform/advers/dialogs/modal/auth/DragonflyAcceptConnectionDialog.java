package com.ddinform.advers.dialogs.modal.auth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyAcceptConnectionDialog extends BottomSheetDialogFragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.dialogs.modal.auth.DragonflyAcceptConnectionDialog";
    private static final String TAG = "DragonflyAcceptConnectionDialog";
    public static boolean isAction;
    private BlurLayout blurLayout;
    BroadcastReceiver br;
    private CountDownTimer countDownTimer;
    private boolean isTimerRunning;
    TextView leftSecondsText;
    private long TIMER_START_ACCEPT_LEFT = 300000;
    boolean isStartDeniedOnce = true;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_accept_dragonfly_connection, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        Control.isGoingDragonFlyAuth = true;
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.scan_bg_blur_view);
        startCountDownTimer();
        return viewInflate;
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
        setBroadcast();
        isAction = true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BlurLayout blurLayout = this.blurLayout;
        if (blurLayout != null) {
            blurLayout.setVisibility(8);
        }
        if (this.br != null && getActivity() != null) {
            try {
                getActivity().unregisterReceiver(this.br);
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "Receiver already unregistered: " + e.getMessage());
            }
        }
        isAction = false;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.auth.DragonflyAcceptConnectionDialog.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !DragonflyAcceptConnectionDialog.this.isAdded() || DragonflyAcceptConnectionDialog.this.getActivity() == null) {
                    return;
                }
                boolean z = extras.getBoolean(Intents.INTENT_MODEM_CLOSE_ACCEPTED_DIALOG, false);
                boolean z2 = extras.getBoolean(Intents.INTENT_MODEM_CLOSE_DENIED_DIALOG, false);
                if (z && DragonflyAcceptConnectionDialog.this.getActivity() != null && !DragonflyAcceptConnectionDialog.this.getActivity().isFinishing() && !DragonflyAcceptConnectionDialog.this.getActivity().isDestroyed()) {
                    if (DragonflyAcceptConnectionDialog.this.getDialog() != null && DragonflyAcceptConnectionDialog.this.getDialog().isShowing()) {
                        DragonflyAcceptConnectionDialog.this.dismissAllowingStateLoss();
                    }
                    Control.isDeniedDragonflyConnection = false;
                    Control.globalHeadSessionDenied = false;
                    Control.isHideDragonFlyAcceptDialog = true;
                    Control.isModemSerialNumberChangedAndPaired = true;
                    if (Control.isStartSuccessOnce) {
                        Intent intent2 = new Intent(DragonflyAcceptConnectionDialog.this.requireActivity(), (Class<?>) MainActivity.class);
                        SharedPreferences.Editor editorEdit = DragonflyAcceptConnectionDialog.this.requireActivity().getSharedPreferences("user", 0).edit();
                        editorEdit.putBoolean(Preferences.KEY_ADDING_DRAGONFLY, true);
                        editorEdit.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
                        editorEdit.apply();
                        Control.isDismissedAcceptDragonfly = true;
                        intent2.putExtra(Intents.INTENT_DRAGONFLY_ID_SESSION_DEVICE, Control.globalSelectedIdDevice);
                        intent2.putExtra(Intents.INTENT_HIDE_DRAGONFLY_ACCEPT_DIALOG, Control.isHideDragonFlyAcceptDialog);
                        DragonflyAcceptConnectionDialog.this.startActivity(intent2);
                        Control.isStartSuccessOnce = false;
                    }
                }
                if (!z2 || DragonflyAcceptConnectionDialog.this.getActivity() == null || DragonflyAcceptConnectionDialog.this.getActivity().isFinishing() || DragonflyAcceptConnectionDialog.this.getActivity().isDestroyed()) {
                    return;
                }
                Control.isDeniedDragonflyConnection = true;
                Control.globalDragonflySerialNumber = "";
                SharedPreferences.Editor editorEdit2 = DragonflyAcceptConnectionDialog.this.requireActivity().getSharedPreferences("user", 0).edit();
                editorEdit2.putBoolean(Preferences.KEY_FIRST_LAUNCH, false);
                editorEdit2.apply();
                SharedPreferences.Editor editorEdit3 = context.getSharedPreferences(context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                editorEdit3.putLong(Preferences.KEY_FK_MODEM, 0L);
                editorEdit3.apply();
                DragonflyAcceptConnectionDialog.this.startActivity(new Intent(DragonflyAcceptConnectionDialog.this.getActivity(), (Class<?>) SelectionDeviceActivity.class));
                Control.isDismissedAcceptDragonfly = true;
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_WAIT_ACCEPT_OR_DENY_DIALOG);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ddinform.advers.dialogs.modal.auth.DragonflyAcceptConnectionDialog$2] */
    public void startCountDownTimer() {
        this.countDownTimer = new CountDownTimer(this.TIMER_START_ACCEPT_LEFT, 5000L) { // from class: com.ddinform.advers.dialogs.modal.auth.DragonflyAcceptConnectionDialog.2
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                DragonflyAcceptConnectionDialog.this.TIMER_START_ACCEPT_LEFT = j;
                if (Control.isDismissedAcceptDragonfly) {
                    return;
                }
                DragonflyAcceptConnectionDialog.this.repeatHeadRequest();
                Log.i(DragonflyAcceptConnectionDialog.TAG, "CHECK HEAD SESSION CODE: " + Control.serverAuthHeadSessionWithFKCode);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                DragonflyAcceptConnectionDialog.this.isTimerRunning = false;
                if (DragonflyAcceptConnectionDialog.this.isAdded() && DragonflyAcceptConnectionDialog.this.getDialog() != null && DragonflyAcceptConnectionDialog.this.getDialog().isShowing()) {
                    DragonflyAcceptConnectionDialog.this.dismiss();
                    if (Control.serverAuthHeadSessionWithFKCode == 409) {
                        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_ENTER_CODE);
                        intent.putExtra(Intents.INTENT_DRAGONFLY_MODEM_WAIT_CONNECTION_OVER, true);
                        if (DragonflyAcceptConnectionDialog.this.getActivity() != null && !DragonflyAcceptConnectionDialog.this.getActivity().isFinishing() && !DragonflyAcceptConnectionDialog.this.getActivity().isDestroyed()) {
                            DragonflyAcceptConnectionDialog.this.requireActivity().sendBroadcast(intent);
                        }
                    }
                    Control.isDismissedAcceptDragonfly = true;
                }
            }
        }.start();
        this.isTimerRunning = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void repeatHeadRequest() {
        new HelperHttp(requireActivity(), BROADCAST_ACTION, Intents.INTENT_HEAD_SESSION_ENDPOINT, Intents.INTENT_HEAD_SESSION_ENDPOINT, null).headSessionWithFkRequest(URL.HEAD_SESSION);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        setBroadcast();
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
