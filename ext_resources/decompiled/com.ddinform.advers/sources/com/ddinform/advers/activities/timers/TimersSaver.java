package com.ddinform.advers.activities.timers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.ddinform.advers.Control;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;

/* JADX INFO: loaded from: classes.dex */
public class TimersSaver {
    private static final String TAG = "TimersSaver";

    public static class TimerData {
        public int days;
        public int hour;
        public boolean isOn;
        public int minute;
        public boolean unlimited;
    }

    public static void saveLocal(Context context, TimerData[] timerDataArr) {
        saveToPreferences(context, timerDataArr);
    }

    public static void saveAndBroadcast(Context context, TimerData[] timerDataArr, boolean z) {
        saveToPreferences(context, timerDataArr);
        sendBroadcast(context, timerDataArr, z);
    }

    private static void saveToPreferences(Context context, TimerData[] timerDataArr) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
        boolean z = timerDataArr[0].unlimited;
        editorEdit.putInt(Preferences.KEY_TIMERS_UNLIMITED, z ? 1 : 0);
        Control.timersUnlimited = z ? 1 : 0;
        saveDays(editorEdit, timerDataArr[0].days, Preferences.KEY_TIMER_1_MONDAY, Preferences.KEY_TIMER_1_TUESDAY, Preferences.KEY_TIMER_1_WEDNESDAY, Preferences.KEY_TIMER_1_THURSDAY, Preferences.KEY_TIMER_1_FRIDAY, Preferences.KEY_TIMER_1_SATURDAY, Preferences.KEY_TIMER_1_SUNDAY);
        editorEdit.putInt(Preferences.KEY_TIMER_1_HOUR, timerDataArr[0].hour);
        editorEdit.putInt(Preferences.KEY_TIMER_1_MINUTE, timerDataArr[0].minute);
        editorEdit.putBoolean(Preferences.KEY_TIMER_1_ON, timerDataArr[0].isOn);
        Control.timer1Day = timerDataArr[0].days;
        Control.timer1Hour = timerDataArr[0].hour;
        Control.timer1Minute = timerDataArr[0].minute;
        Control.timer1On = timerDataArr[0].isOn ? 1 : 0;
        saveDays(editorEdit, timerDataArr[1].days, Preferences.KEY_TIMER_2_MONDAY, Preferences.KEY_TIMER_2_TUESDAY, Preferences.KEY_TIMER_2_WEDNESDAY, Preferences.KEY_TIMER_2_THURSDAY, Preferences.KEY_TIMER_2_FRIDAY, Preferences.KEY_TIMER_2_SATURDAY, Preferences.KEY_TIMER_2_SUNDAY);
        editorEdit.putInt(Preferences.KEY_TIMER_2_HOUR, timerDataArr[1].hour);
        editorEdit.putInt(Preferences.KEY_TIMER_2_MINUTE, timerDataArr[1].minute);
        editorEdit.putBoolean(Preferences.KEY_TIMER_2_ON, timerDataArr[1].isOn);
        Control.timer2Day = timerDataArr[1].days;
        Control.timer2Hour = timerDataArr[1].hour;
        Control.timer2Minute = timerDataArr[1].minute;
        Control.timer2On = timerDataArr[1].isOn ? 1 : 0;
        saveDays(editorEdit, timerDataArr[2].days, Preferences.KEY_TIMER_3_MONDAY, Preferences.KEY_TIMER_3_TUESDAY, Preferences.KEY_TIMER_3_WEDNESDAY, Preferences.KEY_TIMER_3_THURSDAY, Preferences.KEY_TIMER_3_FRIDAY, Preferences.KEY_TIMER_3_SATURDAY, Preferences.KEY_TIMER_3_SUNDAY);
        editorEdit.putInt(Preferences.KEY_TIMER_3_HOUR, timerDataArr[2].hour);
        editorEdit.putInt(Preferences.KEY_TIMER_3_MINUTE, timerDataArr[2].minute);
        editorEdit.putBoolean(Preferences.KEY_TIMER_3_ON, timerDataArr[2].isOn);
        Control.timer3Day = timerDataArr[2].days;
        Control.timer3Hour = timerDataArr[2].hour;
        Control.timer3Minute = timerDataArr[2].minute;
        Control.timer3On = timerDataArr[2].isOn ? 1 : 0;
        Log.i(TAG, "saveToPreferences commit: " + editorEdit.commit());
    }

    private static void saveDays(SharedPreferences.Editor editor, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        editor.putBoolean(str, (i & 1) == 1);
        editor.putBoolean(str2, (i & 2) == 2);
        editor.putBoolean(str3, (i & 4) == 4);
        editor.putBoolean(str4, (i & 8) == 8);
        editor.putBoolean(str5, (i & 16) == 16);
        editor.putBoolean(str6, (i & 32) == 32);
        editor.putBoolean(str7, (i & 64) == 64);
    }

    private static void sendBroadcast(Context context, TimerData[] timerDataArr, boolean z) {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_TIMERS_UNLIMITED, timerDataArr[0].unlimited ? 1 : 0);
        intent.putExtra(Intents.INTENT_TIMER_1_DAY, timerDataArr[0].days);
        intent.putExtra(Intents.INTENT_TIMER_2_DAY, timerDataArr[1].days);
        intent.putExtra(Intents.INTENT_TIMER_3_DAY, timerDataArr[2].days);
        intent.putExtra(Intents.INTENT_TIMER_1_HOUR, timerDataArr[0].hour);
        intent.putExtra(Intents.INTENT_TIMER_1_MINUTE, timerDataArr[0].minute);
        intent.putExtra(Intents.INTENT_TIMER_2_HOUR, timerDataArr[1].hour);
        intent.putExtra(Intents.INTENT_TIMER_2_MINUTE, timerDataArr[1].minute);
        intent.putExtra(Intents.INTENT_TIMER_3_HOUR, timerDataArr[2].hour);
        intent.putExtra(Intents.INTENT_TIMER_3_MINUTE, timerDataArr[2].minute);
        intent.putExtra(Intents.INTENT_TIMER_1_ON, timerDataArr[0].isOn ? 1 : 0);
        intent.putExtra(Intents.INTENT_TIMER_2_ON, timerDataArr[1].isOn ? 1 : 0);
        intent.putExtra(Intents.INTENT_TIMER_3_ON, timerDataArr[2].isOn ? 1 : 0);
        if (z) {
            intent.putExtra(Intents.INTENT_SEND_TIMERS_TO_BLE, true);
        }
        context.sendBroadcast(intent);
        Log.i(TAG, "broadcast sent");
    }
}
