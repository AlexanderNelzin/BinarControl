package com.ddinform.advers.activities.auth.dragonfly;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog;
import com.ddinform.advers.dialogs.modal.auth.DragonflyAcceptConnectionDialog;
import com.ddinform.advers.dialogs.modal.auth.DragonflyModemNotConnectedDialog;
import com.ddinform.advers.dialogs.modal.dragonfly.NoDragonflyHeaterSerialNumberDialog;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.ddinform.advers.utils.scan.QuickResponseCodeValidation;
import com.ddinform.advers.utils.snackbar.SnackBarMaker;

/* JADX INFO: loaded from: classes.dex */
public class ScanDragonflyActivity extends AppCompatActivity implements CustomScannerView.ScannerListener {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity";
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 1001;
    private static final int CAMERA_REQUEST_CODE = 101;
    private static final String SCAN_RESULT_INVALID = "SCAN_RESULT_INVALID";
    private static final String TAG = "ScanDragonflyActivity";
    BroadcastReceiver br;
    ImageView chevronBack;
    private CustomScannerView customScannerView;
    private ImageButton flashButton;
    private ImageButton focusButton;
    private final QuickResponseCodeValidation quickResponseCodeValidation = new QuickResponseCodeValidation();
    TextView textBack;
    private Vibrator vibrator;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setContentView(R.layout.activity_scan_dragonfly);
        this.textBack = (TextView) findViewById(R.id.text_back);
        this.chevronBack = (ImageView) findViewById(R.id.chevron_back);
        this.textBack.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m316xf8026ebe(view);
            }
        });
        this.chevronBack.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m317xe953fe3f(view);
            }
        });
        ((Button) findViewById(R.id.btn_enter_dragonfly_serial_number_manually)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m318xdaa58dc0(view);
            }
        });
        this.customScannerView = (CustomScannerView) findViewById(R.id.scannerView);
        this.flashButton = (ImageButton) findViewById(R.id.flashButton);
        this.focusButton = (ImageButton) findViewById(R.id.focusButton);
        setupScannerButtonListeners();
        this.customScannerView.setScannerListener(this);
        if (!this.customScannerView.hasFlash()) {
            this.flashButton.setVisibility(8);
        }
        if (!this.customScannerView.isAutoFocusAvailable()) {
            this.focusButton.setVisibility(8);
        }
        setupVibrator();
        checkCameraPermission();
        setBroadcast();
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m316xf8026ebe(View view) {
        comeBackToSelection();
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m317xe953fe3f(View view) {
        comeBackToSelection();
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m318xdaa58dc0(View view) {
        viewAuthBottomSheetDialog(getSupportFragmentManager(), new AddManualDragonflySerialNumberDialog(), "AddManualDragonflySerialNumberDialog");
    }

    private void setupScannerButtonListeners() {
        this.flashButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m319x718258d8(view);
            }
        });
        this.focusButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m320x62d3e859(view);
            }
        });
        this.customScannerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m321x542577da(view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupScannerButtonListeners$3$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m319x718258d8(View view) {
        toggleFlash();
    }

    /* JADX INFO: renamed from: lambda$setupScannerButtonListeners$4$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m320x62d3e859(View view) {
        triggerFocus();
    }

    /* JADX INFO: renamed from: lambda$setupScannerButtonListeners$5$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ boolean m321x542577da(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        this.customScannerView.triggerTouchFocus(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString(Intents.INTENT_HEAD_SESSION, null);
                    if (string != null) {
                        ScanDragonflyActivity.this.parsingDragonFlyConnectAnswer(string);
                    }
                    if (extras.getString(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER, null) != null) {
                        NoDragonflyHeaterSerialNumberDialog noDragonflyHeaterSerialNumberDialog = new NoDragonflyHeaterSerialNumberDialog();
                        ScanDragonflyActivity scanDragonflyActivity = ScanDragonflyActivity.this;
                        scanDragonflyActivity.viewAuthBottomSheetDialog(scanDragonflyActivity.getSupportFragmentManager(), noDragonflyHeaterSerialNumberDialog, "NoDragonflyHeaterSerialNumberDialog");
                    }
                    if (extras.getBoolean(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT_FROM_DIALOG, false)) {
                        DragonflyAcceptConnectionDialog dragonflyAcceptConnectionDialog = new DragonflyAcceptConnectionDialog();
                        ScanDragonflyActivity scanDragonflyActivity2 = ScanDragonflyActivity.this;
                        scanDragonflyActivity2.viewAuthBottomSheetDialog(scanDragonflyActivity2.getSupportFragmentManager(), dragonflyAcceptConnectionDialog, "DragonflyAcceptConnectionDialog");
                    }
                    if (extras.getBoolean(Intents.INTENT_BACK_TO_SELECTION, false)) {
                        ScanDragonflyActivity.this.comeBackToSelection();
                    }
                    if (extras.getBoolean(Intents.INTENT_DRAGONFLY_MODEM_WAIT_CONNECTION_OVER, false)) {
                        ScanDragonflyActivity.this.comeBackToSelectionNotAccepted();
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void parsingDragonFlyConnectAnswer(String str) {
        if (Control.serverAuthHeadSessionCode == 200 && !Control.globalHeadSessionIsService) {
            viewAuthBottomSheetDialog(getSupportFragmentManager(), new DragonflyAcceptConnectionDialog(), "DragonflyAcceptConnectionDialog");
            Control.isNewIdConnection = true;
            Control.isHideAuthBackground = false;
            Control.isGoingAuth = true;
            Control.isAddDeviceOnce = true;
            return;
        }
        if (Control.serverAuthHeadSessionCode == 409) {
            viewAuthBottomSheetDialog(getSupportFragmentManager(), new DragonflyModemNotConnectedDialog(), "DragonflyModemNotConnectedDialog");
        }
    }

    private void setupVibrator() {
        this.vibrator = (Vibrator) getSystemService("vibrator");
    }

    private void vibrateOnScan() {
        Vibrator vibrator = this.vibrator;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.vibrator.vibrate(VibrationEffect.createOneShot(200L, -1));
        } else {
            this.vibrator.vibrate(200L);
        }
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            startScanner();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1001);
        }
    }

    private void startScanner() {
        this.customScannerView.startScanner();
    }

    private void toggleFlash() {
        this.customScannerView.toggleFlash();
        updateFlashButton();
    }

    private void updateFlashButton() {
        this.flashButton.setImageResource(this.customScannerView.isFlashOn() ? R.drawable.ic_flash_on : R.drawable.ic_flash_off);
    }

    private void triggerFocus() {
        this.customScannerView.triggerFocus();
        this.focusButton.postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m322xbddf7fc9();
            }
        }, 300L);
    }

    /* JADX INFO: renamed from: lambda$triggerFocus$6$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m322xbddf7fc9() {
        this.focusButton.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent));
    }

    @Override // com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView.ScannerListener
    public void onQRCodeScanned(String str) {
        vibrateOnScan();
        processScannedData(str);
    }

    @Override // com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView.ScannerListener
    public void onScannerStarted() {
        Log.d(TAG, "Scanner started successfully");
    }

    @Override // com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView.ScannerListener
    public void onScannerError(String str) {
        Log.e(TAG, "Scanner error: " + str);
    }

    @Override // com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView.ScannerListener
    public void onFocusTriggered() {
        Log.d(TAG, "Focus triggered successfully");
    }

    private void processScannedData(String str) {
        Log.d(TAG, "Scanned: " + str);
        if (str != null) {
            if (str.length() != 12) {
                recreate();
                return;
            }
            if (str.startsWith("http://") || str.startsWith("https://")) {
                Log.d(TAG, "URL detected: " + str);
                recreate();
                return;
            }
            if (str.startsWith("WIFI:")) {
                Log.d(TAG, "WiFi config detected: " + str);
                recreate();
                return;
            }
            Log.d(TAG, "Text content: " + str);
            Control.globalDragonflySerialNumber = this.quickResponseCodeValidation.replaceSpaces(str);
            new HelperHttp(this, BROADCAST_ACTION, Intents.INTENT_HEAD_SESSION_ENDPOINT, Intents.INTENT_HEAD_SESSION_ENDPOINT, null).headModemSerialNumberRequest(URL.HEAD_SESSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1001 && iArr.length > 0 && iArr[0] == 0) {
            startScanner();
        }
    }

    public void viewAuthBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m323xfbc8771f(fragmentManager, dialogFragment, str);
                    }
                });
                return;
            }
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag(str);
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                fragmentTransactionBeginTransaction.addToBackStack(null);
                dialogFragment.show(fragmentTransactionBeginTransaction, str);
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewAuthBottomSheetDialog$7$com-ddinform-advers-activities-auth-dragonfly-ScanDragonflyActivity, reason: not valid java name */
    /* synthetic */ void m323xfbc8771f(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewAuthBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    public void comeBackToSelection() {
        startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
    }

    public void comeBackToSelectionNotAccepted() {
        Intent intent = new Intent(this, (Class<?>) SelectionDeviceActivity.class);
        intent.putExtra(Intents.INTENT_DRAGONFLY_ACCEPT_TIME_IS_UP, true);
        startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        SnackBarMaker.snackWithCustomTiming(findViewById(android.R.id.content), getString(R.string.auth_dragonfly_wrong_qr), 5000);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            this.customScannerView.resumeScanner();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.customScannerView.pauseScanner();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.customScannerView.stopScanner();
        Intent intent = new Intent(Intents.INTENT_MODEM_NOT_CONNECTED_DIALOG);
        intent.putExtra(Intents.INTENT_MODEM_CLOSE_NOT_CONNECTED_MODEM_DIALOG, true);
        sendBroadcast(intent);
        new Intent(Intents.INTENT_MODEM_CLOSE_WARNING_DENIED_ACCEPT).putExtra(Intents.INTENT_MODEM_CLOSE_WARNING_DENIED_DIALOG, true);
        sendBroadcast(intent);
        Control.serverAuthHeadSessionCode = 0;
        Control.serverAuthHeadSessionWithFKCode = 0;
        Control.globalHeadSessionToken = "0";
        Control.globalOpenAcceptDialogOnce = true;
        Control.globalHeadSessionDenied = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.customScannerView.destroyScanner();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        comeBackToSelection();
    }
}
