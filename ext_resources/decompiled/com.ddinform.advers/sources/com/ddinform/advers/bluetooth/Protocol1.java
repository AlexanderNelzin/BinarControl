package com.ddinform.advers.bluetooth;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.ddinform.advers.Control;
import com.ddinform.advers.activities.settings.Setup14TCMiniActivity;
import com.ddinform.advers.activities.settings.SetupAirActivity;
import com.ddinform.advers.activities.settings.SetupBinar10Activity;
import com.ddinform.advers.activities.settings.SetupBinarActivity;
import com.ddinform.advers.activities.settings.SetupSpherosActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.timers.TimersActivity;
import com.ddinform.advers.activities.update.ble.CheckUpdateActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.log.HexLogger;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Protocol1 {
    public static final String TAG = "Protocol1";
    Terminal terminal;
    boolean isShowNoSerialNumber = true;
    boolean isAcceptedConnection = true;

    static /* synthetic */ void lambda$read$0() {
    }

    public Protocol1(Terminal terminal) {
        this.terminal = terminal;
    }

    /* JADX WARN: Code duplicated, block: B:212:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:214:0x0935  */
    /* JADX WARN: Code duplicated, block: B:216:0x093b  */
    /* JADX WARN: Code duplicated, block: B:218:0x0960  */
    /* JADX WARN: Code duplicated, block: B:221:0x0972  */
    /* JADX WARN: Code duplicated, block: B:223:0x0976  */
    /* JADX WARN: Code duplicated, block: B:225:0x099c  */
    /* JADX WARN: Code duplicated, block: B:227:0x09a0  */
    /* JADX WARN: Code duplicated, block: B:228:0x09df  */
    /* JADX WARN: Code duplicated, block: B:231:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:240:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:242:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:248:0x0add  */
    /* JADX WARN: Code duplicated, block: B:250:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:252:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:256:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:260:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:262:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:268:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:275:0x0bac  */
    /* JADX WARN: Code duplicated, block: B:277:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:283:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:287:0x0c1f  */
    /* JADX WARN: Code duplicated, block: B:289:0x0c31  */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x08fe, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:216:0x093b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:223:0x0976, please report this as an issue */
    public void read(int[] iArr) {
        String str;
        String str2;
        char c;
        String str3;
        char c2;
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr2;
        Intent intent;
        char c3;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        int i5;
        Intent intent5;
        int i6;
        byte[] bArr;
        String str4 = TAG;
        if (iArr == null || iArr.length < 20) {
            StringBuilder sb = new StringBuilder("Protocol1: buf is null or too short: ");
            sb.append(iArr != null ? Integer.valueOf(iArr.length) : "null");
            Log.w(TAG, sb.toString());
            return;
        }
        Control.isPu28Protocol1 = true;
        Control.isActualBleVersion = true;
        boolean z = Control.isCelsius;
        int i7 = Control.workBy;
        Terminal terminal = this.terminal;
        if (terminal == null || terminal.control == null) {
            return;
        }
        int i8 = iArr[0];
        char c4 = 2;
        if (i8 == 2) {
            this.terminal.control.setStatus(iArr);
        } else if (i8 == 1) {
            if (iArr[1] == 0) {
                if (!SetupAirActivity.isAction) {
                    new Intent(this.terminal.activity, (Class<?>) SetupAirActivity.class).putExtra("rx_setup_array", iArr);
                    SetupAirActivity.oldProtocolSetupToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                }
            } else {
                int i9 = iArr[2];
                if (i9 == 0) {
                    if (!SetupBinarActivity.isAction) {
                        new Intent(this.terminal.activity, (Class<?>) SetupBinarActivity.class).putExtra("rx_setup_array", iArr);
                        SetupBinarActivity.oldProtocolSetupToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                    }
                } else if (i9 == 1) {
                    if (!Setup14TCMiniActivity.isAction) {
                        new Intent(this.terminal.activity, (Class<?>) Setup14TCMiniActivity.class).putExtra("rx_setup_array", iArr);
                        Setup14TCMiniActivity.oldProtocolSetupToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                    }
                } else if (i9 == 2 && !SetupBinar10Activity.isAction) {
                    new Intent(this.terminal.activity, (Class<?>) SetupBinar10Activity.class).putExtra("rx_setup_array", iArr);
                    SetupBinar10Activity.oldProtocolSetupToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                }
            }
            if (this.terminal.devices != null) {
                if (this.terminal.devices.terminal != null && this.terminal.devices.terminal.control != null) {
                    this.terminal.devices.terminal.control.viewAsTypeDevice(this.terminal.deviceType);
                }
                if (this.terminal.devices.controlDemo != null) {
                    this.terminal.devices.controlDemo.viewAsTypeDevice(this.terminal.deviceType);
                }
            }
        } else if (i8 == 8) {
            Control.globalVersionHeater = iArr[1] + "." + iArr[2] + "." + iArr[3] + "." + iArr[4];
            Control.globalVersionPanel = iArr[5] + "." + iArr[6] + "." + iArr[7] + "." + iArr[8];
            int i10 = iArr[1];
            if (i10 == 10 && iArr[3] == 15) {
                Control.is14Tc10Mosfet = true;
                Control.is14TcMiniMosfet = false;
            } else if (i10 == 10 && iArr[3] == 16) {
                Control.is14Tc10Mosfet = false;
                Control.is14TcMiniMosfet = true;
            } else {
                Control.is14Tc10Mosfet = false;
                Control.is14TcMiniMosfet = false;
            }
            Log.i(TAG, "rx version:" + iArr[1]);
            Terminal terminal2 = this.terminal;
            terminal2.deviceType = terminal2.devices.versionToTypeDevice(Integer.valueOf(iArr[1]));
            if (this.terminal.deviceType == 0) {
                Control.isPreheater = false;
                Control.isBinar10 = false;
                SetupAirActivity.oldProtocolVersionToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
            } else {
                Control.isPreheater = true;
                if (this.terminal.deviceType == 1) {
                    Control.isBinar10 = false;
                    SetupBinarActivity.oldProtocolVersionToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                } else if (this.terminal.deviceType == 2) {
                    Control.isBinar10 = false;
                    Setup14TCMiniActivity.oldProtocolVersionToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                } else if (this.terminal.deviceType == 3) {
                    Control.isBinar10 = false;
                    SetupSpherosActivity.oldProtocolVersionToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                } else if (this.terminal.deviceType == 4) {
                    Control.isBinar10 = true;
                    SetupBinar10Activity.oldProtocolVersionToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
                }
            }
            if (this.terminal.control != null) {
                this.terminal.control.setViewPreheater(Control.isPreheater);
            }
            Control.isReadingVersionFromProtocol = true;
        }
        if ((z != Control.isCelsius || i7 != Control.workBy) && this.terminal.slider != null) {
            this.terminal.slider.reviewGrade();
        }
        if (iArr[0] == 6) {
            Log.i(TAG, "rx timers:" + iArr[1]);
            if (!TimersActivity.isAction) {
                new Intent(this.terminal.activity, (Class<?>) TimersActivity.class).putExtra("rx_timers_array", iArr);
                TimersActivity.oldProtocolTimersToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), iArr);
            }
        }
        int i11 = iArr[0];
        String str5 = Intents.MAIN_BROADCAST_ACTION;
        if (i11 == 9) {
            Log.i(TAG, "rx accept:" + iArr[1]);
            this.terminal.mBleAccept = iArr[1];
            this.terminal.mBleCancel = iArr[2];
            int[] iArr3 = new int[8];
            int i12 = 0;
            boolean z2 = false;
            while (i12 < 8) {
                char c5 = c4;
                if (iArr[i12 + 12] != 255) {
                    z2 = true;
                }
                i12++;
                c4 = c5;
            }
            c2 = c4;
            if (z2) {
                for (int i13 = 0; i13 < 8; i13++) {
                    iArr3[i13] = iArr[i13 + 12];
                    this.terminal.device_ID[i13 + 8] = iArr3[i13];
                }
                if (this.terminal.devices != null) {
                    Log.i(TAG, "KEY PU CONNECT: " + Arrays.toString(iArr3));
                    if (Arrays.toString(iArr3).equals("[255, 255, 255, 255, 0, 0, 0, 0]") || Arrays.toString(iArr3).equals("[-1, -1, -1, -1, -1, -1, -1, -1]") || Arrays.toString(iArr3).equals("[0, 0, 0, 0, 0, 0, 0, 0]") || Arrays.toString(iArr3).equals("[255, 255, 255, 255, 9, 0, 0, 10]")) {
                        Log.i(TAG, "isSaveKey wrong zero key: " + Arrays.toString(iArr3));
                    } else {
                        this.terminal.devices.saveKeyDevice(iArr3);
                        Log.i(TAG, "isSaveKey saveKeyDevice: " + Arrays.toString(iArr3));
                    }
                }
            }
            boolean z3 = (this.terminal.mBleAccept & 1) == 1;
            boolean z4 = this.terminal.mBleCancel == 1;
            c = '\b';
            Log.i(TAG, "CHECK CONNECTION DATA bleAccept: " + z3 + " AND isCancel" + z4 + " AND terminal.isCancelConnection: " + this.terminal.isCancelConnection);
            if (!z3 && !z4 && !this.terminal.isCancelConnection) {
                boolean z5 = this.terminal.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_USER_SAVED_PU_28, false);
                Log.i(TAG, "isSavedPu28: " + z5);
                if (z5) {
                    i6 = 12;
                    i = 11;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Protocol1.lambda$read$0();
                        }
                    }, 1000L);
                } else {
                    i6 = 12;
                    i = 11;
                    this.terminal.devices.setTextNameDeviceOnlineWait();
                }
                try {
                    byte[] bArr2 = new byte[20];
                    Terminal terminal3 = this.terminal;
                    bArr2[0] = 5;
                    try {
                        if (z5) {
                            try {
                                SharedPreferences sharedPreferences = terminal3.activity.getSharedPreferences("PU28", 0);
                                byte b = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_1, "1"));
                                byte b2 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_2, "2"));
                                byte b3 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_3, "3"));
                                i2 = i6;
                                try {
                                    byte b4 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_4, "4"));
                                    try {
                                        byte b5 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_5, "5"));
                                        try {
                                            byte b6 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_6, "6"));
                                            byte b7 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_7, "7"));
                                            str2 = Preferences.KEY_SELECTED_DEVICE;
                                            try {
                                                byte b8 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_ID_8, "8"));
                                                str3 = Terminal.APP_PREFERENCES;
                                                try {
                                                    byte b9 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_1, "9"));
                                                    str5 = Intents.MAIN_BROADCAST_ACTION;
                                                    byte b10 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_2, "10"));
                                                    try {
                                                        byte b11 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_3, "11"));
                                                        byte b12 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_4, "12"));
                                                        byte b13 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_5, "13"));
                                                        byte b14 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_6, "14"));
                                                        byte b15 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_7, "15"));
                                                        byte b16 = Byte.parseByte(sharedPreferences.getString(Preferences.KEY_DEVICES_PU_28_KEY_8, "16"));
                                                        int i14 = this.terminal.device_ID[8];
                                                        int i15 = this.terminal.device_ID[9];
                                                        int i16 = this.terminal.device_ID[10];
                                                        int i17 = this.terminal.device_ID[i];
                                                        int i18 = this.terminal.device_ID[i2];
                                                        int i19 = this.terminal.device_ID[13];
                                                        int i20 = this.terminal.device_ID[14];
                                                        int i21 = this.terminal.device_ID[15];
                                                        Log.d("PU28_AUTO_CONNECT", ((int) b) + "," + ((int) b2) + "," + ((int) b3) + "," + ((int) b4) + "," + ((int) b5) + "," + ((int) b6) + "," + ((int) b7) + "," + ((int) b8) + "," + ((int) b9) + "," + ((int) b10) + "," + ((int) b11) + "," + ((int) b12) + "," + ((int) b13) + "," + ((int) b14) + "," + ((int) b15) + "," + ((int) b16));
                                                        bArr2[1] = b;
                                                        bArr2[c2] = b2;
                                                        bArr2[3] = b3;
                                                        bArr2[4] = b4;
                                                        bArr2[5] = b5;
                                                        bArr2[6] = b6;
                                                        bArr2[7] = b7;
                                                        bArr2[8] = b8;
                                                        bArr2[9] = b9;
                                                        bArr2[10] = b10;
                                                        bArr2[i] = b11;
                                                        bArr2[i2] = b12;
                                                        bArr2[13] = b13;
                                                        bArr2[14] = b14;
                                                        bArr2[15] = b15;
                                                        bArr2[16] = b16;
                                                        HexLogger.logHex(bArr2);
                                                        if (Terminal.service != null) {
                                                            bArr = bArr2;
                                                            Terminal.service.write(bArr);
                                                            String str6 = "SENT CONNECT AUTO DATA onSerialConnect: " + Arrays.toString(bArr);
                                                            str4 = TAG;
                                                            Log.i(str4, str6);
                                                        } else {
                                                            str4 = TAG;
                                                            bArr = bArr2;
                                                            Log.w(str4, "Terminal.service is null, cannot write auto data");
                                                        }
                                                        Log.i(str4, "SENT CONNECT AUTO DATA onSerialConnect: " + Arrays.toString(bArr));
                                                    } catch (Exception e) {
                                                        e = e;
                                                        str4 = TAG;
                                                        this.terminal.onSerialIoError(e);
                                                    }
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    str5 = Intents.MAIN_BROADCAST_ACTION;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                str5 = Intents.MAIN_BROADCAST_ACTION;
                                                str3 = Terminal.APP_PREFERENCES;
                                                this.terminal.onSerialIoError(e);
                                                str = str5;
                                                i3 = 0;
                                                i4 = iArr[i3];
                                                if (i4 == i) {
                                                    Log.i(str4, "rx story:" + iArr[1]);
                                                    iArr2 = iArr;
                                                    StoryActivity.oldProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(str3, i3).getString(str2, Control.globalSelectedIdDevice), i3), iArr2);
                                                } else {
                                                    iArr2 = iArr;
                                                    if (i4 == i2) {
                                                        Log.i(str4, "rx graph:" + iArr2[1]);
                                                        intent4 = new Intent(str);
                                                        intent4.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr2);
                                                        if (this.terminal.activity != null) {
                                                            this.terminal.activity.sendBroadcast(intent4);
                                                        }
                                                    } else {
                                                        if (i4 == 17) {
                                                            Log.i(str4, "rx id:" + iArr2[1]);
                                                            if (iArr2[1] + iArr2[c2] + iArr2[3] + iArr2[4] != 0) {
                                                                if (Control.isBinar10) {
                                                                    this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 24) + ((iArr2[c2] & 255) << 16) + ((iArr2[3] & 255) << 8) + (iArr2[4] & 255);
                                                                    this.terminal.serialNumberHeater = ((iArr2[5] & 255) << 24) + ((iArr2[6] & 255) << 16) + ((iArr2[7] & 255) << 8) + (iArr2[c] & 255);
                                                                } else {
                                                                    this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 8) + (iArr2[c2] & 255);
                                                                    this.terminal.serialNumberHeater = ((iArr2[3] & 255) << 16) + ((iArr2[4] & 255) << 8) + (iArr2[5] & 255);
                                                                }
                                                                Log.i(str4, "assembly: " + this.terminal.assemblyNumberHeater);
                                                                Log.i(str4, "serial: " + this.terminal.serialNumberHeater);
                                                                if (this.terminal.assemblyNumberHeater != 65535) {
                                                                    if (this.terminal.devices != null) {
                                                                        Terminal terminal4 = this.terminal;
                                                                        terminal4.idHeater = terminal4.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                                        if (this.terminal.idHeater == null) {
                                                                            this.terminal.idHeater = "";
                                                                            if (this.isShowNoSerialNumber) {
                                                                                intent3 = new Intent(str);
                                                                                intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                                if (this.terminal.activity != null) {
                                                                                    this.terminal.activity.sendBroadcast(intent3);
                                                                                }
                                                                                this.isShowNoSerialNumber = false;
                                                                            }
                                                                        } else if (this.terminal.idHeater.isEmpty()) {
                                                                            this.terminal.idHeater = "";
                                                                            if (this.isShowNoSerialNumber) {
                                                                                intent2 = new Intent(str);
                                                                                intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                                if (this.terminal.activity != null) {
                                                                                    this.terminal.activity.sendBroadcast(intent2);
                                                                                }
                                                                                this.isShowNoSerialNumber = false;
                                                                                Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (this.terminal.devices != null) {
                                                                    Terminal terminal5 = this.terminal;
                                                                    terminal5.idHeater = terminal5.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                                    if (this.terminal.idHeater == null) {
                                                                        this.terminal.idHeater = "";
                                                                        if (this.isShowNoSerialNumber) {
                                                                            intent3 = new Intent(str);
                                                                            intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                            if (this.terminal.activity != null) {
                                                                                this.terminal.activity.sendBroadcast(intent3);
                                                                            }
                                                                            this.isShowNoSerialNumber = false;
                                                                        }
                                                                    } else if (this.terminal.idHeater.isEmpty()) {
                                                                        this.terminal.idHeater = "";
                                                                        if (this.isShowNoSerialNumber) {
                                                                            intent2 = new Intent(str);
                                                                            intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                            if (this.terminal.activity != null) {
                                                                                this.terminal.activity.sendBroadcast(intent2);
                                                                            }
                                                                            this.isShowNoSerialNumber = false;
                                                                            Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                        }
                                                                    }
                                                                }
                                                                Log.i(str4, "idHeater: " + this.terminal.idHeater);
                                                                if (this.terminal.devices != null) {
                                                                    this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                                                                    this.terminal.devices.saveHeaterIdDevice();
                                                                }
                                                            } else if (this.isShowNoSerialNumber) {
                                                                intent = new Intent(str);
                                                                intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                if (this.terminal.activity != null) {
                                                                    this.terminal.activity.sendBroadcast(intent);
                                                                }
                                                                c3 = 0;
                                                                this.isShowNoSerialNumber = false;
                                                                Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                            }
                                                        }
                                                        i5 = iArr2[c3];
                                                        if ((i5 & 255) >= 160) {
                                                            Log.i(str4, "rx boot:" + iArr2[1]);
                                                            Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                                            if (CheckUpdateActivity.isAction) {
                                                                intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                                intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                                if (this.terminal.activity != null) {
                                                                    this.terminal.activity.sendBroadcast(intent5);
                                                                }
                                                            }
                                                        }
                                                        Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                                        Control.isReadingDataFromPu28Protocol = true;
                                                    }
                                                }
                                                c3 = 0;
                                                i5 = iArr2[c3];
                                                if ((i5 & 255) >= 160) {
                                                    Log.i(str4, "rx boot:" + iArr2[1]);
                                                    Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                                    if (CheckUpdateActivity.isAction) {
                                                        intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                        intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                        if (this.terminal.activity != null) {
                                                            this.terminal.activity.sendBroadcast(intent5);
                                                        }
                                                    }
                                                }
                                                Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                                Control.isReadingDataFromPu28Protocol = true;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            str2 = Preferences.KEY_SELECTED_DEVICE;
                                            str3 = Terminal.APP_PREFERENCES;
                                            this.terminal.onSerialIoError(e);
                                            str = str5;
                                            i3 = 0;
                                            i4 = iArr[i3];
                                            if (i4 == i) {
                                                Log.i(str4, "rx story:" + iArr[1]);
                                                iArr2 = iArr;
                                                StoryActivity.oldProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(str3, i3).getString(str2, Control.globalSelectedIdDevice), i3), iArr2);
                                            } else {
                                                iArr2 = iArr;
                                                if (i4 == i2) {
                                                    Log.i(str4, "rx graph:" + iArr2[1]);
                                                    intent4 = new Intent(str);
                                                    intent4.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr2);
                                                    if (this.terminal.activity != null) {
                                                        this.terminal.activity.sendBroadcast(intent4);
                                                    }
                                                } else {
                                                    if (i4 == 17) {
                                                        Log.i(str4, "rx id:" + iArr2[1]);
                                                        if (iArr2[1] + iArr2[c2] + iArr2[3] + iArr2[4] != 0) {
                                                            if (Control.isBinar10) {
                                                                this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 24) + ((iArr2[c2] & 255) << 16) + ((iArr2[3] & 255) << 8) + (iArr2[4] & 255);
                                                                this.terminal.serialNumberHeater = ((iArr2[5] & 255) << 24) + ((iArr2[6] & 255) << 16) + ((iArr2[7] & 255) << 8) + (iArr2[c] & 255);
                                                            } else {
                                                                this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 8) + (iArr2[c2] & 255);
                                                                this.terminal.serialNumberHeater = ((iArr2[3] & 255) << 16) + ((iArr2[4] & 255) << 8) + (iArr2[5] & 255);
                                                            }
                                                            Log.i(str4, "assembly: " + this.terminal.assemblyNumberHeater);
                                                            Log.i(str4, "serial: " + this.terminal.serialNumberHeater);
                                                            if (this.terminal.assemblyNumberHeater != 65535) {
                                                                if (this.terminal.devices != null) {
                                                                    Terminal terminal6 = this.terminal;
                                                                    terminal6.idHeater = terminal6.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                                    if (this.terminal.idHeater == null) {
                                                                        this.terminal.idHeater = "";
                                                                        if (this.isShowNoSerialNumber) {
                                                                            intent3 = new Intent(str);
                                                                            intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                            if (this.terminal.activity != null) {
                                                                                this.terminal.activity.sendBroadcast(intent3);
                                                                            }
                                                                            this.isShowNoSerialNumber = false;
                                                                        }
                                                                    } else if (this.terminal.idHeater.isEmpty()) {
                                                                        this.terminal.idHeater = "";
                                                                        if (this.isShowNoSerialNumber) {
                                                                            intent2 = new Intent(str);
                                                                            intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                            if (this.terminal.activity != null) {
                                                                                this.terminal.activity.sendBroadcast(intent2);
                                                                            }
                                                                            this.isShowNoSerialNumber = false;
                                                                            Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                        }
                                                                    }
                                                                }
                                                            } else if (this.terminal.devices != null) {
                                                                Terminal terminal7 = this.terminal;
                                                                terminal7.idHeater = terminal7.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                                if (this.terminal.idHeater == null) {
                                                                    this.terminal.idHeater = "";
                                                                    if (this.isShowNoSerialNumber) {
                                                                        intent3 = new Intent(str);
                                                                        intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                        if (this.terminal.activity != null) {
                                                                            this.terminal.activity.sendBroadcast(intent3);
                                                                        }
                                                                        this.isShowNoSerialNumber = false;
                                                                    }
                                                                } else if (this.terminal.idHeater.isEmpty()) {
                                                                    this.terminal.idHeater = "";
                                                                    if (this.isShowNoSerialNumber) {
                                                                        intent2 = new Intent(str);
                                                                        intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                        if (this.terminal.activity != null) {
                                                                            this.terminal.activity.sendBroadcast(intent2);
                                                                        }
                                                                        this.isShowNoSerialNumber = false;
                                                                        Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                    }
                                                                }
                                                            }
                                                            Log.i(str4, "idHeater: " + this.terminal.idHeater);
                                                            if (this.terminal.devices != null) {
                                                                this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                                                                this.terminal.devices.saveHeaterIdDevice();
                                                            }
                                                        } else if (this.isShowNoSerialNumber) {
                                                            intent = new Intent(str);
                                                            intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                            if (this.terminal.activity != null) {
                                                                this.terminal.activity.sendBroadcast(intent);
                                                            }
                                                            c3 = 0;
                                                            this.isShowNoSerialNumber = false;
                                                            Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                        }
                                                    }
                                                    i5 = iArr2[c3];
                                                    if ((i5 & 255) >= 160) {
                                                        Log.i(str4, "rx boot:" + iArr2[1]);
                                                        Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                                        if (CheckUpdateActivity.isAction) {
                                                            intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                            intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                            if (this.terminal.activity != null) {
                                                                this.terminal.activity.sendBroadcast(intent5);
                                                            }
                                                        }
                                                    }
                                                    Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                                    Control.isReadingDataFromPu28Protocol = true;
                                                }
                                            }
                                            c3 = 0;
                                            i5 = iArr2[c3];
                                            if ((i5 & 255) >= 160) {
                                                Log.i(str4, "rx boot:" + iArr2[1]);
                                                Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                                if (CheckUpdateActivity.isAction) {
                                                    intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                    intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                    if (this.terminal.activity != null) {
                                                        this.terminal.activity.sendBroadcast(intent5);
                                                    }
                                                }
                                            }
                                            Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                            Control.isReadingDataFromPu28Protocol = true;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        str2 = Preferences.KEY_SELECTED_DEVICE;
                                        str3 = Terminal.APP_PREFERENCES;
                                        this.terminal.onSerialIoError(e);
                                        str = str5;
                                        i3 = 0;
                                        i4 = iArr[i3];
                                        if (i4 == i) {
                                            Log.i(str4, "rx story:" + iArr[1]);
                                            iArr2 = iArr;
                                            StoryActivity.oldProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(str3, i3).getString(str2, Control.globalSelectedIdDevice), i3), iArr2);
                                        } else {
                                            iArr2 = iArr;
                                            if (i4 == i2) {
                                                Log.i(str4, "rx graph:" + iArr2[1]);
                                                intent4 = new Intent(str);
                                                intent4.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr2);
                                                if (this.terminal.activity != null) {
                                                    this.terminal.activity.sendBroadcast(intent4);
                                                }
                                            } else {
                                                if (i4 == 17) {
                                                    Log.i(str4, "rx id:" + iArr2[1]);
                                                    if (iArr2[1] + iArr2[c2] + iArr2[3] + iArr2[4] != 0) {
                                                        if (Control.isBinar10) {
                                                            this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 24) + ((iArr2[c2] & 255) << 16) + ((iArr2[3] & 255) << 8) + (iArr2[4] & 255);
                                                            this.terminal.serialNumberHeater = ((iArr2[5] & 255) << 24) + ((iArr2[6] & 255) << 16) + ((iArr2[7] & 255) << 8) + (iArr2[c] & 255);
                                                        } else {
                                                            this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 8) + (iArr2[c2] & 255);
                                                            this.terminal.serialNumberHeater = ((iArr2[3] & 255) << 16) + ((iArr2[4] & 255) << 8) + (iArr2[5] & 255);
                                                        }
                                                        Log.i(str4, "assembly: " + this.terminal.assemblyNumberHeater);
                                                        Log.i(str4, "serial: " + this.terminal.serialNumberHeater);
                                                        if (this.terminal.assemblyNumberHeater != 65535) {
                                                            if (this.terminal.devices != null) {
                                                                Terminal terminal8 = this.terminal;
                                                                terminal8.idHeater = terminal8.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                                if (this.terminal.idHeater == null) {
                                                                    this.terminal.idHeater = "";
                                                                    if (this.isShowNoSerialNumber) {
                                                                        intent3 = new Intent(str);
                                                                        intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                        if (this.terminal.activity != null) {
                                                                            this.terminal.activity.sendBroadcast(intent3);
                                                                        }
                                                                        this.isShowNoSerialNumber = false;
                                                                    }
                                                                } else if (this.terminal.idHeater.isEmpty()) {
                                                                    this.terminal.idHeater = "";
                                                                    if (this.isShowNoSerialNumber) {
                                                                        intent2 = new Intent(str);
                                                                        intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                        if (this.terminal.activity != null) {
                                                                            this.terminal.activity.sendBroadcast(intent2);
                                                                        }
                                                                        this.isShowNoSerialNumber = false;
                                                                        Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                    }
                                                                }
                                                            }
                                                        } else if (this.terminal.devices != null) {
                                                            Terminal terminal9 = this.terminal;
                                                            terminal9.idHeater = terminal9.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                            if (this.terminal.idHeater == null) {
                                                                this.terminal.idHeater = "";
                                                                if (this.isShowNoSerialNumber) {
                                                                    intent3 = new Intent(str);
                                                                    intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                    if (this.terminal.activity != null) {
                                                                        this.terminal.activity.sendBroadcast(intent3);
                                                                    }
                                                                    this.isShowNoSerialNumber = false;
                                                                }
                                                            } else if (this.terminal.idHeater.isEmpty()) {
                                                                this.terminal.idHeater = "";
                                                                if (this.isShowNoSerialNumber) {
                                                                    intent2 = new Intent(str);
                                                                    intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                    if (this.terminal.activity != null) {
                                                                        this.terminal.activity.sendBroadcast(intent2);
                                                                    }
                                                                    this.isShowNoSerialNumber = false;
                                                                    Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                                }
                                                            }
                                                        }
                                                        Log.i(str4, "idHeater: " + this.terminal.idHeater);
                                                        if (this.terminal.devices != null) {
                                                            this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                                                            this.terminal.devices.saveHeaterIdDevice();
                                                        }
                                                    } else if (this.isShowNoSerialNumber) {
                                                        intent = new Intent(str);
                                                        intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                        if (this.terminal.activity != null) {
                                                            this.terminal.activity.sendBroadcast(intent);
                                                        }
                                                        c3 = 0;
                                                        this.isShowNoSerialNumber = false;
                                                        Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                    }
                                                }
                                                i5 = iArr2[c3];
                                                if ((i5 & 255) >= 160) {
                                                    Log.i(str4, "rx boot:" + iArr2[1]);
                                                    Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                                    if (CheckUpdateActivity.isAction) {
                                                        intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                        intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                        if (this.terminal.activity != null) {
                                                            this.terminal.activity.sendBroadcast(intent5);
                                                        }
                                                    }
                                                }
                                                Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                                Control.isReadingDataFromPu28Protocol = true;
                                            }
                                        }
                                        c3 = 0;
                                        i5 = iArr2[c3];
                                        if ((i5 & 255) >= 160) {
                                            Log.i(str4, "rx boot:" + iArr2[1]);
                                            Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                            if (CheckUpdateActivity.isAction) {
                                                intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                if (this.terminal.activity != null) {
                                                    this.terminal.activity.sendBroadcast(intent5);
                                                }
                                            }
                                        }
                                        Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                        Control.isReadingDataFromPu28Protocol = true;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                str2 = Preferences.KEY_SELECTED_DEVICE;
                                i2 = i6;
                                str3 = Terminal.APP_PREFERENCES;
                                this.terminal.onSerialIoError(e);
                                str = str5;
                                i3 = 0;
                                i4 = iArr[i3];
                                if (i4 == i) {
                                    Log.i(str4, "rx story:" + iArr[1]);
                                    iArr2 = iArr;
                                    StoryActivity.oldProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(str3, i3).getString(str2, Control.globalSelectedIdDevice), i3), iArr2);
                                } else {
                                    iArr2 = iArr;
                                    if (i4 == i2) {
                                        Log.i(str4, "rx graph:" + iArr2[1]);
                                        intent4 = new Intent(str);
                                        intent4.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr2);
                                        if (this.terminal.activity != null) {
                                            this.terminal.activity.sendBroadcast(intent4);
                                        }
                                    } else {
                                        if (i4 == 17) {
                                            Log.i(str4, "rx id:" + iArr2[1]);
                                            if (iArr2[1] + iArr2[c2] + iArr2[3] + iArr2[4] != 0) {
                                                if (Control.isBinar10) {
                                                    this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 24) + ((iArr2[c2] & 255) << 16) + ((iArr2[3] & 255) << 8) + (iArr2[4] & 255);
                                                    this.terminal.serialNumberHeater = ((iArr2[5] & 255) << 24) + ((iArr2[6] & 255) << 16) + ((iArr2[7] & 255) << 8) + (iArr2[c] & 255);
                                                } else {
                                                    this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 8) + (iArr2[c2] & 255);
                                                    this.terminal.serialNumberHeater = ((iArr2[3] & 255) << 16) + ((iArr2[4] & 255) << 8) + (iArr2[5] & 255);
                                                }
                                                Log.i(str4, "assembly: " + this.terminal.assemblyNumberHeater);
                                                Log.i(str4, "serial: " + this.terminal.serialNumberHeater);
                                                if (this.terminal.assemblyNumberHeater != 65535) {
                                                    if (this.terminal.devices != null) {
                                                        Terminal terminal10 = this.terminal;
                                                        terminal10.idHeater = terminal10.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                        if (this.terminal.idHeater == null) {
                                                            this.terminal.idHeater = "";
                                                            if (this.isShowNoSerialNumber) {
                                                                intent3 = new Intent(str);
                                                                intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                if (this.terminal.activity != null) {
                                                                    this.terminal.activity.sendBroadcast(intent3);
                                                                }
                                                                this.isShowNoSerialNumber = false;
                                                            }
                                                        } else if (this.terminal.idHeater.isEmpty()) {
                                                            this.terminal.idHeater = "";
                                                            if (this.isShowNoSerialNumber) {
                                                                intent2 = new Intent(str);
                                                                intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                                if (this.terminal.activity != null) {
                                                                    this.terminal.activity.sendBroadcast(intent2);
                                                                }
                                                                this.isShowNoSerialNumber = false;
                                                                Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                            }
                                                        }
                                                    }
                                                } else if (this.terminal.devices != null) {
                                                    Terminal terminal11 = this.terminal;
                                                    terminal11.idHeater = terminal11.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                                    if (this.terminal.idHeater == null) {
                                                        this.terminal.idHeater = "";
                                                        if (this.isShowNoSerialNumber) {
                                                            intent3 = new Intent(str);
                                                            intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                            if (this.terminal.activity != null) {
                                                                this.terminal.activity.sendBroadcast(intent3);
                                                            }
                                                            this.isShowNoSerialNumber = false;
                                                        }
                                                    } else if (this.terminal.idHeater.isEmpty()) {
                                                        this.terminal.idHeater = "";
                                                        if (this.isShowNoSerialNumber) {
                                                            intent2 = new Intent(str);
                                                            intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                            if (this.terminal.activity != null) {
                                                                this.terminal.activity.sendBroadcast(intent2);
                                                            }
                                                            this.isShowNoSerialNumber = false;
                                                            Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                                        }
                                                    }
                                                }
                                                Log.i(str4, "idHeater: " + this.terminal.idHeater);
                                                if (this.terminal.devices != null) {
                                                    this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                                                    this.terminal.devices.saveHeaterIdDevice();
                                                }
                                            } else if (this.isShowNoSerialNumber) {
                                                intent = new Intent(str);
                                                intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                                if (this.terminal.activity != null) {
                                                    this.terminal.activity.sendBroadcast(intent);
                                                }
                                                c3 = 0;
                                                this.isShowNoSerialNumber = false;
                                                Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                            }
                                        }
                                        i5 = iArr2[c3];
                                        if ((i5 & 255) >= 160) {
                                            Log.i(str4, "rx boot:" + iArr2[1]);
                                            Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                            if (CheckUpdateActivity.isAction) {
                                                intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                                intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                                if (this.terminal.activity != null) {
                                                    this.terminal.activity.sendBroadcast(intent5);
                                                }
                                            }
                                        }
                                        Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                        Control.isReadingDataFromPu28Protocol = true;
                                    }
                                }
                                c3 = 0;
                                i5 = iArr2[c3];
                                if ((i5 & 255) >= 160) {
                                    Log.i(str4, "rx boot:" + iArr2[1]);
                                    Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                                    if (CheckUpdateActivity.isAction) {
                                        intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                                        intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                                        if (this.terminal.activity != null) {
                                            this.terminal.activity.sendBroadcast(intent5);
                                        }
                                    }
                                }
                                Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                                Control.isReadingDataFromPu28Protocol = true;
                            }
                        } else {
                            str5 = Intents.MAIN_BROADCAST_ACTION;
                            str2 = Preferences.KEY_SELECTED_DEVICE;
                            i2 = i6;
                            str3 = Terminal.APP_PREFERENCES;
                            bArr2[1] = (byte) terminal3.device_ID[0];
                            bArr2[c2] = (byte) this.terminal.device_ID[1];
                            bArr2[3] = (byte) this.terminal.device_ID[c2];
                            bArr2[4] = (byte) this.terminal.device_ID[3];
                            bArr2[5] = (byte) this.terminal.device_ID[4];
                            bArr2[6] = (byte) this.terminal.device_ID[5];
                            bArr2[7] = (byte) this.terminal.device_ID[6];
                            bArr2[8] = (byte) this.terminal.device_ID[7];
                            bArr2[9] = (byte) this.terminal.device_ID[8];
                            bArr2[10] = (byte) this.terminal.device_ID[9];
                            bArr2[i] = (byte) this.terminal.device_ID[10];
                            bArr2[i2] = (byte) this.terminal.device_ID[i];
                            bArr2[13] = (byte) this.terminal.device_ID[i2];
                            bArr2[14] = (byte) this.terminal.device_ID[13];
                            bArr2[15] = (byte) this.terminal.device_ID[14];
                            bArr2[16] = (byte) this.terminal.device_ID[15];
                            Control.globalPu28AuthKey = Arrays.toString(bArr2);
                            HexLogger.logHex(bArr2);
                            Log.i(TAG, "SENT CONNECT DATA onSerialConnect: " + Arrays.toString(bArr2));
                            if (Terminal.service != null) {
                                Terminal.service.write(bArr2);
                            } else {
                                Log.w(TAG, "Terminal.service is null, cannot write data");
                            }
                            SharedPreferences.Editor editorEdit = this.terminal.activity.getSharedPreferences("PU28", 0).edit();
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_1, String.valueOf((int) bArr2[1]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_2, String.valueOf((int) bArr2[c2]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_3, String.valueOf((int) bArr2[3]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_4, String.valueOf((int) bArr2[4]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_5, String.valueOf((int) bArr2[5]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_6, String.valueOf((int) bArr2[6]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_7, String.valueOf((int) bArr2[7]));
                            editorEdit.putString(Preferences.KEY_DEVICES_PU_28_ID_8, String.valueOf((int) bArr2[8]));
                            editorEdit.apply();
                        }
                    } catch (Exception e8) {
                        e = e8;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
            } else {
                str5 = Intents.MAIN_BROADCAST_ACTION;
                str2 = Preferences.KEY_SELECTED_DEVICE;
                str3 = Terminal.APP_PREFERENCES;
                i = 11;
                i2 = 12;
                if (z4 || this.terminal.isCancelConnection) {
                    str = str5;
                    this.terminal.handlerCount = -1;
                    Terminal.disconnect();
                    this.terminal.close();
                    if (this.terminal.devices != null) {
                        this.terminal.devices.listDrawerPosition = -2;
                    }
                    i3 = 0;
                } else if (this.terminal.devices != null) {
                    if (this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size()) {
                        this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).isNewDevice = false;
                    }
                    this.terminal.devices.saveNewDevice();
                    Log.i(TAG, "KEY PU CONNECTED: " + Arrays.toString(iArr3));
                    SharedPreferences sharedPreferences2 = this.terminal.activity.getSharedPreferences("user", 0);
                    if (!sharedPreferences2.getBoolean(Preferences.KEY_USER_ACCEPTED_PU_28_CONNECTION, false) && this.isAcceptedConnection) {
                        Log.i(TAG, "ACCEPTED PU 28");
                        str = str5;
                        Intent intent6 = new Intent(str);
                        intent6.putExtra(Intents.INTENT_ACCEPTED_BLE_CONNECT, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent6);
                        }
                        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                        editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                        editorEdit2.putBoolean(Preferences.KEY_USER_ACCEPTED_PU_28_CONNECTION, true);
                        editorEdit2.apply();
                        this.terminal.devices.setTextNameDeviceOnline();
                        i3 = 0;
                        this.isAcceptedConnection = false;
                    }
                }
            }
            str = str5;
            i3 = 0;
        } else {
            str = Intents.MAIN_BROADCAST_ACTION;
            str2 = Preferences.KEY_SELECTED_DEVICE;
            c = '\b';
            str3 = Terminal.APP_PREFERENCES;
            c2 = 2;
            i = 11;
            i2 = 12;
            i3 = 0;
        }
        i4 = iArr[i3];
        if (i4 == i) {
            Log.i(str4, "rx story:" + iArr[1]);
            iArr2 = iArr;
            StoryActivity.oldProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(str3, i3).getString(str2, Control.globalSelectedIdDevice), i3), iArr2);
        } else {
            iArr2 = iArr;
            if (i4 == i2) {
                Log.i(str4, "rx graph:" + iArr2[1]);
                intent4 = new Intent(str);
                intent4.putExtra(Intents.INTENT_RX_GRAPH_ARRAY, iArr2);
                if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                    this.terminal.activity.sendBroadcast(intent4);
                }
            } else {
                if (i4 == 17) {
                    Log.i(str4, "rx id:" + iArr2[1]);
                    if (iArr2[1] + iArr2[c2] + iArr2[3] + iArr2[4] != 0) {
                        if (Control.isBinar10) {
                            this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 24) + ((iArr2[c2] & 255) << 16) + ((iArr2[3] & 255) << 8) + (iArr2[4] & 255);
                            this.terminal.serialNumberHeater = ((iArr2[5] & 255) << 24) + ((iArr2[6] & 255) << 16) + ((iArr2[7] & 255) << 8) + (iArr2[c] & 255);
                        } else {
                            this.terminal.assemblyNumberHeater = ((iArr2[1] & 255) << 8) + (iArr2[c2] & 255);
                            this.terminal.serialNumberHeater = ((iArr2[3] & 255) << 16) + ((iArr2[4] & 255) << 8) + (iArr2[5] & 255);
                        }
                        Log.i(str4, "assembly: " + this.terminal.assemblyNumberHeater);
                        Log.i(str4, "serial: " + this.terminal.serialNumberHeater);
                        if (this.terminal.assemblyNumberHeater != 65535 || this.terminal.assemblyNumberHeater == 0) {
                            if (this.terminal.devices != null && this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size()) {
                                Terminal terminal12 = this.terminal;
                                terminal12.idHeater = terminal12.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                if (this.terminal.idHeater == null) {
                                    this.terminal.idHeater = "";
                                    if (this.isShowNoSerialNumber) {
                                        intent3 = new Intent(str);
                                        intent3.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                            this.terminal.activity.sendBroadcast(intent3);
                                        }
                                        this.isShowNoSerialNumber = false;
                                    }
                                } else if (this.terminal.idHeater.isEmpty()) {
                                    this.terminal.idHeater = "";
                                    if (this.isShowNoSerialNumber) {
                                        intent2 = new Intent(str);
                                        intent2.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                            this.terminal.activity.sendBroadcast(intent2);
                                        }
                                        this.isShowNoSerialNumber = false;
                                        Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                                    }
                                }
                            }
                        } else {
                            this.terminal.idHeater = this.terminal.assemblyNumberHeater + String.format("%07d", Integer.valueOf(this.terminal.serialNumberHeater));
                            if (this.terminal.idHeater.length() < 11) {
                                for (int i22 = 0; i22 < 11 - this.terminal.idHeater.length(); i22++) {
                                    this.terminal.idHeater = "0" + this.terminal.idHeater;
                                }
                            }
                        }
                        Log.i(str4, "idHeater: " + this.terminal.idHeater);
                        if (this.terminal.devices != null && this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size()) {
                            this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                            this.terminal.devices.saveHeaterIdDevice();
                        }
                    } else if (this.isShowNoSerialNumber) {
                        intent = new Intent(str);
                        intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent);
                        }
                        c3 = 0;
                        this.isShowNoSerialNumber = false;
                        Control.isNoHeaterSerialNumber = Objects.equals(this.terminal.idHeater, "");
                    }
                }
                i5 = iArr2[c3];
                if ((i5 & 255) >= 160 && (i5 & 255) <= 207) {
                    Log.i(str4, "rx boot:" + iArr2[1]);
                    Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
                    if (CheckUpdateActivity.isAction) {
                        intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                        intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent5);
                        }
                    }
                }
                Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                Control.isReadingDataFromPu28Protocol = true;
            }
        }
        c3 = 0;
        i5 = iArr2[c3];
        if ((i5 & 255) >= 160) {
            Log.i(str4, "rx boot:" + iArr2[1]);
            Log.i(str4, "rx boot ARRAY:" + Arrays.toString(iArr2) + "");
            if (CheckUpdateActivity.isAction) {
                intent5 = new Intent(CheckUpdateActivity.BROADCAST_ACTION);
                intent5.putExtra(Intents.INTENT_RX_UPDATE_ARRAY, iArr2);
                if (this.terminal.activity != null) {
                    this.terminal.activity.sendBroadcast(intent5);
                }
            }
        }
        Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
        Control.isReadingDataFromPu28Protocol = true;
    }
}
