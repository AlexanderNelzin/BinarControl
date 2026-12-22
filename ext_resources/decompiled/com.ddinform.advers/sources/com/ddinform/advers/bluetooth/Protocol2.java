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
import com.ddinform.advers.R;
import com.ddinform.advers.Slider;
import com.ddinform.advers.activities.story.StoryActivity;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.activities.timers.TimersActivity;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.UByte;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: loaded from: classes.dex */
public class Protocol2 {
    private static final String TAG = "Protocol2";
    boolean isCheckNoActualBleVersion = true;
    boolean isShowNoSerialNumber = true;
    Terminal terminal;

    static /* synthetic */ void lambda$read$1() {
    }

    public Protocol2(Terminal terminal) {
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
        int i3 = 11;
        if (this.terminal.modeConnect == 3) {
            this.terminal.getParameters(3, 8, 9);
            this.terminal.getParameters(10, 11, 6);
            this.terminal.getParameters(5, 7, 4);
            Log.i("TEST_BEZ_v2", "deviceType:" + this.terminal.deviceType);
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
            int i4 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i4 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(13, 11, 12);
            int i5 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i5 < 2) {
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
            int i6 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i6 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 14, 5);
            int i7 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i7 < 2) {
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
            int i8 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i8 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 15, 16);
            int i9 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i9 < 2) {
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
            int i10 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i10 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(17, 18, 19);
            int i11 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i11 < 2) {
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
            int i12 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i12 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(20, 21, 22);
            int i13 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i13 < 2) {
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
            int i14 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i14 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(23, 5, 0);
            int i15 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i15 < 2) {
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
            int i16 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i16 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(10, 24, 25);
            int i17 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i17 < 2) {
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
            int i18 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i18 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSetup(5, 0, 0);
            int i19 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i19 < 2) {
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
            int i20 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i20 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(27, 28, 29);
            int i21 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i21 < 2) {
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
            int i22 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i22 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(30, 31, 32);
            int i23 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i23 < 2) {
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
            int i24 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i24 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(33, 34, 35);
            int i25 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i25 < 2) {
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
            int i26 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i26 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(36, 37, 38);
            int i27 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i27 < 2) {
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
            int i28 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i28 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getTimers(26, 0, 0);
            int i29 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i29 < 2) {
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
            int i30 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i30 < 10) {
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
            int i31 = this.terminal.counterTrans;
            Objects.requireNonNull(this.terminal);
            if (i31 < 10) {
                this.terminal.counterTrans++;
                return;
            }
            this.terminal.counterTrans = 0;
            this.terminal.getSerialNumberHeater();
            int i32 = this.terminal.counterFault;
            Objects.requireNonNull(this.terminal);
            if (i32 < 2) {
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
            this.terminal.getParameters(3, 8, 9);
            this.terminal.getParameters(10, 11, 6);
            this.terminal.getParameters(5, 7, 4);
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 20) {
            if (Control.isPreheater) {
                Terminal terminal34 = this.terminal;
                terminal34.getArrays(4, terminal34.storyList.size(), 1, 0, 3, this.terminal.indexGraphArray);
            } else {
                Terminal terminal35 = this.terminal;
                terminal35.getArrays(4, terminal35.storyList.size(), 2, 0, 3, this.terminal.indexGraphArray);
            }
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 21) {
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 22) {
            if (Control.isPreheater) {
                i3 = Control.isWarmingUp ? 16 : 17;
            } else if (Control.workBy != 3 && Control.stage != 5) {
                i3 = 12;
            }
            if (!Slider.isPush && !this.terminal.isWriteSetupNow()) {
                this.terminal.getSetup(i3, 0, 0);
            }
            this.terminal.modeConnect++;
            return;
        }
        if (this.terminal.modeConnect == 23) {
            boolean z = TimersActivity.isAction;
            this.terminal.modeConnect++;
            return;
        }
        this.terminal.modeConnect = 19;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b7 A[PHI: r15
      0x02b7: PHI (r15v32 int) = 
      (r15v31 int)
      (r15v31 int)
      (r15v31 int)
      (r15v33 int)
      (r15v34 int)
      (r15v35 int)
      (r15v35 int)
      (r15v35 int)
      (r15v35 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v36 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v37 int)
      (r15v38 int)
      (r15v38 int)
      (r15v38 int)
      (r15v38 int)
      (r15v38 int)
      (r15v38 int)
      (r15v39 int)
      (r15v39 int)
      (r15v39 int)
      (r15v39 int)
      (r15v39 int)
      (r15v40 int)
      (r15v40 int)
      (r15v40 int)
      (r15v40 int)
      (r15v40 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v41 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v42 int)
      (r15v43 int)
      (r15v43 int)
      (r15v43 int)
      (r15v43 int)
      (r15v44 int)
      (r15v44 int)
      (r15v44 int)
      (r15v44 int)
      (r15v45 int)
      (r15v45 int)
      (r15v45 int)
      (r15v46 int)
      (r15v46 int)
      (r15v46 int)
      (r15v46 int)
      (r15v47 int)
      (r15v47 int)
      (r15v47 int)
      (r15v47 int)
      (r15v48 int)
      (r15v48 int)
      (r15v48 int)
      (r15v48 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v49 int)
      (r15v50 int)
      (r15v50 int)
      (r15v50 int)
      (r15v50 int)
      (r15v51 int)
      (r15v51 int)
      (r15v51 int)
      (r15v51 int)
      (r15v52 int)
      (r15v52 int)
      (r15v52 int)
      (r15v52 int)
      (r15v53 int)
      (r15v53 int)
      (r15v53 int)
      (r15v53 int)
      (r15v54 int)
      (r15v54 int)
      (r15v54 int)
      (r15v54 int)
      (r15v55 int)
      (r15v55 int)
      (r15v55 int)
      (r15v55 int)
      (r15v56 int)
      (r15v56 int)
      (r15v56 int)
      (r15v56 int)
      (r15v57 int)
      (r15v57 int)
      (r15v57 int)
      (r15v57 int)
      (r15v58 int)
      (r15v58 int)
      (r15v58 int)
      (r15v58 int)
      (r15v59 int)
      (r15v59 int)
      (r15v59 int)
      (r15v59 int)
      (r15v60 int)
      (r15v60 int)
      (r15v60 int)
      (r15v60 int)
      (r15v61 int)
      (r15v61 int)
      (r15v61 int)
      (r15v61 int)
      (r15v62 int)
      (r15v62 int)
      (r15v62 int)
      (r15v62 int)
      (r15v63 int)
      (r15v63 int)
      (r15v64 int)
      (r15v65 int)
     binds: [B:513:0x0c86, B:515:0x0c8c, B:517:0x0c92, B:507:0x0c6a, B:501:0x0c4e, B:491:0x0c17, B:493:0x0c1d, B:495:0x0c23, B:499:0x0c41, B:447:0x0b55, B:449:0x0b5b, B:451:0x0b61, B:473:0x0bc5, B:475:0x0bcd, B:477:0x0bd1, B:480:0x0bd7, B:482:0x0bdf, B:484:0x0be8, B:486:0x0bf5, B:488:0x0c01, B:489:0x0c03, B:420:0x0ad9, B:422:0x0adf, B:424:0x0ae5, B:429:0x0b03, B:431:0x0b0b, B:433:0x0b0f, B:436:0x0b15, B:438:0x0b1d, B:440:0x0b26, B:442:0x0b33, B:444:0x0b3f, B:445:0x0b41, B:406:0x0a8d, B:408:0x0a93, B:410:0x0a99, B:415:0x0ac1, B:417:0x0ac9, B:418:0x0acb, B:397:0x0a5c, B:399:0x0a62, B:401:0x0a68, B:403:0x0a77, B:404:0x0a79, B:388:0x0a2b, B:390:0x0a31, B:392:0x0a37, B:394:0x0a46, B:395:0x0a48, B:368:0x09c9, B:370:0x09cf, B:372:0x09d5, B:374:0x09ed, B:376:0x09f5, B:378:0x09f9, B:381:0x09ff, B:383:0x0a07, B:385:0x0a0f, B:386:0x0a11, B:348:0x0967, B:350:0x096d, B:352:0x0973, B:354:0x098b, B:356:0x0993, B:358:0x0997, B:361:0x099d, B:363:0x09a5, B:365:0x09ad, B:366:0x09af, B:341:0x093c, B:343:0x0942, B:345:0x0948, B:346:0x094a, B:334:0x0911, B:336:0x0917, B:338:0x091d, B:339:0x091f, B:329:0x08ec, B:331:0x08f2, B:332:0x08f4, B:322:0x08c1, B:324:0x08c7, B:326:0x08cd, B:327:0x08cf, B:315:0x0896, B:317:0x089c, B:319:0x08a2, B:320:0x08a4, B:308:0x086b, B:310:0x0871, B:312:0x0877, B:313:0x0879, B:272:0x07be, B:274:0x07c4, B:276:0x07ca, B:294:0x0828, B:296:0x0830, B:298:0x0834, B:301:0x083a, B:303:0x0842, B:305:0x084f, B:306:0x0851, B:265:0x0793, B:267:0x0799, B:269:0x079f, B:270:0x07a1, B:258:0x075f, B:260:0x0765, B:262:0x076b, B:263:0x076d, B:251:0x072b, B:253:0x0731, B:255:0x0737, B:256:0x0739, B:244:0x06f7, B:246:0x06fd, B:248:0x0703, B:249:0x0705, B:237:0x06c3, B:239:0x06c9, B:241:0x06cf, B:242:0x06d1, B:230:0x068f, B:232:0x0695, B:234:0x069b, B:235:0x069d, B:223:0x065b, B:225:0x0661, B:227:0x0667, B:228:0x0669, B:216:0x0627, B:218:0x062d, B:220:0x0633, B:221:0x0635, B:209:0x05f3, B:211:0x05f9, B:213:0x05ff, B:214:0x0601, B:202:0x05bf, B:204:0x05c5, B:206:0x05cb, B:207:0x05cd, B:195:0x058b, B:197:0x0591, B:199:0x0597, B:200:0x0599, B:188:0x0557, B:190:0x055d, B:192:0x0563, B:193:0x0565, B:181:0x0523, B:183:0x0529, B:185:0x052f, B:186:0x0531, B:178:0x0516, B:179:0x0518, B:176:0x04ef, B:112:0x02b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x0844  */
    /* JADX WARN: Code duplicated, block: B:306:0x0851  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v435 */
    /* JADX WARN: Type inference failed for: r0v436 */
    /* JADX WARN: Type inference failed for: r0v590 */
    /* JADX WARN: Type inference failed for: r0v591 */
    /* JADX WARN: Type inference failed for: r0v926 */
    /* JADX WARN: Type inference failed for: r0v927 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v84 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v78 */
    /* JADX WARN: Type inference failed for: r6v79 */
    /* JADX WARN: Type inference failed for: r6v80 */
    /* JADX WARN: Type inference failed for: r6v81 */
    /* JADX WARN: Type inference failed for: r6v82 */
    /* JADX WARN: Type inference failed for: r6v83 */
    /* JADX WARN: Type inference failed for: r6v84 */
    /* JADX WARN: Type inference failed for: r6v85 */
    /* JADX WARN: Type inference failed for: r6v86 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r6v88 */
    /* JADX WARN: Type inference failed for: r6v89 */
    /* JADX WARN: Type inference failed for: r6v90 */
    /* JADX WARN: Type inference failed for: r6v91 */
    /* JADX WARN: Type inference failed for: r6v92 */
    /* JADX WARN: Type inference failed for: r6v93 */
    /* JADX WARN: Type inference failed for: r6v94 */
    /* JADX WARN: Type inference failed for: r6v95 */
    /* JADX WARN: Type inference failed for: r7v104 */
    /* JADX WARN: Type inference failed for: r7v105 */
    /* JADX WARN: Type inference failed for: r7v106 */
    /* JADX WARN: Type inference failed for: r7v107 */
    /* JADX WARN: Type inference failed for: r7v108 */
    /* JADX WARN: Type inference failed for: r7v109 */
    /* JADX WARN: Type inference failed for: r7v110 */
    /* JADX WARN: Type inference failed for: r7v111 */
    /* JADX WARN: Type inference failed for: r7v112 */
    /* JADX WARN: Type inference failed for: r7v113 */
    /* JADX WARN: Type inference failed for: r7v114 */
    /* JADX WARN: Type inference failed for: r7v115 */
    /* JADX WARN: Type inference failed for: r7v116 */
    /* JADX WARN: Type inference failed for: r7v117 */
    /* JADX WARN: Type inference failed for: r7v118 */
    /* JADX WARN: Type inference failed for: r7v119 */
    /* JADX WARN: Type inference failed for: r7v120 */
    /* JADX WARN: Type inference failed for: r7v121 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r7v97 */
    /* JADX WARN: Type inference failed for: r7v98 */
    public void read(int[] iArr) {
        String str;
        char c;
        int i;
        String str2;
        String str3;
        String str4;
        byte b;
        int i2;
        long j;
        int i3;
        TextView textView;
        Integer numExtractIntFromString;
        int i4;
        int i5;
        int i6;
        TextView textView2;
        Integer numExtractIntFromString2;
        String str5;
        String str6;
        if (iArr == null || iArr.length < 20) {
            StringBuilder sb = new StringBuilder("Protocol2: buf is null or too short: ");
            sb.append(iArr != null ? Integer.valueOf(iArr.length) : "null");
            Log.w(TAG, sb.toString());
            return;
        }
        boolean z = false;
        NewProtocol newProtocol = new NewProtocol(new boolean[]{false, false, false}, new int[]{0, 0, 0}, new int[]{0, 0, 0}, new long[]{0, 0, 0});
        newProtocol.packet = new byte[20];
        for (int i7 = 0; i7 < 20; i7++) {
            newProtocol.packet[i7] = (byte) iArr[i7];
        }
        boolean zPacketToVal = newProtocol.packetToVal();
        if (newProtocol.packet[0] == 5) {
            return;
        }
        if (newProtocol.packet[0] > 5 || !zPacketToVal) {
            Log.e(TAG, "Incorrect protocol...");
            return;
        }
        byte[] bArr = new byte[12];
        byte[] bArr2 = new byte[10];
        String str7 = "F";
        String str8 = ")";
        String str9 = "(";
        String str10 = "";
        if (newProtocol.packet[0] != 3) {
            if (newProtocol.typeParam[0] == 1) {
                str5 = "F";
            } else if (newProtocol.typeParam[0] == 2) {
                str5 = "R";
            } else if (newProtocol.typeParam[0] == 4) {
                str5 = "C";
            } else {
                str5 = "";
            }
            if (newProtocol.typeParam[1] == 1) {
                str6 = "F";
            } else if (newProtocol.typeParam[1] == 2) {
                str6 = "R";
            } else {
                str6 = newProtocol.typeParam[1] == 4 ? "C" : "";
            }
            if (newProtocol.typeParam[2] != 1) {
                if (newProtocol.typeParam[2] == 2) {
                    str7 = "R";
                } else {
                    str7 = newProtocol.typeParam[2] == 4 ? "C" : "";
                }
            }
            String str11 = newProtocol.isEmpty[z] ? "(E" : "(";
            if (newProtocol.isWait[z]) {
                str11 = str11 + "W";
            }
            String str12 = str11 + ")";
            String str13 = newProtocol.isEmpty[1] ? "(E" : "(";
            if (newProtocol.isWait[1]) {
                str13 = str13 + "W";
            }
            String str14 = str13 + ")";
            String str15 = newProtocol.isEmpty[2] ? "(E" : "(";
            if (newProtocol.isWait[2]) {
                str15 = str15 + "W";
            }
            Log.i(TAG, "readParameters: " + str5 + newProtocol.numParam[z] + "=" + newProtocol.param[z] + str12 + ", " + str6 + newProtocol.numParam[1] + "=" + newProtocol.param[1] + str14 + ", " + str7 + newProtocol.numParam[2] + "=" + newProtocol.param[2] + (str15 + ")"));
        } else {
            z = false;
            if (newProtocol.typeParam[0] != 1) {
                if (newProtocol.typeParam[0] == 2) {
                    str7 = "R";
                } else {
                    str7 = newProtocol.typeParam[0] == 4 ? "C" : "";
                }
            }
            String str16 = newProtocol.isEmpty[0] ? "(E" : "(";
            if (newProtocol.isWait[0]) {
                str16 = str16 + "W";
            }
            Log.i(TAG, "readArrays: " + str7 + newProtocol.numParam[0] + "=" + newProtocol.param[0] + (str16 + ")"));
        }
        int i8 = z ? 1 : 0;
        byte b2 = -1;
        byte b3 = -1;
        ?? r6 = -1;
        ?? r7 = -1;
        byte b4 = -1;
        byte b5 = -1;
        byte b6 = -1;
        byte b7 = -1;
        ?? r16 = z;
        while (true) {
            byte b8 = b3;
            byte b9 = b2;
            byte b10 = b7;
            if (i8 < newProtocol.typeParam.length) {
                Control.isReadingBleProtocol = true;
                Control.isPu28Protocol1 = r16;
                if (newProtocol.typeParam[i8] == 1) {
                    if (newProtocol.numParam[i8] < this.terminal.isReadFlash.length && !newProtocol.isWait[i8]) {
                        this.terminal.isReadFlash[newProtocol.numParam[i8]] = true;
                        if (newProtocol.isSetter[i8]) {
                            this.terminal.valueWriteFlash[newProtocol.numParam[i8]] = newProtocol.param[i8];
                        }
                    }
                    int i9 = newProtocol.numParam[i8];
                    if (i9 == 3) {
                        i = i8;
                        str2 = str8;
                        str3 = str9;
                        r6 = r6;
                        r7 = r7;
                        if (!newProtocol.isSetter[i == true ? 1 : 0]) {
                            if (newProtocol.isWait[i == true ? 1 : 0]) {
                                r6 = 0;
                                r7 = r7;
                            } else {
                                r6 = r6;
                                r7 = r7;
                                if (!newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.device_ID[8] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 24) & 255);
                                    this.terminal.device_ID[9] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 16) & 255);
                                    this.terminal.device_ID[10] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 8) & 255);
                                    this.terminal.device_ID[11] = (byte) (newProtocol.param[i == true ? 1 : 0] & 255);
                                    r6 = 2;
                                    r7 = r7;
                                }
                            }
                        }
                    } else if (i9 == 4) {
                        i = i8;
                        str2 = str8;
                        str3 = str9;
                        r6 = r6;
                        r7 = r7;
                        if (!newProtocol.isSetter[i == true ? 1 : 0]) {
                            if (newProtocol.isWait[i == true ? 1 : 0]) {
                                r7 = 0;
                                r6 = r6;
                            } else {
                                r6 = r6;
                                r7 = r7;
                                if (!newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.device_ID[12] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 24) & 255);
                                    this.terminal.device_ID[13] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 16) & 255);
                                    this.terminal.device_ID[14] = (byte) ((newProtocol.param[i == true ? 1 : 0] >> 8) & 255);
                                    this.terminal.device_ID[15] = (byte) (newProtocol.param[i == true ? 1 : 0] & 255);
                                    r7 = 2;
                                    r6 = r6;
                                }
                            }
                        }
                    } else if (i9 == 5) {
                        i = i8;
                        if (newProtocol.isSetter[i == true ? 1 : 0] || newProtocol.isWait[i == true ? 1 : 0] || newProtocol.isEmpty[i == true ? 1 : 0]) {
                            str2 = str8;
                            str3 = str9;
                            r6 = r6;
                            r7 = r7;
                        } else {
                            this.terminal.versionPanel = str10;
                            StringBuilder sb2 = new StringBuilder();
                            Terminal terminal = this.terminal;
                            sb2.append(terminal.versionPanel);
                            str2 = str8;
                            str3 = str9;
                            sb2.append(Integer.toString((byte) ((newProtocol.param[i == true ? 1 : 0] >> 24) & 255)));
                            sb2.append(".");
                            terminal.versionPanel = sb2.toString();
                            StringBuilder sb3 = new StringBuilder();
                            Terminal terminal2 = this.terminal;
                            sb3.append(terminal2.versionPanel);
                            sb3.append(Integer.toString((byte) ((newProtocol.param[i == true ? 1 : 0] >> 16) & 255)));
                            sb3.append(".");
                            terminal2.versionPanel = sb3.toString();
                            StringBuilder sb4 = new StringBuilder();
                            Terminal terminal3 = this.terminal;
                            sb4.append(terminal3.versionPanel);
                            sb4.append(Integer.toString((byte) ((newProtocol.param[i == true ? 1 : 0] >> 8) & 255)));
                            sb4.append(".");
                            terminal3.versionPanel = sb4.toString();
                            StringBuilder sb5 = new StringBuilder();
                            Terminal terminal4 = this.terminal;
                            sb5.append(terminal4.versionPanel);
                            sb5.append(Integer.toString((byte) (newProtocol.param[i == true ? 1 : 0] & 255)));
                            terminal4.versionPanel = sb5.toString();
                            Log.i(TAG, "versionPanel: " + this.terminal.versionPanel);
                            if (this.terminal.devices != null) {
                                this.terminal.devices.addSetupActivity("VERSION_PANEL", this.terminal.versionPanel);
                            }
                            Control.globalVersionPanel = this.terminal.versionPanel;
                            ?? r4 = r16;
                            SharedPreferences.Editor editorEdit = this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, r4 == true ? 1 : 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), r4 == true ? 1 : 0).edit();
                            editorEdit.putString("VERSION_PANEL", Control.globalVersionPanel);
                            editorEdit.apply();
                            if (this.terminal.versionPanel != null) {
                                try {
                                    String[] strArrSplit = this.terminal.versionPanel.split("\\.");
                                    int length = strArrSplit.length;
                                    int[] iArr2 = new int[length];
                                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                                        iArr2[i10] = Integer.parseInt(strArrSplit[i10]);
                                    }
                                    Control.isActualBleVersion = (length >= 4 && iArr2[0] == 12 && iArr2[1] == 0 && (i2 = iArr2[2]) >= 2 && (i2 > 2 || iArr2[3] >= 4)) || Objects.equals(this.terminal.versionPanel, "12.0.3.9");
                                    Log.i(TAG, "IS ACTUAL BLE > 12.0.2.4 || 12.0.3.9 : " + Control.isActualBleVersion);
                                } catch (NumberFormatException e) {
                                    Log.e(TAG, "NumberFormatException: " + e.getMessage());
                                }
                            }
                            r6 = r6;
                            r7 = r7;
                            if (this.isCheckNoActualBleVersion) {
                                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m648lambda$read$0$comddinformadversbluetoothProtocol2();
                                    }
                                }, 3500L);
                                r6 = r6;
                                r7 = r7;
                            }
                        }
                    } else {
                        switch (i9) {
                            case 8:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0]) {
                                    str2 = str8;
                                    str3 = str9;
                                    r6 = r6;
                                    r7 = r7;
                                } else if (newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    str2 = str8;
                                    str3 = str9;
                                    r6 = r16;
                                    r7 = r7;
                                } else {
                                    str2 = str8;
                                    str3 = str9;
                                    r6 = 1;
                                    r7 = r7;
                                }
                                break;
                            case 9:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0]) {
                                    str2 = str8;
                                    str3 = str9;
                                    r6 = r6;
                                    r7 = r7;
                                } else if (newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    str2 = str8;
                                    str3 = str9;
                                    r7 = r16;
                                    r6 = r6;
                                } else {
                                    str2 = str8;
                                    str3 = str9;
                                    r7 = 1;
                                    r6 = r6;
                                }
                                break;
                            case 10:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.work_time = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_WORK_TIME, this.terminal.work_time);
                                    }
                                    Control.workTime = this.terminal.work_time;
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 11:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    if (((this.terminal.activity == null || (textView = (TextView) this.terminal.activity.findViewById(R.id.text_value)) == null || (numExtractIntFromString = Slider.extractIntFromString(textView.getText().toString())) == null) ? r16 : numExtractIntFromString.intValue()) == 100) {
                                        i3 = (int) newProtocol.param[i == true ? 1 : 0];
                                    } else {
                                        if (((int) newProtocol.param[i == true ? 1 : 0]) == 0) {
                                            j = newProtocol.param[i == true ? 1 : 0];
                                        } else {
                                            j = newProtocol.param[i == true ? 1 : 0];
                                        }
                                        i3 = (int) j;
                                    }
                                    int i11 = i3 + 1;
                                    Terminal.valueSetpointPower = i11;
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_AIR_POWER, i11);
                                    }
                                    if (this.terminal.control.timerNoStatus == 0 && !this.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                        Control control = this.terminal.control;
                                        if (!Control.isPreheater) {
                                            Control control2 = this.terminal.control;
                                            if (Control.workBy == 3) {
                                                Control control3 = this.terminal.control;
                                                int i12 = Control.stage;
                                                Control control4 = this.terminal.control;
                                                if (i12 != 5) {
                                                    Control control5 = this.terminal.control;
                                                    Control.tempDefined = i11;
                                                    if (this.terminal.slider != null) {
                                                        Slider slider = this.terminal.slider;
                                                        Control control6 = this.terminal.control;
                                                        slider.setPosition(Control.tempDefined);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 12:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i13 = (int) newProtocol.param[i == true ? 1 : 0];
                                    Terminal.valueSetpointAir = i13;
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_AIR_SETPOINT, i13);
                                    }
                                    if (this.terminal.control.timerNoStatus == 0 && !this.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                        Control control7 = this.terminal.control;
                                        if (!Control.isPreheater) {
                                            Control control8 = this.terminal.control;
                                            if (Control.workBy != 3) {
                                                Control control9 = this.terminal.control;
                                                int i14 = Control.stage;
                                                Control control10 = this.terminal.control;
                                                if (i14 != 5) {
                                                    Control control11 = this.terminal.control;
                                                    Control.tempDefined = i13;
                                                    if (this.terminal.slider != null) {
                                                        Slider slider2 = this.terminal.slider;
                                                        Control control12 = this.terminal.control;
                                                        slider2.setPosition(Control.tempDefined);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 13:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.air_mode = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity("AIR_MODE", this.terminal.air_mode);
                                    }
                                    int i15 = this.terminal.air_mode - 1;
                                    if (Control.workBy != i15) {
                                        Control.workBy = i15;
                                        if (this.terminal.slider != null) {
                                            this.terminal.slider.setPosition();
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 14:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.vent_in_standby = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_VENT_IN_STANDBY, this.terminal.vent_in_standby);
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 15:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.warmup_mode = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (this.terminal.devices != null) {
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_MODE, this.terminal.warmup_mode);
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 16:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i16 = (int) newProtocol.param[i == true ? 1 : 0];
                                    Terminal.valueSetpointWarming = i16;
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_WARM_UP_SETPOINT, i16);
                                    if (this.terminal.control.timerNoStatus == 0 && !this.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                        Control control13 = this.terminal.control;
                                        if (Control.isPreheater) {
                                            Control control14 = this.terminal.control;
                                            if (Control.isWarmingUp) {
                                                Control control15 = this.terminal.control;
                                                Control.tempDefined = i16;
                                                Slider slider3 = this.terminal.slider;
                                                Control control16 = this.terminal.control;
                                                slider3.setPosition(Control.tempDefined);
                                            }
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 17:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i17 = (int) newProtocol.param[i == true ? 1 : 0];
                                    Terminal.valueSetpointPreheater = i17;
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_PREHEATER_SETPOINT, i17);
                                    if (this.terminal.control.timerNoStatus == 0 && !this.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                        Control control17 = this.terminal.control;
                                        if (Control.isPreheater) {
                                            Control control18 = this.terminal.control;
                                            if (!Control.isWarmingUp) {
                                                Control control19 = this.terminal.control;
                                                Control.tempDefined = i17;
                                                Slider slider4 = this.terminal.slider;
                                                Control control20 = this.terminal.control;
                                                slider4.setPosition(Control.tempDefined);
                                            }
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 18:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.pump_in_standby = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_IN_STANDBY, this.terminal.pump_in_standby);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 19:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.pump_on_engine = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_PUMP_ON_ENGINE, this.terminal.pump_on_engine);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 20:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.furnace_on = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_ON, this.terminal.furnace_on);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 21:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.furnace_setpoint = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_FURNACE_SETPOINT, this.terminal.furnace_setpoint);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 22:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.signaling_on = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_SIGNALING_ON, this.terminal.signaling_on);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 23:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.engine_on = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_ENGINE_ON, this.terminal.engine_on);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 24:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    if (((this.terminal.activity == null || (textView2 = (TextView) this.terminal.activity.findViewById(R.id.text_value)) == null || (numExtractIntFromString2 = Slider.extractIntFromString(textView2.getText().toString())) == null) ? r16 : numExtractIntFromString2.intValue()) == 100) {
                                        i5 = (int) newProtocol.param[i == true ? 1 : 0];
                                    } else {
                                        if (((int) newProtocol.param[i == true ? 1 : 0]) == 0) {
                                            i5 = (int) newProtocol.param[i == true ? 1 : 0];
                                        } else {
                                            i4 = (int) newProtocol.param[i == true ? 1 : 0];
                                        }
                                        Terminal.valueSetpointVentilation = i4;
                                        this.terminal.devices.addSetupActivity(Intents.INTENT_AIR_VENTILATION, i4);
                                        if (this.terminal.control.timerNoStatus == 0 && !this.terminal.control.isChange_1 && !Control.isCurrentTime && !Control.isSliderTime) {
                                            Control control21 = this.terminal.control;
                                            if (!Control.isPreheater) {
                                                Control control22 = this.terminal.control;
                                                i6 = Control.stage;
                                                Control control23 = this.terminal.control;
                                                if (i6 == 5) {
                                                    Control control24 = this.terminal.control;
                                                    Control.tempDefined = i4;
                                                    Slider slider5 = this.terminal.slider;
                                                    Control control25 = this.terminal.control;
                                                    slider5.setPosition(Control.tempDefined);
                                                }
                                            }
                                        }
                                    }
                                    i4 = i5 + 1;
                                    Terminal.valueSetpointVentilation = i4;
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_AIR_VENTILATION, i4);
                                    if (this.terminal.control.timerNoStatus == 0) {
                                        Control control26 = this.terminal.control;
                                        if (!Control.isPreheater) {
                                            Control control27 = this.terminal.control;
                                            i6 = Control.stage;
                                            Control control28 = this.terminal.control;
                                            if (i6 == 5) {
                                                Control control29 = this.terminal.control;
                                                Control.tempDefined = i4;
                                                Slider slider6 = this.terminal.slider;
                                                Control control210 = this.terminal.control;
                                                slider6.setPosition(Control.tempDefined);
                                            }
                                        }
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 25:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.eco_mode = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addSetupActivity(Intents.INTENT_ECO_MODE, this.terminal.eco_mode);
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 26:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timers_unlimited = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMERS_UNLIMITED, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timersUnlimited = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 27:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer1_day = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_DAY, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer1Day = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 28:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer2_day = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_DAY, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer2Day = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer3_day = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_DAY, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer3Day = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 30:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer1_hour = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_HOUR, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer1Hour = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer2_hour = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_HOUR, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer2Hour = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 32:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer3_hour = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_HOUR, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer3Hour = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 33:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer1_minute = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_MINUTE, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer1Minute = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 34:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer2_minute = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_MINUTE, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer2Minute = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 35:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer3_minute = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_MINUTE, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer3Minute = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 36:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer1_on = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_1_ON, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer1On = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 37:
                                i = i8;
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.timer2_on = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_2_ON, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                    Control.timer2On = (int) newProtocol.param[i == true ? 1 : 0];
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            case 38:
                                if (!newProtocol.isSetter[i8]) {
                                    if (newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                        i = i8;
                                    } else {
                                        i = i8;
                                        this.terminal.timer3_on = (int) newProtocol.param[i == true ? 1 : 0];
                                        this.terminal.devices.addTimersActivity(Intents.INTENT_TIMER_3_ON, (int) newProtocol.param[i == true ? 1 : 0], TAG);
                                        Control.timer3On = (int) newProtocol.param[i == true ? 1 : 0];
                                    }
                                } else {
                                    i = i8;
                                    if (!newProtocol.isWait[i == true ? 1 : 0]) {
                                        boolean z2 = newProtocol.isEmpty[i == true ? 1 : 0];
                                    }
                                }
                                str2 = str8;
                                str3 = str9;
                                r6 = r6;
                                r7 = r7;
                                break;
                            default:
                                switch (i9) {
                                    case 41:
                                        if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            r6 = r6;
                                            r7 = r7;
                                        } else {
                                            bArr2[r16] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                            bArr2[1] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                            bArr2[2] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                            bArr2[3] = (byte) (newProtocol.param[i8] & 255);
                                            Log.i(TAG, "CHECK VERSION 41: " + Arrays.toString(bArr2));
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            b4 = 1;
                                            r6 = r6;
                                            r7 = r7;
                                        }
                                        break;
                                    case 42:
                                        if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            r6 = r6;
                                            r7 = r7;
                                        } else {
                                            bArr2[4] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                            bArr2[5] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                            bArr2[6] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                            bArr2[7] = (byte) (newProtocol.param[i8] & 255);
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            b5 = 1;
                                            r6 = r6;
                                            r7 = r7;
                                        }
                                        break;
                                    case 43:
                                        if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            r6 = r6;
                                            r7 = r7;
                                        } else {
                                            bArr2[8] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                            bArr2[9] = (byte) (newProtocol.param[i8] & 255);
                                            i = i8;
                                            str2 = str8;
                                            str3 = str9;
                                            b6 = 1;
                                            r6 = r6;
                                            r7 = r7;
                                        }
                                        break;
                                    default:
                                        switch (i9) {
                                            case 57:
                                                if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                    Log.i(TAG, "assemblerNumber: " + ((int) newProtocol.param[i8]));
                                                }
                                                i = i8;
                                                str2 = str8;
                                                str3 = str9;
                                                r6 = r6;
                                                r7 = r7;
                                                break;
                                            case 58:
                                                if (!newProtocol.isSetter[i8] && !newProtocol.isWait[i8] && !newProtocol.isEmpty[i8]) {
                                                    Log.i(TAG, "serialNumber: " + ((int) newProtocol.param[i8]));
                                                }
                                                i = i8;
                                                str2 = str8;
                                                str3 = str9;
                                                r6 = r6;
                                                r7 = r7;
                                                break;
                                            case 59:
                                                if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    r6 = r6;
                                                    r7 = r7;
                                                } else {
                                                    bArr[r16] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                    bArr[1] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                    bArr[2] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                    bArr[3] = (byte) (newProtocol.param[i8] & 255);
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    b10 = 1;
                                                    r6 = r6;
                                                    r7 = r7;
                                                }
                                                break;
                                            case LockFreeTaskQueueCore.FROZEN_SHIFT /* 60 */:
                                                if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    r6 = r6;
                                                    r7 = r7;
                                                } else {
                                                    bArr[4] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                    bArr[5] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                    bArr[6] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                    bArr[7] = (byte) (newProtocol.param[i8] & 255);
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    b9 = 1;
                                                    r6 = r6;
                                                    r7 = r7;
                                                }
                                                break;
                                            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                                                if (newProtocol.isSetter[i8] || newProtocol.isWait[i8] || newProtocol.isEmpty[i8]) {
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    r6 = r6;
                                                    r7 = r7;
                                                } else {
                                                    bArr[8] = (byte) ((newProtocol.param[i8] >> 24) & 255);
                                                    bArr[9] = (byte) ((newProtocol.param[i8] >> 16) & 255);
                                                    bArr[10] = (byte) ((newProtocol.param[i8] >> 8) & 255);
                                                    bArr[11] = (byte) (newProtocol.param[i8] & 255);
                                                    i = i8;
                                                    str2 = str8;
                                                    str3 = str9;
                                                    b8 = 1;
                                                    r6 = r6;
                                                    r7 = r7;
                                                }
                                                break;
                                            default:
                                                i = i8;
                                                str2 = str8;
                                                str3 = str9;
                                                r6 = r6;
                                                r7 = r7;
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    str4 = str10;
                } else {
                    i = i8;
                    str2 = str8;
                    str3 = str9;
                    if (newProtocol.typeParam[i == true ? 1 : 0] == 2) {
                        if (newProtocol.numParam[i == true ? 1 : 0] < this.terminal.isReadRam.length && !newProtocol.isWait[i == true ? 1 : 0]) {
                            this.terminal.isReadRam[newProtocol.numParam[i == true ? 1 : 0]] = true;
                        }
                        switch (newProtocol.numParam[i == true ? 1 : 0]) {
                            case 3:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.control.voltage = (float) (newProtocol.param[i == true ? 1 : 0] / 10.0d);
                                    this.terminal.control.viewVoltage();
                                    Log.i(TAG, "voltage: " + this.terminal.control.voltage);
                                }
                                break;
                            case 5:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    Control.isWarmingUp = newProtocol.param[i == true ? 1 : 0] == 1;
                                    Log.i(TAG, "warmingUp: -1");
                                }
                                break;
                            case 6:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    Control.workTimeCurrent = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (this.terminal.control != null) {
                                        this.terminal.control.viewCurrentTime();
                                    }
                                    Log.i(TAG, "workTimeCurrent: " + Control.workTimeCurrent);
                                }
                                break;
                            case 7:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i18 = (int) newProtocol.param[i == true ? 1 : 0];
                                    if (Control.faultCode != i18) {
                                        Control.faultCode = i18;
                                        this.terminal.control.isHideFaultCode = false;
                                        this.terminal.control.viewFaultCode();
                                        if (i18 > 0) {
                                            Intent intent = new Intent(Intents.INTENT_BLE_HEATER_ERROR_DIALOG);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
                                            if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                                this.terminal.activity.sendBroadcast(intent);
                                            }
                                            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                            intent2.putExtra(Intents.INTENT_SHOW_BLE_HEATER_ERROR_MAIN, true);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
                                            intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
                                            if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                                this.terminal.activity.sendBroadcast(intent2);
                                            }
                                        }
                                    }
                                    Log.i(TAG, "faultCode: " + i18);
                                }
                                break;
                            case 8:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    byte b11 = (byte) newProtocol.param[i == true ? 1 : 0];
                                    if (b11 <= -50 || b11 >= 126) {
                                        Log.w(TAG, "tempAir invalid, ignoring: " + ((int) b11) + " raw: " + newProtocol.param[i == true ? 1 : 0]);
                                    } else {
                                        Control.tempAir = b11;
                                        Control.tempPanel = b11;
                                        this.terminal.control.viewTemperatureFix();
                                        Log.i(TAG, "tempAir: " + Control.tempAir);
                                    }
                                }
                                break;
                            case 9:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    byte b12 = (byte) newProtocol.param[i == true ? 1 : 0];
                                    if (b12 <= -50 || b12 >= 126) {
                                        Log.w(TAG, "tempLiq invalid, ignoring: " + ((int) b12) + " raw: " + newProtocol.param[i == true ? 1 : 0]);
                                    } else {
                                        Control.tempLiq = b12;
                                        this.terminal.control.viewTemperatureFix();
                                        Log.i(TAG, "tempLiq: " + Control.tempLiq);
                                    }
                                }
                                break;
                            case 10:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i19 = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.stage = i19;
                                    if (i19 != this.terminal.lastRawStage) {
                                        Log.i(TAG, "stage: " + this.terminal.stage);
                                    }
                                }
                                break;
                            case 11:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    int i20 = (int) newProtocol.param[i == true ? 1 : 0];
                                    this.terminal.mode = i20;
                                    if (i20 != this.terminal.lastRawMode) {
                                        Log.i(TAG, "mode: " + this.terminal.mode);
                                    }
                                }
                                break;
                            case 12:
                                if (!newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    Log.i(TAG, "baudrate: " + ((int) newProtocol.param[i == true ? 1 : 0]));
                                }
                                break;
                        }
                    } else {
                        if (newProtocol.typeParam[i == true ? 1 : 0] == 3) {
                            if (newProtocol.numParam[i == true ? 1 : 0] == 4 && !newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0]) {
                                if (!newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    long j2 = newProtocol.index[0];
                                    long j3 = newProtocol.time[0];
                                    long j4 = newProtocol.param[0];
                                    if (j3 != 0) {
                                        str4 = str10;
                                        b = b6;
                                        if (j2 == this.terminal.storyList.size()) {
                                            Terminal.StoryList storyList = new Terminal.StoryList();
                                            storyList.unix = j3;
                                            storyList.code = j4;
                                            this.terminal.storyList.add(storyList);
                                            Date date = new Date((j3 * 1000) - ((long) TimeZone.getDefault().getRawOffset()));
                                            Calendar calendar = Calendar.getInstance();
                                            calendar.setTime(date);
                                            long timeInMillis = calendar.getTimeInMillis() / 1000;
                                            long j5 = j4 > 255 ? ((j4 & 65280) >> 8) + (j4 & 255) : j4;
                                            Log.i(TAG, "TerminalStory idSelectedDevice:" + this.terminal.devices.getIdSelectedDevice());
                                            StoryActivity.newProtocolStoryToPreferences(this.terminal.activity.getSharedPreferences(this.terminal.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0), timeInMillis, (int) j5);
                                            if (Control.isPreheater) {
                                                Terminal terminal5 = this.terminal;
                                                terminal5.getArrays(4, terminal5.storyList.size(), 1, 0, 3, this.terminal.indexGraphArray);
                                            } else {
                                                Terminal terminal6 = this.terminal;
                                                terminal6.getArrays(4, terminal6.storyList.size(), 2, 0, 3, this.terminal.indexGraphArray);
                                            }
                                        }
                                    }
                                } else {
                                    str4 = str10;
                                    b = b6;
                                    if (this.terminal.storyList.size() > 0 && this.terminal.idHeater != null && this.terminal.idHeater.length() >= 8) {
                                        Log.i(TAG, "Mysql, idHeater: " + this.terminal.idHeater);
                                        new Thread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2$$ExternalSyntheticLambda1
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Protocol2.lambda$read$1();
                                            }
                                        }).start();
                                    }
                                }
                            }
                        } else {
                            str4 = str10;
                            b = b6;
                            if (newProtocol.typeParam[i == true ? 1 : 0] == 4) {
                                if (newProtocol.numParam[i == true ? 1 : 0] < this.terminal.isReadCommand.length && !newProtocol.isWait[i == true ? 1 : 0]) {
                                    this.terminal.isReadCommand[newProtocol.numParam[i == true ? 1 : 0]] = false;
                                    Log.i(TAG, "send command is ok: " + newProtocol.numParam[i == true ? 1 : 0]);
                                }
                                if (newProtocol.numParam[i == true ? 1 : 0] == 7 && newProtocol.isSetter[i == true ? 1 : 0] && !newProtocol.isWait[i == true ? 1 : 0] && !newProtocol.isEmpty[i == true ? 1 : 0]) {
                                    this.terminal.isWriteSetup = false;
                                    Log.i(TAG, "isWriteSetup isOk");
                                    this.terminal.counterWriteSetup = 0;
                                    this.terminal.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m649lambda$read$2$comddinformadversbluetoothProtocol2();
                                        }
                                    });
                                }
                            }
                        }
                        b6 = b;
                    }
                    str4 = str10;
                    b = b6;
                    b6 = b;
                }
                b3 = b8;
                b2 = b9;
                int i21 = i + 1;
                str10 = str4;
                b7 = b10;
                str8 = str2;
                str9 = str3;
                r16 = 0;
                i8 = i21;
                r6 = r6;
                r7 = r7;
            } else {
                String str17 = str8;
                String str18 = str9;
                String str19 = str10;
                byte b13 = b6;
                if (this.terminal.mBleAccept != 1) {
                    if (r6 == 1 && r7 == 1) {
                        this.terminal.mBleAccept = 1;
                        Terminal terminal7 = this.terminal;
                        Objects.requireNonNull(terminal7);
                        terminal7.counterTrans = 10;
                        Terminal terminal8 = this.terminal;
                        Objects.requireNonNull(terminal8);
                        terminal8.modeConnect = 2;
                        int[] iArr3 = new int[8];
                        int i22 = 0;
                        for (int i23 = 8; i22 < i23; i23 = 8) {
                            iArr3[i22] = this.terminal.device_ID[i22 + 8];
                            i22++;
                        }
                        this.terminal.devices.saveKeyDevice(iArr3);
                        if (this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size()) {
                            this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).isNewDevice = false;
                        }
                        this.terminal.devices.saveNewDevice();
                        Log.i(TAG, "save device...");
                        Intent intent3 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        intent3.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent3);
                        }
                    } else if (r6 == 0 || r7 == 0) {
                        this.terminal.devices.setTextNameDeviceOnlineWait();
                        this.terminal.mBleAccept = 0;
                        Terminal terminal9 = this.terminal;
                        Objects.requireNonNull(terminal9);
                        terminal9.counterTrans = 10;
                        Terminal terminal10 = this.terminal;
                        Objects.requireNonNull(terminal10);
                        terminal10.modeConnect = 1;
                        Log.i(TAG, "modeConnect: " + this.terminal.modeConnect);
                    } else if (r6 == 2 && r7 == 2) {
                        this.terminal.devices.setTextNameDeviceOnline();
                        this.terminal.mBleAccept = 0;
                        Terminal terminal11 = this.terminal;
                        Objects.requireNonNull(terminal11);
                        terminal11.counterTrans = 10;
                        Terminal terminal12 = this.terminal;
                        Objects.requireNonNull(terminal12);
                        terminal12.modeConnect = 0;
                        Log.i(TAG, "modeConnect: " + this.terminal.modeConnect);
                        Control.isAcceptedBLE = true;
                        Intent intent4 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent4.putExtra(Intents.INTENT_ACCEPTED_BLE_CONNECT, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent4);
                        }
                        Intent intent5 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        intent5.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent5);
                        }
                    }
                    if (this.terminal.modeConnect == 0) {
                        Intent intent6 = new Intent(Intents.INTENT_WAIT_ACCEPT_BLE_DIALOG);
                        intent6.putExtra(Intents.INTENT_CLOSE_ACCEPTED_BLE_DIALOG, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent6);
                        }
                    }
                }
                byte b14 = 1;
                if (b4 == 1 && b5 == 1 && b13 == 1) {
                    this.terminal.mBleAccept = 1;
                    Terminal terminal13 = this.terminal;
                    Objects.requireNonNull(terminal13);
                    terminal13.counterTrans = 10;
                    Terminal terminal14 = this.terminal;
                    Objects.requireNonNull(terminal14);
                    terminal14.modeConnect = 3;
                    int i24 = bArr2[9];
                    if (i24 >= 5) {
                        str = ((((str19 + Integer.toString(bArr2[0] & 255) + ".") + Integer.toString(bArr2[1] & 255) + ".") + Integer.toString(bArr2[2] & 255) + ".") + Integer.toString(bArr2[3] & 255)) + " ";
                        if (i24 >= 8) {
                            str = (((((str + str18) + Integer.toString(bArr2[5] & 255) + ".") + Integer.toString(bArr2[6] & 255) + ".") + Integer.toString(bArr2[7] & 255) + ".") + Integer.toString(bArr2[8] & 255)) + str17;
                        }
                    } else if (i24 == 4) {
                        str = (((str19 + Integer.toString((bArr2[0] << 8) + bArr2[1]) + ".") + Integer.toString(bArr2[2] & 127)) + Integer.toString((bArr2[2] >> 7) & 1)) + Integer.toString(bArr2[3] & 255);
                    } else {
                        str = str19;
                    }
                    if (str.length() <= 4) {
                        Log.i(TAG, "versionHeater is empty, length: " + i24);
                    } else {
                        Terminal terminal15 = this.terminal;
                        terminal15.deviceType = terminal15.devices.versionToTypeDevice(str);
                        if (this.terminal.deviceType == 0) {
                            Control.isPreheater = false;
                        } else if (this.terminal.deviceType == 1 || this.terminal.deviceType == 2) {
                            Control.isPreheater = true;
                        }
                        if (this.terminal.control != null) {
                            this.terminal.control.setViewPreheater(Control.isPreheater);
                        }
                        if (this.terminal.devices != null && this.terminal.devices.terminal != null && this.terminal.devices.terminal.control != null) {
                            this.terminal.devices.terminal.control.viewAsTypeDevice(this.terminal.deviceType);
                        }
                        Log.i(TAG, "versionHeater: " + str);
                        Control.globalVersionHeater = str;
                        SharedPreferences.Editor editorEdit2 = this.terminal.activity.getSharedPreferences("user", 0).edit();
                        editorEdit2.putString(Preferences.KEY_AUTHORIZATION_HEADER, Control.authHeaderValue);
                        editorEdit2.apply();
                        Log.i(TAG, "deviceType: " + this.terminal.deviceType);
                        if (this.terminal.devices != null) {
                            this.terminal.devices.addSetupActivity("VERSION_HEATER", str);
                        }
                        Control.typeDevice = this.terminal.deviceType;
                        char c2 = bArr2[0];
                        char c3 = '\n';
                        if (c2 == '\n') {
                            c = 4;
                            if (bArr2[2] == 15 && bArr2[4] == 255) {
                                Control.is14Tc10Mosfet = true;
                                Control.is14TcMiniMosfet = false;
                            } else {
                                c3 = '\n';
                            }
                        } else {
                            c = 4;
                        }
                        if (c2 == c3 && bArr2[2] == 16 && bArr2[c] == 255) {
                            Control.is14Tc10Mosfet = false;
                            Control.is14TcMiniMosfet = true;
                        } else {
                            Control.is14Tc10Mosfet = false;
                            Control.is14TcMiniMosfet = false;
                        }
                    }
                    b14 = 1;
                }
                if (b10 == b14 && b9 == b14 && b8 == b14) {
                    byte b15 = bArr[0];
                    byte b16 = bArr[b14];
                    if (b15 + b16 != 0) {
                        this.terminal.assemblyNumberHeater = ((b15 & UByte.MAX_VALUE) << 8) + (b16 & UByte.MAX_VALUE);
                        this.terminal.serialNumberHeater = ((bArr[2] & UByte.MAX_VALUE) << 16) + ((bArr[3] & UByte.MAX_VALUE) << 8) + (bArr[4] & UByte.MAX_VALUE);
                        Log.i(TAG, "assembly: " + this.terminal.assemblyNumberHeater);
                        Log.i(TAG, "serial: " + this.terminal.serialNumberHeater);
                        if (this.terminal.assemblyNumberHeater == 65535 || this.terminal.assemblyNumberHeater == 0) {
                            if (this.terminal.devices != null && this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size()) {
                                Terminal terminal16 = this.terminal;
                                terminal16.idHeater = terminal16.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId;
                                if (this.terminal.idHeater == null) {
                                    this.terminal.idHeater = str19;
                                    if (this.isShowNoSerialNumber) {
                                        Intent intent7 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                        intent7.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                            this.terminal.activity.sendBroadcast(intent7);
                                        }
                                        this.isShowNoSerialNumber = false;
                                    }
                                } else if (this.terminal.idHeater.isEmpty()) {
                                    this.terminal.idHeater = str19;
                                    if (this.isShowNoSerialNumber) {
                                        Intent intent8 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                                        intent8.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                                            this.terminal.activity.sendBroadcast(intent8);
                                        }
                                        this.isShowNoSerialNumber = false;
                                    }
                                }
                            }
                        } else {
                            this.terminal.idHeater = this.terminal.assemblyNumberHeater + String.format("%07d", Integer.valueOf(this.terminal.serialNumberHeater));
                            if (this.terminal.idHeater.length() < 11) {
                                for (int i25 = 0; i25 < 11 - this.terminal.idHeater.length(); i25++) {
                                    this.terminal.idHeater = "0" + this.terminal.idHeater;
                                }
                            }
                        }
                        Log.i(TAG, "idHeater BLE: " + this.terminal.idHeater);
                        if (this.terminal.devices != null) {
                            this.terminal.devices.addSetupActivity(Intents.INTENT_ID_DEVICE, this.terminal.idHeater);
                            if (this.terminal.devices.listDrawerPosition >= 0 && this.terminal.devices.listDrawerPosition < this.terminal.devices.listDrawer.size() && !Objects.equals(this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId, this.terminal.idHeater)) {
                                Log.i(TAG, "Mysql get story and graph: " + this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId);
                                this.terminal.devices.listDrawer.get(this.terminal.devices.listDrawerPosition).heaterId = this.terminal.idHeater;
                                this.terminal.devices.saveHeaterIdDevice();
                            }
                        }
                    } else {
                        Intent intent9 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                        intent9.putExtra(Intents.INTENT_NO_SERIAL_NUMBER, true);
                        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
                            this.terminal.activity.sendBroadcast(intent9);
                        }
                    }
                } else {
                    if (this.terminal.idHeater == null) {
                        this.terminal.idHeater = str19;
                    }
                    if (this.terminal.idHeater.isEmpty()) {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m650lambda$read$3$comddinformadversbluetoothProtocol2();
                            }
                        }, 2500L);
                    }
                }
                if (this.terminal.stage != -1 && this.terminal.mode != -1) {
                    if (this.terminal.control != null) {
                        if (this.terminal.stage != this.terminal.lastRawStage || this.terminal.mode != this.terminal.lastRawMode || Control.isChangedSavedDevice) {
                            this.terminal.control.setStage(this.terminal.stage, this.terminal.mode);
                            Log.i(TAG, "setStageMode: " + this.terminal.stage + ", " + this.terminal.mode);
                        }
                        Terminal terminal17 = this.terminal;
                        terminal17.lastRawStage = terminal17.stage;
                        Terminal terminal18 = this.terminal;
                        terminal18.lastRawMode = terminal18.mode;
                    }
                    this.terminal.stage = -1;
                    this.terminal.mode = -1;
                }
                Control.globalBleHeaterSerialNumber = this.terminal.idHeater;
                Control.isReadingDataFromBleProtocol = true;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.bluetooth.Protocol2$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        Protocol2.lambda$read$4();
                    }
                }, DragonflyTimersSender.SEND_DELAY_MS);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$read$0$com-ddinform-advers-bluetooth-Protocol2, reason: not valid java name */
    /* synthetic */ void m648lambda$read$0$comddinformadversbluetoothProtocol2() {
        if (Control.isActualBleVersion) {
            return;
        }
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        Control.isActualBleVersion = false;
        intent.putExtra(Intents.INTENT_NO_ACTUAL_BLE_VERSION, true);
        if (this.terminal.activity != null && !this.terminal.activity.isFinishing()) {
            this.terminal.activity.sendBroadcast(intent);
        }
        this.isCheckNoActualBleVersion = false;
    }

    /* JADX INFO: renamed from: lambda$read$2$com-ddinform-advers-bluetooth-Protocol2, reason: not valid java name */
    /* synthetic */ void m649lambda$read$2$comddinformadversbluetoothProtocol2() {
        if (Control.isSettingsChanged) {
            Toast.makeText(this.terminal.activity, R.string.toast_settings_saved, 0).show();
        }
    }

    /* JADX INFO: renamed from: lambda$read$3$com-ddinform-advers-bluetooth-Protocol2, reason: not valid java name */
    /* synthetic */ void m650lambda$read$3$comddinformadversbluetoothProtocol2() {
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
}
