package com.ddinform.advers.bluetooth;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.Slider;
import com.ddinform.advers.activities.analytics.AnalyticsActivity;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.server.dragonfly.DragonflyServer;
import com.ddinform.advers.server.eco.MysqlActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.network.NetworkUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class Protocol2_2 {
    private static final String TAG = "Protocol2_2";
    Terminal terminal;
    final int PARAMETER_HTR_VOLTAGE = 3;
    final int PARAMETER_UNIX_TIME = 4;
    final int PARAMETER_STATUS_WARMING_UP = 5;
    final int PARAMETER_TIME_WORK = 6;
    final int PARAMETER_HTR_FAULT_CODE = 7;
    final int PARAMETER_TEMPERATURE_1 = 8;
    final int PARAMETER_TEMPERATURE_2 = 9;
    final int PARAMETER_HTR_STAGE = 10;
    final int PARAMETER_HTR_PHASE = 11;
    final int PARAMETER_USART_BAUDRATE = 12;
    final int BLE_ID_ADAPTER_0 = 1;
    final int BLE_ID_ADAPTER_1 = 2;
    final int BLE_KEY_ADAPTER_0 = 3;
    final int BLE_KEY_ADAPTER_1 = 4;
    final int SOFTWARE_VERSION_ADAPTER_0 = 5;
    final int BLE_ID_PHONE_0 = 6;
    final int BLE_ID_PHONE_1 = 7;
    final int BLE_KEY_PHONE_0 = 8;
    final int BLE_KEY_PHONE_1 = 9;
    final int SETUP_WORK_TIME = 10;
    final int SETUP_POWER = 11;
    final int AIR_SETPOINT_TEMPERATURE = 12;
    final int SETUP_MODE = 13;
    final int VENTILATION_IN_STANDBY = 14;
    final int WARM_UP_MODE = 15;
    final int WARM_UP_SETPOINT_T = 16;
    final int PREHEATER_SETPOINT_T = 17;
    final int PUMP_IN_STANDBY = 18;
    final int PUMP_ON_ENGINE = 19;
    final int TURN_ON_FURNACE = 20;
    final int FURNACE_SETPONT_T = 21;
    final int SIGNALING_IN_ON = 22;
    final int ENGINE_IN_ON = 23;
    final int AIR_POWER_VENTILATION = 24;
    final int HEATER_ECONOM_MODE = 25;
    final int TIMER_IS_UNLIMITED = 26;
    final int TIMER1_DAY = 27;
    final int TIMER2_DAY = 28;
    final int TIMER3_DAY = 29;
    final int TIMER1_HOUR = 30;
    final int TIMER2_HOUR = 31;
    final int TIMER3_HOUR = 32;
    final int TIMER1_MINUTE = 33;
    final int TIMER2_MINUTE = 34;
    final int TIMER3_MINUTE = 35;
    final int TIMER1_ON = 36;
    final int TIMER2_ON = 37;
    final int TIMER3_ON = 38;
    final int TIMERS_IS_ON = 39;
    final int HEATER_TOTAL_OPERATING_TIME = 40;
    final int FIRMWARE_DATA_VER_0 = 41;
    final int FIRMWARE_DATA_VER_1 = 42;
    final int FIRMWARE_DATA_VER_2 = 43;
    final int VERSION_DATA_CYCLOGRAMM = 44;
    boolean isDataCanBeSent = false;

    static /* synthetic */ void lambda$read$0() {
    }

    public Protocol2_2(Terminal terminal) {
        this.terminal = terminal;
    }

    public void handler() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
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
            if (this.terminal.deviceType == 0) {
                Terminal terminal = this.terminal;
                Objects.requireNonNull(terminal);
                terminal.counterTrans = 10;
                this.terminal.modeConnect = 4;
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
                z4 = true;
            } else {
                this.terminal.getSetup(13, 11, 12);
                z4 = false;
            }
            if (!this.terminal.isReadFlash[10] || !this.terminal.isReadFlash[14] || !this.terminal.isReadFlash[5]) {
                this.terminal.getSetup(10, 14, 5);
                z4 = false;
            }
            if (!this.terminal.isReadFlash[24] || !this.terminal.isReadFlash[5]) {
                this.terminal.getSetup(24, 5, 0);
                z4 = false;
            }
            if (z4) {
                Terminal terminal6 = this.terminal;
                Objects.requireNonNull(terminal6);
                terminal6.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i3 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i3 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for setup Planar");
            Terminal terminal7 = this.terminal;
            Objects.requireNonNull(terminal7);
            terminal7.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect = 12;
            return;
        }
        if (this.terminal.modeConnect == 5) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 6) {
            if (this.terminal.isReadFlash[10] && this.terminal.isReadFlash[15] && this.terminal.isReadFlash[16]) {
                z3 = true;
            } else {
                this.terminal.getSetup(10, 15, 16);
                z3 = false;
            }
            if (!this.terminal.isReadFlash[17] || !this.terminal.isReadFlash[18] || !this.terminal.isReadFlash[19]) {
                this.terminal.getSetup(17, 18, 19);
                z3 = false;
            }
            if (!this.terminal.isReadFlash[20] || !this.terminal.isReadFlash[21] || !this.terminal.isReadFlash[22]) {
                this.terminal.getSetup(20, 21, 22);
                z3 = false;
            }
            if (!this.terminal.isReadFlash[23] || !this.terminal.isReadFlash[25] || !this.terminal.isReadFlash[5]) {
                this.terminal.getSetup(23, 25, 5);
                z3 = false;
            }
            if (z3) {
                Terminal terminal8 = this.terminal;
                Objects.requireNonNull(terminal8);
                terminal8.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i4 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i4 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for setup Binar");
            Terminal terminal9 = this.terminal;
            Objects.requireNonNull(terminal9);
            terminal9.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect = 12;
            return;
        }
        if (this.terminal.modeConnect == 7) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 8) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 9) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 10) {
            if (this.terminal.isReadFlash[10] && this.terminal.isReadFlash[24] && this.terminal.isReadFlash[25]) {
                z2 = true;
            } else {
                this.terminal.getSetup(10, 15, 16);
                z2 = false;
            }
            if (!this.terminal.isReadFlash[5]) {
                this.terminal.getSetup(5, 0, 0);
                z2 = false;
            }
            if (z2) {
                Terminal terminal10 = this.terminal;
                Objects.requireNonNull(terminal10);
                terminal10.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 12;
                return;
            }
            int i5 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i5 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for setup 14-TC");
            Terminal terminal11 = this.terminal;
            Objects.requireNonNull(terminal11);
            terminal11.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect = 12;
            return;
        }
        if (this.terminal.modeConnect == 11) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 12) {
            if (this.terminal.isReadFlash[27] && this.terminal.isReadFlash[28] && this.terminal.isReadFlash[29]) {
                z = true;
            } else {
                this.terminal.getTimers(27, 28, 29);
                z = false;
            }
            if (!this.terminal.isReadFlash[30] || !this.terminal.isReadFlash[31] || !this.terminal.isReadFlash[32]) {
                this.terminal.getTimers(30, 31, 32);
                z = false;
            }
            if (!this.terminal.isReadFlash[33] || !this.terminal.isReadFlash[34] || !this.terminal.isReadFlash[35]) {
                this.terminal.getTimers(33, 34, 35);
                z = false;
            }
            if (!this.terminal.isReadFlash[36] || !this.terminal.isReadFlash[37] || !this.terminal.isReadFlash[38]) {
                this.terminal.getTimers(36, 37, 38);
                z = false;
            }
            if (!this.terminal.isReadFlash[26]) {
                this.terminal.getTimers(26, 0, 0);
                z = false;
            }
            if (z) {
                Terminal terminal12 = this.terminal;
                Objects.requireNonNull(terminal12);
                terminal12.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect = 17;
                return;
            }
            int i6 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i6 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for timers");
            Terminal terminal13 = this.terminal;
            Objects.requireNonNull(terminal13);
            terminal13.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect = 17;
            return;
        }
        if (this.terminal.modeConnect == 13) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 14) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 15) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 16) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 17) {
            int i7 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i7 < 10) {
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
                Terminal terminal14 = this.terminal;
                Objects.requireNonNull(terminal14);
                terminal14.counterTrans = 10;
                this.terminal.counterFault = 0;
                this.terminal.modeConnect++;
                return;
            }
            int i8 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i8 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSerialNumberHeater();
            int i9 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i9 < 2) {
                this.terminal.counterFault++;
                return;
            }
            Log.e(TAG, "no response for parameter: 59, 60, 61");
            Terminal terminal15 = this.terminal;
            Objects.requireNonNull(terminal15);
            terminal15.counterTrans = 10;
            this.terminal.counterFault = 0;
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 19) {
            this.terminal.getFlags(7, 1, 2);
            this.terminal.getFlags(12, 0, 0);
            this.terminal.modeConnect = 21;
            return;
        }
        if (this.terminal.modeConnect == 20) {
            this.terminal.getFlags(12, 0, 0);
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 21) {
            int i10 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i10 < 10) {
                this.terminal.counterTrans++;
                if (this.terminal.isReadStory && this.terminal.isReadGraph) {
                    Terminal terminal16 = this.terminal;
                    terminal16.getArrays(3, terminal16.indexGraphArray, 4, this.terminal.storyList.size(), 0, 0);
                    return;
                } else if (this.terminal.isReadStory) {
                    Terminal terminal17 = this.terminal;
                    terminal17.getArrays(4, terminal17.storyList.size(), 0, 0, 0, 0);
                    return;
                } else {
                    if (this.terminal.isReadGraph) {
                        Terminal terminal18 = this.terminal;
                        terminal18.getArrays(3, terminal18.indexGraphArray, 0, 0, 0, 0);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x030b  */
    /* JADX WARN: Code duplicated, block: B:537:0x0c7d  */
    /* JADX WARN: Code duplicated, block: B:605:0x0e78  */
    /* JADX WARN: Code duplicated, block: B:614:0x0eaf A[PHI: r15 r19
      0x0eaf: PHI (r15v22 char) = 
      (r15v20 char)
      (r15v20 char)
      (r15v20 char)
      (r15v23 char)
      (r15v24 char)
      (r15v25 char)
      (r15v25 char)
      (r15v25 char)
      (r15v25 char)
      (r15v25 char)
      (r15v25 char)
     binds: [B:573:0x0d22, B:575:0x0d28, B:577:0x0d2e, B:566:0x0d05, B:560:0x0ce9, B:558:0x0cde, B:546:0x0ca2, B:551:0x0cc3, B:554:0x0cc9, B:556:0x0ccf, B:557:0x0cd1] A[DONT_GENERATE, DONT_INLINE]
      0x0eaf: PHI (r19v9 byte) = 
      (r19v7 byte)
      (r19v7 byte)
      (r19v7 byte)
      (r19v10 byte)
      (r19v11 byte)
      (r19v12 byte)
      (r19v13 byte)
      (r19v13 byte)
      (r19v13 byte)
      (r19v13 byte)
      (r19v13 byte)
     binds: [B:573:0x0d22, B:575:0x0d28, B:577:0x0d2e, B:566:0x0d05, B:560:0x0ce9, B:558:0x0cde, B:546:0x0ca2, B:551:0x0cc3, B:554:0x0cc9, B:556:0x0ccf, B:557:0x0cd1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:623:0x0f18 A[PHI: r11 r12 r14 r15 r19 r34
      0x0f18: PHI (r11v20 int) = 
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v22 int)
      (r11v2 int)
      (r11v23 int)
      (r11v2 int)
      (r11v2 int)
      (r11v24 int)
      (r11v2 int)
      (r11v25 int)
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]
      0x0f18: PHI (r12v7 int) = 
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v3 int)
      (r12v9 int)
      (r12v10 int)
      (r12v3 int)
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]
      0x0f18: PHI (r14v47 byte[]) = 
      (r14v46 byte[])
      (r14v46 byte[])
      (r14v49 byte[])
      (r14v49 byte[])
      (r14v49 byte[])
      (r14v49 byte[])
      (r14v52 byte[])
      (r14v52 byte[])
      (r14v53 byte[])
      (r14v55 byte[])
      (r14v57 byte[])
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]
      0x0f18: PHI (r15v16 char) = 
      (r15v15 char)
      (r15v15 char)
      (r15v19 char)
      (r15v19 char)
      (r15v19 char)
      (r15v19 char)
      (r15v20 char)
      (r15v20 char)
      (r15v21 char)
      (r15v23 char)
      (r15v24 char)
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]
      0x0f18: PHI (r19v4 byte) = 
      (r19v3 byte)
      (r19v3 byte)
      (r19v6 byte)
      (r19v6 byte)
      (r19v6 byte)
      (r19v6 byte)
      (r19v7 byte)
      (r19v7 byte)
      (r19v8 byte)
      (r19v10 byte)
      (r19v11 byte)
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]
      0x0f18: PHI (r34v4 java.lang.String) = 
      (r34v3 java.lang.String)
      (r34v3 java.lang.String)
      (r34v6 java.lang.String)
      (r34v6 java.lang.String)
      (r34v6 java.lang.String)
      (r34v6 java.lang.String)
      (r34v7 java.lang.String)
      (r34v7 java.lang.String)
      (r34v8 java.lang.String)
      (r34v10 java.lang.String)
      (r34v12 java.lang.String)
     binds: [B:625:0x0f28, B:629:0x0f34, B:616:0x0ec1, B:622:0x0f17, B:620:0x0ecd, B:621:0x0ecf, B:613:0x0e99, B:607:0x0e7b, B:570:0x0d12, B:571:0x0d15, B:564:0x0cf7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:644:0x0fc0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0100  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:79:0x0133  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:86:0x0166  */
    /* JADX WARN: Code duplicated, block: B:89:0x016e  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x0108, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x013b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x016e, please report this as an issue */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v16 */
    public void read(int[] iArr) {
        int i;
        String str;
        byte b;
        String str2;
        byte b2;
        String str3;
        ?? r8;
        char c;
        byte[] bArr;
        int i2;
        byte b3;
        boolean z;
        boolean z2;
        byte b4;
        boolean z3;
        byte b5;
        char c2;
        int i3;
        int i4;
        TextView textView;
        Integer numExtractIntFromString;
        int i5;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        final Protocol2_2 protocol2_2 = this;
        if (iArr == null || iArr.length < 20) {
            StringBuilder sb = new StringBuilder("Protocol2_2: buf is null or too short: ");
            sb.append(iArr != null ? Integer.valueOf(iArr.length) : "null");
            Log.w(TAG, sb.toString());
            return;
        }
        Control.isPu28Protocol1 = false;
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{0, 0, 0}, new int[]{0, 0, 0}, new long[]{0, 0, 0});
        newProtocol.packet = new byte[20];
        for (int i6 = 0; i6 < 20; i6++) {
            newProtocol.packet[i6] = (byte) iArr[i6];
        }
        boolean zPacketToVal = newProtocol.packetToVal();
        if (iArr[0] > 6 || !zPacketToVal) {
            Log.e(TAG, "Incorrect protocol...");
            return;
        }
        byte[] bArr2 = new byte[12];
        int i7 = 10;
        byte[] bArr3 = new byte[10];
        String str10 = "";
        if (newProtocol.packet[0] != 3 && newProtocol.packet[0] != 5) {
            if (newProtocol.typeParam[0] == 1) {
                str4 = "F";
            } else if (newProtocol.typeParam[0] == 2) {
                str4 = "R";
            } else if (newProtocol.typeParam[0] == 3) {
                str4 = "A";
            } else if (newProtocol.typeParam[0] == 4) {
                str4 = "C";
            } else {
                str4 = newProtocol.typeParam[0] == 5 ? "G" : "";
            }
            if (newProtocol.typeParam[1] == 1) {
                str5 = "F";
            } else if (newProtocol.typeParam[1] == 2) {
                str5 = "R";
            } else if (newProtocol.typeParam[1] == 3) {
                str5 = "A";
            } else if (newProtocol.typeParam[1] == 4) {
                str5 = "C";
            } else {
                str5 = newProtocol.typeParam[1] == 5 ? "G" : "";
            }
            i = 0;
            if (newProtocol.typeParam[2] == 1) {
                str6 = "F";
            } else if (newProtocol.typeParam[2] == 2) {
                str6 = "R";
            } else if (newProtocol.typeParam[2] == 3) {
                str6 = "A";
            } else if (newProtocol.typeParam[2] == 4) {
                str6 = "C";
            } else {
                if (newProtocol.typeParam[2] == 5) {
                    str6 = "G";
                } else {
                    str6 = "";
                }
                if (newProtocol.isEmpty[0]) {
                    str7 = "(E";
                } else {
                    str7 = "(";
                }
                if (newProtocol.isWait[0]) {
                    str7 = str7 + "W";
                }
                String str11 = str7 + ")";
                if (newProtocol.isEmpty[1]) {
                    str8 = "(E";
                } else {
                    str8 = "(";
                }
                if (newProtocol.isWait[1]) {
                    str8 = str8 + "W";
                }
                String str12 = str8 + ")";
                if (newProtocol.isEmpty[2]) {
                    str9 = "(E";
                } else {
                    str9 = "(";
                }
                if (newProtocol.isWait[2]) {
                    str9 = str9 + "W";
                }
                Log.i(TAG, "readParameters: " + str4 + newProtocol.numParam[0] + "=" + newProtocol.param[0] + str11 + ", " + str5 + newProtocol.numParam[1] + "=" + newProtocol.param[1] + str12 + ", " + str6 + newProtocol.numParam[2] + "=" + newProtocol.param[2] + (str9 + ")"));
            }
            if (newProtocol.isEmpty[0]) {
                str7 = "(E";
            } else {
                str7 = "(";
            }
            if (newProtocol.isWait[0]) {
                str7 = str7 + "W";
            }
            String str13 = str7 + ")";
            if (newProtocol.isEmpty[1]) {
                str8 = "(E";
            } else {
                str8 = "(";
            }
            if (newProtocol.isWait[1]) {
                str8 = str8 + "W";
            }
            String str14 = str8 + ")";
            if (newProtocol.isEmpty[2]) {
                str9 = "(E";
            } else {
                str9 = "(";
            }
            if (newProtocol.isWait[2]) {
                str9 = str9 + "W";
            }
            Log.i(TAG, "readParameters: " + str4 + newProtocol.numParam[0] + "=" + newProtocol.param[0] + str13 + ", " + str5 + newProtocol.numParam[1] + "=" + newProtocol.param[1] + str14 + ", " + str6 + newProtocol.numParam[2] + "=" + newProtocol.param[2] + (str9 + ")"));
        } else {
            i7 = 10;
            i = 0;
            if (newProtocol.typeParam[0] == 1) {
                str = "F";
            } else if (newProtocol.typeParam[0] == 2) {
                str = "R";
            } else if (newProtocol.typeParam[0] == 3) {
                str = "A";
            } else if (newProtocol.typeParam[0] == 4) {
                str = "C";
            } else if (newProtocol.typeParam[0] == 5) {
                str = "G";
            } else {
                str = newProtocol.typeParam[0] == 6 ? "P" : "";
            }
            String str15 = newProtocol.isEmpty[0] ? "(E" : "(";
            if (newProtocol.isWait[0]) {
                str15 = str15 + "W";
            }
            Log.i(TAG, "readArrays: " + str + newProtocol.numParam[0] + "=" + newProtocol.param[0] + (str15 + ")"));
        }
        int i8 = i;
        byte b6 = -1;
        byte b7 = -1;
        byte b8 = -1;
        byte b9 = -1;
        int i9 = -1;
        int i10 = -1;
        byte b10 = -1;
        byte b11 = -1;
        while (true) {
            byte b12 = b11;
            byte[] bArr4 = bArr2;
            byte b13 = b10;
            if (i8 < newProtocol.typeParam.length) {
                Control.isReadingBleProtocol = true;
                if (newProtocol.typeParam[i8] == 1) {
                    if (newProtocol.numParam[i8] < protocol2_2.terminal.isReadFlash.length && !newProtocol.isWait[i8]) {
                        protocol2_2.terminal.isReadFlash[newProtocol.numParam[i8]] = true;
                        if (newProtocol.isSetter[i8]) {
                            protocol2_2.terminal.valueWriteFlash[newProtocol.numParam[i8]] = newProtocol.param[i8];
                        }
                    }
                    int i11 = newProtocol.numParam[i8];
                    if (i11 == 3) {
                        b6 = b6;
                        str10 = str10;
                        c2 = 5;
                        bArr3 = bArr3;
                        if (!newProtocol.isSetter[i8]) {
                            if (newProtocol.isWait[i8]) {
                                i10 = 0;
                            } else if (!newProtocol.isEmpty[i8]) {
                                protocol2_2.terminal.device_ID[8] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                protocol2_2.terminal.device_ID[9] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                protocol2_2.terminal.device_ID[10] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                protocol2_2.terminal.device_ID[11] = (byte) (newProtocol.param[i8] & 255);
                                i10 = 2;
                            }
                        }
                    } else if (i11 != 4) {
                        c2 = 5;
                        if (i11 == 5) {
                            b6 = b6;
                            if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                bArr3 = bArr3;
                                str10 = str10;
                            } else {
                                protocol2_2.terminal.versionPanel = str10;
                                StringBuilder sb2 = new StringBuilder();
                                Terminal terminal = protocol2_2.terminal;
                                sb2.append(terminal.versionPanel);
                                bArr3 = bArr3;
                                str10 = str10;
                                sb2.append(Integer.toString((byte) ((newProtocol.param[i8] >> 24) & 255)));
                                sb2.append(".");
                                terminal.versionPanel = sb2.toString();
                                StringBuilder sb3 = new StringBuilder();
                                Terminal terminal2 = protocol2_2.terminal;
                                sb3.append(terminal2.versionPanel);
                                sb3.append(Integer.toString((byte) ((newProtocol.param[i8] >> 16) & 255)));
                                sb3.append(".");
                                terminal2.versionPanel = sb3.toString();
                                StringBuilder sb4 = new StringBuilder();
                                Terminal terminal3 = protocol2_2.terminal;
                                sb4.append(terminal3.versionPanel);
                                sb4.append(Integer.toString((byte) ((newProtocol.param[i8] >> 8) & 255)));
                                sb4.append(".");
                                terminal3.versionPanel = sb4.toString();
                                StringBuilder sb5 = new StringBuilder();
                                Terminal terminal4 = protocol2_2.terminal;
                                sb5.append(terminal4.versionPanel);
                                sb5.append(Integer.toString((byte) (newProtocol.param[i8] & 255)));
                                terminal4.versionPanel = sb5.toString();
                                Log.i(TAG, "versionPanel: " + protocol2_2.terminal.versionPanel);
                                if (protocol2_2.terminal.devices != null) {
                                    protocol2_2.terminal.devices.addSetupActivity("VERSION_PANEL", protocol2_2.terminal.versionPanel);
                                }
                                Control.globalVersionPanel = protocol2_2.terminal.versionPanel;
                                int i12 = i;
                                SharedPreferences.Editor editorEdit = protocol2_2.terminal.activity.getSharedPreferences(protocol2_2.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, i12).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), i12).edit();
                                editorEdit.putString("VERSION_PANEL", Control.globalVersionPanel);
                                editorEdit.apply();
                                if (protocol2_2.terminal.versionPanel != null) {
                                    try {
                                        String[] strArrSplit = protocol2_2.terminal.versionPanel.split("\\.");
                                        int length = strArrSplit.length;
                                        int[] iArr2 = new int[length];
                                        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                                            iArr2[i13] = Integer.parseInt(strArrSplit[i13]);
                                        }
                                        try {
                                            if (length >= 4 && iArr2[0] == 12 && iArr2[1] == 0 && (i3 = iArr2[2]) >= 2) {
                                                boolean z4 = i3 > 2 || iArr2[3] >= 4;
                                                Control.isActualBleVersion = z4;
                                                Log.i(TAG, "IS ACTUAL BLE > 12.0.2.4 || 12.0.3.9 : " + Control.isActualBleVersion);
                                            }
                                            Control.isActualBleVersion = z4;
                                            Log.i(TAG, "IS ACTUAL BLE > 12.0.2.4 || 12.0.3.9 : " + Control.isActualBleVersion);
                                        } catch (NumberFormatException e) {
                                            e = e;
                                            Log.e(TAG, "NumberFormatException: " + e.getMessage());
                                        }
                                        if (Objects.equals(protocol2_2.terminal.versionPanel, "12.0.3.9")) {
                                        }
                                    } catch (NumberFormatException e2) {
                                        e = e2;
                                    }
                                }
                            }
                        } else {
                            switch (i11) {
                                case 8:
                                    b6 = b6;
                                    c2 = 5;
                                    if (!newProtocol.isSetter[i8]) {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                    } else if (!newProtocol.isEmpty[i8]) {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                        i10 = 1;
                                    } else {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                        i10 = i;
                                    }
                                    break;
                                case 9:
                                    b6 = b6;
                                    c2 = 5;
                                    if (!newProtocol.isSetter[i8]) {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                    } else if (!newProtocol.isEmpty[i8]) {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                        i9 = 1;
                                    } else {
                                        bArr3 = bArr3;
                                        str10 = str10;
                                        i9 = i;
                                    }
                                    break;
                                case 10:
                                    c2 = 5;
                                    if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                        b6 = b6;
                                    } else {
                                        b6 = b6;
                                        int i14 = (int) newProtocol.param[i8];
                                        if (i14 >= i7) {
                                            protocol2_2.terminal.work_time = i14;
                                            if (protocol2_2.terminal.devices != null) {
                                                protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_WORK_TIME, protocol2_2.terminal.work_time);
                                            }
                                            Control.workTime = protocol2_2.terminal.work_time;
                                            if (!Control.isCurrentTime && Control.isSliderTime && protocol2_2.terminal.slider != null) {
                                                protocol2_2.terminal.slider.setPositionTime(protocol2_2.terminal.work_time, TAG);
                                            }
                                        }
                                    }
                                    bArr3 = bArr3;
                                    str10 = str10;
                                    break;
                                case 11:
                                    if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                        c2 = 5;
                                    } else {
                                        if (((protocol2_2.terminal.activity == null || (textView = (TextView) protocol2_2.terminal.activity.findViewById(R.id.text_value)) == null || (numExtractIntFromString = Slider.extractIntFromString(textView.getText().toString())) == null) ? i : numExtractIntFromString.intValue()) == 100 || ((int) newProtocol.param[i8]) == 0) {
                                            int i15 = (int) newProtocol.param[i8];
                                            i4 = i15 + 1;
                                        } else {
                                            i4 = (int) newProtocol.param[i8];
                                        }
                                        Terminal.valueSetpointPower = i4;
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i4);
                                        }
                                        if (protocol2_2.terminal.control.timerNoStatus != 0 || protocol2_2.terminal.control.isChange_1 || Control.isCurrentTime || Control.isSliderTime) {
                                            c2 = 5;
                                        } else {
                                            Control control = protocol2_2.terminal.control;
                                            if (Control.isPreheater) {
                                                c2 = 5;
                                            } else {
                                                Control control2 = protocol2_2.terminal.control;
                                                if (Control.workBy == 3) {
                                                    Control control3 = protocol2_2.terminal.control;
                                                    int i16 = Control.stage;
                                                    Control control4 = protocol2_2.terminal.control;
                                                    c2 = 5;
                                                    if (i16 != 5) {
                                                        Control control5 = protocol2_2.terminal.control;
                                                        Control.tempDefined = i4;
                                                        if (protocol2_2.terminal.slider != null) {
                                                            Slider slider = protocol2_2.terminal.slider;
                                                            Control control6 = protocol2_2.terminal.control;
                                                            slider.setPosition(Control.tempDefined);
                                                        }
                                                    }
                                                } else {
                                                    c2 = 5;
                                                }
                                            }
                                        }
                                    }
                                    b6 = b6;
                                    bArr3 = bArr3;
                                    str10 = str10;
                                    break;
                                case 12:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        int i17 = (int) newProtocol.param[i8];
                                        Terminal.valueSetpointAir = i17;
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_AIR_SETPOINT, i17);
                                        }
                                        if (protocol2_2.terminal.control.timerNoStatus == 0 && !protocol2_2.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                            Control control7 = protocol2_2.terminal.control;
                                            if (!Control.isPreheater) {
                                                Control control8 = protocol2_2.terminal.control;
                                                if (Control.workBy != 3) {
                                                    Control control9 = protocol2_2.terminal.control;
                                                    int i18 = Control.stage;
                                                    Control control10 = protocol2_2.terminal.control;
                                                    if (i18 != 5) {
                                                        Control control11 = protocol2_2.terminal.control;
                                                        Control.tempDefined = i17;
                                                        if (protocol2_2.terminal.slider != null) {
                                                            Slider slider2 = protocol2_2.terminal.slider;
                                                            Control control12 = protocol2_2.terminal.control;
                                                            slider2.setPosition(Control.tempDefined);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 13:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.air_mode = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity("AIR_MODE", protocol2_2.terminal.air_mode);
                                        }
                                        int i19 = protocol2_2.terminal.air_mode - 1;
                                        if (Control.workBy != i19) {
                                            Control.workBy = i19;
                                            if (protocol2_2.terminal.slider != null) {
                                                protocol2_2.terminal.slider.setPosition();
                                            }
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 14:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.vent_in_standby = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_VENT_IN_STANDBY, protocol2_2.terminal.vent_in_standby);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 15:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.warmup_mode = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_MODE, protocol2_2.terminal.warmup_mode);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 16:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        int i20 = (int) newProtocol.param[i8];
                                        Terminal.valueSetpointWarming = i20;
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, i20);
                                        }
                                        if (protocol2_2.terminal.control.timerNoStatus == 0 && !protocol2_2.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                            Control control13 = protocol2_2.terminal.control;
                                            if (Control.isPreheater) {
                                                Control control14 = protocol2_2.terminal.control;
                                                if (Control.isWarmingUp) {
                                                    Control control15 = protocol2_2.terminal.control;
                                                    Control.tempDefined = i20;
                                                    if (protocol2_2.terminal.slider != null) {
                                                        Slider slider3 = protocol2_2.terminal.slider;
                                                        Control control16 = protocol2_2.terminal.control;
                                                        slider3.setPosition(Control.tempDefined);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 17:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        int i21 = (int) newProtocol.param[i8];
                                        Terminal.valueSetpointPreheater = i21;
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, i21);
                                        }
                                        if (protocol2_2.terminal.control.timerNoStatus == 0 && !protocol2_2.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && Control.isPreheater && !Control.isWarmingUp) {
                                            Control.tempDefined = i21;
                                            if (protocol2_2.terminal.slider != null) {
                                                protocol2_2.terminal.slider.setPosition(Control.tempDefined);
                                            }
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 18:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.pump_in_standby = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_IN_STANDBY, protocol2_2.terminal.pump_in_standby);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 19:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.pump_on_engine = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_ON_ENGINE, protocol2_2.terminal.pump_on_engine);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 20:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.furnace_on = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_ON, protocol2_2.terminal.furnace_on);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 21:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.furnace_setpoint = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_SETPOINT, protocol2_2.terminal.furnace_setpoint);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 22:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.signaling_on = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_SIGNALING_ON, protocol2_2.terminal.signaling_on);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 23:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.engine_on = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_ENGINE_ON, protocol2_2.terminal.engine_on);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 24:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        if (Slider.extractIntFromString(((TextView) protocol2_2.terminal.activity.findViewById(R.id.text_value)).getText().toString()).intValue() == 100 || ((int) newProtocol.param[i8]) == 0) {
                                            int i22 = (int) newProtocol.param[i8];
                                            i5 = i22 + 1;
                                        } else {
                                            i5 = (int) newProtocol.param[i8];
                                        }
                                        Terminal.valueSetpointPower = i5;
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i5);
                                        }
                                        if (protocol2_2.terminal.control.timerNoStatus == 0 && !protocol2_2.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                            Control control17 = protocol2_2.terminal.control;
                                            if (!Control.isPreheater) {
                                                Control control18 = protocol2_2.terminal.control;
                                                int i23 = Control.stage;
                                                Control control19 = protocol2_2.terminal.control;
                                                if (i23 == 5) {
                                                    Control control20 = protocol2_2.terminal.control;
                                                    Control.tempDefined = i5;
                                                    if (protocol2_2.terminal.slider != null) {
                                                        Slider slider4 = protocol2_2.terminal.slider;
                                                        Control control21 = protocol2_2.terminal.control;
                                                        slider4.setPosition(Control.tempDefined);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 25:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.eco_mode = (int) newProtocol.param[i8];
                                        if (protocol2_2.terminal.devices != null) {
                                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_ECO_MODE, protocol2_2.terminal.eco_mode);
                                        }
                                    }
                                    c2 = 5;
                                    break;
                                case 26:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timers_unlimited = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMERS_UNLIMITED, (int) newProtocol.param[i8], TAG);
                                        Control.timersUnlimited = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 27:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer1_day = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_DAY, (int) newProtocol.param[i8], TAG);
                                        Control.timer1Day = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 28:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer2_day = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_DAY, (int) newProtocol.param[i8], TAG);
                                        Control.timer2Day = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer3_day = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_DAY, (int) newProtocol.param[i8], TAG);
                                        Control.timer3Day = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 30:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer1_hour = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_HOUR, (int) newProtocol.param[i8], TAG);
                                        Control.timer1Hour = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer2_hour = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_HOUR, (int) newProtocol.param[i8], TAG);
                                        Control.timer2Hour = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 32:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer3_hour = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_HOUR, (int) newProtocol.param[i8], TAG);
                                        Control.timer3Hour = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 33:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer1_minute = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_MINUTE, (int) newProtocol.param[i8], TAG);
                                        Control.timer1Minute = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 34:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer2_minute = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_MINUTE, (int) newProtocol.param[i8], TAG);
                                        Control.timer2Minute = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 35:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer3_minute = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_MINUTE, (int) newProtocol.param[i8], TAG);
                                        Control.timer3Minute = (int) newProtocol.param[i8];
                                    }
                                    c2 = 5;
                                    break;
                                case 36:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer1_on = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_ON, (int) newProtocol.param[i8], TAG);
                                        Control.timer1On = (int) newProtocol.param[i8];
                                        Log.i(TAG, "GET DATA MEN TIMER 1 ON");
                                    }
                                    c2 = 5;
                                    break;
                                case 37:
                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                        protocol2_2.terminal.timer2_on = (int) newProtocol.param[i8];
                                        protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_ON, (int) newProtocol.param[i8], TAG);
                                        Control.timer2On = (int) newProtocol.param[i8];
                                        Log.i(TAG, "GET DATA MEN TIMER 2 ON");
                                    }
                                    c2 = 5;
                                    break;
                                case 38:
                                    if (!newProtocol.isSetter[i8]) {
                                        if (!newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                            protocol2_2.terminal.timer3_on = (int) newProtocol.param[i8];
                                            protocol2_2.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_ON, (int) newProtocol.param[i8], TAG);
                                            Control.timer3On = (int) newProtocol.param[i8];
                                            Log.i(TAG, "GET DATA MEN TIMER 3 ON");
                                        }
                                    } else if (!newProtocol.isWait[i8]) {
                                        boolean z5 = newProtocol.isEmpty[i8];
                                    }
                                    c2 = 5;
                                    break;
                                default:
                                    switch (i11) {
                                        case 41:
                                            if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                c2 = 5;
                                            } else {
                                                bArr3[i] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                bArr3[1] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                bArr3[2] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                bArr3[3] = (byte) (newProtocol.param[i8] & 255);
                                                b6 = b6;
                                                bArr3 = bArr3;
                                                str10 = str10;
                                                c2 = 5;
                                                b13 = 1;
                                            }
                                            break;
                                        case 42:
                                            if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                c2 = 5;
                                            } else {
                                                bArr3[4] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                bArr3[5] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                bArr3[6] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                bArr3[7] = (byte) (newProtocol.param[i8] & 255);
                                                b6 = b6;
                                                bArr3 = bArr3;
                                                str10 = str10;
                                                c2 = 5;
                                                b12 = 1;
                                            }
                                            break;
                                        case 43:
                                            if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                c2 = 5;
                                            } else {
                                                bArr3[8] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                bArr3[9] = (byte) (newProtocol.param[i8] & 255);
                                                bArr3 = bArr3;
                                                str10 = str10;
                                                c2 = 5;
                                                b6 = 1;
                                            }
                                            break;
                                        default:
                                            switch (i11) {
                                                case 57:
                                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                        Log.i(TAG, "assemblerNumber: " + ((int) newProtocol.param[i8]));
                                                    }
                                                    break;
                                                case 58:
                                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                        Log.i(TAG, "serialNumber: " + ((int) newProtocol.param[i8]));
                                                    }
                                                    break;
                                                case 59:
                                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                        bArr4[i] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                        bArr4[1] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                        bArr4[2] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                        bArr4[3] = (byte) (newProtocol.param[i8] & 255);
                                                        b7 = 1;
                                                    }
                                                    break;
                                                case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                        bArr4[4] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                        bArr4[5] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                        bArr4[6] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                        bArr4[7] = (byte) (newProtocol.param[i8] & 255);
                                                        b8 = 1;
                                                    }
                                                    break;
                                                case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                    if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                        bArr4[8] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                        bArr4[9] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                        bArr4[i7] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                        bArr4[11] = (byte) (newProtocol.param[i8] & 255);
                                                        b9 = 1;
                                                    }
                                                    break;
                                                default:
                                                    break;
                                            }
                                            c2 = 5;
                                            break;
                                    }
                                    break;
                            }
                        }
                    } else {
                        b6 = b6;
                        str10 = str10;
                        c2 = 5;
                        bArr3 = bArr3;
                        if (!newProtocol.isSetter[i8]) {
                            if (newProtocol.isWait[i8]) {
                                i9 = 0;
                            } else if (!newProtocol.isEmpty[i8]) {
                                protocol2_2.terminal.device_ID[12] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                protocol2_2.terminal.device_ID[13] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                protocol2_2.terminal.device_ID[14] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                protocol2_2.terminal.device_ID[15] = (byte) (newProtocol.param[i8] & 255);
                                i9 = 2;
                            }
                        }
                    }
                    i2 = i8;
                    bArr = bArr3;
                } else {
                    b6 = b6;
                    bArr = bArr3;
                    str10 = str10;
                    if (newProtocol.typeParam[i8] == 2) {
                        if (newProtocol.numParam[i8] >= protocol2_2.terminal.isReadRam.length || newProtocol.isWait[i8]) {
                            z2 = true;
                        } else {
                            z2 = true;
                            protocol2_2.terminal.isReadRam[newProtocol.numParam[i8]] = true;
                        }
                        switch (newProtocol.numParam[i8]) {
                            case 3:
                                b4 = b7;
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                z3 = z2;
                                if (newProtocol.isSetter[i2] || newProtocol.isWait[i2] || newProtocol.isEmpty[i2]) {
                                    b5 = b4;
                                } else {
                                    protocol2_2.terminal.control.voltage = (float) (newProtocol.param[i2] / 10.0d);
                                    protocol2_2.terminal.control.viewVoltage();
                                    Log.i(TAG, "voltage: " + protocol2_2.terminal.control.voltage);
                                    b5 = b4;
                                    protocol2_2.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) (protocol2_2.terminal.control.voltage * 10.0f), (long) Control.tempAir, (long) Control.tempLiq);
                                }
                                break;
                            case 4:
                            default:
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                b5 = b7;
                                break;
                            case 5:
                                b4 = b7;
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                z3 = z2;
                                if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    Control.isWarmingUp = newProtocol.param[i2] == 1 ? z3 : false;
                                    Log.i(TAG, "warmingUp: -1");
                                }
                                b5 = b4;
                                break;
                            case 6:
                                b4 = b7;
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                z3 = z2;
                                if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    Control.workTimeCurrent = (int) newProtocol.param[i2];
                                    if (protocol2_2.terminal.control != null) {
                                        protocol2_2.terminal.control.viewCurrentTime();
                                    }
                                    Log.i(TAG, "workTimeCurrent: " + Control.workTimeCurrent);
                                }
                                b5 = b4;
                                break;
                            case 7:
                                b4 = b7;
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                z3 = z2;
                                if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    int i24 = (int) newProtocol.param[i2];
                                    if (Control.faultCode != i24) {
                                        Control.faultCode = i24;
                                        protocol2_2.terminal.control.isHideFaultCode = false;
                                        protocol2_2.terminal.control.viewFaultCode();
                                        if (i24 > 0) {
                                            Intent intent = new Intent(Intents.INTENT_BLE_HEATER_ERROR_DIALOG);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
                                            if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                                protocol2_2.terminal.activity.sendBroadcast(intent);
                                            }
                                            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                            intent2.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, z3);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                                protocol2_2.terminal.activity.sendBroadcast(intent2);
                                            }
                                        }
                                    }
                                    Log.i(TAG, "faultCode: " + i24);
                                }
                                b5 = b4;
                                break;
                            case 8:
                                i2 = i8;
                                if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    byte b14 = (byte) newProtocol.param[i2];
                                    if (b14 <= -50 || b14 >= 126) {
                                        Log.w(TAG, "tempAir invalid, ignoring: " + ((int) b14) + " raw param: " + newProtocol.param[i2]);
                                    } else {
                                        Control.tempAir = b14;
                                        Control.tempPanel = b14;
                                        protocol2_2.terminal.control.viewTemperatureFix();
                                        Log.i(TAG, "tempAir: " + Control.tempAir);
                                    }
                                    protocol2_2.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) (protocol2_2.terminal.control.voltage * 10.0f), Control.tempAir, Control.tempLiq);
                                }
                                b5 = b7;
                                break;
                            case 9:
                                if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                    b8 = b8;
                                    b9 = b9;
                                    i2 = i8;
                                    bArr = bArr;
                                    b5 = b7;
                                } else {
                                    byte b15 = (byte) newProtocol.param[i8];
                                    if (b15 <= -50 || b15 >= 126) {
                                        Log.w(TAG, "tempLiq invalid, ignoring: " + ((int) b15) + " raw param: " + newProtocol.param[i8]);
                                    } else {
                                        Control.tempLiq = b15;
                                        protocol2_2.terminal.control.viewTemperatureFix();
                                        Log.i(TAG, "tempLiq: " + Control.tempLiq);
                                    }
                                    float f = protocol2_2.terminal.control.voltage * 10.0f;
                                    i2 = i8;
                                    protocol2_2 = this;
                                    protocol2_2.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) f, Control.tempAir, Control.tempLiq);
                                    b5 = b7;
                                }
                                break;
                            case 10:
                                if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                    int i25 = (int) newProtocol.param[i8];
                                    protocol2_2.terminal.stage = i25;
                                    if (i25 != protocol2_2.terminal.lastRawStage) {
                                        Log.i(TAG, "stage: " + protocol2_2.terminal.stage);
                                    }
                                }
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                b5 = b7;
                                break;
                            case 11:
                                if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                    int i26 = (int) newProtocol.param[i8];
                                    protocol2_2.terminal.mode = i26;
                                    if (i26 != protocol2_2.terminal.lastRawMode) {
                                        Log.i(TAG, "mode: " + protocol2_2.terminal.mode);
                                    }
                                }
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                b5 = b7;
                                break;
                            case 12:
                                if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                    Log.i(TAG, "baudrate: " + ((int) newProtocol.param[i8]));
                                }
                                b8 = b8;
                                b9 = b9;
                                i2 = i8;
                                bArr = bArr;
                                b5 = b7;
                                break;
                        }
                        b3 = b5;
                    } else {
                        b8 = b8;
                        b9 = b9;
                        i2 = i8;
                        bArr = bArr;
                        b3 = b7;
                        if (newProtocol.typeParam[i2] == 3) {
                            int i27 = newProtocol.numParam[i2];
                            if (i27 == 3) {
                                if (newProtocol.isSetter[i2] || newProtocol.isWait[i2] || newProtocol.isEmpty[i2]) {
                                    b3 = b3;
                                } else {
                                    long j = newProtocol.index[0];
                                    long j2 = newProtocol.time[0];
                                    long j3 = newProtocol.param[0];
                                    Log.i(TAG, "Array packet, index=" + j + ", point=" + protocol2_2.terminal.indexGraphArray + ", unixTime=" + j2);
                                    if (j2 > 0 && j == protocol2_2.terminal.indexGraphArray) {
                                        protocol2_2.terminal.indexGraphArray++;
                                        if (protocol2_2.terminal.indexGraphArray >= 150) {
                                            protocol2_2.terminal.indexGraphArray = 0;
                                        }
                                        Terminal.GraphList graphList = new Terminal.GraphList();
                                        graphList.unix = j2;
                                        graphList.voltage = (j3 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                        graphList.temp1 = (j3 >> 8) & 255;
                                        graphList.temp2 = j3 & 255;
                                        protocol2_2.terminal.graphList.add(graphList);
                                        Date date = new Date((j2 * 1000) - ((long) TimeZone.getDefault().getRawOffset()));
                                        Log.i(TAG, "Read from adapter Graph array[" + j + "]=" + date.toString() + ":" + graphList.voltage + "|" + graphList.temp1 + "|" + graphList.temp2);
                                        Calendar calendar = Calendar.getInstance();
                                        calendar.setTime(date);
                                        int i28 = calendar.get(7);
                                        int i29 = i28 + (-2);
                                        if (i29 < 0) {
                                            i29 = i28 + 5;
                                        }
                                        MainActivity.graphArray[MainActivity.startPointGraph].week = i29;
                                        MainActivity.graphArray[MainActivity.startPointGraph].hour = calendar.get(11);
                                        MainActivity.graphArray[MainActivity.startPointGraph].minute = calendar.get(12);
                                        MainActivity.graphArray[MainActivity.startPointGraph].voltage = (float) (graphList.voltage / 10.0d);
                                        MainActivity.graphArray[MainActivity.startPointGraph].temp = (int) MainActivity.celToFar(graphList.temp1);
                                        MainActivity.startPointGraph++;
                                        if (MainActivity.startPointGraph >= 5040) {
                                            MainActivity.startPointGraph = 0;
                                        }
                                        protocol2_2 = this;
                                        AnalyticsActivity.newProtocolGraphToPreferences(protocol2_2.terminal.activity.getSharedPreferences(protocol2_2.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), graphList.unix, graphList.voltage, (int) graphList.temp1, (int) graphList.temp2);
                                        protocol2_2.checkShiftOfVoltageAndTemp(graphList.unix, graphList.voltage, graphList.temp1, graphList.temp2);
                                    }
                                    if (j2 == 0) {
                                        protocol2_2.terminal.isReadGraph = false;
                                        if (protocol2_2.terminal.graphList.size() > 0 && protocol2_2.terminal.idHeater != null && protocol2_2.terminal.idHeater.length() >= 8) {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol2_2.terminal.idHeater);
                                            Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                            intent3.putExtra(Intents.INTENT_REVIEW_GRAPH, true);
                                            if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                                protocol2_2.terminal.activity.sendBroadcast(intent3);
                                            }
                                            new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2_2$$ExternalSyntheticLambda0
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Protocol2_2.lambda$read$0();
                                                }
                                            }).start();
                                        } else {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol2_2.terminal.idHeater.length());
                                        }
                                    }
                                }
                            } else if (i27 != 4 || newProtocol.isSetter[i2] || newProtocol.isWait[i2] || newProtocol.isEmpty[i2]) {
                                b3 = b3;
                            } else {
                                long j4 = newProtocol.index[0];
                                long j5 = newProtocol.time[0];
                                long j6 = newProtocol.param[0];
                                if (j5 == 0 || j4 != protocol2_2.terminal.storyList.size()) {
                                    z = false;
                                } else {
                                    Terminal.StoryList storyList = new Terminal.StoryList();
                                    storyList.unix = j5;
                                    storyList.code = j6;
                                    protocol2_2.terminal.storyList.add(storyList);
                                    Date date2 = new Date((j5 * 1000) - ((long) TimeZone.getDefault().getRawOffset()));
                                    Calendar calendar2 = Calendar.getInstance();
                                    calendar2.setTime(date2);
                                    long timeInMillis = calendar2.getTimeInMillis() / 1000;
                                    if (j6 > 255) {
                                        j6 = (j6 & 255) + ((65280 & j6) >> 8);
                                    }
                                    Log.i(TAG, "TerminalStory idSelectedDevice:" + protocol2_2.terminal.devices.getIdSelectedDevice());
                                    z = false;
                                    StoryActivity.newProtocolStoryToPreferences(protocol2_2.terminal.activity.getSharedPreferences(protocol2_2.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), timeInMillis, (int) j6);
                                }
                                if (j5 == 0) {
                                    protocol2_2.terminal.isReadStory = z;
                                    if (protocol2_2.terminal.storyList.size() > 0 && protocol2_2.terminal.idHeater != null && protocol2_2.terminal.idHeater.length() >= 8) {
                                        Log.i(TAG, "Mysql, idHeater: " + protocol2_2.terminal.idHeater);
                                        new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2_2$$ExternalSyntheticLambda1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m654lambda$read$1$comddinformadversbluetoothProtocol2_2();
                                            }
                                        }).start();
                                    } else {
                                        Log.i(TAG, "Mysql, idHeater: " + protocol2_2.terminal.idHeater.length());
                                    }
                                }
                                b3 = b3;
                            }
                        } else {
                            b3 = b3;
                            if (newProtocol.typeParam[i2] == 4) {
                                if (newProtocol.numParam[i2] < protocol2_2.terminal.isReadCommand.length && !newProtocol.isWait[i2]) {
                                    protocol2_2.terminal.isReadCommand[newProtocol.numParam[i2]] = false;
                                    Log.i(TAG, "send command is ok: " + newProtocol.numParam[i2]);
                                }
                                if (newProtocol.numParam[i2] == 7 && newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    protocol2_2.terminal.isWriteSetup = false;
                                    Log.i(TAG, "isWriteSetup isOk");
                                    protocol2_2.terminal.counterWriteSetup = 0;
                                    protocol2_2.terminal.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2_2$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m655lambda$read$2$comddinformadversbluetoothProtocol2_2();
                                        }
                                    });
                                }
                            } else if (newProtocol.typeParam[i2] == 5) {
                                int i30 = newProtocol.numParam[i2];
                                if (i30 != 1) {
                                    if (i30 != 2) {
                                        if (i30 == 7) {
                                            if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                                for (int i31 = 0; i31 < 32; i31++) {
                                                    long j7 = 1 << i31;
                                                    if ((newProtocol.param[i2] & j7) == j7) {
                                                        protocol2_2.terminal.getParameter(i31 + 1);
                                                    }
                                                }
                                                Log.i(TAG, "flags 7: " + newProtocol.param[i2]);
                                            }
                                        } else if (i30 == 12 && !newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                            if ((newProtocol.param[i2] & 12) == 12) {
                                                protocol2_2.terminal.isReadGraph = true;
                                                protocol2_2.terminal.isReadStory = true;
                                            } else if ((newProtocol.param[i2] & 4) == 4) {
                                                protocol2_2.terminal.isReadGraph = true;
                                            } else if ((newProtocol.param[i2] & 8) == 8) {
                                                protocol2_2.terminal.isReadStory = true;
                                            }
                                            Log.i(TAG, "flags 12: " + newProtocol.param[i2]);
                                        }
                                    } else if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                        int[] iArr3 = new int[3];
                                        iArr3[0] = 0;
                                        int i32 = 1;
                                        iArr3[1] = 0;
                                        iArr3[2] = 0;
                                        int i33 = 0;
                                        for (int i34 = 0; i34 < 32; i34++) {
                                            int i35 = i33;
                                            long j8 = i32 << i34;
                                            if ((newProtocol.param[i2] & j8) == j8) {
                                                i33 = i35 + 1;
                                                iArr3[i35] = i34 + 33;
                                                if (i33 >= 3) {
                                                    i32 = 1;
                                                    protocol2_2.terminal.getSetup(iArr3[0], iArr3[1], iArr3[2]);
                                                    iArr3[0] = 0;
                                                    iArr3[1] = 0;
                                                    iArr3[2] = 0;
                                                    i33 = 0;
                                                } else {
                                                    i32 = 1;
                                                }
                                            } else {
                                                i32 = 1;
                                                i33 = i35;
                                            }
                                        }
                                        if (i33 > 0) {
                                            protocol2_2.terminal.getSetup(iArr3[0], iArr3[i32], iArr3[2]);
                                        }
                                        Log.i(TAG, "flags 2: " + newProtocol.param[i2]);
                                    }
                                } else if (!newProtocol.isSetter[i2] && !newProtocol.isWait[i2] && !newProtocol.isEmpty[i2]) {
                                    int[] iArr4 = new int[3];
                                    iArr4[0] = 0;
                                    int i36 = 1;
                                    iArr4[1] = 0;
                                    iArr4[2] = 0;
                                    int i37 = 0;
                                    for (int i38 = 0; i38 < 32; i38++) {
                                        long j9 = i36 << i38;
                                        if ((newProtocol.param[i2] & j9) == j9) {
                                            int i39 = i37 + 1;
                                            iArr4[i37] = i38 + 1;
                                            if (i39 >= 3) {
                                                i36 = 1;
                                                protocol2_2.terminal.getSetup(iArr4[0], iArr4[1], iArr4[2]);
                                                iArr4[0] = 0;
                                                iArr4[1] = 0;
                                                iArr4[2] = 0;
                                                i37 = 0;
                                            } else {
                                                i36 = 1;
                                                i37 = i39;
                                            }
                                        } else {
                                            i36 = 1;
                                        }
                                    }
                                    if (i37 > 0) {
                                        protocol2_2.terminal.getSetup(iArr4[0], iArr4[i36], iArr4[2]);
                                    }
                                    Log.i(TAG, "flags 1: " + newProtocol.param[i2]);
                                }
                            }
                            b7 = b3;
                            b8 = b8;
                            b9 = b9;
                        }
                    }
                    b7 = b3;
                    b8 = b8;
                    b9 = b9;
                }
                b11 = b12;
                b10 = b13;
                i8 = i2 + 1;
                bArr3 = bArr;
                b6 = b6;
                bArr2 = bArr4;
                str10 = str10;
                i = 0;
                i7 = 10;
            } else {
                byte b16 = b6;
                byte[] bArr5 = bArr3;
                String str16 = str10;
                byte b17 = b7;
                byte b18 = b8;
                byte b19 = b9;
                if (protocol2_2.terminal.mBleAccept != 1) {
                    if (i10 == 1 && i9 == 1) {
                        protocol2_2.terminal.mBleAccept = 1;
                        Terminal terminal5 = protocol2_2.terminal;
                        Objects.requireNonNull(terminal5);
                        b = 10;
                        terminal5.counterTrans = 10;
                        Terminal terminal6 = protocol2_2.terminal;
                        Objects.requireNonNull(terminal6);
                        terminal6.modeConnect = 2;
                        int[] iArr5 = new int[8];
                        int i40 = 0;
                        for (int i41 = 8; i40 < i41; i41 = 8) {
                            iArr5[i40] = protocol2_2.terminal.device_ID[i40 + 8];
                            i40++;
                        }
                        protocol2_2.terminal.devices.saveKeyDevice(iArr5);
                        if (protocol2_2.terminal.devices.listDrawerPosition >= 0 && protocol2_2.terminal.devices.listDrawerPosition < protocol2_2.terminal.devices.listDrawer.size()) {
                            protocol2_2.terminal.devices.listDrawer.get(protocol2_2.terminal.devices.listDrawerPosition).isNewDevice = false;
                        }
                        protocol2_2.terminal.devices.saveNewDevice();
                        Log.i(TAG, "save device...");
                    } else {
                        b = 10;
                        if (i10 == 0 || i9 == 0) {
                            protocol2_2.terminal.devices.setTextNameDeviceOnlineWait();
                            protocol2_2.terminal.mBleAccept = 0;
                            Terminal terminal7 = protocol2_2.terminal;
                            Objects.requireNonNull(terminal7);
                            terminal7.counterTrans = 10;
                            Terminal terminal8 = protocol2_2.terminal;
                            Objects.requireNonNull(terminal8);
                            terminal8.modeConnect = 1;
                            Log.i(TAG, "modeConnect: " + protocol2_2.terminal.modeConnect);
                        } else if (i10 == 2 && i9 == 2) {
                            protocol2_2.terminal.devices.setTextNameDeviceOnline();
                            protocol2_2.terminal.mBleAccept = 0;
                            Terminal terminal9 = protocol2_2.terminal;
                            Objects.requireNonNull(terminal9);
                            terminal9.counterTrans = 10;
                            Terminal terminal10 = protocol2_2.terminal;
                            Objects.requireNonNull(terminal10);
                            terminal10.modeConnect = 0;
                            Log.i(TAG, "modeConnect: " + protocol2_2.terminal.modeConnect);
                            Control.isAcceptedBLE = true;
                            Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                            intent4.putExtra(Intents.INTENT_ACCEPTED_BLE_CONNECT, true);
                            if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                protocol2_2.terminal.activity.sendBroadcast(intent4);
                            }
                        }
                    }
                    if (protocol2_2.terminal.modeConnect == 0) {
                        Intent intent5 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        intent5.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                            protocol2_2.terminal.activity.sendBroadcast(intent5);
                        }
                    }
                } else {
                    b = 10;
                }
                if (b13 == 1 && b12 == 1 && b16 == 1) {
                    protocol2_2.terminal.mBleAccept = 1;
                    Terminal terminal11 = protocol2_2.terminal;
                    Objects.requireNonNull(terminal11);
                    terminal11.counterTrans = b;
                    Terminal terminal12 = protocol2_2.terminal;
                    Objects.requireNonNull(terminal12);
                    terminal12.modeConnect = 3;
                    byte b20 = bArr5[9];
                    if (b20 >= 5) {
                        str2 = str16;
                        String str17 = ((((str2 + Integer.toString(bArr5[0] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[1] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[2] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[3] & UByte.MAX_VALUE)) + " ";
                        str3 = b20 >= 8 ? (((((str17 + "(") + Integer.toString(bArr5[5] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[6] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[7] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr5[8] & UByte.MAX_VALUE)) + ")" : str17;
                    } else {
                        str2 = str16;
                        if (b20 == 4) {
                            str3 = (((str2 + Integer.toString((bArr5[0] << 8) + bArr5[1]) + ".") + Integer.toString(bArr5[2] & ByteCompanionObject.MAX_VALUE)) + Integer.toString((bArr5[2] >> 7) & 1)) + Integer.toString(bArr5[3] & UByte.MAX_VALUE);
                        } else if (b20 == 4) {
                            str3 = (((str2 + Integer.toString((bArr5[0] << 8) + bArr5[1]) + ".") + Integer.toString(bArr5[2] & ByteCompanionObject.MAX_VALUE)) + Integer.toString((bArr5[2] >> 7) & 1)) + Integer.toString(bArr5[3] & UByte.MAX_VALUE);
                        } else {
                            str3 = str2;
                        }
                    }
                    if (str3.length() <= 4) {
                        Log.i(TAG, "versionHeater is empty, length: " + ((int) b20));
                    } else {
                        Terminal terminal13 = protocol2_2.terminal;
                        terminal13.deviceType = terminal13.devices.versionToTypeDevice(str3);
                        if (protocol2_2.terminal.deviceType == 0) {
                            Control.isPreheater = false;
                        } else if (protocol2_2.terminal.deviceType == 1 || protocol2_2.terminal.deviceType == 2) {
                            Control.isPreheater = true;
                        }
                        if (protocol2_2.terminal.control != null) {
                            protocol2_2.terminal.control.setViewPreheater(Control.isPreheater);
                        }
                        if (protocol2_2.terminal.devices != null && protocol2_2.terminal.devices.terminal != null && protocol2_2.terminal.devices.terminal.control != null) {
                            protocol2_2.terminal.devices.terminal.control.viewAsTypeDevice(protocol2_2.terminal.deviceType);
                        }
                        Log.i(TAG, "versionHeater: " + str3);
                        Log.i(TAG, "deviceType: " + protocol2_2.terminal.deviceType);
                        if (protocol2_2.terminal.devices != null) {
                            protocol2_2.terminal.devices.addSetupActivity("VERSION_HEATER", str3);
                        }
                        Control.globalVersionHeater = str3;
                        if (protocol2_2.terminal.activity == null || NetworkUtils.isInternetAvailable(protocol2_2.terminal.activity)) {
                            r8 = 0;
                        } else {
                            r8 = 0;
                            SharedPreferences.Editor editorEdit2 = protocol2_2.terminal.activity.getSharedPreferences("user", 0).edit();
                            editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                            editorEdit2.apply();
                        }
                        Control.typeDevice = protocol2_2.terminal.deviceType;
                        byte b21 = bArr5[r8];
                        if (b21 == b && bArr5[2] == 15) {
                            c = 4;
                            if (bArr5[4] == 255) {
                                Control.is14Tc10Mosfet = true;
                                Control.is14TcMiniMosfet = r8;
                            }
                        } else {
                            c = 4;
                        }
                        if (b21 == b && bArr5[2] == 16 && bArr5[c] == 255) {
                            Control.is14Tc10Mosfet = r8;
                            Control.is14TcMiniMosfet = true;
                        } else {
                            Control.is14Tc10Mosfet = r8;
                            Control.is14TcMiniMosfet = r8;
                        }
                    }
                    b2 = 1;
                } else {
                    str2 = str16;
                    b2 = 1;
                }
                if (b17 == b2 && b18 == b2 && b19 == b2) {
                    byte b22 = bArr4[0];
                    byte b23 = bArr4[b2];
                    if (b22 + b23 != 0) {
                        protocol2_2.terminal.assemblyNumberHeater = ((b22 & UByte.MAX_VALUE) << 8) + (b23 & UByte.MAX_VALUE);
                        protocol2_2.terminal.serialNumberHeater = ((bArr4[2] & UByte.MAX_VALUE) << 16) + ((bArr4[3] & UByte.MAX_VALUE) << 8) + (bArr4[4] & UByte.MAX_VALUE);
                        Log.i(TAG, "assembly: " + protocol2_2.terminal.assemblyNumberHeater);
                        Log.i(TAG, "serial: " + protocol2_2.terminal.serialNumberHeater);
                        if (protocol2_2.terminal.assemblyNumberHeater == 65535 || protocol2_2.terminal.assemblyNumberHeater == 0) {
                            if (protocol2_2.terminal.devices != null && protocol2_2.terminal.devices.listDrawerPosition >= 0 && protocol2_2.terminal.devices.listDrawerPosition < protocol2_2.terminal.devices.listDrawer.size()) {
                                Terminal terminal14 = protocol2_2.terminal;
                                terminal14.idHeater = terminal14.devices.listDrawer.get(protocol2_2.terminal.devices.listDrawerPosition).heaterId;
                                if (protocol2_2.terminal.idHeater == null) {
                                    protocol2_2.terminal.idHeater = str2;
                                    Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent6.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                    if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                        protocol2_2.terminal.activity.sendBroadcast(intent6);
                                    }
                                } else if (protocol2_2.terminal.idHeater.isEmpty()) {
                                    protocol2_2.terminal.idHeater = str2;
                                    Intent intent7 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent7.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                    if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                                        protocol2_2.terminal.activity.sendBroadcast(intent7);
                                    }
                                    Control.isNoHeaterSerialNumber = Objects.equals(protocol2_2.terminal.idHeater, str2);
                                }
                            }
                        } else {
                            protocol2_2.terminal.idHeater = protocol2_2.terminal.assemblyNumberHeater + String.format("%07d", Integer.valueOf(protocol2_2.terminal.serialNumberHeater));
                            if (protocol2_2.terminal.idHeater.length() < 11) {
                                for (int i42 = 0; i42 < 11 - protocol2_2.terminal.idHeater.length(); i42++) {
                                    protocol2_2.terminal.idHeater = "0" + protocol2_2.terminal.idHeater;
                                }
                            }
                        }
                        Log.i(TAG, "idHeater BLE: " + protocol2_2.terminal.idHeater);
                        if (protocol2_2.terminal.devices != null) {
                            protocol2_2.terminal.devices.addSetupActivity(Intents.INTENT_ID_DEVICE, protocol2_2.terminal.idHeater);
                            if (protocol2_2.terminal.devices.listDrawerPosition >= 0 && protocol2_2.terminal.devices.listDrawerPosition < protocol2_2.terminal.devices.listDrawer.size() && !Objects.equals(protocol2_2.terminal.devices.listDrawer.get(protocol2_2.terminal.devices.listDrawerPosition).heaterId, protocol2_2.terminal.idHeater)) {
                                Log.i(TAG, "Mysql get story and graph: " + protocol2_2.terminal.devices.listDrawer.get(protocol2_2.terminal.devices.listDrawerPosition).heaterId);
                                protocol2_2.terminal.devices.listDrawer.get(protocol2_2.terminal.devices.listDrawerPosition).heaterId = protocol2_2.terminal.idHeater;
                                protocol2_2.terminal.devices.saveHeaterIdDevice();
                            }
                        }
                    } else {
                        Intent intent8 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent8.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                        if (protocol2_2.terminal.activity != null && !protocol2_2.terminal.activity.isFinishing()) {
                            protocol2_2.terminal.activity.sendBroadcast(intent8);
                        }
                        Control.isNoHeaterSerialNumber = Objects.equals(protocol2_2.terminal.idHeater, str2);
                    }
                } else {
                    Control.isNoHeaterSerialNumber = Objects.equals(protocol2_2.terminal.idHeater, str2);
                }
                if (protocol2_2.terminal.stage != -1 && protocol2_2.terminal.mode != -1) {
                    if (protocol2_2.terminal.control != null) {
                        if (protocol2_2.terminal.stage != protocol2_2.terminal.lastRawStage || protocol2_2.terminal.mode != protocol2_2.terminal.lastRawMode || Control.isChangedSavedDevice) {
                            protocol2_2.terminal.control.setStage(protocol2_2.terminal.stage, protocol2_2.terminal.mode);
                            Log.i(TAG, "setStageMode: " + protocol2_2.terminal.stage + ", " + protocol2_2.terminal.mode);
                        }
                        Terminal terminal15 = protocol2_2.terminal;
                        terminal15.lastRawStage = terminal15.stage;
                        Terminal terminal16 = protocol2_2.terminal;
                        terminal16.lastRawMode = terminal16.mode;
                    }
                    protocol2_2.terminal.stage = -1;
                    protocol2_2.terminal.mode = -1;
                }
                Control.globalBleHeaterSerialNumber = protocol2_2.terminal.idHeater;
                Control.isReadingDataFromBleProtocol = true;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2_2$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        Protocol2_2.lambda$read$3();
                    }
                }, 4000L);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$read$1$com-ddinform-advers-bluetooth-Protocol2_2, reason: not valid java name */
    /* synthetic */ void m654lambda$read$1$comddinformadversbluetoothProtocol2_2() {
        DragonflyServer dragonflyServer = this.terminal.dragonflyServer;
    }

    /* JADX INFO: renamed from: lambda$read$2$com-ddinform-advers-bluetooth-Protocol2_2, reason: not valid java name */
    /* synthetic */ void m655lambda$read$2$comddinformadversbluetoothProtocol2_2() {
        if (Control.isSettingsChanged) {
            Toast.makeText(this.terminal.activity, R.string.toast_settings_saved, 0).show();
        }
    }

    static /* synthetic */ void lambda$read$3() {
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
