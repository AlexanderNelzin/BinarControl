package com.ddinform.advers.activities.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.extensions.StatusBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class DebugActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.settings.DebugActivity";
    private static final String TAG = "DebugActivity";
    public static boolean isAction;
    BroadcastReceiver br;
    String debugName;
    long debugVal;
    boolean isInfiniteScreenPressed;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_debug);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        setBroadcast();
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.settings.DebugActivity.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Log.i(DebugActivity.TAG, "Answer... debug_name=" + extras.getString("debug_name"));
                    Log.i(DebugActivity.TAG, "Answer... debug_val=" + extras.getLong("debug_val"));
                    DebugActivity.this.debugName = extras.getString("debug_name");
                    DebugActivity.this.debugVal = extras.getLong("debug_val");
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void onClickCancel(View view) {
        finish();
    }

    public void onClickRead(View view) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m371x8e99df60();
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$onClickRead$0$com-ddinform-advers-activities-settings-DebugActivity, reason: not valid java name */
    /* synthetic */ void m371x8e99df60() {
        getSetup("SWTL", R.id.edit_debug_worktimeMin);
        getSetup("SWTH", R.id.edit_debug_worktimeMax);
        getSetup("SSWT", R.id.edit_debug_worktimeSet);
        getSetup("SPSL", R.id.edit_debug_preheaterMin);
        getSetup("SPSH", R.id.edit_debug_preheaterMax);
        getSetup("SPST", R.id.edit_debug_preheaterSet);
        getSetup("SWSL", R.id.edit_debug_warmingMin);
        getSetup("SWSH", R.id.edit_debug_warmingMax);
        getSetup("SWST", R.id.edit_debug_warmingSet);
        getSetup("SFST", R.id.edit_debug_furnaceSet);
    }

    public void onClickWrite(View view) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m372xce13a712();
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$onClickWrite$1$com-ddinform-advers-activities-settings-DebugActivity, reason: not valid java name */
    /* synthetic */ void m372xce13a712() {
        setSetup("SWTL", R.id.edit_debug_worktimeMin, 5);
        setSetup("SWTH", R.id.edit_debug_worktimeMax, 5);
        setSetup("SSWT", R.id.edit_debug_worktimeSet, 5);
        setSetup("SPSL", R.id.edit_debug_preheaterMin, 2);
        setSetup("SPSH", R.id.edit_debug_preheaterMax, 2);
        setSetup("SPST", R.id.edit_debug_preheaterSet, 2);
        setSetup("SWSL", R.id.edit_debug_warmingMin, 2);
        setSetup("SWSH", R.id.edit_debug_warmingMax, 2);
        setSetup("SWST", R.id.edit_debug_warmingSet, 2);
        setSetup("SFST", R.id.edit_debug_furnaceSet, 2);
    }

    private void getSetup(String str, int i) {
        final EditText editText = (EditText) findViewById(i);
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                editText.setText("--");
            }
        });
        int i2 = 10;
        while (i2 > 0) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_READ_DEBUG, true);
            intent.putExtra(Intents.INTENT_DEBUG_NANE, str);
            sendBroadcast(intent);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 500 && !str.equals(this.debugName)) {
            }
            Log.e(TAG, "DEBUG NAME " + str);
            if (str.equals(this.debugName)) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m370x6e9cbb65(editText);
                    }
                });
                return;
            }
            i2--;
            Log.e(TAG, "DEBUGGING --" + ((Object) editText.getText()));
        }
    }

    /* JADX INFO: renamed from: lambda$getSetup$3$com-ddinform-advers-activities-settings-DebugActivity, reason: not valid java name */
    /* synthetic */ void m370x6e9cbb65(EditText editText) {
        editText.setText(Long.toString(this.debugVal));
    }

    private void setSetup(String str, int i, int i2) {
        final EditText editText = (EditText) findViewById(i);
        final long jStringToLong = stringToLong(String.valueOf(editText.getText()));
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                editText.setText("--");
            }
        });
        for (int i3 = 10; i3 > 0; i3--) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_WRITE_DEBUG, true);
            intent.putExtra(Intents.INTENT_DEBUG_NANE, str);
            intent.putExtra(Intents.INTENT_DEBUG_VAL, jStringToLong);
            intent.putExtra(Intents.INTENT_DEBUG_TYPE, i2);
            sendBroadcast(intent);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 500 && !str.equals(this.debugName)) {
            }
            if (str.equals(this.debugName)) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.settings.DebugActivity$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.setText(Long.toString(jStringToLong));
                    }
                });
                return;
            }
        }
    }

    private long stringToLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }
}
