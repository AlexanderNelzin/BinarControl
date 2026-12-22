package com.ddinform.advers.activities.timers;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.ddinform.advers.Control;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DragonflyTimersSender {
    private static final String[] DAY_CODES = {"mon", "tue", "wed", "thu", "fri", "sat", "sun"};
    public static final long SEND_DELAY_MS = 10000;
    private static final String TAG = "DragonflyTimersSender";
    private static DragonflyTimersSender instance;
    private Context appContext;
    private boolean editorOpen;
    private boolean inFlight;
    private boolean resendAfterFlight;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Map<String, Pending> pendingByDevice = new HashMap();
    private final Map<String, Snapshot> baseByDevice = new HashMap();
    private final Runnable countdown = new Runnable() { // from class: com.ddinform.advers.activities.timers.DragonflyTimersSender$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m538x9606944d();
        }
    };

    static final class Snapshot {
        boolean unlimited;
        final boolean[] on = new boolean[3];
        final int[] hour = new int[3];
        final int[] minute = new int[3];
        final boolean[][] days = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 3, 7);

        Snapshot() {
        }

        static Snapshot fromScreen(TimersSaver.TimerData[] timerDataArr) {
            Snapshot snapshot = new Snapshot();
            for (int i = 0; i < 3; i++) {
                snapshot.on[i] = timerDataArr[i].isOn;
                snapshot.hour[i] = timerDataArr[i].hour;
                snapshot.minute[i] = timerDataArr[i].minute;
            }
            snapshot.unlimited = timerDataArr[0].unlimited;
            snapshot.days[0] = new boolean[]{Control.dragonflyTimer1Monday, Control.dragonflyTimer1Tuesday, Control.dragonflyTimer1Wednesday, Control.dragonflyTimer1Thursday, Control.dragonflyTimer1Friday, Control.dragonflyTimer1Saturday, Control.dragonflyTimer1Sunday};
            snapshot.days[1] = new boolean[]{Control.dragonflyTimer2Monday, Control.dragonflyTimer2Tuesday, Control.dragonflyTimer2Wednesday, Control.dragonflyTimer2Thursday, Control.dragonflyTimer2Friday, Control.dragonflyTimer2Saturday, Control.dragonflyTimer2Sunday};
            snapshot.days[2] = new boolean[]{Control.dragonflyTimer3Monday, Control.dragonflyTimer3Tuesday, Control.dragonflyTimer3Wednesday, Control.dragonflyTimer3Thursday, Control.dragonflyTimer3Friday, Control.dragonflyTimer3Saturday, Control.dragonflyTimer3Sunday};
            return snapshot;
        }

        boolean sameAs(Snapshot snapshot) {
            if (snapshot == null || this.unlimited != snapshot.unlimited) {
                return false;
            }
            for (int i = 0; i < 3; i++) {
                if (this.on[i] != snapshot.on[i] || this.hour[i] != snapshot.hour[i] || this.minute[i] != snapshot.minute[i]) {
                    return false;
                }
                for (int i2 = 0; i2 < 7; i2++) {
                    if (this.days[i][i2] != snapshot.days[i][i2]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.unlimited ? "repeat" : "once");
            int i = 0;
            while (i < 3) {
                sb.append(" | ");
                int i2 = i + 1;
                sb.append(i2);
                sb.append(this.on[i] ? " вкл " : " выкл ");
                sb.append(this.hour[i]);
                sb.append(':');
                sb.append(this.minute[i] < 10 ? "0" : "");
                sb.append(this.minute[i]);
                sb.append(' ');
                for (int i3 = 0; i3 < 7; i3++) {
                    if (this.days[i][i3]) {
                        sb.append(DragonflyTimersSender.DAY_CODES[i3]);
                        sb.append(',');
                    }
                }
                i = i2;
            }
            return sb.toString();
        }
    }

    private static final class Pending {
        Snapshot base;
        Snapshot edited;
        int version;

        private Pending() {
        }

        boolean hasChanges() {
            Snapshot snapshot = this.base;
            return snapshot == null || !this.edited.sameAs(snapshot);
        }
    }

    public static synchronized DragonflyTimersSender get() {
        if (instance == null) {
            instance = new DragonflyTimersSender();
        }
        return instance;
    }

    /* JADX INFO: renamed from: lambda$new$0$com-ddinform-advers-activities-timers-DragonflyTimersSender, reason: not valid java name */
    /* synthetic */ void m538x9606944d() {
        Log.i(TAG, "10 с без действий — отправляем накопленное");
        sendNow();
    }

    private DragonflyTimersSender() {
    }

    public void attach(Context context, TimersSaver.TimerData[] timerDataArr) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.editorOpen = false;
        String strSelectedDevice = selectedDevice(applicationContext);
        if (this.pendingByDevice.containsKey(strSelectedDevice)) {
            Log.i(TAG, "открыли таймеры — ждёт правка, не ушедшая в прошлый раз: " + this.pendingByDevice.get(strSelectedDevice).edited);
            restartCountdown();
            return;
        }
        this.baseByDevice.put(strSelectedDevice, Snapshot.fromScreen(timerDataArr));
    }

    public void onUserChange(Context context, TimersSaver.TimerData[] timerDataArr) {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        String strSelectedDevice = selectedDevice(applicationContext);
        Pending pending = this.pendingByDevice.get(strSelectedDevice);
        if (pending == null) {
            pending = new Pending();
            pending.base = this.baseByDevice.get(strSelectedDevice);
            this.pendingByDevice.put(strSelectedDevice, pending);
        }
        pending.edited = Snapshot.fromScreen(timerDataArr);
        pending.version++;
        Log.i(TAG, "правка таймеров ждёт отправки: " + pending.edited);
        restartCountdown();
    }

    public void setEditorOpen(boolean z) {
        if (z == this.editorOpen) {
            return;
        }
        this.editorOpen = z;
        if (z) {
            this.handler.removeCallbacks(this.countdown);
        } else {
            restartCountdown();
        }
    }

    /* JADX INFO: renamed from: flushNow, reason: merged with bridge method [inline-methods] */
    public void m537xfb40d1fa(final Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.handler.post(new Runnable() { // from class: com.ddinform.advers.activities.timers.DragonflyTimersSender$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m537xfb40d1fa(context);
                }
            });
            return;
        }
        if (this.appContext == null) {
            this.appContext = context.getApplicationContext();
        }
        sendNow();
    }

    public void applyPendingOver(Context context, Terminal terminal) {
        Pending pending = this.pendingByDevice.get(selectedDevice(context));
        if (pending == null) {
            return;
        }
        Snapshot snapshot = pending.edited;
        Log.i(TAG, "ответ чтения не перетирает ждущую правку: " + snapshot);
        Control.dragonflyTimer1Monday = snapshot.days[0][0];
        Control.dragonflyTimer1Tuesday = snapshot.days[0][1];
        Control.dragonflyTimer1Wednesday = snapshot.days[0][2];
        Control.dragonflyTimer1Thursday = snapshot.days[0][3];
        Control.dragonflyTimer1Friday = snapshot.days[0][4];
        Control.dragonflyTimer1Saturday = snapshot.days[0][5];
        Control.dragonflyTimer1Sunday = snapshot.days[0][6];
        Control.dragonflyTimer2Monday = snapshot.days[1][0];
        Control.dragonflyTimer2Tuesday = snapshot.days[1][1];
        Control.dragonflyTimer2Wednesday = snapshot.days[1][2];
        Control.dragonflyTimer2Thursday = snapshot.days[1][3];
        Control.dragonflyTimer2Friday = snapshot.days[1][4];
        Control.dragonflyTimer2Saturday = snapshot.days[1][5];
        Control.dragonflyTimer2Sunday = snapshot.days[1][6];
        Control.dragonflyTimer3Monday = snapshot.days[2][0];
        Control.dragonflyTimer3Tuesday = snapshot.days[2][1];
        Control.dragonflyTimer3Wednesday = snapshot.days[2][2];
        Control.dragonflyTimer3Thursday = snapshot.days[2][3];
        Control.dragonflyTimer3Friday = snapshot.days[2][4];
        Control.dragonflyTimer3Saturday = snapshot.days[2][5];
        Control.dragonflyTimer3Sunday = snapshot.days[2][6];
        Control.timer1On = snapshot.on[0] ? 1 : 0;
        Control.timer2On = snapshot.on[1] ? 1 : 0;
        Control.timer3On = snapshot.on[2] ? 1 : 0;
        Control.timer1Hour = snapshot.hour[0];
        Control.timer1Minute = snapshot.minute[0];
        Control.timer2Hour = snapshot.hour[1];
        Control.timer2Minute = snapshot.minute[1];
        Control.timer3Hour = snapshot.hour[2];
        Control.timer3Minute = snapshot.minute[2];
        Control.timersUnlimited = snapshot.unlimited ? 1 : 0;
        if (terminal != null) {
            terminal.timer1_on = snapshot.on[0] ? 1 : 0;
            terminal.timer2_on = snapshot.on[1] ? 1 : 0;
            terminal.timer3_on = snapshot.on[2] ? 1 : 0;
            terminal.timer1_hour = snapshot.hour[0];
            terminal.timer1_minute = snapshot.minute[0];
            terminal.timer2_hour = snapshot.hour[1];
            terminal.timer2_minute = snapshot.minute[1];
            terminal.timer3_hour = snapshot.hour[2];
            terminal.timer3_minute = snapshot.minute[2];
            terminal.timers_unlimited = snapshot.unlimited ? 1 : 0;
        }
    }

    private void restartCountdown() {
        Context context;
        this.handler.removeCallbacks(this.countdown);
        if (this.editorOpen || (context = this.appContext) == null || !this.pendingByDevice.containsKey(selectedDevice(context))) {
            return;
        }
        this.handler.postDelayed(this.countdown, SEND_DELAY_MS);
    }

    void sendNow() {
        final String strSelectedDevice;
        Pending pending;
        this.handler.removeCallbacks(this.countdown);
        Context context = this.appContext;
        if (context == null || (pending = this.pendingByDevice.get((strSelectedDevice = selectedDevice(context)))) == null) {
            return;
        }
        if (this.inFlight) {
            this.resendAfterFlight = true;
            Log.i(TAG, "запрос таймеров ещё идёт — правка уйдёт следующим");
            return;
        }
        if (!pending.hasChanges()) {
            this.pendingByDevice.remove(strSelectedDevice);
            Log.i(TAG, "итог правок совпал с исходным — не отправляем");
            return;
        }
        if (Control.dragonFlyTimer1Id == 0 || Control.dragonFlyTimer2Id == 0 || Control.dragonFlyTimer3Id == 0) {
            Log.w(TAG, "id таймеров ещё не получены — правка ждёт");
            return;
        }
        final Snapshot snapshot = pending.edited;
        final int i = pending.version;
        JSONObject json = toJson(snapshot);
        Log.i(TAG, "SET TIMERS JSON: " + json);
        this.inFlight = true;
        new HelperHttp(context, Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_TIMERS_ENDPOINT, "parameters", null).setTimersRequest(1, URL.TIMERS, json, new HelperHttp.TimersResult() { // from class: com.ddinform.advers.activities.timers.DragonflyTimersSender.1
            @Override // com.ddinform.advers.server.api.HelperHttp.TimersResult
            public void onSaved() {
                DragonflyTimersSender.this.onSent(strSelectedDevice, i, snapshot);
            }

            @Override // com.ddinform.advers.server.api.HelperHttp.TimersResult
            public void onFailed(int i2) {
                DragonflyTimersSender.this.onSendFailed(i2);
            }
        });
        Control.isFirstDragonFlyTimers = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSent(String str, int i, Snapshot snapshot) {
        this.inFlight = false;
        this.baseByDevice.put(str, snapshot);
        Pending pending = this.pendingByDevice.get(str);
        if (pending != null) {
            if (pending.version == i) {
                this.pendingByDevice.remove(str);
                Log.i(TAG, "таймеры отправлены");
            } else {
                pending.base = snapshot;
                Log.i(TAG, "таймеры отправлены, новая правка ждёт следующей отправки");
            }
        }
        if (this.resendAfterFlight) {
            this.resendAfterFlight = false;
            sendNow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSendFailed(int i) {
        String str;
        this.inFlight = false;
        this.resendAfterFlight = false;
        Log.e(TAG, "таймеры не отправлены, код " + i + " — правка ждёт");
        Context context = this.appContext;
        if (context != null) {
            if (i == 0) {
                str = "Таймеры не сохранены: нет интернета";
            } else {
                str = "Таймеры не сохранены: ошибка " + i;
            }
            Toast.makeText(context, str, 1).show();
        }
    }

    private static JSONObject toJson(Snapshot snapshot) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timezone", TimeZone.getDefault().getID());
            int[] iArr = {Control.dragonFlyTimer1Id, Control.dragonFlyTimer2Id, Control.dragonFlyTimer3Id};
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < 3; i++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", iArr[i]);
                jSONObject2.put("time", (snapshot.hour[i] * 60) + snapshot.minute[i]);
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < 7; i2++) {
                    if (snapshot.days[i][i2]) {
                        jSONArray2.put(DAY_CODES[i2]);
                    }
                }
                jSONObject2.put("days", jSONArray2);
                jSONObject2.put("type", snapshot.unlimited ? "repeat" : "once");
                jSONObject2.put("is_active", snapshot.on[i]);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put(Intents.INTENT_TIMERS_ENDPOINT, jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            Log.e(TAG, "timers, exception: " + e);
            return jSONObject;
        }
    }

    private static String selectedDevice(Context context) {
        String string = context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        return string == null ? "" : string;
    }
}
