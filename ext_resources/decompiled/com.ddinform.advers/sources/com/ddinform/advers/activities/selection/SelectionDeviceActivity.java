package com.ddinform.advers.activities.selection;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.auth.dragonfly.ScanDragonflyActivity;
import com.ddinform.advers.activities.auth.eco.AddEcoHeaterSerialNumberActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.dialogs.modal.auth.DragonflyDeniedConnectionDialog;
import com.ddinform.advers.dialogs.modal.auth.DragonflyNotAcceptedDialog;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SelectionDeviceActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.selection.SelectionDeviceActivity";
    private static final int PERMISSION_REQUEST_CODE = 100;
    public static final String TAG = "SelectionDeviceActivity";
    public static boolean isAction;
    private static final String[] permissionsBLE = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
    LinearLayout backToConnection;
    BroadcastReceiver br;
    boolean isBLE;
    boolean isDragonflyModem;
    boolean isECO;
    ImageView leftBackChevron;
    Button selectBleBtn;
    Button selectDragonflyBtn;
    Button selectEcoBtn;
    TextView textAppVersion;
    TextView textDevicesBack;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        boolean z = true;
        setRequestedOrientation(1);
        setContentView(R.layout.activity_selection_device);
        this.backToConnection = (LinearLayout) findViewById(R.id.back_to_connection);
        this.leftBackChevron = (ImageView) findViewById(R.id.left_back_chevron);
        this.textDevicesBack = (TextView) findViewById(R.id.text_devices_back);
        TextView textView = (TextView) findViewById(R.id.text_app_version);
        this.textAppVersion = textView;
        if (textView != null) {
            textView.setText("v.3.64.20");
        }
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        Control.isAddingDeviceInSearchBleMode = false;
        Control.isStartSuccessOnce = true;
        Control.isDismissedAcceptDragonfly = false;
        this.leftBackChevron.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m361x41417bb2(view);
            }
        });
        this.textDevicesBack.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m362xab7103d1(view);
            }
        });
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (Control.isDeniedDragonflyConnection && !isFinishing()) {
            viewDeniedBottomSheetDialog(getSupportFragmentManager(), new DragonflyDeniedConnectionDialog(), "DragonflyDeniedConnectionDialog");
        }
        Intent intent = getIntent();
        if ((intent != null ? intent.getBooleanExtra(Intents.INTENT_DRAGONFLY_ACCEPT_TIME_IS_UP, false) : false) && !isFinishing()) {
            viewNotAcceptedBottomSheetDialog(getSupportFragmentManager(), new DragonflyNotAcceptedDialog(), "DragonflyNotAcceptedDialog");
        }
        this.selectEcoBtn = (Button) findViewById(R.id.btn_select_modem_eco);
        this.selectBleBtn = (Button) findViewById(R.id.btn_select_ble_adapter);
        this.selectDragonflyBtn = (Button) findViewById(R.id.btn_select_modem_dragonfly);
        final SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        this.selectEcoBtn.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m363x15a08bf0(editorEdit, view);
            }
        });
        this.selectBleBtn.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m365xe9ff9c2e(view);
            }
        });
        this.selectDragonflyBtn.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m366x542f244d(editorEdit, view);
            }
        });
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
        boolean z5 = sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
        if (z2 && z3 && !z4 && z5) {
            this.backToConnection.setVisibility(0);
            this.leftBackChevron.setVisibility(0);
            this.textDevicesBack.setVisibility(0);
            this.backToConnection.setClickable(true);
            this.leftBackChevron.setClickable(true);
            this.textDevicesBack.setClickable(true);
        } else {
            this.backToConnection.setVisibility(8);
            this.leftBackChevron.setVisibility(8);
            this.textDevicesBack.setVisibility(8);
            this.backToConnection.setClickable(false);
            this.leftBackChevron.setClickable(false);
            this.textDevicesBack.setClickable(false);
        }
        if (Control.isDisableBackToFinishedSession) {
            this.backToConnection.setVisibility(8);
            this.leftBackChevron.setVisibility(8);
            this.textDevicesBack.setVisibility(8);
            this.backToConnection.setClickable(false);
            this.leftBackChevron.setClickable(false);
            this.textDevicesBack.setClickable(false);
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(z) { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity.1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                SelectionDeviceActivity.this.handleBackNavigation();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m361x41417bb2(View view) {
        Log.i(TAG, "BACK TO CURRENT CONNECTION");
        Control.isAddingDeviceInSearchBleMode = false;
        Control.isBackToCurrentConnectionStage = true;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        intent.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        if (Objects.equals(Control.currentDevice, "BLE")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
        } else if (Objects.equals(Control.currentDevice, "ECO")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
        } else if (Objects.equals(Control.currentDevice, "DragonFly")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
            editorEdit.apply();
        }
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
        sendBroadcast(intent2);
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m362xab7103d1(View view) {
        Log.i(TAG, "BACK TO CURRENT CONNECTION");
        Control.isAddingDeviceInSearchBleMode = false;
        Control.isBackToCurrentConnectionStage = true;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(603979776);
        intent.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        if (Objects.equals(Control.currentDevice, "BLE")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
        } else if (Objects.equals(Control.currentDevice, "ECO")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
        } else if (Objects.equals(Control.currentDevice, "DragonFly")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
            editorEdit.apply();
        }
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
        sendBroadcast(intent2);
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m363x15a08bf0(SharedPreferences.Editor editor, View view) {
        if (isFinishing()) {
            return;
        }
        editor.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
        editor.putBoolean(Preferences.KEY_BLE_DEVICE, false);
        editor.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        editor.apply();
        Control.isSearchingBleDevices = false;
        Intent intent = new Intent(this, (Class<?>) AddEcoHeaterSerialNumberActivity.class);
        intent.putExtra(Intents.INTENT_ADDING_BLE_CONNECTION, false);
        intent.putExtra(Intents.INTENT_ADDING_DRAGONFLY_CONNECTION, false);
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m365xe9ff9c2e(View view) {
        if (isFinishing()) {
            return;
        }
        Control.isAddingDeviceInSearchBleMode = true;
        if (!hasBluetoothPermissions()) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(R.string.location_permission_title);
            builder.setMessage(R.string.location_permission_message);
            builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m364x7fd0140f(dialogInterface, i);
                }
            });
            builder.setCancelable(false);
            builder.show();
            return;
        }
        startMainScreenAfterPermissions();
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m364x7fd0140f(DialogInterface dialogInterface, int i) {
        requestBluetoothPermissions();
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m366x542f244d(SharedPreferences.Editor editor, View view) {
        if (isFinishing()) {
            return;
        }
        editor.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        editor.putBoolean(Preferences.KEY_BLE_DEVICE, false);
        editor.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
        editor.putBoolean(Preferences.KEY_FIRST_SELECTION_DEVICE, false);
        editor.apply();
        Control.isSearchingBleDevices = false;
        Intent intent = new Intent(this, (Class<?>) ScanDragonflyActivity.class);
        intent.putExtra(Intents.INTENT_ADDING_DRAGONFLY_CONNECTION, true);
        startActivity(intent);
    }

    public void viewDeniedBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (!fragmentManager.isDestroyed() && !isFinishing()) {
                if (fragmentManager.isStateSaved()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m368x1393e4c5(fragmentManager, dialogFragment, str);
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
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewDeniedBottomSheetDialog$6$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m368x1393e4c5(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (isFinishing() || fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewDeniedBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    public void viewNotAcceptedBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (!fragmentManager.isDestroyed() && !isFinishing()) {
                if (fragmentManager.isStateSaved()) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m369x9f54629f(fragmentManager, dialogFragment, str);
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
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewNotAcceptedBottomSheetDialog$7$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m369x9f54629f(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (isFinishing() || fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewNotAcceptedBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    public void startMainScreenAfterPermissions() {
        if (isFinishing()) {
            return;
        }
        SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
        editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        editorEdit.putBoolean(Preferences.KEY_FIRST_SELECTION_DEVICE, false);
        editorEdit.apply();
        Control.isSearchingBleDevices = true;
        Control.isAddingDeviceInSearchBleMode = true;
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra(Intents.INTENT_ADDING_BLE_CONNECTION, true);
        startActivity(intent);
    }

    private boolean hasBluetoothPermissions() {
        if (Build.VERSION.SDK_INT >= 31) {
            return ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private void requestBluetoothPermissions() {
        if (Build.VERSION.SDK_INT >= 31) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.ACCESS_FINE_LOCATION"}, 100);
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN"}, 100);
        }
    }

    private boolean areAllPermissionsGranted(int[] iArr) {
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 100) {
            if (areAllPermissionsGranted(iArr)) {
                startMainScreenAfterPermissions();
                return;
            }
            if (isFinishing()) {
                return;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Требуются разрешения");
            builder.setMessage(R.string.permissions_explanation);
            builder.setPositiveButton("Настройки", new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.activities.selection.SelectionDeviceActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f$0.m367x7b8d5f4(dialogInterface, i2);
                }
            });
            builder.setNegativeButton("Отмена", (DialogInterface.OnClickListener) null);
            builder.setCancelable(false);
            builder.show();
        }
    }

    /* JADX INFO: renamed from: lambda$onRequestPermissionsResult$8$com-ddinform-advers-activities-selection-SelectionDeviceActivity, reason: not valid java name */
    /* synthetic */ void m367x7b8d5f4(DialogInterface dialogInterface, int i) {
        openAppSettings();
    }

    private void openAppSettings() {
        try {
            try {
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", getPackageName(), null));
                startActivity(intent);
            } catch (Exception unused) {
                startActivity(new Intent("android.settings.APPLICATION_SETTINGS"));
            }
        } catch (Exception unused2) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        isAction = true;
        Control.isBackToCurrentConnectionStage = false;
        Control.isDragonflyCheckButtons = false;
        Control.isSearchingBleDevices = false;
        Control.isDeniedDragonflyConnection = false;
        SharedPreferences sharedPreferences = getSharedPreferences(Terminal.APP_PREFERENCES, 0);
        String string = sharedPreferences.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (!Objects.equals(string, "")) {
            editorEdit.putBoolean("USER_APPROVED_NO_ACTUAL_BLE_VERSION", false);
            editorEdit.apply();
        }
        Control.showBleCheckMessage = true;
        Control.showAcceptBleDialog = true;
        Control.showNoActualPU = true;
        SharedPreferences.Editor editorEdit2 = getSharedPreferences("user", 0).edit();
        editorEdit2.putBoolean(Preferences.KEY_IS_CHECKED_BLE_DATA, false);
        editorEdit2.putBoolean(Preferences.KEY_LET_OPEN_HEATER_ERROR, false);
        editorEdit2.apply();
        if (!Objects.equals(string, "")) {
            editorEdit.putBoolean(Preferences.KEY_PREHEATER_MODE, false);
            editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, "0");
            editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, "0");
            editorEdit.apply();
        }
        Control.isShowHeaterFormOnce = true;
        Control.isReloadOnMainScreen = false;
        Control.isAddingDeviceInSearchBleMode = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBackNavigation() {
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
        if (!Control.isDisableBackToFinishedSession && z && z2 && z3) {
            Log.i(TAG, "BACK TO CURRENT CONNECTION");
            Control.isAddingDeviceInSearchBleMode = false;
            Control.isBackToCurrentConnectionStage = true;
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setFlags(603979776);
            intent.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            if (Objects.equals(Control.currentDevice, "BLE")) {
                editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
                editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                editorEdit.apply();
            } else if (Objects.equals(Control.currentDevice, "ECO")) {
                editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                editorEdit.apply();
            } else if (Objects.equals(Control.currentDevice, "DragonFly")) {
                editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
                editorEdit.apply();
            }
            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent2.putExtra(Intents.INTENT_BACK_TO_ACTIVE_CONNECTION_FROM_SELECTION, true);
            sendBroadcast(intent2);
            startActivity(intent);
        }
    }
}
