package com.ddinform.advers.server.socket;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.network.NetworkUtils;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OldWebSocketManager {
    private static final String TAG = "OldWebSocketManager";
    Activity activity;
    Devices devices;
    float socketVoltage;
    String strCommand;
    String strStage;
    int tempIn;
    private WebSocket webSocket;
    private final String wsUrl;
    boolean isModemOnline = false;
    private final OkHttpClient client = new OkHttpClient();

    public OldWebSocketManager(String str, Activity activity, Devices devices) {
        this.wsUrl = str;
        this.activity = activity;
        this.devices = devices;
    }

    public void connect() {
        this.webSocket = this.client.newWebSocket(new Request.Builder().url(this.wsUrl).build(), new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.ddinform.advers.server.socket.OldWebSocketManager$1, reason: invalid class name */
    class AnonymousClass1 extends WebSocketListener {
        AnonymousClass1() {
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            Log.d(OldWebSocketManager.TAG, "WebSocket соединение открыто: " + response.headers());
            OldWebSocketManager.this.sendOpenSocketMessageWithFkAndTimeZone();
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String str) {
            Log.d(OldWebSocketManager.TAG, "Получено текстовое сообщение: " + str);
            if (str.equals("Session not found")) {
                OldWebSocketManager.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m816x7b9e9c7b();
                    }
                });
            }
            OldWebSocketManager.this.handleWebSocketMessage(str);
        }

        /* JADX INFO: renamed from: lambda$onMessage$0$com-ddinform-advers-server-socket-OldWebSocketManager$1, reason: not valid java name */
        /* synthetic */ void m816x7b9e9c7b() {
            OldWebSocketManager.this.deleteFinishedSession();
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString byteString) {
            Log.d(OldWebSocketManager.TAG, "Получено бинарное сообщение: " + byteString.hex());
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i, String str) {
            Log.d(OldWebSocketManager.TAG, "Закрытие соединения: " + i + " / " + str);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i, String str) {
            Log.d(OldWebSocketManager.TAG, "Соединение закрыто: " + i + " / " + str);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable th, Response response) {
            if (th == null) {
                Log.e("Ошибка вебсокета", "Unknown error (null)");
            } else {
                Log.e("Ошибка вебсокета", "Error: " + th.getMessage());
            }
            if (response != null) {
                Log.e("Ошибка вебсокета", "Response code: " + response.code());
            }
            if (!NetworkUtils.isInternetAvailable(OldWebSocketManager.this.activity)) {
                OldWebSocketManager.this.devices.showOfflineDeviceScreen();
            }
            OldWebSocketManager.this.reconnect();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v1 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public void handleWebSocketMessage(java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not com.ddinform.advers: com.ddinform.advers.server.socket.OldWebSocketManager.handleWebSocketMessage(java.lang.String):void");
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$0$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m797xd19feec8(long j, long j2) {
        long j3 = j - j2;
        if (j3 > 0) {
            this.devices.setTextNameDeviceOfflineDragonflyModem((int) j3);
            Log.i(TAG, "MODEM OFFLINE NORMAL TIME");
        } else {
            this.devices.setTextNameDeviceOfflineDragonflyModemWithNegativeTime();
            Log.i(TAG, "MODEM OFFLINE NEGATIVE TIME");
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$1$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m798xfaf44409() {
        TextView textView = (TextView) this.activity.findViewById(R.id.dragonfly_modem_offline_text);
        if (textView != null) {
            textView.setVisibility(8);
            textView.setText("");
        }
        this.devices.setTextNameDeviceOnlineDragonfly();
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$2$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m807x2448994a() {
        if (this.devices.terminal != null && this.devices.terminal.control != null) {
            this.devices.terminal.control.setStageButtonsSocket(this.strStage);
            TextView textView = (TextView) this.activity.findViewById(R.id.text_heater_stage);
            ImageView imageView = (ImageView) this.activity.findViewById(R.id.icon_heater_stage);
            if (this.isModemOnline) {
                if (textView != null && imageView != null) {
                    textView.setVisibility(0);
                    imageView.setVisibility(0);
                }
            } else if (textView != null && imageView != null) {
                textView.setVisibility(8);
                imageView.setVisibility(8);
            }
        }
        if (Objects.equals(this.strStage, Control.socketOldStage)) {
            return;
        }
        Control.socketOldStage = this.strStage;
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_SOCKET_HEATER_STAGE, this.strStage);
        this.activity.sendBroadcast(intent);
        TextView textView2 = (TextView) this.activity.findViewById(R.id.text_heater_stage);
        ImageView imageView2 = (ImageView) this.activity.findViewById(R.id.icon_heater_stage);
        if (this.isModemOnline) {
            if (textView2 == null || imageView2 == null) {
                return;
            }
            textView2.setVisibility(0);
            imageView2.setVisibility(0);
            return;
        }
        if (textView2 == null || imageView2 == null) {
            return;
        }
        textView2.setVisibility(8);
        imageView2.setVisibility(8);
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$3$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m808x4d9cee8b() {
        if (this.devices.terminal == null || this.devices.terminal.control == null) {
            return;
        }
        this.devices.terminal.control.viewTemperatureFix();
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$4$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m809x76f143cc() {
        if (this.socketVoltage == -127.0f) {
            this.devices.terminal.control.viewDragonflyNoVoltage();
        } else {
            this.devices.terminal.control.viewVoltage();
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$5$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m810xa045990d() {
        if (this.isModemOnline) {
            this.devices.terminal.control.viewTemperatureFix();
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$6$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m811xc999ee4e() {
        if (this.isModemOnline) {
            if (this.socketVoltage == -127.0f) {
                this.devices.terminal.control.viewDragonflyNoVoltage();
            } else {
                this.devices.terminal.control.viewVoltage();
            }
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$8$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m813x1c4298d0() {
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m812xf2ee438f();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$7$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m812xf2ee438f() {
        Devices devices = this.devices;
        if (devices == null || devices.terminal == null || this.devices.terminal.deviceType != 0) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_manual_slider_control);
        RelativeLayout relativeLayout = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_minus);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.activity.findViewById(R.id.layout_manual_slider_control_plus);
        CircularSeekBar circularSeekBar = (CircularSeekBar) this.activity.findViewById(R.id.new_seek_bar);
        TextView textView = (TextView) this.activity.findViewById(R.id.stage_value);
        View viewFindViewById = this.activity.findViewById(R.id.btn_central);
        TextView textView2 = (TextView) this.activity.findViewById(R.id.text_value);
        TextView textView3 = (TextView) this.activity.findViewById(R.id.name_value);
        RelativeLayout relativeLayout3 = (RelativeLayout) this.activity.findViewById(R.id.ringMain);
        RelativeLayout relativeLayout4 = (RelativeLayout) this.activity.findViewById(R.id.logoMain);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
            relativeLayout.setVisibility(0);
            relativeLayout2.setVisibility(0);
        }
        if (relativeLayout3 != null) {
            relativeLayout3.setVisibility(0);
        }
        if (relativeLayout4 != null) {
            relativeLayout4.setVisibility(8);
        }
        if (circularSeekBar != null) {
            circularSeekBar.setVisibility(0);
        }
        if (viewFindViewById != null && textView2 != null) {
            textView2.setVisibility(0);
        }
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$13$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m802xaff436d8(JSONObject jSONObject) {
        if (jSONObject.has("power") && !jSONObject.isNull("power")) {
            try {
                Terminal.valueSetpointPower = jSONObject.getInt("power");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            Control.isPreheater = false;
            Control.workBy = 3;
            Devices devices = this.devices;
            if (devices == null || devices.terminal == null || this.devices.terminal.slider == null) {
                return;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m799x33f73715();
                }
            });
            return;
        }
        if (!jSONObject.has("temp_air") || jSONObject.isNull("temp_air")) {
            return;
        }
        try {
            Terminal.valueSetpointAir = jSONObject.getInt("temp_air");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        Control.isPreheater = false;
        Control.workBy = 4;
        Devices devices2 = this.devices;
        if (devices2 == null || devices2.terminal == null || this.devices.terminal.slider == null) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m801x869fe197();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$10$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m799x33f73715() {
        Control.tempDefined = Terminal.valueSetpointPower;
        this.devices.terminal.slider.setPosition(Control.tempDefined);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m814x4596ee11();
            }
        }, 1000L);
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$9$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m814x4596ee11() {
        TextView textView = (TextView) this.activity.findViewById(R.id.text_value);
        if (textView != null) {
            textView.setText(Terminal.valueSetpointPower + "%");
        }
        TextView textView2 = (TextView) this.activity.findViewById(R.id.name_value);
        if (textView2 != null) {
            textView2.setText(this.activity.getString(R.string.setPower) + "\n" + this.activity.getString(R.string.forHeating));
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$12$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m801x869fe197() {
        Control.tempDefined = Terminal.valueSetpointAir;
        this.devices.terminal.slider.setPosition(Control.tempDefined);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m800x5d4b8c56();
            }
        }, 1000L);
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$11$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m800x5d4b8c56() {
        String string = this.activity.getString(R.string.celsiusTemperature);
        TextView textView = (TextView) this.activity.findViewById(R.id.text_value);
        if (textView != null) {
            textView.setText(Terminal.valueSetpointAir + string);
        }
        TextView textView2 = (TextView) this.activity.findViewById(R.id.name_value);
        if (textView2 != null) {
            textView2.setText(this.activity.getString(R.string.setTargetTemperature));
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$14$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m803xd9488c19(String str) {
        if (Control.faultCode > 0) {
            Intent intent = new Intent(Intents.INTENT_DRAGONFLY_HEATER_ERROR_DIALOG);
            intent.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
            intent.putExtra(Intents.INTENT_HEATER_ERROR_NAME, Control.faultName);
            intent.putExtra(Intents.INTENT_HEATER_ERROR_RECOMMENDATION, Control.faultRecommendation);
            this.activity.sendBroadcast(intent);
            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent2.putExtra(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, true);
            intent2.putExtra(Intents.INTENT_HEATER_ERROR_CODE, Control.faultCode);
            intent2.putExtra(Intents.INTENT_HEATER_ERROR_NAME, str);
            this.activity.sendBroadcast(intent2);
            return;
        }
        Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent3.putExtra(Intents.INTENT_DRAGONFLY_HEATER_ERROR_HIDE, true);
        intent3.putExtra(Intents.INTENT_SHOW_DRAGONFLY_HEATER_ERROR_MAIN, false);
        this.activity.sendBroadcast(intent3);
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$17$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m806x55458bdc(final String str) {
        if (!str.isEmpty()) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m804x29ce15a(str);
                }
            });
        } else {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m805x2bf1369b();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$15$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m804x29ce15a(String str) {
        Toast.makeText(this.activity, str, 0).show();
    }

    /* JADX INFO: renamed from: lambda$handleWebSocketMessage$16$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m805x2bf1369b() {
        Toast.makeText(this.activity, R.string.toast_socket_error, 0).show();
    }

    public void sendOpenSocketMessageWithFkAndTimeZone() {
        try {
            String string = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject.put("response", jSONObject2);
            String string2 = jSONObject.toString();
            WebSocket webSocket = this.webSocket;
            if (webSocket != null) {
                webSocket.send(string2);
            }
            Log.d(TAG, "sendOpenSocketMessageWithFkAndTimeZone " + string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCommand(String str, boolean z) {
        WebSocket webSocket;
        if (z) {
            String str2 = "{\"response\":{\"command\":\"" + str + "\"}}";
            if (str == null || (webSocket = this.webSocket) == null) {
                Log.w("WebSocket", "Invalid send attempt");
                return;
            }
            webSocket.send(str2);
            Log.i(TAG, "setCommand: " + str2);
        }
    }

    public void setAirSetpoints(int i) {
        if (this.webSocket == null) {
            Log.i(TAG, "WebSocket не подключен");
            return;
        }
        try {
            String string = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
            JSONObject jSONObject = new JSONObject();
            TextView textView = (TextView) this.activity.findViewById(R.id.name_value);
            if (textView != null) {
                if (textView.getText().toString().equals(this.activity.getString(R.string.setTargetTemperature))) {
                    jSONObject.put("temp_air", i);
                } else {
                    jSONObject.put("power", i);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject2.put("setpoints", jSONObject);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", string);
            jSONObject3.put("response", jSONObject2);
            String string2 = jSONObject3.toString();
            this.webSocket.send(string2);
            WebSocket webSocket = this.webSocket;
            if (webSocket != null) {
                webSocket.send(string2);
            }
            Log.i(TAG, "setAirSetpoints " + string2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public long getUnixTimestamp(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        try {
            return simpleDateFormat.parse(str).getTime() / 1000;
        } catch (ParseException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public boolean isLastActivityMoreThan10Minutes(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.getDefault());
        try {
            Date date = simpleDateFormat.parse(str);
            Date date2 = simpleDateFormat.parse(str2);
            long minutes = TimeUnit.MILLISECONDS.toMinutes(Math.abs(date2.getTime() - date.getTime()));
            StringBuilder sb = new StringBuilder("isLastActivityMoreThan10Minutes date1: : ");
            sb.append(date);
            sb.append(" date 2: ");
            sb.append(date2);
            sb.append(" = ");
            sb.append(minutes >= 10);
            Log.i(TAG, sb.toString());
            return minutes >= 10;
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void disconnect() {
        WebSocket webSocket = this.webSocket;
        if (webSocket != null) {
            webSocket.close(1000, "Закрытие по запросу пользователя");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reconnect() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m815xfbf08de8();
            }
        }, 5000L);
    }

    /* JADX INFO: renamed from: lambda$reconnect$18$com-ddinform-advers-server-socket-OldWebSocketManager, reason: not valid java name */
    /* synthetic */ void m815xfbf08de8() {
        Log.d(TAG, "Попытка переподключения...");
        connect();
    }

    public void deleteFinishedSession() {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_DELETE_FINISHED_SESSION, true);
        this.activity.sendBroadcast(intent);
    }

    private void executeWhenGetInfo(final Runnable runnable) {
        final Handler handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.server.socket.OldWebSocketManager.2
            @Override // java.lang.Runnable
            public void run() {
                if (Control.serverGetHeaterInfoCode == 200) {
                    new Handler().postDelayed(runnable, 1000L);
                } else {
                    handler.postDelayed(this, 100L);
                }
            }
        }, 3000L);
    }
}
