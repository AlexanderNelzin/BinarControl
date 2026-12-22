package com.ddinform.advers.fork;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.activities.offline.NoInternetActivity;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.activities.update.modem.DragonflyModemUpdateActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.ddinform.advers.utils.network.NetworkUtils;

/* JADX INFO: loaded from: classes.dex */
public class DispatcherActivity extends AppCompatActivity {
    public static final String TAG = "DispatcherActivity";
    boolean hasSessionDeleted;
    boolean isBLE;
    boolean isBleAuthFinished;
    boolean isCachedEco;
    boolean isDragonflyModem;
    boolean isDragonflyModemUpdating;
    boolean isECO;
    boolean isFirstLaunch = true;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
        this.isFirstLaunch = sharedPreferences.getBoolean(Preferences.KEY_FIRST_LAUNCH, true);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        this.isDragonflyModemUpdating = sharedPreferences.getBoolean(Preferences.KEY_MODEM_IS_UPDATING, false);
        this.hasSessionDeleted = sharedPreferences.getBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
        this.isBleAuthFinished = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_BLE_FORM_FINISHED, false);
        Log.i(TAG, "APP START DEVICE IS DRAGONFLY: " + this.isDragonflyModem);
        Log.i(TAG, "APP START DEVICE IS BLE: " + this.isBLE);
        Log.i(TAG, "APP START DEVICE IS ECO: " + this.isECO);
        SharedPreferences sharedPreferences2 = getSharedPreferences(Terminal.APP_PREFERENCES, 0);
        for (int i = 0; i < 10; i++) {
            String string = sharedPreferences2.getString(Preferences.KEY_DEVICES_ADDRESS + i, "");
            Log.i(TAG, "isCachedAddress: " + string + " and length: " + string.length());
            if (string.equals("0:0:0:0") && !this.isDragonflyModem && !this.isBLE) {
                this.isCachedEco = true;
            }
            boolean z = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_BLE_FORM_FINISHED, false);
            boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_DRAGONFLY_FORM_FINISHED, false);
            if (string.equals("0:0:0:0") && this.isBLE && !z) {
                this.isCachedEco = true;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
                editorEdit.apply();
            }
            if (string.equals("0:0:0:0") && this.isDragonflyModem && !z2) {
                this.isCachedEco = true;
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
                editorEdit2.apply();
            }
        }
        Log.i(TAG, "IS CACHED ECO: " + this.isCachedEco);
        forkLaunch();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(createConfigurationContext(context));
    }

    private Context createConfigurationContext(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT >= 24) {
            configuration.fontScale = 1.0f;
            return context.createConfigurationContext(configuration);
        }
        configuration.fontScale = 1.0f;
        Resources resources = context.getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.fontScale != 1.0f) {
            configuration.fontScale = 1.0f;
            getResources().updateConfiguration(configuration, getResources().getDisplayMetrics());
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        adjustFontScale(getResources().getConfiguration(), 0.99f);
    }

    public void forkLaunch() {
        Intent intent;
        if (this.isCachedEco) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("user", 0).edit();
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
            editorEdit.apply();
            intent = new Intent(this, (Class<?>) MainActivity.class);
            if (!this.isBleAuthFinished) {
                dropBleDataIfEcoExists();
            }
        } else if (this.isFirstLaunch) {
            dropSingleBleData();
            intent = NetworkUtils.isInternetAvailable(this) ? new Intent(this, (Class<?>) SelectionDeviceActivity.class) : new Intent(this, (Class<?>) NoInternetActivity.class);
        } else if (this.isDragonflyModem) {
            if (NetworkUtils.isInternetAvailable(this)) {
                if (this.isDragonflyModemUpdating) {
                    intent = new Intent(this, (Class<?>) DragonflyModemUpdateActivity.class);
                } else {
                    intent = this.hasSessionDeleted ? new Intent(this, (Class<?>) SelectionDeviceActivity.class) : new Intent(this, (Class<?>) MainActivity.class);
                }
            } else {
                Control.isHeatingSocketCommandCanBeSent = true;
                intent = new Intent(this, (Class<?>) MainActivity.class);
            }
        } else {
            intent = new Intent(this, (Class<?>) MainActivity.class);
            SharedPreferences.Editor editorEdit2 = getSharedPreferences("user", 0).edit();
            editorEdit2.putBoolean(Preferences.KEY_IS_CHECKED_BLE_DATA, true);
            editorEdit2.apply();
        }
        intent.setFlags(603979776);
        startActivity(intent);
    }

    private int getCurrentVersionCode() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void adjustFontScale(Configuration configuration, float f) {
        configuration.fontScale = f;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        displayMetrics.scaledDensity = configuration.fontScale * displayMetrics.density;
        getBaseContext().getResources().updateConfiguration(configuration, displayMetrics);
    }

    public void dropBleDataIfEcoExists() {
        SharedPreferences sharedPreferences = getSharedPreferences(Terminal.APP_PREFERENCES, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i = sharedPreferences.getInt(Preferences.KEY_LAST_VERSION, 0);
        int currentVersionCode = getCurrentVersionCode();
        if (currentVersionCode > i) {
            for (int i2 = 0; i2 < 10; i2++) {
                if (isSavedBleDeviceIfEcoExists(sharedPreferences.getString(Preferences.KEY_DEVICES_ADDRESS + i2, ""))) {
                    editorEdit.putString(Preferences.KEY_DEVICES_ADDRESS + i2, "");
                    editorEdit.putString(Preferences.KEY_DEVICES_ID + i2, "");
                    editorEdit.putString(Preferences.KEY_DEVICES_HEATER_ID + i2, "");
                    editorEdit.putString(Preferences.KEY_DEVICES_NAME + i2, "");
                    editorEdit.putInt(Preferences.KEY_DEVICES_TYPE + i2, 255);
                    editorEdit.putString(Preferences.KEY_DEVICES_KEY + i2, "");
                }
            }
            editorEdit.apply();
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putInt(Preferences.KEY_LAST_VERSION, currentVersionCode);
        editorEdit2.apply();
        Log.i(TAG, "dropBleDataIfEcoExists lastVersion : " + i);
        Log.i(TAG, "dropBleDataIfEcoExists currentVersion: " + currentVersionCode);
    }

    public void dropSingleBleData() {
        SharedPreferences sharedPreferences = getSharedPreferences(Terminal.APP_PREFERENCES, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i = sharedPreferences.getInt(Preferences.KEY_LAST_VERSION, 0);
        int currentVersionCode = getCurrentVersionCode();
        if (currentVersionCode > i) {
            for (int i2 = 0; i2 < 10; i2++) {
                editorEdit.putString(Preferences.KEY_DEVICES_ADDRESS + i2, "");
                editorEdit.putString(Preferences.KEY_DEVICES_ID + i2, "");
                editorEdit.putString(Preferences.KEY_DEVICES_HEATER_ID + i2, "");
                editorEdit.putString(Preferences.KEY_DEVICES_NAME + i2, "");
                editorEdit.putInt(Preferences.KEY_DEVICES_TYPE + i2, 255);
                editorEdit.putString(Preferences.KEY_DEVICES_KEY + i2, "");
                editorEdit.putInt(Preferences.KEY_PRIORITY_POSITION + i2, -1);
            }
            editorEdit.apply();
        }
        editorEdit.putInt(Preferences.KEY_LAST_VERSION, currentVersionCode).apply();
    }

    boolean isSavedBleDeviceIfEcoExists(String str) {
        return str != null && str.contains(":") && str.matches(".*[a-zA-Z].*");
    }
}
