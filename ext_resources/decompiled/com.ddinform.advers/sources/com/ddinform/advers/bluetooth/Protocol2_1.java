package com.ddinform.advers.bluetooth;

import android.content.Intent;
import android.util.Log;
import android.widget.Toast;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.server.dragonfly.DragonflyServer;
import com.ddinform.advers.server.eco.MysqlActivity;
import com.ddinform.advers.utils.domain.Intents;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Protocol2_1 {
    public static final String TAG = "Protocol2_1";
    Terminal terminal;
    boolean isShowNoSerialNumber = true;
    boolean isDataCanBeSent = false;

    static /* synthetic */ void lambda$read$1() {
    }

    public Protocol2_1(Terminal terminal) {
        this.terminal = terminal;
    }

    public void handler() {
        if (!this.terminal.isAccept()) {
            if (this.terminal.modeConnect == 0) {
                int i = this.terminal.counterTrans;
                Objects.requireNonNull(this.terminal);
                if (i < 10) {
                    this.terminal.counterTrans++;
                    return;
                } else {
                    this.terminal.counterTrans = 0;
                    this.terminal.setKey();
                    return;
                }
            }
            if (this.terminal.modeConnect == 1) {
                if (this.terminal.counterTrans < 10) {
                    this.terminal.counterTrans++;
                    return;
                } else {
                    this.terminal.counterTrans = 0;
                    this.terminal.getKey();
                    return;
                }
            }
            return;
        }
        if (this.terminal.modeConnect == 2) {
            int i2 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i2 < 10) {
                this.terminal.counterTrans++;
                return;
            } else {
                this.terminal.counterTrans = 0;
                this.terminal.getVersion();
                return;
            }
        }
        if (this.terminal.modeConnect == 3) {
            this.terminal.getParameters(3, 8, 9);
            this.terminal.getParameters(10, 11, 6);
            this.terminal.getParameters(5, 7, 4);
            Log.i("TEST_BEZ_v21", "deviceType:" + this.terminal.deviceType);
            if (this.terminal.deviceType == 0) {
                Terminal terminal = this.terminal;
                Objects.requireNonNull(terminal);
                terminal.counterTrans = 10;
                this.terminal.modeConnect++;
                return;
            }
            if (this.terminal.deviceType == 1) {
                Terminal terminal2 = this.terminal;
                Objects.requireNonNull(terminal2);
                terminal2.counterTrans = 10;
                this.terminal.modeConnect = 6;
                return;
            }
            if (this.terminal.deviceType == 2) {
                Terminal terminal3 = this.terminal;
                Objects.requireNonNull(terminal3);
                terminal3.counterTrans = 10;
                this.terminal.modeConnect = 10;
                return;
            }
            if (this.terminal.deviceType == 3) {
                Terminal terminal4 = this.terminal;
                Objects.requireNonNull(terminal4);
                terminal4.counterTrans = 10;
                this.terminal.modeConnect = 6;
                return;
            }
            Terminal terminal5 = this.terminal;
            Objects.requireNonNull(terminal5);
            terminal5.counterTrans = 10;
            this.terminal.modeConnect = 10;
            return;
        }
        if (this.terminal.modeConnect == 4) {
            if (this.terminal.isReadFlash[13] && this.terminal.isReadFlash[11] && this.terminal.isReadFlash[12]) {
                Terminal terminal6 = this.terminal;
                Objects.requireNonNull(terminal6);
                terminal6.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i3 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i3 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(13, 11, 12);
            int i4 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i4 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 10, 11, 12");
            Terminal terminal7 = this.terminal;
            Objects.requireNonNull(terminal7);
            terminal7.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 5) {
            if (this.terminal.isReadFlash[10] && this.terminal.isReadFlash[14] && this.terminal.isReadFlash[5]) {
                Terminal terminal8 = this.terminal;
                Objects.requireNonNull(terminal8);
                terminal8.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i5 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i5 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 14, 5);
            int i6 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i6 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 13, 14, 15");
            Terminal terminal9 = this.terminal;
            Objects.requireNonNull(terminal9);
            terminal9.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 6) {
            if (this.terminal.isReadFlash[10] && this.terminal.isReadFlash[15] && this.terminal.isReadFlash[16]) {
                Terminal terminal10 = this.terminal;
                Objects.requireNonNull(terminal10);
                terminal10.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i7 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i7 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 15, 16);
            int i8 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i8 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 10, 15, 16");
            Terminal terminal11 = this.terminal;
            Objects.requireNonNull(terminal11);
            terminal11.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 7) {
            if (this.terminal.isReadFlash[17] && this.terminal.isReadFlash[18] && this.terminal.isReadFlash[19]) {
                Terminal terminal12 = this.terminal;
                Objects.requireNonNull(terminal12);
                terminal12.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i9 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i9 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(17, 18, 19);
            int i10 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i10 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 17, 18, 19");
            Terminal terminal13 = this.terminal;
            Objects.requireNonNull(terminal13);
            terminal13.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 8) {
            if (this.terminal.isReadFlash[20] && this.terminal.isReadFlash[21] && this.terminal.isReadFlash[22]) {
                Terminal terminal14 = this.terminal;
                Objects.requireNonNull(terminal14);
                terminal14.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i11 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i11 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(20, 21, 22);
            int i12 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i12 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 20, 21, 22");
            Terminal terminal15 = this.terminal;
            Objects.requireNonNull(terminal15);
            terminal15.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 9) {
            if (this.terminal.isReadFlash[23] && this.terminal.isReadFlash[5]) {
                Terminal terminal16 = this.terminal;
                Objects.requireNonNull(terminal16);
                terminal16.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i13 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i13 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(23, 5, 0);
            int i14 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i14 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 23, 5");
            Terminal terminal17 = this.terminal;
            Objects.requireNonNull(terminal17);
            terminal17.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 10) {
            if (this.terminal.isReadFlash[10] && this.terminal.isReadFlash[24] && this.terminal.isReadFlash[25]) {
                Terminal terminal18 = this.terminal;
                Objects.requireNonNull(terminal18);
                terminal18.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i15 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i15 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 24, 25);
            int i16 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i16 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 10, 24, 25");
            Terminal terminal19 = this.terminal;
            Objects.requireNonNull(terminal19);
            terminal19.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 11) {
            if (this.terminal.isReadFlash[5]) {
                Terminal terminal20 = this.terminal;
                Objects.requireNonNull(terminal20);
                terminal20.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i17 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i17 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(5, 0, 0);
            int i18 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i18 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 5");
            Terminal terminal21 = this.terminal;
            Objects.requireNonNull(terminal21);
            terminal21.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 12) {
            if (this.terminal.isReadFlash[27] && this.terminal.isReadFlash[28] && this.terminal.isReadFlash[29]) {
                Terminal terminal22 = this.terminal;
                Objects.requireNonNull(terminal22);
                terminal22.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i19 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i19 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(27, 28, 29);
            int i20 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i20 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 27, 28, 29");
            Terminal terminal23 = this.terminal;
            Objects.requireNonNull(terminal23);
            terminal23.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 13) {
            if (this.terminal.isReadFlash[30] && this.terminal.isReadFlash[31] && this.terminal.isReadFlash[32]) {
                Terminal terminal24 = this.terminal;
                Objects.requireNonNull(terminal24);
                terminal24.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i21 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i21 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(30, 31, 32);
            int i22 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i22 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 30, 31, 32");
            Terminal terminal25 = this.terminal;
            Objects.requireNonNull(terminal25);
            terminal25.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 14) {
            if (this.terminal.isReadFlash[33] && this.terminal.isReadFlash[34] && this.terminal.isReadFlash[35]) {
                Terminal terminal26 = this.terminal;
                Objects.requireNonNull(terminal26);
                terminal26.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i23 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i23 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(33, 34, 35);
            int i24 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i24 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 33, 34, 35");
            Terminal terminal27 = this.terminal;
            Objects.requireNonNull(terminal27);
            terminal27.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 15) {
            if (this.terminal.isReadFlash[36] && this.terminal.isReadFlash[37] && this.terminal.isReadFlash[38]) {
                Terminal terminal28 = this.terminal;
                Objects.requireNonNull(terminal28);
                terminal28.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i25 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i25 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(36, 37, 38);
            int i26 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i26 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 36, 37, 38");
            Terminal terminal29 = this.terminal;
            Objects.requireNonNull(terminal29);
            terminal29.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 16) {
            if (this.terminal.isReadFlash[26]) {
                Terminal terminal30 = this.terminal;
                Objects.requireNonNull(terminal30);
                terminal30.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 17;
                return;
            }
            int i27 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i27 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(26, 0, 0);
            int i28 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i28 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 26");
            Terminal terminal31 = this.terminal;
            Objects.requireNonNull(terminal31);
            terminal31.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 17) {
            int i29 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i29 < 10) {
                this.terminal.counterTrans++;
                return;
            } else {
                this.terminal.counterTrans = 0;
                this.terminal.setUnixTime();
                this.terminal.modeConnect++;
                return;
            }
        }
        if (this.terminal.modeConnect == 18) {
            if (this.terminal.isReadFlash[59] && this.terminal.isReadFlash[60] && this.terminal.isReadFlash[61]) {
                Terminal terminal32 = this.terminal;
                Objects.requireNonNull(terminal32);
                terminal32.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i30 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i30 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSerialNumberHeater();
            int i31 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i31 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 59, 60, 61");
            Terminal terminal33 = this.terminal;
            Objects.requireNonNull(terminal33);
            terminal33.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 19) {
            this.terminal.getFlags(7, 1, 2);
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 20) {
            this.terminal.getFlags(12, 0, 0);
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 21) {
            int i32 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i32 < 10) {
                this.terminal.counterTrans++;
                if (this.terminal.isReadStory && this.terminal.isReadGraph) {
                    Terminal terminal34 = this.terminal;
                    terminal34.getArrays(3, terminal34.indexGraphArray, 4, this.terminal.storyList.size(), 0, 0);
                    return;
                } else if (this.terminal.isReadStory) {
                    Terminal terminal35 = this.terminal;
                    terminal35.getArrays(4, terminal35.storyList.size(), 0, 0, 0, 0);
                    return;
                } else {
                    if (this.terminal.isReadGraph) {
                        Terminal terminal36 = this.terminal;
                        terminal36.getArrays(3, terminal36.indexGraphArray, 0, 0, 0, 0);
                        return;
                    }
                    return;
                }
            }
            this.terminal.counterTrans = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 22) {
            this.terminal.getParameters(10, 11, 6);
            this.terminal.modeConnect++;
            return;
        }
        this.terminal.modeConnect = 19;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 84561. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public void read(int[] r48) {
        /*
            Method dump skipped, instruction units count: 8456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not com.ddinform.advers: com.ddinform.advers.bluetooth.Protocol2_1.read(int[]):void");
    }

    /* JADX INFO: renamed from: lambda$read$0$com-ddinform-advers-bluetooth-Protocol2_1, reason: not valid java name */
    /* synthetic */ void m651lambda$read$0$comddinformadversbluetoothProtocol2_1() {
        DragonflyServer dragonflyServer = this.terminal.dragonflyServer;
    }

    /* JADX INFO: renamed from: lambda$read$2$com-ddinform-advers-bluetooth-Protocol2_1, reason: not valid java name */
    /* synthetic */ void m652lambda$read$2$comddinformadversbluetoothProtocol2_1() {
        if (Control.isSettingsChanged) {
            Toast.makeText(this.terminal.activity, R.string.toast_settings_saved, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$read$3$com-ddinform-advers-bluetooth-Protocol2_1, reason: not valid java name */
    /* synthetic */ void m653lambda$read$3$comddinformadversbluetoothProtocol2_1() {
        if (this.isShowNoSerialNumber) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
            if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                this.terminal.activity.sendBroadcast(intent);
            }
            this.isShowNoSerialNumber = false;
        }
    }

    static /* synthetic */ void lambda$read$4() {
        Control.isReadingVersionFromProtocol = true;
        Log.i(TAG, "PROTOCOL BLE HEATER SERIAL NUMBER: " + Control.globalBleHeaterSerialNumber);
    }

    public void checkShiftOfVoltageAndTemp(long j, long j2, long j3, long j4) {
        if (j3 == -127 || j4 == -127 || j3 == 127 || j4 == 127) {
            return;
        }
        if (Control.graphTempAndVoltageShift[0] == 0 && Control.graphTempAndVoltageShift[1] == 0 && Control.graphTempAndVoltageShift[2] == 0) {
            Control.graphTempAndVoltageShift[0] = j3;
            Control.graphTempAndVoltageShift[1] = j4;
            Control.graphTempAndVoltageShift[2] = j2;
            this.isDataCanBeSent = true;
        }
        if (Control.graphTempAndVoltageShift[0] - j3 >= 10 || Control.graphTempAndVoltageShift[0] - j3 <= -10) {
            Control.graphTempAndVoltageShift[0] = j3;
            this.isDataCanBeSent = true;
        }
        if (Control.graphTempAndVoltageShift[1] - j4 >= 10 || Control.graphTempAndVoltageShift[1] - j4 <= -10) {
            Control.graphTempAndVoltageShift[1] = j4;
            this.isDataCanBeSent = true;
        }
        if (Control.graphTempAndVoltageShift[2] - j2 >= 50 || Control.graphTempAndVoltageShift[2] - j2 <= -50) {
            Control.graphTempAndVoltageShift[2] = j2;
            this.isDataCanBeSent = true;
        }
        if (this.isDataCanBeSent) {
            if (Control.globalBleHeaterSerialNumber != null && Control.globalBleHeaterSerialNumber.length() >= 8 && Control.globalBleHeaterSerialNumber.length() < 13) {
                Log.i(TAG, "setBleGraphs, idHeater:" + Control.globalBleHeaterSerialNumber + ", unix:" + j + ",voltage:" + j2 + ", temp1:" + j3 + ", temp2:" + j4);
                if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                    new MysqlActivity(this.terminal.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", Control.globalBleHeaterSerialNumber).execute("unix", Long.toString(j), "voltage", Long.toString(j2), "temp1", Long.toString(j3), "temp2", Long.toString(j4));
                } else {
                    Log.w(TAG, "Cannot send graph data: activity is null or finishing");
                }
            } else {
                Log.e(TAG, "setBleGraphs fault, idHeater:" + Control.globalBleHeaterSerialNumber);
            }
            Log.d(TAG, "graphSend: temp1: " + j3 + " temp2: " + j4 + " voltage: " + j2);
            this.isDataCanBeSent = false;
        }
    }
}
