package com.ddinform.advers.server.eco;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.core.view.InputDeviceCompat;
import com.ddinform.advers.Control;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.analytics.AnalyticsActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class EcoServer {
    public static final String TAG = "EcoServer";
    Activity activity;
    BroadcastReceiver br;
    private int codeCommand;
    private int codeData;
    private String commandHeaterId;
    public int countLastGraph;
    public int countLastStory;
    int counterCommand;
    int counterFault;
    int counterHandler;
    private String dataHeaterId;
    Devices devices;
    long graphEndUnix;
    public long graphLastUnix;
    public String idHeater;
    public boolean isCommand;
    private boolean isData;
    boolean isGraphLastUnix;
    public boolean isStoryLastUnix;
    int lastCommand;
    Timer mTimerCommand;
    Timer mTimerData;
    long storyEndUnix;
    public long storyLastUnix;
    MysqlActivity mysql_activity = null;
    final int COUNTER_FAULT_MAX = 20;
    final int CODE_DATA_GET_STATE = 1;
    final int CODE_DATA_SET_STATE = 2;
    final int CODE_DATA_GET_SETTINGS = 3;
    final int CODE_DATA_SET_SETTINGS = 4;
    final int CODE_DATA_GET_PHONES = 5;
    final int CODE_DATA_SET_PHONES = 6;
    final int CODE_DATA_GET_TIMERS = 7;
    final int CODE_DATA_SET_TIMERS = 8;
    final int CODE_DATA_GET_HISTORY = 9;
    final int CODE_DATA_SET_HISTORY = 10;
    final int CODE_DATA_GET_GRAPHS = 11;
    final int CODE_DATA_SET_GRAPHS = 12;
    long unix_settings = -1;
    long unix_timers = -1;

    static /* synthetic */ void lambda$parsingAssets$21() {
    }

    static /* synthetic */ void lambda$parsingPhones$18() {
    }

    static /* synthetic */ void lambda$parsingSettings$14() {
    }

    static /* synthetic */ void lambda$parsingState$0() {
    }

    static /* synthetic */ void lambda$parsingState$11() {
    }

    static /* synthetic */ void lambda$parsingState$12() {
    }

    static /* synthetic */ void lambda$parsingState$2() {
    }

    static /* synthetic */ void lambda$parsingTimers$20() {
    }

    public int levelToDbm(int i) {
        if (i == 0) {
            return -113;
        }
        if (i == 1) {
            return -111;
        }
        if (i < 2 || i > 30) {
            return i == 31 ? -51 : -113;
        }
        return (109 - ((i * 2) - 4)) * (-1);
    }

    public EcoServer(Activity activity, Devices devices, String str) {
        this.activity = activity;
        this.devices = devices;
        this.idHeater = str;
        Control.globalEcoHeaterSerialNumber = str;
        Log.i(TAG, "ECO new Server, idHeater: " + str);
        setBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidDrawerPosition(int i) {
        Devices devices = this.devices;
        return devices != null && devices.listDrawer != null && i >= 0 && i < this.devices.listDrawer.size();
    }

    private void setHandlerCommand() {
        Timer timer = this.mTimerCommand;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimerCommand = timer2;
        timer2.schedule(new AnonymousClass1(), 5000L, 5000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.eco.EcoServer$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (EcoServer.this.isCommand && EcoServer.this.codeCommand > 0) {
                if (EcoServer.this.counterFault <= 0) {
                    if (EcoServer.this.codeCommand == 1 || EcoServer.this.codeCommand == 4) {
                        EcoServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m793lambda$run$0$comddinformadversserverecoEcoServer$1();
                            }
                        });
                    } else {
                        EcoServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$1$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m794lambda$run$1$comddinformadversserverecoEcoServer$1();
                            }
                        });
                    }
                    EcoServer.this.isCommand = false;
                    EcoServer.this.codeCommand = 0;
                    return;
                }
                EcoServer.this.counterFault--;
                if (EcoServer.this.commandHeaterId == null) {
                    EcoServer ecoServer = EcoServer.this;
                    ecoServer.setCommand(ecoServer.codeCommand);
                    return;
                } else {
                    EcoServer ecoServer2 = EcoServer.this;
                    ecoServer2.setCommand(ecoServer2.codeCommand, EcoServer.this.commandHeaterId);
                    return;
                }
            }
            EcoServer.this.mTimerCommand.cancel();
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-server-eco-EcoServer$1, reason: not valid java name */
        /* synthetic */ void m793lambda$run$0$comddinformadversserverecoEcoServer$1() {
            EcoServer ecoServer = EcoServer.this;
            if (ecoServer.isValidDrawerPosition(ecoServer.devices.listDrawerPosition) && EcoServer.this.devices.listDrawer.get(EcoServer.this.devices.listDrawerPosition).isOnlineWeb) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                if (EcoServer.this.codeCommand == 1) {
                    intent.putExtra(Intents.INTENT_MODEM_HEATER_START, true);
                }
                if (EcoServer.this.codeCommand == 4) {
                    intent.putExtra(Intents.INTENT_MODEM_HEATER_STOP, true);
                }
                EcoServer.this.activity.sendBroadcast(intent);
            }
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-server-eco-EcoServer$1, reason: not valid java name */
        /* synthetic */ void m794lambda$run$1$comddinformadversserverecoEcoServer$1() {
            EcoServer ecoServer = EcoServer.this;
            if (ecoServer.isValidDrawerPosition(ecoServer.devices.listDrawerPosition)) {
                boolean z = EcoServer.this.devices.listDrawer.get(EcoServer.this.devices.listDrawerPosition).isOnlineWeb;
            }
        }
    }

    private void resetHandlerCommand() {
        Timer timer = this.mTimerCommand;
        if (timer != null) {
            timer.cancel();
        }
    }

    private void setHandlerData() {
        Timer timer = this.mTimerData;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimerData = timer2;
        timer2.schedule(new AnonymousClass2(), 5000L, 5000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.eco.EcoServer$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        AnonymousClass2() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            EcoServer ecoServer = EcoServer.this;
            if (ecoServer.isValidDrawerPosition(ecoServer.devices.listDrawerPosition) && !EcoServer.this.devices.listDrawer.get(EcoServer.this.devices.listDrawerPosition).isOnlineBle && EcoServer.this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false)) {
                if (EcoServer.this.isData && EcoServer.this.codeData > 0) {
                    if (EcoServer.this.counterFault > 0) {
                        EcoServer.this.counterFault--;
                        switch (EcoServer.this.codeData) {
                            case 1:
                                if (EcoServer.this.dataHeaterId == null) {
                                    EcoServer.this.getParameters();
                                } else {
                                    EcoServer.this.getParameters(EcoServer.this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, EcoServer.this.dataHeaterId));
                                }
                                break;
                            case 2:
                                EcoServer.this.setParameters();
                                break;
                            case 3:
                                if (!Control.isSuccessGetStateSettings) {
                                    EcoServer.this.getSettings();
                                }
                                break;
                            case 4:
                                if (Control.isSettingsChanged) {
                                    EcoServer.this.setSettings();
                                }
                                break;
                            case 5:
                                if (!Control.isSuccessGetStatePhones) {
                                    EcoServer.this.getPhones();
                                }
                                break;
                            case 6:
                                if (Control.isPhonesChanged) {
                                    EcoServer.this.setPhones();
                                }
                                break;
                            case 7:
                                if (!Control.isSuccessGetStateTimers) {
                                    EcoServer.this.getTimers();
                                }
                                break;
                            case 8:
                                if (Control.isTimersChanged) {
                                    EcoServer.this.setTimers();
                                }
                                break;
                            case 9:
                                EcoServer.this.getStory();
                                break;
                            case 11:
                                EcoServer.this.getGraph();
                                break;
                        }
                        return;
                    }
                    EcoServer.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m795lambda$run$0$comddinformadversserverecoEcoServer$2();
                        }
                    });
                    int i = EcoServer.this.codeData;
                    if (i == 3) {
                        Control.getSettingsState = -1;
                    } else if (i == 5) {
                        Control.getPhonesState = -1;
                    } else if (i == 7) {
                        Control.getTimersState = -1;
                    } else if (i == 9) {
                        Control.getHistoryState = -1;
                    } else if (i == 11) {
                        Control.getGraphsState = -1;
                    }
                    EcoServer.this.isData = false;
                    EcoServer.this.codeData = 0;
                    return;
                }
                EcoServer.this.mTimerData.cancel();
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-server-eco-EcoServer$2, reason: not valid java name */
        /* synthetic */ void m795lambda$run$0$comddinformadversserverecoEcoServer$2() {
            EcoServer ecoServer = EcoServer.this;
            if (ecoServer.isValidDrawerPosition(ecoServer.devices.listDrawerPosition)) {
                boolean z = EcoServer.this.devices.listDrawer.get(EcoServer.this.devices.listDrawerPosition).isOnlineWeb;
            }
        }
    }

    private void resetHandlerData() {
        Timer timer = this.mTimerData;
        if (timer != null) {
            timer.cancel();
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.eco.EcoServer$3, reason: invalid class name */
    class AnonymousClass3 extends BroadcastReceiver {
        AnonymousClass3() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            final Bundle extras = intent.getExtras();
            if (extras != null) {
                new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m796lambda$onReceive$0$comddinformadversserverecoEcoServer$3(extras);
                    }
                }).start();
            }
        }

        /* JADX INFO: renamed from: lambda$onReceive$0$com-ddinform-advers-server-eco-EcoServer$3, reason: not valid java name */
        /* synthetic */ void m796lambda$onReceive$0$comddinformadversserverecoEcoServer$3(Bundle bundle) {
            if (EcoServer.this.devices == null || EcoServer.this.devices.terminal == null || EcoServer.this.devices.terminal.control == null) {
                return;
            }
            String string = bundle.getString(Intents.INTENT_GRAPHS_ENDPOINT);
            if (string != null) {
                EcoServer.this.parsingGraphs(string);
            }
            String string2 = bundle.getString(Intents.INTENT_STORY_ENDPOINT);
            if (string2 != null) {
                EcoServer.this.parsingHistory(string2);
            }
            String string3 = bundle.getString(Intents.INTENT_STATE_ENDPOINT);
            if (string3 != null) {
                EcoServer.this.parsingState(string3);
            }
            String string4 = bundle.getString(Intents.INTENT_SETTINGS_ENDPOINT);
            if (string4 != null) {
                EcoServer.this.parsingSettings(string4);
            }
            String string5 = bundle.getString(Intents.INTENT_PHONES_ENDPOINT);
            if (string5 != null) {
                EcoServer.this.parsingPhones(string5);
            }
            String string6 = bundle.getString(Intents.INTENT_TIMERS_ENDPOINT);
            if (string6 != null) {
                EcoServer.this.parsingTimers(string6);
            }
            String string7 = bundle.getString(Intents.INTENT_ASSETS_ENDPOINT);
            if (string7 == null || string7.length() <= 3) {
                return;
            }
            EcoServer.this.parsingAssets(string7);
        }
    }

    public void setBroadcast() {
        this.br = new AnonymousClass3();
        IntentFilter intentFilter = new IntentFilter(Intents.ECO_BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            this.activity.registerReceiver(this.br, intentFilter, 2);
        } else {
            this.activity.registerReceiver(this.br, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:150:0x0374  */
    /* JADX WARN: Code duplicated, block: B:183:0x04ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v11, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.app.Activity] */
    public void parsingState(String str) {
        String str2;
        int i;
        int i2;
        boolean z;
        ?? r12;
        ?? r14;
        int iLevelToDbm;
        boolean z2;
        int i3;
        int i4;
        String str3 = Terminal.APP_PREFERENCES;
        String str4 = "]=";
        if (str != null) {
            int i5 = 2;
            if (str.length() >= 2) {
                boolean z3 = true;
                final String strSubstring = str.substring(1, str.length() - 1);
                Log.i(TAG, "parsingState current_state: " + strSubstring);
                if (strSubstring.equals("ok")) {
                    Log.i(TAG, "tester1 current_state ok");
                    return;
                }
                if (strSubstring.equals("error")) {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            EcoServer.lambda$parsingState$0();
                        }
                    });
                    return;
                }
                ?? r5 = 0;
                if (strSubstring.charAt(0) != '{') {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            EcoServer.lambda$parsingState$1(strSubstring);
                        }
                    });
                    return;
                }
                JSONObject jSONObject = null;
                try {
                    JSONObject jSONObject2 = new JSONObject(strSubstring);
                    try {
                        StringBuilder sb = new StringBuilder("parsingState DEBUG: str.length=");
                        sb.append(strSubstring.length());
                        sb.append(" char2=");
                        sb.append(strSubstring.length() > 2 ? strSubstring.charAt(2) : '?');
                        sb.append(" Terminal.connected=");
                        sb.append(Terminal.connected);
                        sb.append(" listDrawerPosition=");
                        sb.append(this.devices.listDrawerPosition);
                        Log.w(TAG, sb.toString());
                        if (strSubstring.length() > 2 && strSubstring.charAt(2) >= '0' && strSubstring.charAt(2) <= '9') {
                            if (this.devices.listDrawer == null || this.devices.listDrawer.isEmpty()) {
                                return;
                            }
                            int i6 = 0;
                            jSONObject = jSONObject2;
                            while (i6 < this.devices.listDrawer.size()) {
                                String str5 = this.devices.listDrawer.get(i6).heaterId;
                                if (str5 == null || strSubstring.length() < str5.length() + i5) {
                                    i = i6;
                                    i2 = i5;
                                    z = z3;
                                    str2 = strSubstring;
                                    r12 = r5;
                                } else {
                                    String strSubstring2 = strSubstring.substring(i5, str5.length() + i5);
                                    if (str5.equals(strSubstring2)) {
                                        Log.i(TAG, "current_state, heaterId[" + i6 + str4 + strSubstring2);
                                        final int i7 = this.activity.getSharedPreferences(str3, r5).getInt(Preferences.KEY_PRIORITY_POSITION, i6);
                                        if (isValidDrawerPosition(i7)) {
                                            JSONObject jSONObject3 = new JSONObject(strSubstring);
                                            try {
                                                jSONObject = jSONObject3.getJSONObject(MyApplication.getAppContext().getSharedPreferences(str3, r5).getString(Preferences.KEY_SELECTED_DEVICE, str5));
                                                try {
                                                    Log.i(TAG, "current_state, listId[" + i6 + str4 + str5);
                                                    final long j = jSONObject.getLong("unix");
                                                    final long j2 = jSONObject.getLong("current_unix");
                                                    int i8 = jSONObject.getInt("stage");
                                                    int i9 = jSONObject.getInt("mode");
                                                    try {
                                                        r14 = Integer.parseInt(jSONObject.getString("command"));
                                                    } catch (NumberFormatException unused) {
                                                        r14 = r5;
                                                    }
                                                    int i10 = jSONObject.getInt("temp1");
                                                    int i11 = jSONObject.getInt("temp2");
                                                    if (i11 >= i10 || i11 <= -60) {
                                                        i11 = i10;
                                                    }
                                                    String string = jSONObject.getString("balance");
                                                    Log.i(TAG, "BALANCE ECO: " + string);
                                                    try {
                                                        iLevelToDbm = levelToDbm(jSONObject.getInt("level_gsm"));
                                                    } catch (Exception e) {
                                                        e.printStackTrace();
                                                        Log.e(TAG, "current_state level_gsm, exception: " + e);
                                                        Log.e(TAG, "current_state level_gsm: " + strSubstring);
                                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda5
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                EcoServer.lambda$parsingState$2();
                                                            }
                                                        });
                                                        iLevelToDbm = -113;
                                                    }
                                                    Log.i(TAG, "LEVEL GSM:" + iLevelToDbm);
                                                    if (isValidDrawerPosition(i7) && this.devices.listDrawer.get(i7).command > 255) {
                                                        setCommand(this.devices.listDrawer.get(i6).command | r14, strSubstring2);
                                                        this.devices.listDrawer.get(i7).command = 0;
                                                    }
                                                    Log.i(TAG, "FastCommand, listDrawerPosition:" + this.devices.listDrawerPosition + ", position:" + i7);
                                                    Log.i(TAG, "FastCommand, lastCommand:" + this.lastCommand + ", command:" + r14);
                                                    if (this.devices.listDrawerPosition != i7) {
                                                        z2 = false;
                                                    } else {
                                                        if (string != null) {
                                                            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                                            intent.putExtra(Intents.INTENT_PHONE_BALANCE_VALUE, string + " р.");
                                                            this.activity.sendBroadcast(intent);
                                                        }
                                                        int i12 = this.lastCommand;
                                                        if (i12 != 0) {
                                                            int i13 = 3;
                                                            if (i12 >= 255) {
                                                                if ((i12 & 256) != 0) {
                                                                    if (i8 == 1 || i8 == 2) {
                                                                        this.counterCommand = 0;
                                                                    }
                                                                    i8 = 1;
                                                                    i9 = 0;
                                                                }
                                                                if ((i12 & 512) == 0 && (i12 & 1024) == 0) {
                                                                    i13 = i8;
                                                                } else {
                                                                    if (i8 == 3) {
                                                                        this.counterCommand = 0;
                                                                    }
                                                                    if (Control.isPreheater) {
                                                                        i9 = Control.isBinar10 ? 30 : 7;
                                                                    } else {
                                                                        i9 = 35;
                                                                    }
                                                                }
                                                                if ((this.lastCommand & 2048) != 0) {
                                                                    if (i13 == 0) {
                                                                        i3 = 0;
                                                                        this.counterCommand = 0;
                                                                    } else {
                                                                        i3 = 0;
                                                                    }
                                                                    if (i13 == 4) {
                                                                        this.counterCommand = i3;
                                                                    }
                                                                    i8 = 4;
                                                                    i9 = 0;
                                                                } else {
                                                                    i8 = i13;
                                                                }
                                                            } else if (i12 == 1) {
                                                                if (i8 == 1 || i8 == 2) {
                                                                    this.counterCommand = 0;
                                                                }
                                                                i8 = 1;
                                                                i9 = 0;
                                                            } else if (i12 == 2 || i12 == 3) {
                                                                if (i8 == 3) {
                                                                    this.counterCommand = 0;
                                                                }
                                                                if (!Control.isPreheater) {
                                                                    i8 = 3;
                                                                    i9 = 35;
                                                                } else if (Control.isBinar10) {
                                                                    i8 = 3;
                                                                    i9 = 30;
                                                                } else {
                                                                    i8 = 3;
                                                                    i9 = 7;
                                                                }
                                                            } else if (i12 == 4) {
                                                                if (i8 == 0) {
                                                                    i4 = 0;
                                                                    this.counterCommand = 0;
                                                                } else {
                                                                    i4 = 0;
                                                                }
                                                                if (i8 == 4) {
                                                                    this.counterCommand = i4;
                                                                }
                                                                i9 = i4;
                                                                i8 = 4;
                                                            }
                                                            if (r14 == 0) {
                                                                int i14 = this.counterCommand;
                                                                if (i14 > 0) {
                                                                    this.counterCommand = i14 - 1;
                                                                    z2 = false;
                                                                } else {
                                                                    z2 = false;
                                                                    this.lastCommand = 0;
                                                                }
                                                            } else {
                                                                z2 = false;
                                                                this.counterCommand = 10;
                                                            }
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    final int i15 = i9;
                                                    Log.i(TAG, "FastCommand, stage:" + i8 + ", mode:" + i15 + ", counterCommand:" + this.counterCommand);
                                                    final int i16 = i8;
                                                    final int i17 = iLevelToDbm;
                                                    i2 = 2;
                                                    r12 = z2;
                                                    final int i18 = i11;
                                                    str2 = strSubstring;
                                                    i = i6;
                                                    try {
                                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                this.f$0.m782lambda$parsingState$3$comddinformadversserverecoEcoServer(i7, i17, j2, j, i16, i15, i18);
                                                            }
                                                        });
                                                        Control.isModemConnected = true;
                                                        if (Terminal.connected == Terminal.Connected.True || this.devices.listDrawerPosition != i7) {
                                                            z = true;
                                                        } else {
                                                            Control.workTimeCurrent = jSONObject.getInt("work_time");
                                                            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda7
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    this.f$0.m783lambda$parsingState$4$comddinformadversserverecoEcoServer();
                                                                }
                                                            });
                                                            this.devices.terminal.control.voltage = jSONObject.getInt("voltage") / 10.0f;
                                                            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda8
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    this.f$0.m784lambda$parsingState$5$comddinformadversserverecoEcoServer();
                                                                }
                                                            });
                                                            Control.faultCode = jSONObject.getInt("error_code");
                                                            this.devices.terminal.control.isHideFaultCode = r12;
                                                            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda9
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    this.f$0.m785lambda$parsingState$6$comddinformadversserverecoEcoServer();
                                                                }
                                                            });
                                                            Control.tempLiq = i18;
                                                            Control.tempAir = i18;
                                                            Control.tempPanel = i18;
                                                            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda11
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    this.f$0.m786lambda$parsingState$7$comddinformadversserverecoEcoServer();
                                                                }
                                                            });
                                                            if (i16 != -1) {
                                                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda12
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        this.f$0.m787lambda$parsingState$8$comddinformadversserverecoEcoServer(i16, i15);
                                                                    }
                                                                });
                                                            } else if (i16 != -1 && i15 != -1) {
                                                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda13
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        this.f$0.m788lambda$parsingState$9$comddinformadversserverecoEcoServer(i16, i15);
                                                                    }
                                                                });
                                                                Log.i(TAG, "setStageMode: " + i16 + ", " + i15);
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append("isPreheater: ");
                                                                sb2.append(Control.isPreheater);
                                                                Log.i(TAG, sb2.toString());
                                                            }
                                                            if (!Control.isPreheater || Control.isSliderTime) {
                                                                z = true;
                                                                Control.isSliderTime = Control.isPreheater;
                                                            } else {
                                                                z = true;
                                                                Control.isSliderTime = true;
                                                                if (!Control.isCurrentTime) {
                                                                    this.devices.terminal.slider.setPositionTime(Control.workTime, "Server3");
                                                                }
                                                            }
                                                        }
                                                        jSONObject = jSONObject;
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        jSONObject = jSONObject;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    str2 = strSubstring;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                str2 = strSubstring;
                                                jSONObject = jSONObject3;
                                            }
                                        } else {
                                            Log.e(TAG, "current_state, invalid position: " + i7);
                                            i = i6;
                                            i2 = i5;
                                            z = z3;
                                            str2 = strSubstring;
                                            r12 = r5;
                                        }
                                    } else {
                                        i = i6;
                                        i2 = i5;
                                        z = z3;
                                        str2 = strSubstring;
                                        r12 = r5;
                                    }
                                }
                                i6 = i + 1;
                                r5 = r12;
                                strSubstring = str2;
                                str3 = str3;
                                str4 = str4;
                                i5 = i2;
                                z3 = z;
                            }
                            return;
                        }
                        str2 = strSubstring;
                        try {
                            Log.i(TAG, "tester1 current_state str:" + str2);
                            if (this.isCommand) {
                                this.isCommand = false;
                                int i19 = this.codeCommand;
                                if (i19 == 10 || i19 == 11 || i19 == 12) {
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m781lambda$parsingState$10$comddinformadversserverecoEcoServer();
                                        }
                                    });
                                } else {
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            EcoServer.lambda$parsingState$11();
                                        }
                                    });
                                }
                                this.codeCommand = 0;
                                this.counterFault = 0;
                                resetHandlerCommand();
                                return;
                            }
                            return;
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        str2 = strSubstring;
                    }
                    jSONObject = jSONObject2;
                } catch (Exception e7) {
                    e = e7;
                    str2 = strSubstring;
                }
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "current_state, формат JSON не соответствует");
                } else {
                    Log.e(TAG, "current_state, exception: " + e);
                    Log.e(TAG, "current_state ERROR CATCH: " + str2);
                }
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        EcoServer.lambda$parsingState$12();
                    }
                });
                return;
            }
        }
        Log.e(TAG, "parsingState: str is null or too short");
    }

    static /* synthetic */ void lambda$parsingState$1(String str) {
        Log.e(TAG, "parsingState SERVER ERROR: " + str);
        Log.i(TAG, "tester1 current_state?");
    }

    /* JADX INFO: renamed from: lambda$parsingState$3$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m782lambda$parsingState$3$comddinformadversserverecoEcoServer(int i, int i2, long j, long j2, int i3, int i4, int i5) {
        if (!isValidDrawerPosition(i)) {
            Log.e(TAG, "current_state runOnUiThread: invalid position " + i);
            return;
        }
        if (i2 != -113) {
            this.devices.listDrawer.get(i).levelGsm = i2;
        }
        long j3 = j - j2;
        this.devices.listDrawer.get(i).isOnlineWeb = j3 < 600;
        Control.isEcoOnline = this.devices.listDrawer.get(i).isOnlineWeb;
        this.devices.listDrawer.get(i).isOnlineWebToday = j3 < 86400;
        if (i3 != -1 && this.devices.listDrawerPosition == i) {
            this.devices.listDrawer.get(i).heaterMode = this.devices.terminal.control.stageToMode(i3, i4);
        } else if (i3 != -1 && i4 != -1) {
            this.devices.listDrawer.get(i).heaterMode = this.devices.terminal.control.stageToMode(i3, i4);
        }
        Log.i(TAG, "WHAT IS ACTUAL STAGE: " + Control.stage);
        this.devices.listDrawer.get(i).heaterTemperature1 = i5;
        this.devices.listDrawer.get(i).heaterTemperature2 = i5;
        if (this.devices.listDrawerPosition == i) {
            if (i2 != -113) {
                this.devices.listDrawer.get(i).levelGsm = i2;
            }
            if (this.devices.listDrawer.get(i).isOnlineWeb) {
                this.devices.setTextNameDeviceOnline();
                this.devices.changeOnlineDeviceList(false, true);
            } else {
                if (this.devices.listDrawer.get(i).isOnlineBle) {
                    return;
                }
                if (j3 <= 86400) {
                    this.devices.setTextNameDeviceOfflineEcoModem((int) j3);
                }
                this.devices.changeOnlineDeviceList(false, false);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$parsingState$4$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m783lambda$parsingState$4$comddinformadversserverecoEcoServer() {
        this.devices.terminal.control.viewCurrentTime();
    }

    /* JADX INFO: renamed from: lambda$parsingState$5$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m784lambda$parsingState$5$comddinformadversserverecoEcoServer() {
        this.devices.terminal.control.viewVoltage();
    }

    /* JADX INFO: renamed from: lambda$parsingState$6$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m785lambda$parsingState$6$comddinformadversserverecoEcoServer() {
        this.devices.terminal.control.viewFaultCode();
    }

    /* JADX INFO: renamed from: lambda$parsingState$7$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m786lambda$parsingState$7$comddinformadversserverecoEcoServer() {
        this.devices.terminal.control.viewTemperatureFix();
    }

    /* JADX INFO: renamed from: lambda$parsingState$8$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m787lambda$parsingState$8$comddinformadversserverecoEcoServer(int i, int i2) {
        Log.i(TAG, "FastCommand setStageMode (fast): " + i + ", " + i2);
        StringBuilder sb = new StringBuilder("FastCommand isPreheater: ");
        sb.append(Control.isPreheater);
        Log.i(TAG, sb.toString());
        Log.i(TAG, "FastCommand -----------------------");
        Log.i(TAG, "FastCommand isPreheater: " + Control.isPreheater);
        this.devices.terminal.control.setStage(i, i2);
    }

    /* JADX INFO: renamed from: lambda$parsingState$9$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m788lambda$parsingState$9$comddinformadversserverecoEcoServer(int i, int i2) {
        this.devices.terminal.control.setStage(i, i2);
    }

    /* JADX INFO: renamed from: lambda$parsingState$10$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m781lambda$parsingState$10$comddinformadversserverecoEcoServer() {
        Toast.makeText(this.activity, R.string.toast_settings_saved, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingSettings(String str) {
        String str2;
        JSONObject jSONObject;
        boolean z;
        String string;
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingSettings: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "settings: " + strSubstring);
        if (strSubstring.equals("ok")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            commandReadSetup();
            Log.i(TAG, "tester1 isTransSetup ok");
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m778xa383f924();
                }
            });
            return;
        }
        if (strSubstring.equals("error")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    EcoServer.lambda$parsingSettings$14();
                }
            });
            return;
        }
        try {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Control.getSettingsState = 1;
            jSONObject = new JSONObject(strSubstring);
            try {
                jSONObject = jSONObject.getJSONObject(this.idHeater);
                Log.i(TAG, "settings, jArray: " + jSONObject.toString());
                Control.isFirstLoadTimeFromServer = true;
                long j = jSONObject.getLong("unix");
                try {
                    if (this.unix_settings != j) {
                        this.unix_settings = j;
                        int length = jSONObject.getString("version_sv_heater").split("\\.").length;
                        int i = jSONObject.getInt("type");
                        if (i != -1) {
                            this.devices.terminal.deviceType = i;
                            Control.typeDevice = this.devices.terminal.deviceType;
                            if (this.devices.terminal.control != null) {
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda26
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m779xb24e6362();
                                    }
                                });
                            }
                        }
                        int i2 = jSONObject.getInt("work_time");
                        if (i2 != 0) {
                            this.devices.terminal.work_time = i2;
                            Control.workTime = this.devices.terminal.work_time;
                        }
                        String str3 = "WHAT IS CONTROL WORK TIME: " + Control.workTime;
                        str2 = TAG;
                        try {
                            Log.i(str2, str3);
                            if (jSONObject.getInt("unlimited_time") == 1) {
                                this.devices.terminal.work_time = 65535;
                                Control.workTime = 65535;
                            }
                            this.devices.terminal.eco_mode = jSONObject.getInt("eco_mode");
                            this.devices.terminal.warmup_mode = jSONObject.getInt("warming_mode");
                            this.devices.terminal.air_mode = jSONObject.getInt("air_mode");
                            Terminal.valueSetpointPreheater = jSONObject.getInt("set_preheater");
                            Terminal.valueSetpointWarming = jSONObject.getInt("set_warming");
                            Terminal.valueSetpointAir = jSONObject.getInt("set_air");
                            Terminal.valueSetpointPower = jSONObject.getInt("set_power");
                            Terminal.valueSetpointVentilation = jSONObject.getInt("set_ventilation");
                            if (this.devices.terminal.control.timerNoStatus == 0 && !this.devices.terminal.control.isChange_1) {
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda27
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m780xb9b39881();
                                    }
                                });
                            }
                            this.devices.terminal.vent_in_standby = jSONObject.getInt("ventilation_wait");
                            if (jSONObject.getInt("relay") == 0) {
                                this.devices.terminal.furnace_on = 1;
                            } else {
                                this.devices.terminal.furnace_on = 0;
                            }
                            this.devices.terminal.furnace_setpoint = jSONObject.getInt("set_relay");
                            if (jSONObject.getInt("pump_on_wait") == 0) {
                                this.devices.terminal.pump_in_standby = 1;
                            } else {
                                this.devices.terminal.pump_in_standby = 0;
                            }
                            this.devices.terminal.pump_on_engine = jSONObject.getInt("pump_on_engine");
                            if (jSONObject.getInt("signaling_in") == 0) {
                                this.devices.terminal.signaling_on = 1;
                            } else {
                                this.devices.terminal.signaling_on = 0;
                            }
                            this.devices.terminal.engine_on = jSONObject.getInt("engine_in");
                            this.devices.terminal.versionPanel = jSONObject.getString("version_sv_panel");
                            if (isValidDrawerPosition(this.devices.listDrawerPosition)) {
                                this.devices.listDrawer.get(this.devices.listDrawerPosition).modemVersion = jSONObject.getString("version_sv_modem");
                            }
                            Devices devices = this.devices;
                            devices.addSetupActivity(Intents.INTENT_WORK_TIME, devices.terminal.work_time);
                            Devices devices2 = this.devices;
                            devices2.addSetupActivity(Intents.INTENT_ECO_MODE, devices2.terminal.eco_mode);
                            Devices devices3 = this.devices;
                            devices3.addSetupActivity(Intents.INTENT_WARM_UP_MODE, devices3.terminal.warmup_mode);
                            Devices devices4 = this.devices;
                            devices4.addSetupActivity("AIR_MODE", devices4.terminal.air_mode);
                            this.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, Terminal.valueSetpointPreheater);
                            this.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, Terminal.valueSetpointWarming);
                            this.devices.addSetupActivity(Intents.INTENT_AIR_SETPOINT, Terminal.valueSetpointAir);
                            this.devices.addSetupActivity(Intents.INTENT_AIR_POWER, Terminal.valueSetpointPower);
                            this.devices.addSetupActivity(Intents.INTENT_AIR_VENTILATION, Terminal.valueSetpointVentilation);
                            Devices devices5 = this.devices;
                            devices5.addSetupActivity(Intents.INTENT_VENT_IN_STANDBY, devices5.terminal.vent_in_standby);
                            Devices devices6 = this.devices;
                            devices6.addSetupActivity(Intents.INTENT_FURNACE_ON, devices6.terminal.furnace_on);
                            Devices devices7 = this.devices;
                            devices7.addSetupActivity(Intents.INTENT_FURNACE_SETPOINT, devices7.terminal.furnace_setpoint);
                            Devices devices8 = this.devices;
                            devices8.addSetupActivity(Intents.INTENT_PUMP_IN_STANDBY, devices8.terminal.pump_in_standby);
                            Devices devices9 = this.devices;
                            devices9.addSetupActivity(Intents.INTENT_PUMP_ON_ENGINE, devices9.terminal.pump_on_engine);
                            Devices devices10 = this.devices;
                            devices10.addSetupActivity(Intents.INTENT_SIGNALING_ON, devices10.terminal.signaling_on);
                            Devices devices11 = this.devices;
                            devices11.addSetupActivity(Intents.INTENT_ENGINE_ON, devices11.terminal.engine_on);
                            this.devices.addSetupActivity("VERSION_HEATER", jSONObject.getString("version_sv_heater"));
                            Devices devices12 = this.devices;
                            devices12.addSetupActivity("VERSION_PANEL", devices12.terminal.versionPanel);
                            this.devices.addSetupActivity(Intents.INTENT_VERSION_MODEM, jSONObject.getString("version_sv_modem"));
                            String[] strArrSplit = jSONObject.getString("version_sv_heater").split("\\.");
                            if (strArrSplit.length > 8) {
                                string = strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2] + "." + strArrSplit[3] + " (" + strArrSplit[5] + "." + strArrSplit[6] + "." + strArrSplit[7] + "." + strArrSplit[8] + ")";
                            } else if (strArrSplit.length == 4) {
                                string = strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2] + "." + strArrSplit[3];
                                Log.i(str2, "versionHeaterFromServer check == 4");
                            } else {
                                string = jSONObject.getString("version_sv_heater");
                                Log.i(str2, "versionHeaterFromServer check else");
                            }
                            Control.globalVersionHeater = string;
                            if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false)) {
                                Control.globalVersionPanel = jSONObject.getString("version_sv_panel");
                            }
                            Control.globalVersionModem = jSONObject.getString("version_sv_modem");
                            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                            intent.putExtra("TIMEZONE", jSONObject.getString("time_zone"));
                            intent.putExtra("IS_READ_TIMEZONE", true);
                            this.activity.sendBroadcast(intent);
                            Intent intent2 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                            intent2.putExtra(Intents.INTENT_VERSION_MODEM, jSONObject.getString("version_sv_modem"));
                            this.activity.sendBroadcast(intent2);
                            this.devices.terminal.deviceType = this.devices.versionToTypeDevice(jSONObject.getString("version_sv_heater"));
                            if (this.devices.terminal.deviceType == 0) {
                                Control.isPreheater = false;
                            } else if (this.devices.terminal.deviceType == 1 || this.devices.terminal.deviceType == 2) {
                                Control.isPreheater = true;
                            }
                            if (this.devices.terminal.control != null) {
                                this.devices.terminal.control.setViewPreheater(Control.isPreheater);
                            }
                            Devices devices13 = this.devices;
                            if (devices13 != null && devices13.terminal != null && this.devices.terminal.control != null) {
                                this.devices.terminal.control.viewAsTypeDevice(this.devices.terminal.deviceType);
                            }
                            Control.typeDevice = this.devices.terminal.deviceType;
                            String string2 = jSONObject.getString("version_sv_heater");
                            Log.i(str2, "versionHeater:" + string2);
                            String[] strArrSplit2 = string2.split("\\.");
                            if (strArrSplit2.length < 5) {
                                Control.is14Tc10Mosfet = false;
                                Control.is14TcMiniMosfet = false;
                                Log.w(str2, "version array too short for Mosfet check, length=" + strArrSplit2.length);
                            } else if (strArrSplit2[0].equals("10") && strArrSplit2[2].equals("15") && strArrSplit2[4].equals("255")) {
                                Control.is14Tc10Mosfet = true;
                                Control.is14TcMiniMosfet = false;
                            } else if (strArrSplit2[0].equals("10") && strArrSplit2[2].equals("16") && strArrSplit2[4].equals("255")) {
                                Control.is14Tc10Mosfet = false;
                                Control.is14TcMiniMosfet = true;
                            } else {
                                Control.is14Tc10Mosfet = false;
                                Control.is14TcMiniMosfet = false;
                            }
                            if (strArrSplit2.length >= 1 && strArrSplit2[0].equals("34")) {
                                Control.isBinar10 = true;
                            }
                            if (!Control.isPreheater || Control.isSliderTime) {
                                Control.isSliderTime = Control.isPreheater;
                            } else {
                                Control.isSliderTime = true;
                                if (!Control.isCurrentTime) {
                                    this.devices.terminal.slider.setPositionTime(Control.workTime, "Server1");
                                }
                            }
                            z = false;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (jSONObject == null) {
                                Log.i(str2, "settings, формат JSON не соответствует");
                                return;
                            }
                            Log.e(str2, "settings, exception: " + e);
                            return;
                        }
                    } else {
                        str2 = TAG;
                        z = false;
                    }
                    Control.firstLoadSettings = z;
                    Control.isFirstLoadTimeFromServer = z;
                } catch (Exception e2) {
                    e = e2;
                    str2 = TAG;
                }
            } catch (Exception e3) {
                e = e3;
                str2 = TAG;
            }
        } catch (Exception e4) {
            e = e4;
            str2 = TAG;
            jSONObject = null;
        }
    }

    /* JADX INFO: renamed from: lambda$parsingSettings$13$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m778xa383f924() {
        Toast.makeText(this.activity, R.string.toast_settings_saved, 0).show();
        Log.i(TAG, "CHECK DUPLICATE TOAST 2");
    }

    /* JADX INFO: renamed from: lambda$parsingSettings$15$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m779xb24e6362() {
        this.devices.terminal.control.viewAsTypeDevice(this.devices.terminal.deviceType);
    }

    /* JADX INFO: renamed from: lambda$parsingSettings$16$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m780xb9b39881() {
        if (Control.isCurrentTime) {
            return;
        }
        if (!Control.isSliderTime) {
            if (Control.isPreheater) {
                if (!Control.isWarmingUp) {
                    Control.tempDefined = Terminal.valueSetpointPreheater;
                    this.devices.terminal.slider.setPosition(Control.tempDefined);
                    return;
                } else {
                    Control.tempDefined = Terminal.valueSetpointWarming;
                    this.devices.terminal.slider.setPosition(Control.tempDefined);
                    return;
                }
            }
            if (Control.stage == 5) {
                Control.tempDefined = Terminal.valueSetpointVentilation;
                this.devices.terminal.slider.setPosition(Control.tempDefined);
                return;
            } else if (Control.workBy == 3) {
                Control.tempDefined = Terminal.valueSetpointPower;
                this.devices.terminal.slider.setPosition(Control.tempDefined);
                return;
            } else {
                Control.tempDefined = Terminal.valueSetpointAir;
                this.devices.terminal.slider.setPosition(Control.tempDefined);
                return;
            }
        }
        this.devices.terminal.slider.setPositionTime(Control.workTime, "Server2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingPhones(String str) {
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingPhones: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "phones: " + strSubstring);
        if (strSubstring.equals("ok")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            commandReadPhones();
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    EcoServer.lambda$parsingPhones$17();
                }
            });
            return;
        }
        if (strSubstring.equals("phones error")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    EcoServer.lambda$parsingPhones$18();
                }
            });
            return;
        }
        JSONObject jSONObject = null;
        try {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Control.getPhonesState = 1;
            JSONObject jSONObject2 = new JSONObject(strSubstring);
            try {
                jSONObject = jSONObject2.getJSONObject(this.idHeater);
                Log.i(TAG, "phones, jArray: " + jSONObject.toString());
                long j = jSONObject.getLong("unix");
                if (this.unix_settings != j) {
                    this.unix_settings = j;
                    this.devices.terminal.phones[1] = jSONObject.getString("phone1");
                    this.devices.terminal.phones[2] = jSONObject.getString("phone2");
                    this.devices.terminal.phones[3] = jSONObject.getString("phone3");
                    this.devices.terminal.phones[4] = jSONObject.getString("phone4");
                    this.devices.terminal.phones[5] = jSONObject.getString("phone5");
                    this.devices.terminal.phones[6] = jSONObject.getString("phone_balance");
                    Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                    intent.putExtra("TEXT_PHONE_1", this.devices.terminal.phones[1]);
                    intent.putExtra("TEXT_PHONE_2", this.devices.terminal.phones[2]);
                    intent.putExtra("TEXT_PHONE_3", this.devices.terminal.phones[3]);
                    intent.putExtra("TEXT_PHONE_4", this.devices.terminal.phones[4]);
                    intent.putExtra("TEXT_PHONE_5", this.devices.terminal.phones[5]);
                    intent.putExtra("TEXT_PHONE_BALANCE", this.devices.terminal.phones[6]);
                    intent.putExtra("TEXT_PHONES_READ", 1);
                    Log.i(TAG, "Command12Fix: 7");
                    this.activity.sendBroadcast(intent);
                    return;
                }
                return;
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        if (jSONObject == null) {
            Log.i(TAG, "phones, формат JSON не соответствует");
            return;
        }
        Log.e(TAG, "phones, exception: " + e);
    }

    static /* synthetic */ void lambda$parsingPhones$17() {
        if (Control.showSuccessSaved) {
            Log.i(TAG, "CHECK DUPLICATE TOAST 1");
            Control.showSuccessSaved = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingTimers(String str) {
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingTimers: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "timers: " + strSubstring);
        if (strSubstring.equals("ok")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            commandReadTimers();
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m789lambda$parsingTimers$19$comddinformadversserverecoEcoServer();
                }
            });
            return;
        }
        if (strSubstring.equals("error")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    EcoServer.lambda$parsingTimers$20();
                }
            });
            return;
        }
        JSONObject jSONObject = null;
        try {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Control.getTimersState = 1;
            JSONObject jSONObject2 = new JSONObject(strSubstring);
            try {
                jSONObject = jSONObject2.getJSONObject(this.idHeater);
                Log.i(TAG, "timers, jArray: " + jSONObject.toString());
                long j = jSONObject.getLong("unix");
                if (this.unix_timers != j) {
                    this.unix_timers = j;
                    this.devices.terminal.timer1_on = jSONObject.getInt("timer1_mode");
                    int i = jSONObject.getInt("timer1_time");
                    this.devices.terminal.timer1_hour = i / 60;
                    this.devices.terminal.timer1_minute = i % 60;
                    this.devices.terminal.timer1_day = jSONObject.getInt("timer1_week");
                    this.devices.terminal.timer2_on = jSONObject.getInt("timer2_mode");
                    int i2 = jSONObject.getInt("timer2_time");
                    this.devices.terminal.timer2_hour = i2 / 60;
                    this.devices.terminal.timer2_minute = i2 % 60;
                    this.devices.terminal.timer2_day = jSONObject.getInt("timer2_week");
                    this.devices.terminal.timer3_on = jSONObject.getInt("timer3_mode");
                    int i3 = jSONObject.getInt("timer3_time");
                    this.devices.terminal.timer3_hour = i3 / 60;
                    this.devices.terminal.timer3_minute = i3 % 60;
                    this.devices.terminal.timer3_day = jSONObject.getInt("timer3_week");
                    this.devices.terminal.timers_unlimited = jSONObject.getInt("set_work_unlimited");
                    Devices devices = this.devices;
                    devices.addTimersActivity(Intents.INTENT_TIMER_1_ON, devices.terminal.timer1_on, TAG);
                    Devices devices2 = this.devices;
                    devices2.addTimersActivity(Intents.INTENT_TIMER_1_HOUR, devices2.terminal.timer1_hour, TAG);
                    Devices devices3 = this.devices;
                    devices3.addTimersActivity(Intents.INTENT_TIMER_1_MINUTE, devices3.terminal.timer1_minute, TAG);
                    Devices devices4 = this.devices;
                    devices4.addTimersActivity(Intents.INTENT_TIMER_1_DAY, devices4.terminal.timer1_day, TAG);
                    Devices devices5 = this.devices;
                    devices5.addTimersActivity(Intents.INTENT_TIMER_2_ON, devices5.terminal.timer2_on, TAG);
                    Devices devices6 = this.devices;
                    devices6.addTimersActivity(Intents.INTENT_TIMER_2_HOUR, devices6.terminal.timer2_hour, TAG);
                    Devices devices7 = this.devices;
                    devices7.addTimersActivity(Intents.INTENT_TIMER_2_MINUTE, devices7.terminal.timer2_minute, TAG);
                    Devices devices8 = this.devices;
                    devices8.addTimersActivity(Intents.INTENT_TIMER_2_DAY, devices8.terminal.timer2_day, TAG);
                    Devices devices9 = this.devices;
                    devices9.addTimersActivity(Intents.INTENT_TIMER_3_ON, devices9.terminal.timer3_on, TAG);
                    Devices devices10 = this.devices;
                    devices10.addTimersActivity(Intents.INTENT_TIMER_3_HOUR, devices10.terminal.timer3_hour, TAG);
                    Devices devices11 = this.devices;
                    devices11.addTimersActivity(Intents.INTENT_TIMER_3_MINUTE, devices11.terminal.timer3_minute, TAG);
                    Devices devices12 = this.devices;
                    devices12.addTimersActivity(Intents.INTENT_TIMER_3_DAY, devices12.terminal.timer3_day, TAG);
                    Devices devices13 = this.devices;
                    devices13.addTimersActivity(Intents.INTENT_TIMERS_UNLIMITED, devices13.terminal.timers_unlimited, TAG);
                    Control.timer1On = this.devices.terminal.timer1_on;
                    Control.timer1Hour = this.devices.terminal.timer1_hour;
                    Control.timer1Minute = this.devices.terminal.timer1_minute;
                    Control.timer1Day = this.devices.terminal.timer1_day;
                    Control.timer2On = this.devices.terminal.timer2_on;
                    Control.timer2Hour = this.devices.terminal.timer2_hour;
                    Control.timer2Minute = this.devices.terminal.timer2_minute;
                    Control.timer2Day = this.devices.terminal.timer2_day;
                    Control.timer3On = this.devices.terminal.timer3_on;
                    Control.timer3Hour = this.devices.terminal.timer3_hour;
                    Control.timer3Minute = this.devices.terminal.timer3_minute;
                    Control.timer3Day = this.devices.terminal.timer3_day;
                    Control.timersUnlimited = this.devices.terminal.timers_unlimited;
                    return;
                }
                return;
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        e.printStackTrace();
        if (jSONObject == null) {
            Log.i(TAG, "timers, формат JSON не соответствует");
            return;
        }
        Log.e(TAG, "timers, exception: " + jSONObject);
    }

    /* JADX INFO: renamed from: lambda$parsingTimers$19$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m789lambda$parsingTimers$19$comddinformadversserverecoEcoServer() {
        Toast.makeText(this.activity, R.string.toast_timers_saved, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingHistory(String str) {
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingHistory: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "event_history: " + strSubstring);
        if (strSubstring.equals("ok")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Log.i(TAG, "setCommandEraseStory");
            this.devices.terminal.storyList.clear();
            if (isValidDrawerPosition(this.devices.listDrawerPosition) && this.devices.listDrawer.get(this.devices.listDrawerPosition).type == 2) {
                this.devices.terminal.setCommandEraseStory();
                return;
            }
            return;
        }
        if (strSubstring.equals("error")) {
            return;
        }
        this.isData = false;
        this.codeData = 0;
        this.counterFault = 0;
        resetHandlerData();
        Control.getHistoryState = 1;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(strSubstring);
            try {
                JSONArray jSONArray = jSONObject2.getJSONArray(this.idHeater);
                this.countLastStory = jSONArray.length();
                Log.i(TAG, "event_history, countLastStory:" + this.countLastStory);
                this.storyLastUnix = this.storyEndUnix;
                Log.i(TAG, "ServerStory idSelectedDevice:" + this.devices.getIdSelectedDevice());
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.devices.getIdSelectedDevice(), 0);
                for (int i = 0; i < jSONArray.length(); i++) {
                    long j = jSONArray.getJSONObject(i).getLong("unix");
                    int i2 = jSONArray.getJSONObject(i).getInt("code");
                    long rawOffset = TimeZone.getDefault().getRawOffset();
                    long j2 = j - (rawOffset / 1000);
                    long j3 = 1000 * j2;
                    Log.i(TAG, "event_history, unix: " + j2 + ", code: " + i2 + ", time:" + new Date(j3).toString());
                    if (i2 > 255) {
                        i2 = (i2 & 255) + ((65280 & i2) >> 8);
                    }
                    if (i2 > 0) {
                        StoryActivity.newProtocolStoryToPreferences(sharedPreferences, (int) j2, i2);
                    }
                    Date date = new Date(j3 - rawOffset);
                    Log.i(TAG, "event_history array[" + i + "]=" + date.toString() + ":" + i2);
                    Calendar.getInstance().setTime(date);
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_VIEW_STORY, true);
                this.activity.sendBroadcast(intent);
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "event_history, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "event_history, exception: " + jSONObject + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingGraphs(String str) {
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingGraphs: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "vt_graphs: " + strSubstring);
        if (strSubstring.equals("ok")) {
            this.isData = false;
            this.codeData = 0;
            this.counterFault = 0;
            resetHandlerData();
            Log.i(TAG, "setCommandEraseGraph");
            this.devices.terminal.graphList.clear();
            if (isValidDrawerPosition(this.devices.listDrawerPosition) && this.devices.listDrawer.get(this.devices.listDrawerPosition).type == 2) {
                this.devices.terminal.setCommandEraseGraph();
            }
            this.devices.terminal.indexGraphArray = 0;
            return;
        }
        if (strSubstring.equals("error")) {
            return;
        }
        this.isData = false;
        this.codeData = 0;
        this.counterFault = 0;
        resetHandlerData();
        Control.getGraphsState = 1;
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(strSubstring);
            try {
                JSONArray jSONArray = jSONObject2.getJSONArray(this.idHeater);
                this.countLastGraph = jSONArray.length();
                Log.i(TAG, "vt_graphs, countLastGraph:" + this.countLastGraph);
                this.graphLastUnix = this.graphEndUnix;
                for (int i = 0; i < jSONArray.length(); i++) {
                    int i2 = jSONArray.getJSONObject(i).getInt("unix");
                    int i3 = jSONArray.getJSONObject(i).getInt("voltage");
                    int i4 = jSONArray.getJSONObject(i).getInt("temp1");
                    int i5 = jSONArray.getJSONObject(i).getInt("temp2");
                    if (i4 > 127) {
                        i4 += InputDeviceCompat.SOURCE_ANY;
                    }
                    if (i5 > 127) {
                        i5 += InputDeviceCompat.SOURCE_ANY;
                    }
                    Log.i(TAG, "vt_graphs, unix: " + i2 + ", voltage: " + i3 + ", temp1: " + i4 + ", temp2: " + i5);
                    long j = (long) i2;
                    Date date = new Date((1000 * j) - ((long) TimeZone.getDefault().getRawOffset()));
                    Log.i(TAG, "Read from server Graph array[" + i + "]=" + date.toString() + ":" + i3);
                    Calendar.getInstance().setTime(date);
                    AnalyticsActivity.newProtocolGraphToPreferences(this.activity.getSharedPreferences(this.devices.getIdSelectedDevice(), 0), j, (float) i3, i4, i5);
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_REVIEW_GRAPH, true);
                this.activity.sendBroadcast(intent);
            } catch (Exception e) {
                e = e;
                jSONObject = jSONObject2;
                e.printStackTrace();
                if (jSONObject == null) {
                    Log.i(TAG, "vt_graphs, формат JSON не соответствует");
                    return;
                }
                Log.e(TAG, "vt_graphs, exception: " + e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parsingAssets(String str) {
        if (str == null || str.length() < 2) {
            Log.e(TAG, "parsingAssets: str is null or too short");
            return;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        Log.i(TAG, "assets: " + strSubstring);
        if (strSubstring.equals("ok")) {
            return;
        }
        if (strSubstring.equals("error")) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    EcoServer.lambda$parsingAssets$21();
                }
            });
            return;
        }
        Intent intent = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
        intent.putExtra("firmware_json", strSubstring);
        this.activity.sendBroadcast(intent);
    }

    public void close() {
        BroadcastReceiver broadcastReceiver;
        resetHandlerCommand();
        resetHandlerData();
        Activity activity = this.activity;
        if (activity == null || (broadcastReceiver = this.br) == null) {
            return;
        }
        try {
            activity.unregisterReceiver(broadcastReceiver);
        } catch (Exception e) {
            e.printStackTrace();
            Log.i(TAG, "server, close exception:" + e);
        }
    }

    private boolean checkPhones() {
        boolean z;
        if (this.devices.terminal.phones[0] == null) {
            Log.e(TAG, "checkPhones: phones[0] is null");
            return false;
        }
        int i = 1;
        while (true) {
            if (i > 5) {
                z = false;
                break;
            }
            if (this.devices.terminal.phones[i] != null && this.devices.terminal.phones[i].equals(this.devices.terminal.phones[0])) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            return false;
        }
        for (int i2 = 1; i2 <= 5; i2++) {
            if (this.devices.terminal.phones[i2] == null || this.devices.terminal.phones[i2].length() < 1) {
                this.devices.terminal.phones[i2] = this.devices.terminal.phones[0];
                z = true;
                break;
            }
        }
        if (!z) {
            int i3 = 1;
            while (i3 <= 4) {
                int i4 = i3 + 1;
                this.devices.terminal.phones[i3] = this.devices.terminal.phones[i4];
                i3 = i4;
            }
            this.devices.terminal.phones[5] = this.devices.terminal.phones[0];
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getGraph() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8 && this.idHeater.length() < 13) {
            if (Control.globalIsOnlineBle) {
                return false;
            }
            new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m774lambda$getGraph$22$comddinformadversserverecoEcoServer();
                }
            }).start();
            return true;
        }
        Log.e(TAG, "getGraph fault, idHeater:" + this.idHeater);
        return false;
    }

    /* JADX INFO: renamed from: lambda$getGraph$22$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m774lambda$getGraph$22$comddinformadversserverecoEcoServer() {
        int rawOffset = TimeZone.getDefault().getRawOffset();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        long j = rawOffset;
        long timeInMillis = ((calendar.getTimeInMillis() + j) - 86400000) / 1000;
        long timeInMillis2 = ((calendar.getTimeInMillis() + j) - 604800000) / 1000;
        long timeInMillis3 = ((calendar.getTimeInMillis() + j) - 604800000) / 1000;
        long j2 = timeInMillis3 * 1000;
        Log.i(TAG, "getGraph, unixStart1:" + new Date(j2).toString());
        this.isGraphLastUnix = this.graphLastUnix > timeInMillis2;
        Log.i(TAG, "getGraph, interval date unixStart:" + new Date(j2).toString());
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 23, 59, 59);
        long timeInMillis4 = ((calendar.getTimeInMillis() + j) + 86400000) / 1000;
        Log.i(TAG, "getGraph, interval date unixEnd:" + new Date(timeInMillis4 * 1000).toString());
        this.graphEndUnix = timeInMillis4;
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.idHeater == null) {
            return;
        }
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", this.devices.terminal.idHeater).execute("unix_start", Long.toString(timeInMillis3), "unix_end", Long.toString(timeInMillis4));
    }

    public boolean setGraphs(ArrayList<Terminal.GraphList> arrayList) {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            Log.i(TAG, "setGraphs, idHeater:" + this.idHeater + ", voltage:" + arrayList.get(i).voltage + ", temp1:" + arrayList.get(i).temp1 + ", temp2:" + arrayList.get(i).temp2);
            new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", this.idHeater).execute("unix", Long.toString(arrayList.get(i).unix), "voltage", Long.toString(arrayList.get(i).voltage), "temp1", Long.toString(arrayList.get(i).temp1), "temp2", Long.toString(arrayList.get(i).temp2));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getStory() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m777lambda$getStory$23$comddinformadversserverecoEcoServer();
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getStory$23$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m777lambda$getStory$23$comddinformadversserverecoEcoServer() {
        int rawOffset = TimeZone.getDefault().getRawOffset();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 0, 0, 0);
        long j = rawOffset;
        long timeInMillis = ((calendar.getTimeInMillis() + j) - 86400000) / 1000;
        long timeInMillis2 = ((calendar.getTimeInMillis() + j) - 259200000) / 1000;
        long timeInMillis3 = ((calendar.getTimeInMillis() + j) - 7776000000L) / 1000;
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences(this.devices.getIdSelectedDevice(), 0);
        for (int i = 0; i < 8192; i++) {
            long j2 = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i, -1L);
            if (j2 > timeInMillis3) {
                timeInMillis3 = j2;
            }
        }
        long j3 = this.storyLastUnix;
        this.isStoryLastUnix = j3 > timeInMillis2;
        if (j3 != 0 && j3 < timeInMillis && timeInMillis3 < j3) {
            Log.i(TAG, "getStory(event_history), storyLastUnix:" + this.storyLastUnix);
            this.storyLastUnix = 0L;
            timeInMillis3 = j3;
        }
        String string = new Date(this.storyLastUnix * 1000).toString();
        String string2 = new Date(timeInMillis * 1000).toString();
        long j4 = timeInMillis3 * 1000;
        String string3 = new Date(j4).toString();
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 storyLastUnix:" + string + ", now:" + string2);
        StringBuilder sb = new StringBuilder("getStory(");
        sb.append(this.idHeater);
        sb.append("), TESTER_15 isStoryLastUnix:");
        sb.append(this.isStoryLastUnix);
        Log.i(TAG, sb.toString());
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 unixStart:" + string3);
        Log.i(TAG, "getStory(" + this.idHeater + "), unixStart:" + new Date(j4).toString());
        long j5 = 7776000 + timeInMillis3;
        this.storyEndUnix = j5;
        if (this.isStoryLastUnix) {
            j5 = 259200 + timeInMillis3;
        }
        Log.i(TAG, "getStory(" + this.idHeater + "), TESTER_15 unixEnd:" + new Date(1000 * j5).toString());
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.idHeater == null) {
            return;
        }
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STORY_ENDPOINT, "parameters", this.devices.terminal.idHeater).execute("unix_start", Long.toString(timeInMillis3), "unix_end", Long.toString(j5));
        Log.i(TAG, "getStory(event_history), unix_start:" + timeInMillis3 + ", unix_end:" + j5);
    }

    public boolean setStory(ArrayList<Terminal.StoryList> arrayList) {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STORY_ENDPOINT, "parameters", this.idHeater);
            if (arrayList.size() > i) {
                mysqlActivity.execute("unix", Long.toString(arrayList.get(i).unix), "code", Long.toString(arrayList.get(i).code));
            }
        }
        return true;
    }

    public boolean getParameters() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m775lambda$getParameters$24$comddinformadversserverecoEcoServer();
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getParameters$24$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m775lambda$getParameters$24$comddinformadversserverecoEcoServer() {
        MysqlActivity mysqlActivity = this.mysql_activity;
        if (mysqlActivity != null) {
            mysqlActivity.cancel(true);
        }
        if (this.devices.terminal.idHeater != null) {
            MysqlActivity mysqlActivity2 = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STATE_ENDPOINT, "parameters", this.devices.terminal.idHeater);
            this.mysql_activity = mysqlActivity2;
            mysqlActivity2.execute(new String[0]);
            Log.i(TAG, "getParameters for: " + this.idHeater);
        }
    }

    public boolean getParameters(final String str) {
        if (this.idHeater == null || str == null || str.length() < 8 || str.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m776lambda$getParameters$25$comddinformadversserverecoEcoServer(str);
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getParameters$25$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m776lambda$getParameters$25$comddinformadversserverecoEcoServer(String str) {
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STATE_ENDPOINT, "parameters", str).execute(new String[0]);
        Log.i(TAG, "getParameters for: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setParameters() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8 && this.idHeater.length() < 13) {
            if (Control.globalIsOnlineBle) {
                return false;
            }
            new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m792lambda$setParameters$26$comddinformadversserverecoEcoServer();
                }
            }).start();
            return true;
        }
        Log.e(TAG, "setCommand fault, idHeater:" + this.idHeater);
        return false;
    }

    /* JADX INFO: renamed from: lambda$setParameters$26$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m792lambda$setParameters$26$comddinformadversserverecoEcoServer() {
        if (this.devices.terminal.idHeater != null) {
            long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
            Long lValueOf = Long.valueOf(timeInMillis);
            MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STATE_ENDPOINT, "parameters", this.idHeater);
            this.mysql_activity = mysqlActivity;
            lValueOf.getClass();
            mysqlActivity.execute("unix", Long.toString(timeInMillis), "work_time", "20", "voltage", "123", "temp1", "21", "temp2", "22", "stage", "1", "mode", "0", "error_code", "0", "command", "100", "level_gsm", "-113", "warming_up", "0");
            Log.i(TAG, "setParameters, current_state: ");
        }
    }

    public void addCommand(int i) {
        if (isValidDrawerPosition(this.devices.listDrawerPosition)) {
            this.devices.listDrawer.get(this.devices.listDrawerPosition).command |= i;
            this.lastCommand = i;
            this.counterCommand = 10;
        }
    }

    private void addCommand(int i, int i2) {
        if (isValidDrawerPosition(i2)) {
            this.devices.listDrawer.get(i2).command |= i;
            this.lastCommand = i;
            this.counterCommand = 10;
        }
    }

    public boolean setCommand(final int i) {
        String str = this.idHeater;
        if (str != null && str.length() >= 8 && this.idHeater.length() < 13) {
            if (!isValidDrawerPosition(this.devices.listDrawerPosition) || !this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
                return false;
            }
            new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m790lambda$setCommand$27$comddinformadversserverecoEcoServer(i);
                }
            }).start();
            return true;
        }
        Log.e(TAG, "setCommand fault, idHeater:" + this.idHeater);
        return false;
    }

    /* JADX INFO: renamed from: lambda$setCommand$27$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m790lambda$setCommand$27$comddinformadversserverecoEcoServer(int i) {
        if (this.devices.terminal.idHeater != null) {
            Long.valueOf(Calendar.getInstance().getTimeInMillis() / 1000);
            new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STATE_ENDPOINT, "parameters", this.devices.terminal.idHeater).execute("command", Integer.toString(i));
            Log.i(TAG, "setCommand: " + i);
            this.lastCommand = i;
            this.counterCommand = 10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setCommand(final int i, final String str) {
        if (this.idHeater == null) {
            return false;
        }
        if (str != null && str.length() >= 8 && str.length() < 13) {
            if (isValidDrawerPosition(this.devices.listDrawerPosition) && this.devices.listDrawer.get(this.devices.listDrawerPosition).isOnlineWeb) {
                new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m791lambda$setCommand$28$comddinformadversserverecoEcoServer(str, i);
                    }
                }).start();
                return true;
            }
        } else {
            Log.e(TAG, "setCommand fault, idHeater:" + this.idHeater);
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$setCommand$28$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m791lambda$setCommand$28$comddinformadversserverecoEcoServer(String str, int i) {
        Long.valueOf(Calendar.getInstance().getTimeInMillis() / 1000);
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_STATE_ENDPOINT, "parameters", str).execute("command", Integer.toString(i));
        Log.i(TAG, "setCommand: " + i);
    }

    public boolean getSettings() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8 && this.idHeater.length() < 13) {
            if (!Control.globalIsOnlineBle) {
                new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater).execute(new String[0]);
                Log.i(TAG, "getSettings for: " + this.idHeater);
                return true;
            }
        } else {
            Log.e(TAG, "getSettings fault, idHeater:" + this.idHeater);
        }
        return false;
    }

    public boolean loadSettings() {
        String str = this.idHeater;
        if (str != null && str.length() >= 8 && this.idHeater.length() < 13) {
            if (!Control.globalIsOnlineBle) {
                new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater).execute(new String[0]);
                Log.i(TAG, "loadSettings for: " + this.idHeater);
                return true;
            }
        } else {
            Log.e(TAG, "loadSettings fault, idHeater:" + this.idHeater);
        }
        return false;
    }

    public boolean setSettings() {
        String str;
        String str2 = this.idHeater;
        if (str2 == null || str2.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        int i = this.devices.terminal.furnace_on == 0 ? 1 : 0;
        int i2 = this.devices.terminal.pump_in_standby == 0 ? 1 : 0;
        int i3 = this.devices.terminal.signaling_on == 0 ? 1 : 0;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        Long lValueOf = Long.valueOf(timeInMillis);
        String str3 = this.devices.terminal.timezone != null ? this.devices.terminal.timezone : "3";
        if (this.devices.terminal.versionPanel == null) {
            str = "-.-.-.-";
        } else {
            str = this.devices.terminal.versionPanel;
        }
        String str4 = str;
        String str5 = this.devices.terminal.work_time == 65535 ? "1" : "0";
        MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater);
        String string = Integer.toString(this.devices.terminal.deviceType);
        String string2 = Integer.toString(this.devices.terminal.work_time);
        String string3 = Integer.toString(this.devices.terminal.eco_mode);
        String string4 = Integer.toString(this.devices.terminal.warmup_mode);
        String string5 = Integer.toString(this.devices.terminal.air_mode);
        String string6 = Integer.toString(Terminal.valueSetpointPreheater);
        String string7 = Integer.toString(Terminal.valueSetpointWarming);
        String string8 = Integer.toString(Terminal.valueSetpointAir);
        String string9 = Integer.toString(Terminal.valueSetpointPower);
        String string10 = Integer.toString(Terminal.valueSetpointVentilation);
        String string11 = Integer.toString(this.devices.terminal.vent_in_standby);
        String string12 = Integer.toString(i);
        String string13 = Integer.toString(this.devices.terminal.furnace_setpoint);
        String string14 = Integer.toString(i2);
        String string15 = Integer.toString(this.devices.terminal.pump_on_engine);
        String string16 = Integer.toString(i3);
        String string17 = Integer.toString(this.devices.terminal.engine_on);
        lValueOf.getClass();
        mysqlActivity.execute("type", string, "work_time", string2, "unlimited_time", str5, "eco_mode", string3, "warming_mode", string4, "air_mode", string5, "set_preheater", string6, "set_warming", string7, "set_air", string8, "set_power", string9, "set_ventilation", string10, "ventilation_wait", string11, "relay", string12, "set_relay", string13, "pump_on_wait", string14, "pump_on_engine", string15, "signaling_in", string16, "engine_in", string17, "version_sv_panel", str4, "time_zone", str3, "unix", Long.toString(timeInMillis));
        Log.i(TAG, "setSettings for: " + this.idHeater);
        return true;
    }

    public boolean setSettingsWithTimeZone() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        int i = this.devices.terminal.furnace_on == 0 ? 1 : 0;
        int i2 = this.devices.terminal.pump_in_standby == 0 ? 1 : 0;
        int i3 = this.devices.terminal.signaling_on == 0 ? 1 : 0;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        Long lValueOf = Long.valueOf(timeInMillis);
        String str2 = this.devices.terminal.timezone != null ? this.devices.terminal.timezone : "3";
        if (this.devices.terminal.versionPanel != null) {
            String str3 = this.devices.terminal.versionPanel;
        }
        String str4 = this.devices.terminal.work_time == 65535 ? "1" : "0";
        MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater);
        String string = Integer.toString(this.devices.terminal.deviceType);
        String string2 = Integer.toString(this.devices.terminal.work_time);
        String string3 = Integer.toString(this.devices.terminal.eco_mode);
        String string4 = Integer.toString(this.devices.terminal.warmup_mode);
        String string5 = Integer.toString(this.devices.terminal.air_mode);
        String string6 = Integer.toString(Terminal.valueSetpointPreheater);
        String string7 = Integer.toString(Terminal.valueSetpointWarming);
        String string8 = Integer.toString(Terminal.valueSetpointAir);
        String string9 = Integer.toString(Terminal.valueSetpointPower);
        String string10 = Integer.toString(Terminal.valueSetpointVentilation);
        String string11 = Integer.toString(this.devices.terminal.vent_in_standby);
        String string12 = Integer.toString(i);
        String string13 = Integer.toString(this.devices.terminal.furnace_setpoint);
        String string14 = Integer.toString(i2);
        String string15 = Integer.toString(this.devices.terminal.pump_on_engine);
        String string16 = Integer.toString(i3);
        String string17 = Integer.toString(this.devices.terminal.engine_on);
        lValueOf.getClass();
        mysqlActivity.execute("type", string, "work_time", string2, "unlimited_time", str4, "eco_mode", string3, "warming_mode", string4, "air_mode", string5, "set_preheater", string6, "set_warming", string7, "set_air", string8, "set_power", string9, "set_ventilation", string10, "ventilation_wait", string11, "relay", string12, "set_relay", string13, "pump_on_wait", string14, "pump_on_engine", string15, "signaling_in", string16, "engine_in", string17, "time_zone", str2, "unix", Long.toString(timeInMillis));
        Log.i(TAG, "setSettingsWithTimeZone for: " + this.idHeater);
        return true;
    }

    public boolean setSettings(String str) {
        String str2;
        String str3 = this.idHeater;
        if (str3 == null || str3.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        int i = this.devices.terminal.furnace_on == 0 ? 1 : 0;
        int i2 = this.devices.terminal.pump_in_standby == 0 ? 1 : 0;
        int i3 = this.devices.terminal.signaling_on == 0 ? 1 : 0;
        String str4 = this.devices.terminal.timezone != null ? this.devices.terminal.timezone : "3";
        if (this.devices.terminal.versionPanel == null) {
            str2 = "-.-.-.-";
        } else {
            str2 = this.devices.terminal.versionPanel;
        }
        String str5 = str2;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        Long lValueOf = Long.valueOf(timeInMillis);
        String str6 = this.devices.terminal.work_time == 65535 ? "1" : "0";
        MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", this.idHeater);
        String string = Integer.toString(this.devices.terminal.deviceType);
        String string2 = Integer.toString(this.devices.terminal.work_time);
        String string3 = Integer.toString(this.devices.terminal.eco_mode);
        String string4 = Integer.toString(this.devices.terminal.warmup_mode);
        String string5 = Integer.toString(this.devices.terminal.air_mode);
        String string6 = Integer.toString(Terminal.valueSetpointPreheater);
        String string7 = Integer.toString(Terminal.valueSetpointWarming);
        String string8 = Integer.toString(Terminal.valueSetpointAir);
        String string9 = Integer.toString(Terminal.valueSetpointPower);
        String string10 = Integer.toString(Terminal.valueSetpointVentilation);
        String string11 = Integer.toString(this.devices.terminal.vent_in_standby);
        String string12 = Integer.toString(i);
        String string13 = Integer.toString(this.devices.terminal.furnace_setpoint);
        String string14 = Integer.toString(i2);
        String string15 = Integer.toString(this.devices.terminal.pump_on_engine);
        String string16 = Integer.toString(i3);
        String string17 = Integer.toString(this.devices.terminal.engine_on);
        lValueOf.getClass();
        mysqlActivity.execute("type", string, "work_time", string2, "unlimited_time", str6, "eco_mode", string3, "warming_mode", string4, "air_mode", string5, "set_preheater", string6, "set_warming", string7, "set_air", string8, "set_power", string9, "set_ventilation", string10, "ventilation_wait", string11, "relay", string12, "set_relay", string13, "pump_on_wait", string14, "pump_on_engine", string15, "signaling_in", string16, "engine_in", string17, "version_sv_panel", str5, "version_sv_modem", str, "time_zone", str4, "unix", Long.toString(timeInMillis));
        Log.i(TAG, "setSettings(version modem) for: " + this.idHeater + ", modem_version:" + str);
        return true;
    }

    public boolean getPhones() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_PHONES_ENDPOINT, "parameters", this.idHeater).execute(new String[0]);
        Log.i(TAG, "getPhones for: " + this.idHeater);
        return true;
    }

    public boolean setPhones() {
        String[] strArr = new String[7];
        Log.i(TAG, "Command12Fix: 3");
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        int rawOffset = (TimeZone.getDefault().getRawOffset() / 3600) / 1000;
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        Long lValueOf = Long.valueOf(timeInMillis);
        for (int i = 1; i <= 6; i++) {
            String str2 = this.devices.terminal.phones[i];
            strArr[i] = str2;
            if (str2 != null) {
                if (str2.length() >= 5) {
                    if (strArr[i].charAt(0) == '8') {
                        strArr[i] = strArr[i].substring(1);
                        strArr[i] = "7" + strArr[i];
                    } else if (strArr[i].charAt(0) == '9') {
                        strArr[i] = "7" + strArr[i];
                    } else {
                        strArr[i].charAt(0);
                    }
                }
            } else {
                strArr[i] = "----";
            }
        }
        MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_PHONES_ENDPOINT, "parameters", this.idHeater);
        String str3 = strArr[1];
        String str4 = strArr[2];
        String str5 = strArr[3];
        String str6 = strArr[4];
        String str7 = strArr[5];
        String str8 = strArr[6];
        lValueOf.getClass();
        mysqlActivity.execute("phone1", str3, "phone2", str4, "phone3", str5, "phone4", str6, "phone5", str7, "phone_balance", str8, "unix", Long.toString(timeInMillis));
        Log.i(TAG, "setPhones for: " + this.idHeater + ", phones:" + strArr[1] + ", " + strArr[2] + ", " + strArr[3] + ", " + strArr[4] + ", " + strArr[5] + ", " + strArr[6]);
        return true;
    }

    public boolean getTimers() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_TIMERS_ENDPOINT, "parameters", this.idHeater).execute(new String[0]);
        Log.i(TAG, "getTimers");
        return true;
    }

    public boolean setTimers() {
        String str = this.idHeater;
        if (str == null || str.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis() / 1000;
        Long lValueOf = Long.valueOf(timeInMillis);
        MysqlActivity mysqlActivity = new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_TIMERS_ENDPOINT, "parameters", this.idHeater);
        String string = Integer.toString(this.devices.terminal.timer1_on);
        String string2 = Integer.toString((this.devices.terminal.timer1_hour * 60) + this.devices.terminal.timer1_minute);
        String string3 = Integer.toString(this.devices.terminal.timer1_day);
        String string4 = Integer.toString(this.devices.terminal.timer2_on);
        String string5 = Integer.toString((this.devices.terminal.timer2_hour * 60) + this.devices.terminal.timer2_minute);
        String string6 = Integer.toString(this.devices.terminal.timer2_day);
        String string7 = Integer.toString(this.devices.terminal.timer3_on);
        String string8 = Integer.toString((this.devices.terminal.timer3_hour * 60) + this.devices.terminal.timer3_minute);
        String string9 = Integer.toString(this.devices.terminal.timer3_day);
        String string10 = Integer.toString(this.devices.terminal.timers_unlimited);
        lValueOf.getClass();
        mysqlActivity.execute("timer1_mode", string, "timer1_time", string2, "timer1_week", string3, "timer2_mode", string4, "timer2_time", string5, "timer2_week", string6, "timer3_mode", string7, "timer3_time", string8, "timer3_week", string9, "set_work_unlimited", string10, "unix", Long.toString(timeInMillis));
        Log.i(TAG, "setTimers, timer1_time: " + (this.devices.terminal.timer1_hour * 60) + this.devices.terminal.timer1_minute);
        Log.i(TAG, "setTimers, timer2_time: " + (this.devices.terminal.timer2_hour * 60) + this.devices.terminal.timer2_minute);
        Log.i(TAG, "setTimers, timer3_time: " + (this.devices.terminal.timer3_hour * 60) + this.devices.terminal.timer3_minute);
        return true;
    }

    public boolean getFirmware(final String str, final int i, final int i2) {
        String str2 = this.idHeater;
        if (str2 == null || str2.length() < 8 || this.idHeater.length() >= 13 || Control.globalIsOnlineBle) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.server.eco.EcoServer$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m773lambda$getFirmware$29$comddinformadversserverecoEcoServer(str, i, i2);
            }
        }).start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$getFirmware$29$com-ddinform-advers-server-eco-EcoServer, reason: not valid java name */
    /* synthetic */ void m773lambda$getFirmware$29$comddinformadversserverecoEcoServer(String str, int i, int i2) {
        if (this.devices.terminal.idHeater != null) {
            Long.valueOf(Calendar.getInstance().getTimeInMillis() / 1000);
            new MysqlActivity(this.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_ASSETS_ENDPOINT, "firmwares", this.devices.terminal.idHeater).execute("name", str, "addr", Integer.toString(i), "len", Integer.toString(i2));
            Log.i(TAG, "getFirmware: " + str);
        }
    }

    public boolean commandStartHeater() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 1;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(1);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandStartHeaterId(String str) {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 1;
        this.counterFault = 3;
        this.commandHeaterId = str;
        setCommand(1, str);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandStartVentilation() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 2;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(2);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandStartPump() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 3;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(3);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandFinishDevice() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 4;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(4);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandFinishDeviceId(String str) {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 4;
        this.counterFault = 3;
        this.commandHeaterId = str;
        setCommand(4, str);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandReadSetup() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 10;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(10);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandReadTimers() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 11;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(11);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandReadPhones() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 12;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(12);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean commandEnterBoot() {
        if (this.isCommand) {
            return false;
        }
        this.isCommand = true;
        this.codeCommand = 6;
        this.counterFault = 3;
        this.commandHeaterId = null;
        setCommand(6);
        setHandlerCommand();
        Control.isCommandViewControl = true;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_COMMAND_VIEW_CONTROL, Control.isCommandViewControl);
        this.activity.sendBroadcast(intent);
        return true;
    }

    public boolean dataGetState() {
        if (this.isData || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 1;
        this.counterFault = 3;
        this.dataHeaterId = null;
        getParameters();
        setHandlerData();
        return true;
    }

    public boolean dataGetStateId(String str) {
        if (this.isData || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 1;
        this.counterFault = 5;
        this.dataHeaterId = str;
        getParameters(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, this.dataHeaterId));
        setHandlerData();
        return true;
    }

    public boolean dataGetStateS(String str) {
        this.isData = true;
        this.codeData = 1;
        this.counterFault = 5;
        this.dataHeaterId = str;
        getParameters(this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, this.dataHeaterId));
        setHandlerData();
        return true;
    }

    public boolean dataGetSettings() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 3;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (!Control.isSuccessGetStateSettings) {
            getSettings();
        }
        setHandlerData();
        Control.getSettingsState = 0;
        return true;
    }

    public boolean dataSetSettings() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 4;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (Control.isSettingsChanged) {
            setSettings();
        }
        setHandlerData();
        return true;
    }

    public boolean dataGetTimers() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 7;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (!Control.isSuccessGetStateTimers) {
            getTimers();
        }
        setHandlerData();
        Control.getTimersState = 0;
        return true;
    }

    public boolean dataSetTimers() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 8;
        this.counterFault = 3;
        this.dataHeaterId = null;
        Log.i(TAG, "dataSetTimers");
        if (Control.isTimersChanged) {
            setTimers();
        }
        setHandlerData();
        return true;
    }

    public boolean dataGetPhones() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 5;
        this.counterFault = 3;
        this.dataHeaterId = null;
        if (!Control.isSuccessGetStatePhones) {
            getPhones();
        }
        setHandlerData();
        Control.getPhonesState = 0;
        return true;
    }

    public boolean dataSetPhones() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 6;
        this.counterFault = 3;
        this.dataHeaterId = null;
        setPhones();
        setHandlerData();
        return true;
    }

    public boolean dataGetHistory() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 9;
        this.counterFault = 3;
        this.dataHeaterId = null;
        getStory();
        setHandlerData();
        Control.getHistoryState = 0;
        return true;
    }

    public boolean dataSetHistory(ArrayList<Terminal.StoryList> arrayList) {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 10;
        this.counterFault = 3;
        this.dataHeaterId = null;
        setStory(arrayList);
        setHandlerData();
        return true;
    }

    public boolean dataGetGraphs() {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 11;
        this.counterFault = 3;
        this.dataHeaterId = null;
        getGraph();
        setHandlerData();
        Control.getGraphsState = 0;
        return true;
    }

    public boolean dataSetGraphs(ArrayList<Terminal.GraphList> arrayList) {
        if ((this.isData && this.codeData != 1) || this.isCommand) {
            return false;
        }
        this.isData = true;
        this.codeData = 12;
        this.counterFault = 3;
        this.dataHeaterId = null;
        setGraphs(arrayList);
        setHandlerData();
        return true;
    }

    public int tryParseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
