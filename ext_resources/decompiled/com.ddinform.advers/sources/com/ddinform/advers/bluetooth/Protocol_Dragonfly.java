package com.ddinform.advers.bluetooth;

import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.widget.TextView;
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
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.UByte;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class Protocol_Dragonfly {
    public static final String TAG = "Protocol_Dragonfly";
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
    boolean isGetPairing = true;

    static /* synthetic */ void lambda$read$0() {
    }

    static /* synthetic */ void lambda$read$2() {
    }

    public Protocol_Dragonfly(Terminal terminal) {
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
                this.terminal.getSetup(63, 64, 0);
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
    /* JADX WARN: Code duplicated, block: B:138:0x038d  */
    /* JADX WARN: Code duplicated, block: B:508:0x0cd8 A[PHI: r11 r14
      0x0cd8: PHI (r11v9 int) = 
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v12 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
      (r11v2 int)
     binds: [B:540:0x0e8f, B:544:0x0e9b, B:532:0x0e29, B:536:0x0e35, B:525:0x0d31, B:527:0x0d37, B:529:0x0d3d, B:530:0x0d3f, B:518:0x0d14, B:520:0x0d1a, B:522:0x0d20, B:523:0x0d22, B:511:0x0ce8, B:513:0x0cee, B:515:0x0cf4, B:516:0x0cf6, B:504:0x0cce, B:507:0x0cd6, B:498:0x0cb7, B:501:0x0cbf, B:484:0x0c6d, B:486:0x0c73, B:488:0x0c79, B:490:0x0c82, B:492:0x0c9d, B:495:0x0ca2, B:496:0x0ca4] A[DONT_GENERATE, DONT_INLINE]
      0x0cd8: PHI (r14v4 int) = 
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v9 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
      (r14v2 int)
     binds: [B:540:0x0e8f, B:544:0x0e9b, B:532:0x0e29, B:536:0x0e35, B:525:0x0d31, B:527:0x0d37, B:529:0x0d3d, B:530:0x0d3f, B:518:0x0d14, B:520:0x0d1a, B:522:0x0d20, B:523:0x0d22, B:511:0x0ce8, B:513:0x0cee, B:515:0x0cf4, B:516:0x0cf6, B:504:0x0cce, B:507:0x0cd6, B:498:0x0cb7, B:501:0x0cbf, B:484:0x0c6d, B:486:0x0c73, B:488:0x0c79, B:490:0x0c82, B:492:0x0c9d, B:495:0x0ca2, B:496:0x0ca4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:557:0x0f2b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:659:0x1367  */
    /* JADX WARN: Code duplicated, block: B:666:0x13ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0145  */
    /* JADX WARN: Code duplicated, block: B:80:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0177  */
    /* JADX WARN: Instruction removed from duplicated block: B:666:0x13ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x0113, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0145, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0177, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v22 */
    public void read(int[] iArr) {
        int i;
        String str;
        int i2;
        byte b;
        String str2;
        int i3;
        ?? r7;
        char c;
        String str3;
        int i4;
        int i5;
        String str4;
        int i6;
        int i7;
        int i8;
        char c2;
        int i9;
        String str5;
        int i10;
        int i11;
        boolean z;
        int i12;
        int i13;
        int i14;
        int i15;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        final Protocol_Dragonfly protocol_Dragonfly = this;
        Control.isReadingBleProtocol = true;
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{0, 0, 0}, new int[]{0, 0, 0}, new long[]{0, 0, 0});
        newProtocol.packet = new byte[20];
        for (int i16 = 0; i16 < 20; i16++) {
            newProtocol.packet[i16] = (byte) iArr[i16];
        }
        boolean zPacketToVal = newProtocol.packetToVal();
        Log.i(TAG, "BUF CONNECT: " + Arrays.toString(iArr));
        if (iArr[0] > 6 || !zPacketToVal) {
            Log.e(TAG, "Incorrect protocol...");
            return;
        }
        byte[] bArr = new byte[12];
        int i17 = 10;
        byte[] bArr2 = new byte[10];
        String str12 = "(";
        String str13 = "";
        if (newProtocol.packet[0] != 3 && newProtocol.packet[0] != 5) {
            if (newProtocol.typeParam[0] == 1) {
                str6 = "F";
            } else if (newProtocol.typeParam[0] == 2) {
                str6 = "R";
            } else if (newProtocol.typeParam[0] == 3) {
                str6 = "A";
            } else if (newProtocol.typeParam[0] == 4) {
                str6 = "C";
            } else {
                str6 = newProtocol.typeParam[0] == 5 ? "G" : "";
            }
            i = 0;
            if (newProtocol.typeParam[1] == 1) {
                str7 = "F";
            } else if (newProtocol.typeParam[1] == 2) {
                str7 = "R";
            } else if (newProtocol.typeParam[1] == 3) {
                str7 = "A";
            } else if (newProtocol.typeParam[1] == 4) {
                str7 = "C";
            } else {
                if (newProtocol.typeParam[1] == 5) {
                    str7 = "G";
                } else {
                    str7 = "";
                }
                if (newProtocol.typeParam[2] == 1) {
                    str8 = "F";
                } else if (newProtocol.typeParam[2] == 2) {
                    str8 = "R";
                } else if (newProtocol.typeParam[2] == 3) {
                    str8 = "A";
                } else if (newProtocol.typeParam[2] == 4) {
                    str8 = "C";
                } else if (newProtocol.typeParam[2] == 5) {
                    str8 = "G";
                } else {
                    str8 = "";
                }
                if (newProtocol.isEmpty[0]) {
                    str9 = "(E";
                } else {
                    str9 = "(";
                }
                if (newProtocol.isWait[0]) {
                    str9 = str9 + "W";
                }
                String str14 = str9 + ")";
                if (newProtocol.isEmpty[1]) {
                    str10 = "(E";
                } else {
                    str10 = "(";
                }
                if (newProtocol.isWait[1]) {
                    str10 = str10 + "W";
                }
                String str15 = str10 + ")";
                if (newProtocol.isEmpty[2]) {
                    str11 = "(E";
                } else {
                    str11 = "(";
                }
                if (newProtocol.isWait[2]) {
                    str11 = str11 + "W";
                }
                Log.i(TAG, "readParameters: " + str6 + newProtocol.numParam[0] + "=" + newProtocol.param[0] + str14 + ", " + str7 + newProtocol.numParam[1] + "=" + newProtocol.param[1] + str15 + ", " + str8 + newProtocol.numParam[2] + "=" + newProtocol.param[2] + (str11 + ")"));
            }
            if (newProtocol.typeParam[2] == 1) {
                str8 = "F";
            } else if (newProtocol.typeParam[2] == 2) {
                str8 = "R";
            } else if (newProtocol.typeParam[2] == 3) {
                str8 = "A";
            } else if (newProtocol.typeParam[2] == 4) {
                str8 = "C";
            } else if (newProtocol.typeParam[2] == 5) {
                str8 = "G";
            } else {
                str8 = "";
            }
            if (newProtocol.isEmpty[0]) {
                str9 = "(E";
            } else {
                str9 = "(";
            }
            if (newProtocol.isWait[0]) {
                str9 = str9 + "W";
            }
            String str16 = str9 + ")";
            if (newProtocol.isEmpty[1]) {
                str10 = "(E";
            } else {
                str10 = "(";
            }
            if (newProtocol.isWait[1]) {
                str10 = str10 + "W";
            }
            String str17 = str10 + ")";
            if (newProtocol.isEmpty[2]) {
                str11 = "(E";
            } else {
                str11 = "(";
            }
            if (newProtocol.isWait[2]) {
                str11 = str11 + "W";
            }
            Log.i(TAG, "readParameters: " + str6 + newProtocol.numParam[0] + "=" + newProtocol.param[0] + str16 + ", " + str7 + newProtocol.numParam[1] + "=" + newProtocol.param[1] + str17 + ", " + str8 + newProtocol.numParam[2] + "=" + newProtocol.param[2] + (str11 + ")"));
        } else {
            i17 = 10;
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
            String str18 = newProtocol.isEmpty[0] ? "(E" : "(";
            if (newProtocol.isWait[0]) {
                str18 = str18 + "W";
            }
            Log.i(TAG, "readArrays: " + str + newProtocol.numParam[0] + "=" + newProtocol.param[0] + (str18 + ")"));
        }
        int i18 = i;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        int i22 = -1;
        int i23 = -1;
        int i24 = -1;
        int i25 = -1;
        int i26 = -1;
        while (true) {
            byte[] bArr3 = bArr2;
            int i27 = i19;
            String str19 = str12;
            byte[] bArr4 = bArr;
            if (i18 < newProtocol.typeParam.length) {
                StringBuilder sb = new StringBuilder("readData typeParam: ");
                sb.append(newProtocol.typeParam[i18]);
                sb.append(", numParam: ");
                sb.append(newProtocol.numParam[i18]);
                sb.append(", isSetter: ");
                sb.append(newProtocol.isSetter[i18]);
                sb.append(", isEmpty: ");
                sb.append(newProtocol.isEmpty[i18]);
                sb.append(", isWait: ");
                sb.append(newProtocol.isWait[i18]);
                sb.append(", param: ");
                int i28 = i20;
                int i29 = i21;
                sb.append(newProtocol.param[i18]);
                Log.i(TAG, sb.toString());
                Control.isReadingDragonflyProtocolTime = System.currentTimeMillis();
                Log.i(TAG, "Reading DragProtocol... " + Control.isReadingDragonflyProtocolTime);
                if (newProtocol.typeParam[i18] == 1) {
                    if (newProtocol.numParam[i18] < protocol_Dragonfly.terminal.isReadFlash.length && !newProtocol.isWait[i18]) {
                        protocol_Dragonfly.terminal.isReadFlash[newProtocol.numParam[i18]] = true;
                        if (newProtocol.isSetter[i18]) {
                            protocol_Dragonfly.terminal.valueWriteFlash[newProtocol.numParam[i18]] = newProtocol.param[i18];
                        }
                    }
                    int i30 = newProtocol.numParam[i18];
                    if (i30 != 3) {
                        if (i30 != 4) {
                            if (i30 != 5) {
                                if (i30 != 63) {
                                    if (i30 != 64) {
                                        switch (i30) {
                                            case 8:
                                                if (newProtocol.isSetter[i18]) {
                                                    if (newProtocol.isEmpty[i18]) {
                                                        i24 = i;
                                                    } else {
                                                        i24 = 1;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 9:
                                                if (newProtocol.isSetter[i18]) {
                                                    if (newProtocol.isEmpty[i18]) {
                                                        i25 = i;
                                                    } else {
                                                        i25 = 1;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 10:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18] && (i13 = (int) newProtocol.param[i18]) >= i17) {
                                                    protocol_Dragonfly.terminal.work_time = i13;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_WORK_TIME, protocol_Dragonfly.terminal.work_time);
                                                    Control.workTime = protocol_Dragonfly.terminal.work_time;
                                                    if (!Control.isCurrentTime && Control.isSliderTime) {
                                                        protocol_Dragonfly.terminal.slider.setPositionTime(protocol_Dragonfly.terminal.work_time, TAG);
                                                    }
                                                }
                                                break;
                                            case 11:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    if (Slider.extractIntFromString(((TextView) protocol_Dragonfly.terminal.activity.findViewById(R.id.text_value)).getText().toString()).intValue() == 100 || ((int) newProtocol.param[i18]) == 0) {
                                                        int i31 = (int) newProtocol.param[i18];
                                                        i14 = i31 + 1;
                                                    } else {
                                                        i14 = (int) newProtocol.param[i18];
                                                    }
                                                    Terminal.valueSetpointPower = i14;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i14);
                                                    if (protocol_Dragonfly.terminal.control.timerNoStatus == 0 && !protocol_Dragonfly.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater && Control.workBy == 3) {
                                                        if (Control.stage != 5) {
                                                            Control.tempDefined = i14;
                                                            protocol_Dragonfly.terminal.slider.setPosition(Control.tempDefined);
                                                        }
                                                    }
                                                }
                                                break;
                                            case 12:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    int i32 = (int) newProtocol.param[i18];
                                                    Terminal.valueSetpointAir = i32;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_AIR_SETPOINT, i32);
                                                    if (protocol_Dragonfly.terminal.control.timerNoStatus == 0 && !protocol_Dragonfly.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater && Control.workBy != 3 && Control.stage != 5) {
                                                        Control.tempDefined = i32;
                                                        protocol_Dragonfly.terminal.slider.setPosition(Control.tempDefined);
                                                    }
                                                }
                                                break;
                                            case 13:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.air_mode = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity("AIR_MODE", protocol_Dragonfly.terminal.air_mode);
                                                    int i33 = protocol_Dragonfly.terminal.air_mode - 1;
                                                    if (Control.workBy != i33) {
                                                        Control.workBy = i33;
                                                        protocol_Dragonfly.terminal.slider.setPosition();
                                                    }
                                                }
                                                break;
                                            case 14:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.vent_in_standby = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_VENT_IN_STANDBY, protocol_Dragonfly.terminal.vent_in_standby);
                                                }
                                                break;
                                            case 15:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.warmup_mode = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_MODE, protocol_Dragonfly.terminal.warmup_mode);
                                                }
                                                break;
                                            case 16:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    int i34 = (int) newProtocol.param[i18];
                                                    Terminal.valueSetpointWarming = i34;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, i34);
                                                    if (protocol_Dragonfly.terminal.control.timerNoStatus == 0 && !protocol_Dragonfly.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && Control.isPreheater && Control.isWarmingUp) {
                                                        Control.tempDefined = i34;
                                                        protocol_Dragonfly.terminal.slider.setPosition(Control.tempDefined);
                                                    }
                                                }
                                                break;
                                            case 17:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    int i35 = (int) newProtocol.param[i18];
                                                    Terminal.valueSetpointPreheater = i35;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, i35);
                                                    if (protocol_Dragonfly.terminal.control.timerNoStatus == 0 && !protocol_Dragonfly.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && Control.isPreheater && !Control.isWarmingUp) {
                                                        Control.tempDefined = i35;
                                                        protocol_Dragonfly.terminal.slider.setPosition(Control.tempDefined);
                                                    }
                                                }
                                                break;
                                            case 18:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.pump_in_standby = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_IN_STANDBY, protocol_Dragonfly.terminal.pump_in_standby);
                                                }
                                                break;
                                            case 19:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.pump_on_engine = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_ON_ENGINE, protocol_Dragonfly.terminal.pump_on_engine);
                                                }
                                                break;
                                            case 20:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.furnace_on = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_ON, protocol_Dragonfly.terminal.furnace_on);
                                                }
                                                break;
                                            case 21:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.furnace_setpoint = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_SETPOINT, protocol_Dragonfly.terminal.furnace_setpoint);
                                                }
                                                break;
                                            case 22:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.signaling_on = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_SIGNALING_ON, protocol_Dragonfly.terminal.signaling_on);
                                                }
                                                break;
                                            case 23:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.engine_on = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_ENGINE_ON, protocol_Dragonfly.terminal.engine_on);
                                                }
                                                break;
                                            case 24:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    if (Slider.extractIntFromString(((TextView) protocol_Dragonfly.terminal.activity.findViewById(R.id.text_value)).getText().toString()).intValue() == 100 || ((int) newProtocol.param[i18]) == 0) {
                                                        int i36 = (int) newProtocol.param[i18];
                                                        i15 = i36 + 1;
                                                    } else {
                                                        i15 = (int) newProtocol.param[i18];
                                                    }
                                                    Terminal.valueSetpointPower = i15;
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i15);
                                                    if (protocol_Dragonfly.terminal.control.timerNoStatus == 0 && !protocol_Dragonfly.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime && !Control.isPreheater && Control.stage == 5) {
                                                        Control.tempDefined = i15;
                                                        protocol_Dragonfly.terminal.slider.setPosition(Control.tempDefined);
                                                    }
                                                }
                                                break;
                                            case 25:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.eco_mode = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_ECO_MODE, protocol_Dragonfly.terminal.eco_mode);
                                                }
                                                break;
                                            case 26:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timers_unlimited = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMERS_UNLIMITED, (int) newProtocol.param[i18], TAG);
                                                    Control.timersUnlimited = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 27:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer1_day = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_DAY, (int) newProtocol.param[i18], TAG);
                                                    Control.timer1Day = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 28:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer2_day = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_DAY, (int) newProtocol.param[i18], TAG);
                                                    Control.timer2Day = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer3_day = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_DAY, (int) newProtocol.param[i18], TAG);
                                                    Control.timer3Day = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 30:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer1_hour = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_HOUR, (int) newProtocol.param[i18], TAG);
                                                    Control.timer1Hour = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer2_hour = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_HOUR, (int) newProtocol.param[i18], TAG);
                                                    Control.timer2Hour = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 32:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer3_hour = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_HOUR, (int) newProtocol.param[i18], TAG);
                                                    Control.timer3Hour = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 33:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer1_minute = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_MINUTE, (int) newProtocol.param[i18], TAG);
                                                    Control.timer1Minute = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 34:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer2_minute = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_MINUTE, (int) newProtocol.param[i18], TAG);
                                                    Control.timer2Minute = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 35:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer3_minute = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_MINUTE, (int) newProtocol.param[i18], TAG);
                                                    Control.timer3Minute = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 36:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer1_on = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_ON, (int) newProtocol.param[i18], TAG);
                                                    Control.timer1On = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 37:
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    protocol_Dragonfly.terminal.timer2_on = (int) newProtocol.param[i18];
                                                    protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_ON, (int) newProtocol.param[i18], TAG);
                                                    Control.timer2On = (int) newProtocol.param[i18];
                                                }
                                                break;
                                            case 38:
                                                if (!newProtocol.isSetter[i18]) {
                                                    if (!newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                        protocol_Dragonfly.terminal.timer3_on = (int) newProtocol.param[i18];
                                                        protocol_Dragonfly.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_ON, (int) newProtocol.param[i18], TAG);
                                                        Control.timer3On = (int) newProtocol.param[i18];
                                                    }
                                                } else if (!newProtocol.isWait[i18]) {
                                                    boolean z2 = newProtocol.isEmpty[i18];
                                                }
                                                break;
                                            default:
                                                switch (i30) {
                                                    case 41:
                                                        if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                            bArr3[i] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                                            bArr3[1] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                                            bArr3[2] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                            bArr3[3] = (byte) (newProtocol.param[i18] & 255);
                                                            Log.i(TAG, "CHECK VERSION 41: " + Arrays.toString(bArr3));
                                                            i26 = 1;
                                                        }
                                                        break;
                                                    case 42:
                                                        if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                            bArr3[4] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                                            bArr3[5] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                                            bArr3[6] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                            bArr3[7] = (byte) (newProtocol.param[i18] & 255);
                                                            Log.i(TAG, "CHECK VERSION 42: " + Arrays.toString(bArr3));
                                                            i27 = 1;
                                                        }
                                                        break;
                                                    case 43:
                                                        if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                            bArr3[8] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                            bArr3[9] = (byte) (newProtocol.param[i18] & 255);
                                                            Log.i(TAG, "CHECK VERSION 43: " + Arrays.toString(bArr3));
                                                            i28 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        switch (i30) {
                                                            case 57:
                                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                                    Log.i(TAG, "assemblerNumber: " + ((int) newProtocol.param[i18]));
                                                                }
                                                                break;
                                                            case 58:
                                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                                    Log.i(TAG, "serialNumber: " + ((int) newProtocol.param[i18]));
                                                                }
                                                                break;
                                                            case 59:
                                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                                    bArr4[i] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                                                    bArr4[1] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                                                    bArr4[2] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                                    bArr4[3] = (byte) (newProtocol.param[i18] & 255);
                                                                    i29 = 1;
                                                                }
                                                                break;
                                                            case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                                    bArr4[4] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                                                    bArr4[5] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                                                    bArr4[6] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                                    bArr4[7] = (byte) (newProtocol.param[i18] & 255);
                                                                    i22 = 1;
                                                                }
                                                                break;
                                                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                                    bArr4[8] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                                                    bArr4[9] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                                                    bArr4[i17] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                                                    bArr4[11] = (byte) (newProtocol.param[i18] & 255);
                                                                    i23 = 1;
                                                                }
                                                                break;
                                                            default:
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                        Log.i(TAG, "IS_SERVICE: " + ((int) newProtocol.param[i18]));
                                    }
                                } else if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    long j = newProtocol.param[i18];
                                    Control.isReadingFkHeaterFromProtocol = true;
                                }
                            } else if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                protocol_Dragonfly.terminal.versionPanel = str13;
                                StringBuilder sb2 = new StringBuilder();
                                Terminal terminal = protocol_Dragonfly.terminal;
                                sb2.append(terminal.versionPanel);
                                sb2.append(Integer.toString((byte) ((newProtocol.param[i18] >> 24) & 255)));
                                sb2.append(".");
                                terminal.versionPanel = sb2.toString();
                                StringBuilder sb3 = new StringBuilder();
                                Terminal terminal2 = protocol_Dragonfly.terminal;
                                sb3.append(terminal2.versionPanel);
                                sb3.append(Integer.toString((byte) ((newProtocol.param[i18] >> 16) & 255)));
                                sb3.append(".");
                                terminal2.versionPanel = sb3.toString();
                                StringBuilder sb4 = new StringBuilder();
                                Terminal terminal3 = protocol_Dragonfly.terminal;
                                sb4.append(terminal3.versionPanel);
                                sb4.append(Integer.toString((byte) ((newProtocol.param[i18] >> 8) & 255)));
                                sb4.append(".");
                                terminal3.versionPanel = sb4.toString();
                                StringBuilder sb5 = new StringBuilder();
                                Terminal terminal4 = protocol_Dragonfly.terminal;
                                sb5.append(terminal4.versionPanel);
                                sb5.append(Integer.toString((byte) (newProtocol.param[i18] & 255)));
                                terminal4.versionPanel = sb5.toString();
                                Log.i(TAG, "versionPanel: " + protocol_Dragonfly.terminal.versionPanel);
                                protocol_Dragonfly.terminal.devices.addSetupActivity("VERSION_PANEL", protocol_Dragonfly.terminal.versionPanel);
                                Control.globalVersionPanel = protocol_Dragonfly.terminal.versionPanel;
                                SharedPreferences.Editor editorEdit = protocol_Dragonfly.terminal.activity.getSharedPreferences("user", i).edit();
                                editorEdit.putString("VERSION_PANEL", Control.globalVersionPanel);
                                editorEdit.apply();
                            }
                        } else if (!newProtocol.isSetter[i18]) {
                            if (newProtocol.isWait[i18]) {
                                i25 = 0;
                            } else if (!newProtocol.isEmpty[i18]) {
                                protocol_Dragonfly.terminal.device_ID[12] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                                protocol_Dragonfly.terminal.device_ID[13] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                                protocol_Dragonfly.terminal.device_ID[14] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                                protocol_Dragonfly.terminal.device_ID[15] = (byte) (newProtocol.param[i18] & 255);
                                i25 = 2;
                            }
                        }
                    } else if (!newProtocol.isSetter[i18]) {
                        if (newProtocol.isWait[i18]) {
                            i24 = 0;
                        } else if (!newProtocol.isEmpty[i18]) {
                            protocol_Dragonfly.terminal.device_ID[8] = (byte) ((newProtocol.param[i18] >> 24) & 255);
                            protocol_Dragonfly.terminal.device_ID[9] = (byte) ((newProtocol.param[i18] >> 16) & 255);
                            protocol_Dragonfly.terminal.device_ID[10] = (byte) ((newProtocol.param[i18] >> 8) & 255);
                            protocol_Dragonfly.terminal.device_ID[11] = (byte) (newProtocol.param[i18] & 255);
                            i24 = 2;
                        }
                    }
                    str3 = str13;
                    i18 = i18;
                    i19 = i27;
                    str4 = str19;
                    i20 = i28;
                    i21 = i29;
                } else {
                    if (newProtocol.typeParam[i18] == 2) {
                        if (newProtocol.numParam[i18] < protocol_Dragonfly.terminal.isReadRam.length && !newProtocol.isWait[i18]) {
                            protocol_Dragonfly.terminal.isReadRam[newProtocol.numParam[i18]] = true;
                        }
                        switch (newProtocol.numParam[i18]) {
                            case 3:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    protocol_Dragonfly.terminal.control.voltage = (float) (newProtocol.param[i18] / 10.0d);
                                    protocol_Dragonfly.terminal.control.viewVoltage();
                                    Log.i(TAG, "voltage: " + protocol_Dragonfly.terminal.control.voltage);
                                    float f = protocol_Dragonfly.terminal.control.voltage * 10.0f;
                                    protocol_Dragonfly = this;
                                    protocol_Dragonfly.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) f, Control.tempAir, Control.tempLiq);
                                }
                                break;
                            case 4:
                            default:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                break;
                            case 5:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    Control.isWarmingUp = newProtocol.param[i18] == 1;
                                    Log.i(TAG, "warmingUp: -1");
                                }
                                break;
                            case 6:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    Control.workTimeCurrent = (int) newProtocol.param[i18];
                                    if (protocol_Dragonfly.terminal.control != null) {
                                        protocol_Dragonfly.terminal.control.viewCurrentTime();
                                    }
                                    Log.i(TAG, "workTimeCurrent: " + Control.workTimeCurrent);
                                }
                                break;
                            case 7:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    int i37 = (int) newProtocol.param[i18];
                                    if (Control.faultCode != i37) {
                                        Control.faultCode = i37;
                                        protocol_Dragonfly.terminal.control.isHideFaultCode = false;
                                        protocol_Dragonfly.terminal.control.viewFaultCode();
                                        if (i37 > 0) {
                                            Intent intent = new Intent(Intents.INTENT_BLE_HEATER_ERROR_DIALOG);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
                                            protocol_Dragonfly.terminal.activity.sendBroadcast(intent);
                                            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                            intent2.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, true);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            protocol_Dragonfly.terminal.activity.sendBroadcast(intent2);
                                        }
                                    }
                                    Log.i(TAG, "faultCode: " + i37);
                                }
                                break;
                            case 8:
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    Control.tempAir = (byte) newProtocol.param[i18];
                                    Control.tempPanel = (byte) newProtocol.param[i18];
                                    protocol_Dragonfly.terminal.control.viewTemperatureFix();
                                    Log.i(TAG, "tempAir: " + Control.tempAir);
                                    float f2 = protocol_Dragonfly.terminal.control.voltage * 10.0f;
                                    protocol_Dragonfly = this;
                                    protocol_Dragonfly.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) f2, Control.tempAir, Control.tempLiq);
                                }
                                break;
                            case 9:
                                if (newProtocol.isSetter[i18] || newProtocol.isWait[i18] || newProtocol.isEmpty[i18]) {
                                    str3 = str13;
                                    i4 = i22;
                                    i12 = i26;
                                    i5 = i27;
                                    str4 = str19;
                                    i6 = i28;
                                    i7 = i29;
                                } else {
                                    Control.tempLiq = (byte) newProtocol.param[i18];
                                    protocol_Dragonfly.terminal.control.viewTemperatureFix();
                                    Log.i(TAG, "tempLiq: " + Control.tempLiq);
                                    float f3 = protocol_Dragonfly.terminal.control.voltage * 10.0f;
                                    str3 = str13;
                                    i4 = i22;
                                    i12 = i26;
                                    i5 = i27;
                                    str4 = str19;
                                    i6 = i28;
                                    i7 = i29;
                                    protocol_Dragonfly = this;
                                    protocol_Dragonfly.checkShiftOfVoltageAndTemp(new Date().getTime() / 1000, (long) f3, Control.tempAir, Control.tempLiq);
                                }
                                break;
                            case 10:
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    protocol_Dragonfly.terminal.stage = (int) newProtocol.param[i18];
                                    Log.i(TAG, "stage: " + protocol_Dragonfly.terminal.stage);
                                }
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                break;
                            case 11:
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    protocol_Dragonfly.terminal.mode = (int) newProtocol.param[i18];
                                    Log.i(TAG, "mode: " + protocol_Dragonfly.terminal.mode);
                                }
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                break;
                            case 12:
                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    Log.i(TAG, "baudrate: " + ((int) newProtocol.param[i18]));
                                }
                                str3 = str13;
                                i4 = i22;
                                i12 = i26;
                                i5 = i27;
                                str4 = str19;
                                i6 = i28;
                                i7 = i29;
                                break;
                        }
                        int i38 = i23;
                        i8 = i12;
                        i23 = i38;
                        i18 = i18;
                    } else {
                        str3 = str13;
                        i4 = i22;
                        int i39 = i26;
                        i5 = i27;
                        str4 = str19;
                        i6 = i28;
                        i7 = i29;
                        if (newProtocol.typeParam[i18] == 3) {
                            int i40 = newProtocol.numParam[i18];
                            if (i40 == 3) {
                                i8 = i39;
                                i23 = i23;
                                if (newProtocol.isSetter[i18] || newProtocol.isWait[i18] || newProtocol.isEmpty[i18]) {
                                    i18 = i18;
                                    i23 = i23;
                                    i8 = i8;
                                } else {
                                    long j2 = newProtocol.index[0];
                                    long j3 = newProtocol.time[0];
                                    long j4 = newProtocol.param[0];
                                    Log.i(TAG, "Array packet, index=" + j2 + ", point=" + protocol_Dragonfly.terminal.indexGraphArray + ", unixTime=" + j3);
                                    if (j3 <= 0) {
                                        i9 = 8;
                                        str5 = Intents.MAIN_BROADCAST_ACTION;
                                    } else if (j2 == protocol_Dragonfly.terminal.indexGraphArray) {
                                        protocol_Dragonfly.terminal.indexGraphArray++;
                                        if (protocol_Dragonfly.terminal.indexGraphArray >= 150) {
                                            protocol_Dragonfly.terminal.indexGraphArray = 0;
                                        }
                                        Terminal.GraphList graphList = new Terminal.GraphList();
                                        graphList.unix = j3;
                                        graphList.voltage = (j4 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                        graphList.temp1 = (j4 >> 8) & 255;
                                        graphList.temp2 = j4 & 255;
                                        protocol_Dragonfly.terminal.graphList.add(graphList);
                                        Date date = new Date((j3 * 1000) - ((long) TimeZone.getDefault().getRawOffset()));
                                        Log.i(TAG, "Read from adapter Graph array[" + j2 + "]=" + date.toString() + ":" + graphList.voltage + "|" + graphList.temp1 + "|" + graphList.temp2);
                                        Calendar calendar = Calendar.getInstance();
                                        calendar.setTime(date);
                                        int i41 = calendar.get(7);
                                        int i42 = i41 + (-2);
                                        if (i42 < 0) {
                                            i42 = i41 + 5;
                                        }
                                        MainActivity.graphArray[MainActivity.startPointGraph].week = i42;
                                        MainActivity.graphArray[MainActivity.startPointGraph].hour = calendar.get(11);
                                        MainActivity.graphArray[MainActivity.startPointGraph].minute = calendar.get(12);
                                        MainActivity.graphArray[MainActivity.startPointGraph].voltage = (float) (graphList.voltage / 10.0d);
                                        MainActivity.graphArray[MainActivity.startPointGraph].temp = (int) MainActivity.celToFar(graphList.temp1);
                                        MainActivity.startPointGraph++;
                                        if (MainActivity.startPointGraph >= 5040) {
                                            i10 = 0;
                                            MainActivity.startPointGraph = 0;
                                        } else {
                                            i10 = 0;
                                        }
                                        AnalyticsActivity.newProtocolGraphToPreferences(protocol_Dragonfly.terminal.activity.getSharedPreferences(protocol_Dragonfly.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, i10).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), i10), graphList.unix, graphList.voltage, (int) graphList.temp1, (int) graphList.temp2);
                                        long j5 = graphList.unix;
                                        long j6 = graphList.voltage;
                                        long j7 = graphList.temp1;
                                        long j8 = graphList.temp2;
                                        str5 = Intents.MAIN_BROADCAST_ACTION;
                                        i9 = 8;
                                        protocol_Dragonfly.checkShiftOfVoltageAndTemp(j5, j6, j7, j8);
                                    } else {
                                        str5 = Intents.MAIN_BROADCAST_ACTION;
                                        i9 = 8;
                                    }
                                    if (j3 == 0) {
                                        protocol_Dragonfly.terminal.isReadGraph = false;
                                        if (protocol_Dragonfly.terminal.graphList.size() > 0 && protocol_Dragonfly.terminal.idHeater != null && protocol_Dragonfly.terminal.idHeater.length() >= i9) {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater);
                                            Intent intent3 = new Intent(str5);
                                            intent3.putExtra(Intents.INTENT_REVIEW_GRAPH, true);
                                            protocol_Dragonfly.terminal.activity.sendBroadcast(intent3);
                                            new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol_Dragonfly$$ExternalSyntheticLambda0
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Protocol_Dragonfly.lambda$read$0();
                                                }
                                            }).start();
                                        } else {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater.length());
                                        }
                                    }
                                }
                            } else if (i40 != 4 || newProtocol.isSetter[i18] || newProtocol.isWait[i18] || newProtocol.isEmpty[i18]) {
                                i23 = i23;
                                i18 = i18;
                                i8 = i39;
                            } else {
                                long j9 = newProtocol.index[0];
                                long j10 = newProtocol.time[0];
                                long j11 = newProtocol.param[0];
                                int i43 = (j10 > 0L ? 1 : (j10 == 0L ? 0 : -1));
                                if (i43 != 0) {
                                    i11 = i43;
                                    if (j9 == protocol_Dragonfly.terminal.storyList.size()) {
                                        Terminal.StoryList storyList = new Terminal.StoryList();
                                        storyList.unix = j10;
                                        storyList.code = j11;
                                        protocol_Dragonfly.terminal.storyList.add(storyList);
                                        Date date2 = new Date((j10 * 1000) - ((long) TimeZone.getDefault().getRawOffset()));
                                        Calendar calendar2 = Calendar.getInstance();
                                        calendar2.setTime(date2);
                                        long timeInMillis = calendar2.getTimeInMillis() / 1000;
                                        long j12 = j11 > 255 ? ((j11 & 65280) >> 8) + (j11 & 255) : j11;
                                        StringBuilder sb6 = new StringBuilder("Read Story array[");
                                        i8 = i39;
                                        sb6.append(j9);
                                        sb6.append("]=");
                                        sb6.append(date2.toString());
                                        sb6.append(":");
                                        sb6.append(storyList.unix);
                                        sb6.append("|");
                                        sb6.append(storyList.code);
                                        Log.i(TAG, sb6.toString());
                                        Log.i(TAG, "TerminalStory idSelectedDevice:" + protocol_Dragonfly.terminal.devices.getIdSelectedDevice());
                                        z = false;
                                        StoryActivity.newProtocolStoryToPreferences(protocol_Dragonfly.terminal.activity.getSharedPreferences(protocol_Dragonfly.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), timeInMillis, (int) j12);
                                    } else {
                                        i8 = i39;
                                    }
                                    if (i11 == 0) {
                                        protocol_Dragonfly.terminal.isReadStory = z;
                                        if (protocol_Dragonfly.terminal.storyList.size() <= 0 && protocol_Dragonfly.terminal.idHeater != null && protocol_Dragonfly.terminal.idHeater.length() >= 8) {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater);
                                            new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol_Dragonfly$$ExternalSyntheticLambda1
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    this.f$0.m656lambda$read$1$comddinformadversbluetoothProtocol_Dragonfly();
                                                }
                                            }).start();
                                        } else {
                                            Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater.length());
                                        }
                                    }
                                    i18 = i18;
                                    i23 = i23;
                                    i8 = i8;
                                } else {
                                    i8 = i39;
                                    i11 = i43;
                                }
                                z = false;
                                if (i11 == 0) {
                                    protocol_Dragonfly.terminal.isReadStory = z;
                                    if (protocol_Dragonfly.terminal.storyList.size() <= 0) {
                                        Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater.length());
                                    } else {
                                        Log.i(TAG, "Mysql, idHeater: " + protocol_Dragonfly.terminal.idHeater.length());
                                    }
                                }
                                i18 = i18;
                                i23 = i23;
                                i8 = i8;
                            }
                        } else {
                            i23 = i23;
                            i18 = i18;
                            i8 = i39;
                            if (newProtocol.typeParam[i18] == 4) {
                                if (newProtocol.numParam[i18] < protocol_Dragonfly.terminal.isReadCommand.length && !newProtocol.isWait[i18]) {
                                    protocol_Dragonfly.terminal.isReadCommand[newProtocol.numParam[i18]] = false;
                                    Log.i(TAG, "send command is ok: " + newProtocol.numParam[i18]);
                                }
                                if (newProtocol.numParam[i18] == 7 && newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                    protocol_Dragonfly.terminal.isWriteSetup = false;
                                    Log.i(TAG, "isWriteSetup isOk");
                                    protocol_Dragonfly.terminal.counterWriteSetup = 0;
                                    protocol_Dragonfly.terminal.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol_Dragonfly$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Protocol_Dragonfly.lambda$read$2();
                                        }
                                    });
                                }
                            } else {
                                char c3 = 5;
                                if (newProtocol.typeParam[i18] == 5) {
                                    int i44 = newProtocol.numParam[i18];
                                    if (i44 != 1) {
                                        c2 = 2;
                                        if (i44 != 2) {
                                            if (i44 == 7) {
                                                if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                    for (int i45 = 0; i45 < 32; i45++) {
                                                        long j13 = 1 << i45;
                                                        if ((newProtocol.param[i18] & j13) == j13) {
                                                            protocol_Dragonfly.terminal.getParameter(i45 + 1);
                                                        }
                                                    }
                                                    Log.i(TAG, "flags 7: " + newProtocol.param[i18]);
                                                }
                                            } else if (i44 == 12 && !newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                                if ((newProtocol.param[i18] & 12) == 12) {
                                                    protocol_Dragonfly.terminal.isReadGraph = true;
                                                    protocol_Dragonfly.terminal.isReadStory = true;
                                                } else if ((newProtocol.param[i18] & 4) == 4) {
                                                    protocol_Dragonfly.terminal.isReadGraph = true;
                                                } else if ((newProtocol.param[i18] & 8) == 8) {
                                                    protocol_Dragonfly.terminal.isReadStory = true;
                                                }
                                                Log.i(TAG, "flags 12: " + newProtocol.param[i18]);
                                            }
                                        } else if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                            int[] iArr2 = new int[3];
                                            iArr2[0] = 0;
                                            int i46 = 1;
                                            iArr2[1] = 0;
                                            iArr2[2] = 0;
                                            int i47 = 0;
                                            int i48 = 0;
                                            while (i47 < 32) {
                                                char c4 = c3;
                                                int i49 = i48;
                                                long j14 = i46 << i47;
                                                if ((newProtocol.param[i18] & j14) == j14) {
                                                    i48 = i49 + 1;
                                                    iArr2[i49] = i47 + 33;
                                                    if (i48 >= 3) {
                                                        i46 = 1;
                                                        protocol_Dragonfly.terminal.getSetup(iArr2[0], iArr2[1], iArr2[2]);
                                                        iArr2[0] = 0;
                                                        iArr2[1] = 0;
                                                        iArr2[2] = 0;
                                                        i48 = 0;
                                                    } else {
                                                        i46 = 1;
                                                    }
                                                } else {
                                                    i46 = 1;
                                                    i48 = i49;
                                                }
                                                i47++;
                                                c3 = c4;
                                            }
                                            if (i48 > 0) {
                                                protocol_Dragonfly.terminal.getSetup(iArr2[0], iArr2[i46], iArr2[2]);
                                            }
                                            Log.i(TAG, "flags 2: " + newProtocol.param[i18]);
                                        }
                                    } else {
                                        c2 = 2;
                                        if (!newProtocol.isSetter[i18] && !newProtocol.isWait[i18] && !newProtocol.isEmpty[i18]) {
                                            int[] iArr3 = new int[3];
                                            iArr3[0] = 0;
                                            int i50 = 1;
                                            iArr3[1] = 0;
                                            iArr3[2] = 0;
                                            int i51 = 0;
                                            int i52 = 0;
                                            while (i51 < 32) {
                                                char c5 = c2;
                                                int i53 = i51;
                                                long j15 = i50 << i51;
                                                if ((newProtocol.param[i18] & j15) == j15) {
                                                    int i54 = i52 + 1;
                                                    iArr3[i52] = i53 + 1;
                                                    if (i54 >= 3) {
                                                        i50 = 1;
                                                        protocol_Dragonfly.terminal.getSetup(iArr3[0], iArr3[1], iArr3[c5]);
                                                        iArr3[0] = 0;
                                                        iArr3[1] = 0;
                                                        iArr3[c5] = 0;
                                                        i52 = 0;
                                                    } else {
                                                        i50 = 1;
                                                        i52 = i54;
                                                    }
                                                } else {
                                                    i50 = 1;
                                                }
                                                i51 = i53 + 1;
                                                c2 = c5;
                                            }
                                            char c6 = c2;
                                            if (i52 > 0) {
                                                protocol_Dragonfly.terminal.getSetup(iArr3[0], iArr3[i50], iArr3[c6]);
                                            }
                                            Log.i(TAG, "flags 1: " + newProtocol.param[i18]);
                                        }
                                    }
                                }
                            }
                            i26 = i8;
                            i19 = i5;
                            i20 = i6;
                            i21 = i7;
                            i22 = i4;
                            i23 = i23;
                        }
                    }
                    i26 = i8;
                    i19 = i5;
                    i20 = i6;
                    i21 = i7;
                    i22 = i4;
                    i23 = i23;
                }
                i18++;
                bArr2 = bArr3;
                bArr = bArr4;
                str12 = str4;
                str13 = str3;
                i17 = 10;
                i = 0;
            } else {
                String str20 = str13;
                int i55 = i20;
                int i56 = i21;
                int i57 = i22;
                int i58 = i23;
                int i59 = i26;
                if (protocol_Dragonfly.terminal.mBleAccept != 1) {
                    if (i24 == 1 && i25 == 1) {
                        protocol_Dragonfly.terminal.mBleAccept = 1;
                        Terminal terminal5 = protocol_Dragonfly.terminal;
                        Objects.requireNonNull(terminal5);
                        b = 10;
                        terminal5.counterTrans = 10;
                        Terminal terminal6 = protocol_Dragonfly.terminal;
                        Objects.requireNonNull(terminal6);
                        terminal6.modeConnect = 2;
                        int[] iArr4 = new int[8];
                        System.arraycopy(protocol_Dragonfly.terminal.device_ID, 8, iArr4, 0, 8);
                        protocol_Dragonfly.terminal.devices.saveKeyDevice(iArr4);
                        if (protocol_Dragonfly.terminal.devices.listDrawerPosition >= 0 && protocol_Dragonfly.terminal.devices.listDrawerPosition < protocol_Dragonfly.terminal.devices.listDrawer.size()) {
                            protocol_Dragonfly.terminal.devices.listDrawer.get(protocol_Dragonfly.terminal.devices.listDrawerPosition).isNewDevice = false;
                        }
                        protocol_Dragonfly.terminal.devices.saveNewDevice();
                        Log.i(TAG, "save device...");
                    } else {
                        b = 10;
                        if (i24 == 0 || i25 == 0) {
                            protocol_Dragonfly.terminal.devices.setTextNameDeviceOnlineWait();
                            protocol_Dragonfly.terminal.mBleAccept = 0;
                            Terminal terminal7 = protocol_Dragonfly.terminal;
                            Objects.requireNonNull(terminal7);
                            terminal7.counterTrans = 10;
                            Terminal terminal8 = protocol_Dragonfly.terminal;
                            Objects.requireNonNull(terminal8);
                            terminal8.modeConnect = 1;
                            Log.i(TAG, "modeConnect: " + protocol_Dragonfly.terminal.modeConnect);
                            Control.isAcceptedBLE = true;
                            Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                            intent4.putExtra(Intents.INTENT_ACCEPTED_BLE_CONNECT, true);
                            protocol_Dragonfly.terminal.activity.sendBroadcast(intent4);
                        } else if (i24 == 2 && i25 == 2) {
                            protocol_Dragonfly.terminal.devices.setTextNameDeviceOnline();
                            protocol_Dragonfly.terminal.mBleAccept = 0;
                            Terminal terminal9 = protocol_Dragonfly.terminal;
                            Objects.requireNonNull(terminal9);
                            terminal9.counterTrans = 10;
                            Terminal terminal10 = protocol_Dragonfly.terminal;
                            Objects.requireNonNull(terminal10);
                            terminal10.modeConnect = 0;
                            Log.i(TAG, "modeConnect: " + protocol_Dragonfly.terminal.modeConnect);
                        }
                    }
                    if (protocol_Dragonfly.terminal.modeConnect == 0) {
                        Intent intent5 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        i2 = 1;
                        intent5.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        protocol_Dragonfly.terminal.activity.sendBroadcast(intent5);
                    } else {
                        i2 = 1;
                    }
                } else {
                    i2 = 1;
                    b = 10;
                }
                if (i59 == i2 && i27 == i2 && i55 == i2) {
                    protocol_Dragonfly.terminal.mBleAccept = i2;
                    Terminal terminal11 = protocol_Dragonfly.terminal;
                    Objects.requireNonNull(terminal11);
                    terminal11.counterTrans = b;
                    Terminal terminal12 = protocol_Dragonfly.terminal;
                    Objects.requireNonNull(terminal12);
                    terminal12.modeConnect = 3;
                    byte b2 = bArr3[9];
                    str2 = str20;
                    String str21 = ((((((((((str2 + (bArr3[0] & UByte.MAX_VALUE) + ".") + (bArr3[1] & UByte.MAX_VALUE) + ".") + (bArr3[2] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr3[3] & UByte.MAX_VALUE)) + " ") + str19) + (bArr3[5] & UByte.MAX_VALUE) + ".") + (bArr3[6] & UByte.MAX_VALUE) + ".") + (bArr3[7] & UByte.MAX_VALUE) + ".") + Integer.toString(bArr3[8] & UByte.MAX_VALUE)) + ")";
                    if (str21.length() > 4) {
                        Terminal terminal13 = protocol_Dragonfly.terminal;
                        terminal13.deviceType = terminal13.devices.versionToTypeDevice(str21);
                        if (protocol_Dragonfly.terminal.deviceType == 0) {
                            Control.isPreheater = false;
                        } else if (protocol_Dragonfly.terminal.deviceType == 1 || protocol_Dragonfly.terminal.deviceType == 2) {
                            Control.isPreheater = true;
                        }
                        if (protocol_Dragonfly.terminal.control != null) {
                            protocol_Dragonfly.terminal.control.setViewPreheater(Control.isPreheater);
                        }
                        if (protocol_Dragonfly.terminal.devices != null && protocol_Dragonfly.terminal.devices.terminal != null && protocol_Dragonfly.terminal.devices.terminal.control != null) {
                            protocol_Dragonfly.terminal.devices.terminal.control.viewAsTypeDevice(protocol_Dragonfly.terminal.deviceType);
                        }
                        Log.i(TAG, "versionHeater: " + str21);
                        Log.i(TAG, "deviceType: " + protocol_Dragonfly.terminal.deviceType);
                        protocol_Dragonfly.terminal.devices.addSetupActivity("VERSION_HEATER", str21);
                        Control.globalVersionHeater = str21;
                        Control.isReadingVersionFromProtocol = true;
                        if (NetworkUtils.isInternetAvailable(protocol_Dragonfly.terminal.activity)) {
                            r7 = 0;
                        } else {
                            r7 = 0;
                            SharedPreferences.Editor editorEdit2 = protocol_Dragonfly.terminal.activity.getSharedPreferences("user", 0).edit();
                            editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                            editorEdit2.apply();
                        }
                        SharedPreferences.Editor editorEdit3 = protocol_Dragonfly.terminal.activity.getSharedPreferences("user", r7).edit();
                        editorEdit3.putString("VERSION_HEATER", Control.globalVersionHeater);
                        editorEdit3.apply();
                        Control.typeDevice = protocol_Dragonfly.terminal.deviceType;
                        byte b3 = bArr3[r7];
                        if (b3 == b && bArr3[2] == 15) {
                            c = 4;
                            if (bArr3[4] == 255) {
                                Control.is14Tc10Mosfet = true;
                                Control.is14TcMiniMosfet = r7;
                            }
                        } else {
                            c = 4;
                        }
                        if (b3 == b && bArr3[2] == 16 && bArr3[c] == 255) {
                            Control.is14Tc10Mosfet = r7;
                            Control.is14TcMiniMosfet = true;
                        } else {
                            Control.is14Tc10Mosfet = r7;
                            Control.is14TcMiniMosfet = r7;
                        }
                    } else {
                        Log.i(TAG, "versionHeater is empty, length: " + ((int) b2));
                    }
                    i3 = 1;
                } else {
                    str2 = str20;
                    i3 = i2;
                }
                if (i56 == i3 && i57 == i3 && i58 == i3) {
                    byte b4 = bArr4[0];
                    byte b5 = bArr4[i3];
                    if (b4 + b5 != 0) {
                        protocol_Dragonfly.terminal.assemblyNumberHeater = ((b4 & UByte.MAX_VALUE) << 8) + (b5 & UByte.MAX_VALUE);
                        protocol_Dragonfly.terminal.serialNumberHeater = ((bArr4[2] & UByte.MAX_VALUE) << 16) + ((bArr4[3] & UByte.MAX_VALUE) << 8) + (255 & bArr4[4]);
                        Log.i(TAG, "assembly numb: " + protocol_Dragonfly.terminal.assemblyNumberHeater);
                        Log.i(TAG, "serial numb: " + protocol_Dragonfly.terminal.serialNumberHeater);
                        if (protocol_Dragonfly.terminal.assemblyNumberHeater == 65535 || protocol_Dragonfly.terminal.assemblyNumberHeater == 0) {
                            if (protocol_Dragonfly.terminal.devices != null && protocol_Dragonfly.terminal.devices.listDrawerPosition >= 0 && protocol_Dragonfly.terminal.devices.listDrawerPosition < protocol_Dragonfly.terminal.devices.listDrawer.size()) {
                                Terminal terminal14 = protocol_Dragonfly.terminal;
                                terminal14.idHeater = terminal14.devices.listDrawer.get(protocol_Dragonfly.terminal.devices.listDrawerPosition).heaterId;
                                if (protocol_Dragonfly.terminal.idHeater == null) {
                                    protocol_Dragonfly.terminal.idHeater = str2;
                                    Intent intent6 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent6.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                    protocol_Dragonfly.terminal.activity.sendBroadcast(intent6);
                                } else if (protocol_Dragonfly.terminal.idHeater.isEmpty()) {
                                    protocol_Dragonfly.terminal.idHeater = str2;
                                    Intent intent7 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                    intent7.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                    protocol_Dragonfly.terminal.activity.sendBroadcast(intent7);
                                }
                            }
                        } else {
                            protocol_Dragonfly.terminal.idHeater = protocol_Dragonfly.terminal.assemblyNumberHeater + String.format("%07d", Integer.valueOf(protocol_Dragonfly.terminal.serialNumberHeater));
                            if (protocol_Dragonfly.terminal.idHeater.length() < 11) {
                                for (int i60 = 0; i60 < 11 - protocol_Dragonfly.terminal.idHeater.length(); i60++) {
                                    protocol_Dragonfly.terminal.idHeater = "0" + protocol_Dragonfly.terminal.idHeater;
                                }
                            }
                        }
                        Log.i(TAG, "idHeater: " + protocol_Dragonfly.terminal.idHeater);
                        if (protocol_Dragonfly.terminal.devices != null) {
                            protocol_Dragonfly.terminal.devices.addSetupActivity(Intents.INTENT_ID_DEVICE, protocol_Dragonfly.terminal.idHeater);
                            if (protocol_Dragonfly.terminal.devices.listDrawerPosition >= 0 && protocol_Dragonfly.terminal.devices.listDrawerPosition < protocol_Dragonfly.terminal.devices.listDrawer.size() && !Objects.equals(protocol_Dragonfly.terminal.devices.listDrawer.get(protocol_Dragonfly.terminal.devices.listDrawerPosition).heaterId, protocol_Dragonfly.terminal.idHeater)) {
                                Log.i(TAG, "Mysql get story and graph: " + protocol_Dragonfly.terminal.devices.listDrawer.get(protocol_Dragonfly.terminal.devices.listDrawerPosition).heaterId);
                                protocol_Dragonfly.terminal.devices.listDrawer.get(protocol_Dragonfly.terminal.devices.listDrawerPosition).heaterId = protocol_Dragonfly.terminal.idHeater;
                                protocol_Dragonfly.terminal.devices.saveHeaterIdDevice();
                            }
                        }
                    } else {
                        Intent intent8 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent8.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                        protocol_Dragonfly.terminal.activity.sendBroadcast(intent8);
                        Control.globalBleHeaterSerialNumber = protocol_Dragonfly.terminal.idHeater;
                    }
                } else {
                    Control.isNoHeaterSerialNumber = Objects.equals(protocol_Dragonfly.terminal.idHeater, str2);
                }
                if (protocol_Dragonfly.terminal.stage != -1 && protocol_Dragonfly.terminal.mode != -1) {
                    protocol_Dragonfly.terminal.control.setStage(protocol_Dragonfly.terminal.stage, protocol_Dragonfly.terminal.mode);
                    Log.i(TAG, "setStageMode: " + protocol_Dragonfly.terminal.stage + ", " + protocol_Dragonfly.terminal.mode);
                    protocol_Dragonfly.terminal.stage = -1;
                    protocol_Dragonfly.terminal.mode = -1;
                }
                Control.globalBleHeaterSerialNumber = protocol_Dragonfly.terminal.idHeater;
                Control.isReadingDataFromBleProtocol = true;
                Control.isReadingVersionFromProtocol = true;
                Log.i(TAG, "PROTOCOL BLE HEATER SERIAL NUMBER: " + Control.globalBleHeaterSerialNumber);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$read$1$com-ddinform-advers-bluetooth-Protocol_Dragonfly, reason: not valid java name */
    /* synthetic */ void m656lambda$read$1$comddinformadversbluetoothProtocol_Dragonfly() {
        DragonflyServer dragonflyServer = this.terminal.dragonflyServer;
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
                new MysqlActivity(this.terminal.activity, Intents.ECO_BROADCAST_ACTION, Intents.INTENT_GRAPHS_ENDPOINT, "parameters", Control.globalBleHeaterSerialNumber).execute("unix", Long.toString(j), "voltage", Long.toString(j2), "temp1", Long.toString(j3), "temp2", Long.toString(j4));
            } else {
                Log.e(TAG, "setBleGraphs fault, idHeater:" + Control.globalBleHeaterSerialNumber);
            }
            Log.d(TAG, "graphSend: temp1: " + j3 + " temp2: " + j4 + " voltage: " + j2);
            this.isDataCanBeSent = false;
        }
    }
}
