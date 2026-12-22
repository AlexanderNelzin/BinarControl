package com.ddinform.advers.server.api;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.installation.InstallationHeaterActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.volley.CustomStringRequest;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.managers.BroadcastManager;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class HelperHttp {
    public static final String TAG = "HelperHttp";
    private final String byActon;
    private final String byId;
    private final String byMode;
    private final Context context;
    boolean isDragonflyModem;
    private AtomicBoolean isExecuting = new AtomicBoolean(false);
    private StoryCallback storyCallback;
    String subLink;

    public interface StoryCallback {
        void onError(int i);

        void onSuccess(String str);
    }

    public interface TimersResult {
        void onFailed(int i);

        void onSaved();
    }

    public HelperHttp(Context context, String str, String str2, String str3, String str4) {
        this.context = context;
        this.byActon = str;
        this.byMode = str2;
        this.subLink = str3;
        this.byId = str4;
        this.isDragonflyModem = context.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
    }

    public void headModemSerialNumberRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda70
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m723x8858d67e(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda1
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m724x6d9a453f(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.1
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadSessionCode = networkResponse.statusCode;
                    try {
                        String str2 = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers));
                        Log.i(HelperHttp.TAG, "headersFromRequest headModemSerialNumberRequest: " + networkResponse.headers);
                        Log.i(HelperHttp.TAG, "resultFromRequest headModemSerialNumberRequest: ".concat(str2));
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadSessionIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                            HelperHttp.this.sendHeadSessionServiceBroadcast(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER);
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKModem = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            Control.globalSelectedIdDevice = String.valueOf(Control.globalFKModem);
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(sharedPreferences.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_MODEM, Control.globalFKModem);
                            editorEdit.apply();
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putString(Preferences.KEY_SELECTED_DEVICE, String.valueOf(Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")))));
                            editorEdit2.apply();
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadSessionToken = networkResponse.headers.get("Token");
                        }
                        if (networkResponse.headers.get("Denied") != null) {
                            Control.globalHeadSessionDenied = Boolean.parseBoolean(networkResponse.headers.get("Denied"));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                map.put("ModemSN", Control.globalDragonflySerialNumber);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headModemSerialNumberRequest$0$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m723x8858d67e(String str, String str2) {
        Control.serverAuthHeadSessionCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
        Log.d(TAG, "TEST REQUEST HURRAY HEAD SERIAL MODEM SESSION CODE = " + Control.serverAuthHeadSessionCode + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$headModemSerialNumberRequest$1$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m724x6d9a453f(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadSessionCode = volleyError.networkResponse.statusCode;
            if (Control.serverAuthHeadSessionCode == 409) {
                sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
            }
            Log.e(TAG, "TEST REQUEST BAD HEAD SERIAL MODEM SESSION = " + Control.serverAuthHeadSessionCode + " on link " + str);
            return;
        }
        Log.i(TAG, "NO LIFE");
        if (volleyError instanceof TimeoutError) {
            Log.e(TAG, "NO LIFE: TimeoutError");
        } else if (volleyError instanceof NoConnectionError) {
            Log.e(TAG, "NO LIFE: NoConnectionError", volleyError);
        } else if (volleyError instanceof NetworkError) {
            Log.e(TAG, "NO LIFE: NetworkError", volleyError);
        }
        Log.e(TAG, "NO LIFE cause: " + volleyError.getCause());
    }

    public void headSessionWithFkRequest401(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda54
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m729x740ff3c6(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda56
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m730x59516287(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.2
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadSessionWithFKCode = networkResponse.statusCode;
                    try {
                        String str2 = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers));
                        Log.i(HelperHttp.TAG, "headersFromRequest headSessionWithFkRequest: " + networkResponse.headers);
                        Log.i(HelperHttp.TAG, "resultFromRequest headSessionWithFkRequest: ".concat(str2));
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadSessionIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                            HelperHttp.this.sendHeadSessionServiceBroadcast(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER);
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKModem = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            Control.globalSelectedIdDevice = String.valueOf(Control.globalFKModem);
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(sharedPreferences.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_MODEM, Control.globalFKModem);
                            editorEdit.apply();
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putString(Preferences.KEY_SELECTED_DEVICE, String.valueOf(Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")))));
                            editorEdit2.apply();
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadSessionToken = networkResponse.headers.get("Token");
                            Intent intent = new Intent(Intents.INTENT_WAIT_ACCEPT_OR_DENY_DIALOG);
                            intent.putExtra(Intents.INTENT_MODEM_CLOSE_ACCEPTED_DIALOG, true);
                            HelperHttp.this.context.sendBroadcast(intent);
                            SharedPreferences.Editor editorEdit3 = HelperHttp.this.context.getSharedPreferences("user", 0).edit();
                            editorEdit3.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                            editorEdit3.apply();
                            SharedPreferences.Editor editorEdit4 = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit4.putString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, networkResponse.headers.get("Token"));
                            editorEdit4.apply();
                            Log.i(HelperHttp.TAG, "SAVE TOKEN DRAGONFLY 401");
                        }
                        if (networkResponse.headers.get("Denied") != null) {
                            Control.globalHeadSessionDenied = Boolean.parseBoolean(networkResponse.headers.get("Denied"));
                            Intent intent2 = new Intent(Intents.INTENT_WAIT_ACCEPT_OR_DENY_DIALOG);
                            intent2.putExtra(Intents.INTENT_MODEM_CLOSE_DENIED_DIALOG, true);
                            HelperHttp.this.context.sendBroadcast(intent2);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                String string = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                HelperHttp.this.context.getSharedPreferences(string, 0);
                Log.i(HelperHttp.TAG, "savedSelectedId: " + string);
                if (!Objects.equals(string, "0")) {
                    map.put("Id", String.valueOf(string));
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest401$3$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m729x740ff3c6(String str, String str2) {
        Control.serverAuthHeadSessionWithFKCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
        if (Control.serverGetHeaterInfoCode == 401) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda69
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m728x8ece8505();
                }
            }, 2000L);
        }
        Log.d(TAG, "TEST REQUEST HURRAY HEAD FK SESSION CODE = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest401$2$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m728x8ece8505() {
        getHeaterInfo(URL.HEATER_INFO, TAG);
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest401$4$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m730x59516287(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadSessionWithFKCode = volleyError.networkResponse.statusCode;
            if (Control.serverAuthHeadSessionWithFKCode == 409) {
                sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
            }
            Log.e(TAG, "TEST REQUEST BAD HEAD FK SESSION = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
        }
    }

    public void headSessionWithFkRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda58
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m726x715f78a(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda59
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m727xec57664b(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.3
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String str2 = "";
                if (networkResponse != null) {
                    String strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadSessionWithFKCode = networkResponse.statusCode;
                    try {
                        String str3 = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers));
                        Log.i(HelperHttp.TAG, "headersFromRequest headSessionWithFkRequest: " + networkResponse.headers);
                        Log.i(HelperHttp.TAG, "resultFromRequest headSessionWithFkRequest: ".concat(str3));
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadSessionIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                            HelperHttp.this.sendHeadSessionServiceBroadcast(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER);
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKModem = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            Control.globalSelectedIdDevice = String.valueOf(Control.globalFKModem);
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(sharedPreferences.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_MODEM, Control.globalFKModem);
                            editorEdit.apply();
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putString(Preferences.KEY_SELECTED_DEVICE, String.valueOf(Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")))));
                            editorEdit2.apply();
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadSessionToken = networkResponse.headers.get("Token");
                            Intent intent = new Intent(Intents.INTENT_WAIT_ACCEPT_OR_DENY_DIALOG);
                            intent.putExtra(Intents.INTENT_MODEM_CLOSE_ACCEPTED_DIALOG, true);
                            HelperHttp.this.context.sendBroadcast(intent);
                            SharedPreferences.Editor editorEdit3 = HelperHttp.this.context.getSharedPreferences("user", 0).edit();
                            editorEdit3.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                            editorEdit3.apply();
                            SharedPreferences sharedPreferences2 = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                            SharedPreferences.Editor editorEdit4 = sharedPreferences2.edit();
                            if (sharedPreferences2.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, "").isEmpty()) {
                                editorEdit4.putString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, networkResponse.headers.get("Token"));
                                editorEdit4.apply();
                                Log.i(HelperHttp.TAG, "SAVE TOKEN DRAGONFLY");
                            }
                        }
                        if (networkResponse.headers.get(r3) != null) {
                            Control.globalHeadSessionDenied = Boolean.parseBoolean(networkResponse.headers.get("Denied"));
                            Intent intent2 = new Intent(Intents.INTENT_WAIT_ACCEPT_OR_DENY_DIALOG);
                            intent2.putExtra(Intents.INTENT_MODEM_CLOSE_DENIED_DIALOG, true);
                            HelperHttp.this.context.sendBroadcast(intent2);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                    str2 = strValueOf;
                }
                return Response.success(str2, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                String string = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                HelperHttp.this.context.getSharedPreferences(string, 0);
                Log.i(HelperHttp.TAG, "savedSelectedId: " + string);
                if (!Objects.equals(string, "0")) {
                    map.put("Id", String.valueOf(string));
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest$6$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m726x715f78a(String str, String str2) {
        Control.serverAuthHeadSessionWithFKCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
        if (Control.serverGetHeaterInfoCode == 401) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda57
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m725x21d488c9();
                }
            }, 2000L);
        }
        Log.d(TAG, "TEST REQUEST HURRAY HEAD FK SESSION CODE = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest$5$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m725x21d488c9() {
        getHeaterInfo(URL.HEATER_INFO, TAG);
    }

    /* JADX INFO: renamed from: lambda$headSessionWithFkRequest$7$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m727xec57664b(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadSessionWithFKCode = volleyError.networkResponse.statusCode;
            if (Control.serverAuthHeadSessionWithFKCode == 409) {
                sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
            }
            Log.e(TAG, "TEST REQUEST BAD HEAD FK SESSION = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
        }
    }

    public void headSessionWithModemSerialNumberAndServiceRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda35
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m731x727e46ca(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda36
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m732x57bfb58b(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.4
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadSessionWithFKCode = networkResponse.statusCode;
                    try {
                        Log.i(HelperHttp.TAG, "resultFromRequest headSessionWithModemSerialNumberAndServiceRequest: ".concat(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers))));
                        Log.i(HelperHttp.TAG, "headersFromRequest headSessionWithModemSerialNumberAndServiceRequest: " + networkResponse.headers);
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadSessionIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKModem = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            Control.globalSelectedIdDevice = String.valueOf(Control.globalFKModem);
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(sharedPreferences.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_MODEM, Control.globalFKModem);
                            editorEdit.apply();
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            editorEdit2.putString(Preferences.KEY_SELECTED_DEVICE, String.valueOf(Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")))));
                            editorEdit2.apply();
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadSessionToken = networkResponse.headers.get("Token");
                        }
                        if (networkResponse.headers.get("Denied") != null) {
                            Control.globalHeadSessionDenied = Boolean.parseBoolean(networkResponse.headers.get("Denied"));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                map.put("ModemSN", Control.globalDragonflySerialNumber);
                map.put("ServiceApproved", String.valueOf(Control.isGlobalHeadServiceApproved));
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headSessionWithModemSerialNumberAndServiceRequest$8$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m731x727e46ca(String str, String str2) {
        Control.serverAuthHeadSessionWithFKCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendUserAcceptedSessionServiceBroadcast();
        Log.d(TAG, "TEST REQUEST HURRAY HEAD SERVICE SESSION CODE = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$headSessionWithModemSerialNumberAndServiceRequest$9$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m732x57bfb58b(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadSessionWithFKCode = volleyError.networkResponse.statusCode;
            if (Control.serverAuthHeadSessionWithFKCode == 409) {
                sendHeadSessionBroadcast(Intents.INTENT_HEAD_SESSION);
            }
            Log.e(TAG, "TEST REQUEST BAD HEAD SERVICE SESSION = " + Control.serverAuthHeadSessionWithFKCode + " on link " + str);
        }
    }

    public void headTokenWithSerialNumberAndVersionRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda41
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m737x91505261(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda42
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$headTokenWithSerialNumberAndVersionRequest$11(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.5
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String str2 = "";
                if (networkResponse != null) {
                    String strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadTokenCode = networkResponse.statusCode;
                    try {
                        Log.i(HelperHttp.TAG, "resultFromRequest headTokenWithSerialNumberAndVersionRequest: ".concat(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers))));
                        Log.i(HelperHttp.TAG, "headersFromRequest headTokenWithSerialNumberAndVersionRequest: " + networkResponse.headers);
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadTokenIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                            if (!HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false)) {
                                HelperHttp.this.sendHeadTokenServiceBroadcast();
                            }
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKHeater = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_HEATER, Control.globalFKHeater);
                            editorEdit.apply();
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadToken = networkResponse.headers.get("Token");
                            SharedPreferences.Editor editorEdit2 = HelperHttp.this.context.getSharedPreferences("user", 0).edit();
                            editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                            editorEdit2.apply();
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                            if (sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, "").isEmpty()) {
                                editorEdit3.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, networkResponse.headers.get("Token"));
                                editorEdit3.apply();
                                Log.i(HelperHttp.TAG, "SAVE TOKEN BLE");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                    str2 = strValueOf;
                }
                return Response.success(str2, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                Log.i(HelperHttp.TAG, "HEADERS TOKEN SN+V => Control.globalBleHeaterSerialNumber: " + Control.globalBleHeaterSerialNumber + " AND Control.globalVersionHeater: " + Control.globalVersionHeater);
                StringBuilder sb = new StringBuilder("HEADERS TOKEN VersionBLE => Control.globalVersionPanel: ");
                sb.append(Control.globalVersionPanel);
                Log.i(HelperHttp.TAG, sb.toString());
                if (Control.globalBleHeaterSerialNumber != null && Control.globalBleHeaterSerialNumber.length() >= 8 && Control.globalBleHeaterSerialNumber.length() < 13) {
                    map.put("HeaterSN", Control.globalBleHeaterSerialNumber);
                }
                if (Control.globalVersionHeater != null && !Objects.equals(Control.globalVersionHeater, "") && !Control.globalVersionHeater.equals("-.-.-.-")) {
                    map.put("Version", Control.globalVersionHeater);
                }
                if (Control.globalVersionPanel != null && !Objects.equals(Control.globalVersionPanel, "") && !Control.globalVersionPanel.equals("-.-.-.-")) {
                    map.put("VersionBLE", Control.globalVersionPanel);
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headTokenWithSerialNumberAndVersionRequest$10$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m737x91505261(String str, String str2) {
        Control.serverAuthHeadTokenCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendBroadcast(str2);
        Log.d(TAG, "TEST REQUEST HURRAY HEAD TOKEN SN+V CODE = " + Control.serverAuthHeadTokenCode + " on link " + str);
    }

    static /* synthetic */ void lambda$headTokenWithSerialNumberAndVersionRequest$11(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadTokenCode = volleyError.networkResponse.statusCode;
            int i = Control.serverAuthHeadTokenCode;
            Log.e(TAG, "TEST REQUEST BAD HEAD TOKEN SN+V = " + Control.serverAuthHeadTokenCode + " on link " + str);
        }
    }

    public void headTokenWithVersionOnlyRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda4
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m738x91c651c5(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda5
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$headTokenWithVersionOnlyRequest$13(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.6
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String str2 = "";
                if (networkResponse != null) {
                    String strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadTokenCode = networkResponse.statusCode;
                    try {
                        Log.i(HelperHttp.TAG, "resultFromRequest headTokenWithVersionOnlyRequest: ".concat(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers))));
                        Log.i(HelperHttp.TAG, "headersFromRequest headTokenWithVersionOnlyRequest: " + networkResponse.headers);
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadTokenIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                            if (!HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false)) {
                                HelperHttp.this.sendHeadTokenServiceBroadcast();
                            }
                        }
                        if (networkResponse.headers.get("Id") != null) {
                            Control.globalFKHeater = Integer.parseInt((String) Objects.requireNonNull(networkResponse.headers.get("Id")));
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putLong(Preferences.KEY_FK_HEATER, Control.globalFKHeater);
                            editorEdit.apply();
                            Log.i(HelperHttp.TAG, "savedFkHeater: " + Control.globalFKHeater);
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadToken = networkResponse.headers.get("Token");
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                            if (sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, "").isEmpty()) {
                                editorEdit2.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, networkResponse.headers.get("Token"));
                                editorEdit2.apply();
                                Log.i(HelperHttp.TAG, "SAVE TOKEN BLE SERVICE");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                    str2 = strValueOf;
                }
                return Response.success(str2, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                Log.i(HelperHttp.TAG, "HEADERS TOKEN VERSION => Control.globalBleHeaterSerialNumber: " + Control.globalBleHeaterSerialNumber + " AND Control.globalVersionHeater: " + Control.globalVersionHeater);
                StringBuilder sb = new StringBuilder("HEADERS TOKEN VERSION VersionBLE => Control.globalVersionPanel: ");
                sb.append(Control.globalVersionPanel);
                Log.i(HelperHttp.TAG, sb.toString());
                if (Control.globalVersionHeater != null && !Objects.equals(Control.globalVersionHeater, "") && !Control.globalVersionHeater.equals("-.-.-.-")) {
                    map.put("Version", Control.globalVersionHeater);
                }
                if (Control.globalVersionPanel != null && !Objects.equals(Control.globalVersionPanel, "") && !Control.globalVersionPanel.equals("-.-.-.-")) {
                    map.put("VersionBLE", Control.globalVersionPanel);
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headTokenWithVersionOnlyRequest$12$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m738x91c651c5(String str, String str2) {
        Control.serverAuthHeadTokenCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendBroadcast(str2);
        Log.d(TAG, "TEST REQUEST HURRAY HEAD TOKEN VERSION CODE = " + Control.serverAuthHeadTokenCode + " on link " + str);
    }

    static /* synthetic */ void lambda$headTokenWithVersionOnlyRequest$13(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadTokenCode = volleyError.networkResponse.statusCode;
            int i = Control.serverAuthHeadTokenCode;
            Log.e(TAG, "TEST REQUEST BAD HEAD TOKEN VERSION = " + Control.serverAuthHeadTokenCode + " on link " + str);
        }
    }

    public void headTokenWithFkRequest401(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda24
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m736xf6ecd6e8(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda25
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$headTokenWithFkRequest401$16(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.7
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadTokenWithFKCode = networkResponse.statusCode;
                    try {
                        Log.i(HelperHttp.TAG, "resultFromRequest headTokenWithFkRequest: ".concat(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers))));
                        Log.i(HelperHttp.TAG, "headersFromRequest headTokenWithFkRequest: " + networkResponse.headers);
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadTokenIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadToken = networkResponse.headers.get("Token");
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).edit();
                            editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, networkResponse.headers.get("Token"));
                            Log.i(HelperHttp.TAG, "SAVE TOKEN BLE 401");
                            editorEdit.apply();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                long j = sharedPreferences.getLong(Preferences.KEY_FK_HEATER, Control.globalFKHeater);
                Log.i(HelperHttp.TAG, "savedFkHeater token: " + j);
                if (j != 0) {
                    map.put("Id", String.valueOf(j));
                }
                if (sharedPreferences.getBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false)) {
                    map.put("IsService", String.valueOf(true));
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headTokenWithFkRequest401$15$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m736xf6ecd6e8(String str, String str2) {
        Control.serverAuthHeadTokenWithFKCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendBroadcast(str2);
        Log.d(TAG, "TEST REQUEST HURRAY HEAD FK TOKEN CODE = " + Control.serverAuthHeadTokenWithFKCode + " on link " + str);
        if (Control.serverGetHeaterInfoCode == 401) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m735x11ab6827();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: renamed from: lambda$headTokenWithFkRequest401$14$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m735x11ab6827() {
        getHeaterInfo(URL.HEATER_INFO, TAG);
    }

    static /* synthetic */ void lambda$headTokenWithFkRequest401$16(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadTokenWithFKCode = volleyError.networkResponse.statusCode;
            int i = Control.serverAuthHeadTokenWithFKCode;
            Log.e(TAG, "TEST REQUEST BAD HEAD FK TOKEN = " + Control.serverAuthHeadTokenWithFKCode + " on link " + str);
        }
    }

    public void headTokenWithFkRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda44
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m734x833c9f70(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda55
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$headTokenWithFkRequest$19(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.8
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String str2 = "";
                if (networkResponse != null) {
                    String strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAuthHeadTokenWithFKCode = networkResponse.statusCode;
                    try {
                        Log.i(HelperHttp.TAG, "resultFromRequest headTokenWithFkRequest: ".concat(new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers))));
                        Log.i(HelperHttp.TAG, "headersFromRequest headTokenWithFkRequest: " + networkResponse.headers);
                        if (networkResponse.headers.get("IsService") != null) {
                            Control.globalHeadTokenIsService = Boolean.parseBoolean(networkResponse.headers.get("IsService"));
                        }
                        if (networkResponse.headers.get("Token") != null) {
                            Control.globalHeadToken = networkResponse.headers.get("Token");
                            SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            if (sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, "").isEmpty()) {
                                editorEdit.putString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, networkResponse.headers.get("Token"));
                                editorEdit.apply();
                                Log.i(HelperHttp.TAG, "SAVE TOKEN BLE");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                    str2 = strValueOf;
                }
                return Response.success(str2, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                long j = sharedPreferences.getLong(Preferences.KEY_FK_HEATER, Control.globalFKHeater);
                Log.i(HelperHttp.TAG, "savedFkHeater token: " + j);
                if (j != 0) {
                    map.put("Id", String.valueOf(j));
                }
                if (sharedPreferences.getBoolean(Preferences.KEY_TOKEN_IS_SERVICE, false)) {
                    map.put("IsService", String.valueOf(true));
                }
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$headTokenWithFkRequest$18$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m734x833c9f70(String str, String str2) {
        Control.serverAuthHeadTokenWithFKCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendBroadcast(str2);
        Log.d(TAG, "TEST REQUEST HURRAY HEAD FK TOKEN CODE = " + Control.serverAuthHeadTokenWithFKCode + " on link " + str);
        if (Control.serverGetHeaterInfoCode == 401) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda64
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m733x9dfb30af();
                }
            }, 2000L);
        }
    }

    /* JADX INFO: renamed from: lambda$headTokenWithFkRequest$17$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m733x9dfb30af() {
        getHeaterInfo(URL.HEATER_INFO, TAG);
    }

    static /* synthetic */ void lambda$headTokenWithFkRequest$19(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAuthHeadTokenWithFKCode = volleyError.networkResponse.statusCode;
            int i = Control.serverAuthHeadTokenWithFKCode;
            Log.e(TAG, "TEST REQUEST BAD HEAD FK TOKEN = " + Control.serverAuthHeadTokenWithFKCode + " on link " + str);
        }
    }

    public void headMobileOnline(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(4, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda65
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                HelperHttp.lambda$headMobileOnline$20(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda67
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$headMobileOnline$21(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.9
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.android.volley.Request
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverHeadMobileOnlineCode = networkResponse.statusCode;
                    try {
                        String str2 = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers));
                        Log.i(HelperHttp.TAG, "headersFromRequest headMobileOnline: " + networkResponse.headers);
                        Log.i(HelperHttp.TAG, "resultFromRequest headMobileOnline: ".concat(str2));
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                String string = HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                HelperHttp.this.context.getSharedPreferences(string, 0);
                Log.i(HelperHttp.TAG, "savedSelectedId: " + string);
                Log.i(HelperHttp.TAG, "Control.isMobileOnline: " + Control.isMobileOnline);
                if (!Objects.equals(string, "0")) {
                    map.put("Id", String.valueOf(string));
                }
                if (Control.isMobileOnline) {
                    map.put("IsOnline", String.valueOf(true));
                }
                return map;
            }
        });
    }

    static /* synthetic */ void lambda$headMobileOnline$20(String str, String str2) {
        Control.serverHeadMobileOnlineCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        if (Control.isMobileOnline) {
            Log.d(TAG, "TEST REQUEST HURRAY HEAD MOBILE ONLINE CODE = " + Control.serverHeadMobileOnlineCode + " on link " + str);
            return;
        }
        Log.d(TAG, "TEST REQUEST HURRAY HEAD MOBILE OFFLINE CODE = " + Control.serverHeadMobileOnlineCode + " on link " + str);
    }

    static /* synthetic */ void lambda$headMobileOnline$21(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverHeadMobileOnlineCode = volleyError.networkResponse.statusCode;
            int i = Control.serverHeadMobileOnlineCode;
            if (Control.isMobileOnline) {
                Log.e(TAG, "TEST REQUEST BAD HEAD MOBILE ONLINE  = " + Control.serverHeadMobileOnlineCode + " on link " + str);
                return;
            }
            Log.e(TAG, "TEST REQUEST BAD HEAD MOBILE OFFLINE  = " + Control.serverHeadMobileOnlineCode + " on link " + str);
        }
    }

    public void getHeaterInfo(final String str, final String str2) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda32
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m709x6a04e8ed(str2, str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda34
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m710x4f4657ae(str2, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.10
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    String string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                    Log.i(HelperHttp.TAG, "PAIRING TOKEN GET HEATER INFO DRAGONFLY: " + string);
                    return map;
                }
                Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                String string2 = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                map.put("Pairing", string2);
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET HEATER INFO BLE: " + string2);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getHeaterInfo$22$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m709x6a04e8ed(String str, String str2, NetworkResponse networkResponse) {
        Control.serverGetHeaterInfoCode = networkResponse.statusCode;
        sendHeaterInfoBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, str + " TEST REQUEST HURRAY GET HEATER INFO CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str2);
    }

    /* JADX INFO: renamed from: lambda$getHeaterInfo$23$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m710x4f4657ae(String str, String str2, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverGetHeaterInfoCode = volleyError.networkResponse.statusCode;
            Log.e(TAG, str + " TEST REQUEST BAD GET HEATER INFO = " + Control.serverGetHeaterInfoCode + " on link " + str2);
            if (Control.serverGetHeaterInfoCode == 401) {
                if (this.isDragonflyModem) {
                    sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
                } else {
                    sendBroadcastBle401Error(Intents.INTENT_401_BLE);
                }
            }
            if (Control.serverGetHeaterInfoCode == 409) {
                Toast.makeText(this.context.getApplicationContext(), R.string.toast_heater_is_not_exist, 0).show();
                return;
            }
            return;
        }
        Log.i(TAG, "NO LIFE");
    }

    public void getHeaterForm(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda22
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m707x7e804a19(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda33
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m708x63c1b8da(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.11
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET HEATER FORM: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getHeaterForm$24$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m707x7e804a19(String str, NetworkResponse networkResponse) {
        Control.serverGetHeaterFormCode = networkResponse.statusCode;
        sendHeaterFormBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET HEATER FORM CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getHeaterForm$25$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m708x63c1b8da(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverGetHeaterFormCode = volleyError.networkResponse.statusCode;
            Log.e(TAG, "TEST REQUEST BAD GET HEATER FORM = " + Control.serverGetHeaterFormCode + " on link " + str);
            if (Control.serverGetHeaterFormCode == 401) {
                if (this.isDragonflyModem) {
                    sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
                } else {
                    sendBroadcastBle401Error(Intents.INTENT_401_BLE);
                }
            }
            if (Control.serverGetHeaterFormCode == 409) {
                Toast.makeText(this.context.getApplicationContext(), R.string.toast_heater_is_not_exist, 0).show();
            }
        }
    }

    public void getVehicleBrands(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda15
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m721xe30a92f6(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda16
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$getVehicleBrands$27(str, volleyError);
            }
        }));
    }

    /* JADX INFO: renamed from: lambda$getVehicleBrands$26$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m721xe30a92f6(String str, NetworkResponse networkResponse) {
        sendVehicleBrandsBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET VEHICLES CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    static /* synthetic */ void lambda$getVehicleBrands$27(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Log.e(TAG, "TEST REQUEST BAD VEHICLES on link " + str);
        }
    }

    public void getVehicleModels(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda26
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m722x61d9149a(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda27
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$getVehicleModels$29(str, volleyError);
            }
        }));
    }

    /* JADX INFO: renamed from: lambda$getVehicleModels$28$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m722x61d9149a(String str, NetworkResponse networkResponse) {
        sendVehicleModelsBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET VEHICLE MODELS CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    static /* synthetic */ void lambda$getVehicleModels$29(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Log.e(TAG, "TEST REQUEST BAD VEHICLE MODELS on link " + str);
        }
    }

    public void getAnnotationsRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new CustomStringRequest(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda2
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                HelperHttp.lambda$getAnnotationsRequest$30(str, (String) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda3
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m703xe4949aab(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.12
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            protected Response<String> parseNetworkResponse(NetworkResponse networkResponse) {
                String strValueOf;
                if (networkResponse != null) {
                    strValueOf = String.valueOf(networkResponse.statusCode);
                    Control.serverAnnotationsCode = networkResponse.statusCode;
                    try {
                        String str2 = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers));
                        Log.i(HelperHttp.TAG, "headersFromRequest ANNOTATIONS: " + networkResponse.headers);
                        Log.i(HelperHttp.TAG, "resultFromRequest ANNOTATIONS: ".concat(str2));
                        HelperHttp.this.sendBroadcastGetAnnotationsSettings(NetworkResponseGet.parseToString(networkResponse));
                        if (networkResponse.headers.get("Version") != null) {
                            Control.globalAnnotationVersion = networkResponse.headers.get("Version");
                            SharedPreferences.Editor editorEdit = HelperHttp.this.context.getSharedPreferences("user", 0).edit();
                            editorEdit.putString(Preferences.KEY_ANNOTATION_VERSION, Control.globalAnnotationVersion);
                            editorEdit.apply();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(HelperHttp.TAG, "exception:" + e);
                    }
                } else {
                    strValueOf = "";
                }
                return Response.success(strValueOf, HttpHeaderParser.parseCacheHeaders(networkResponse));
            }

            @Override // com.ddinform.advers.server.volley.CustomStringRequest, com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                String string = HelperHttp.this.context.getSharedPreferences("user", 0).getString(Preferences.KEY_ANNOTATION_VERSION, Control.globalAnnotationVersion);
                map.put("Version", string);
                Log.i(HelperHttp.TAG, "ACTUAL ANNOTATION VERSION: " + string);
                return map;
            }
        });
    }

    static /* synthetic */ void lambda$getAnnotationsRequest$30(String str, String str2) {
        Control.serverAnnotationsCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        Control.isFirstAnnotationsPOST = false;
        Log.d(TAG, "TEST REQUEST HURRAY GET ANNOTATIONS = " + Control.serverAnnotationsCode + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getAnnotationsRequest$31$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m703xe4949aab(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverAnnotationsCode = volleyError.networkResponse.statusCode;
            Control.isFirstAnnotationsPOST = true;
            Log.e(TAG, "TEST REQUEST BAD GET ANNOTATIONS = " + Control.serverAnnotationsCode + " on link " + str);
            int i = Control.serverAnnotationsCode;
            if (Control.serverAnnotationsCode == 409) {
                Toast.makeText(this.context.getApplicationContext(), R.string.toast_heater_is_not_exist, 0).show();
            }
        }
    }

    public void getSettingsRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda12
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m715xfa2c16bd(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda13
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m716xdf6d857e(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.13
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET SETTINGS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getSettingsRequest$32$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m715xfa2c16bd(String str, NetworkResponse networkResponse) {
        Control.serverSettingsCode = networkResponse.statusCode;
        Control.isFirstSettingsPOST = false;
        sendBroadcastGetSettings(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET SETTINGS CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getSettingsRequest$33$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m716xdf6d857e(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverSettingsCode = volleyError.networkResponse.statusCode;
            Control.isFirstSettingsPOST = true;
            if (Control.serverSettingsCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            if (Control.serverSettingsCode == 409 && this.isDragonflyModem) {
                sendBroadcastDragonFly409Error();
            }
            Log.e(TAG, "TEST REQUEST BAD GET SETTINGS = " + Control.serverSettingsCode + " on link " + str);
        }
    }

    public void getTimersRequest(final String str) {
        NetworkResponseGet networkResponseGet = new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda28
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m719x8a67bcaa(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda29
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m720x6fa92b6b(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.14
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET TIMERS: " + string);
                return map;
            }
        };
        RequestQueue requestQueueNewRequestQueue = Volley.newRequestQueue(this.context);
        networkResponseGet.setShouldCache(false);
        requestQueueNewRequestQueue.add(networkResponseGet);
    }

    /* JADX INFO: renamed from: lambda$getTimersRequest$34$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m719x8a67bcaa(String str, NetworkResponse networkResponse) {
        Control.serverTimersCode = networkResponse.statusCode;
        Control.isFirstTimersPOST = false;
        getDragonflyTimersBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY TIMERS GET CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getTimersRequest$35$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m720x6fa92b6b(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverTimersCode = volleyError.networkResponse.statusCode;
            Control.isFirstTimersPOST = true;
            if (Control.serverTimersCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            if (Control.serverTimersCode == 409 && this.isDragonflyModem) {
                sendBroadcastDragonFly409Error();
            }
            Log.e(TAG, "TEST REQUEST BAD GET TIMERS = " + Control.serverTimersCode + " on link " + str);
        }
    }

    public void getGraphRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda0
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m705x55344ada(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda11
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m706x3a75b99b(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.15
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET GRAPH: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getGraphRequest$36$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m705x55344ada(String str, NetworkResponse networkResponse) {
        Control.serverGraphCode = networkResponse.statusCode;
        Control.isFirstGraphPOST = false;
        sendBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GRAPH GET CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getGraphRequest$37$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m706x3a75b99b(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverGraphCode = volleyError.networkResponse.statusCode;
            Control.isFirstGraphPOST = true;
            if (Control.serverGraphCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            if (Control.serverGraphCode == 409 && this.isDragonflyModem) {
                sendBroadcastDragonFly409Error();
            }
            Log.e(TAG, "TEST REQUEST BAD GET GRAPH = " + Control.serverGraphCode + " on link " + str);
        }
    }

    public void setStoryCallback(StoryCallback storyCallback) {
        this.storyCallback = storyCallback;
    }

    public void getStoryRequest(String str) {
        final String string = this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda48
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m717xbccdaa83(string, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda49
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m718xa20f1944(volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.16
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                map.put("Pairing", HelperHttp.this.context.getSharedPreferences(string, 0).getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionToken.replace("\"", "").trim()));
                Log.i(HelperHttp.TAG, "GET STORY HEADERS: " + map);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getStoryRequest$38$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m717xbccdaa83(String str, NetworkResponse networkResponse) {
        Control.serverStoryCode = networkResponse.statusCode;
        if (networkResponse.statusCode == 200) {
            Control.isFirstStoryPOST = false;
            String toString = NetworkResponseGet.parseToString(networkResponse);
            StoryCallback storyCallback = this.storyCallback;
            if (storyCallback != null) {
                storyCallback.onSuccess(toString);
            }
            StringBuilder sb = new StringBuilder("GET STORY OK for device=");
            sb.append(str);
            sb.append(", size=");
            sb.append(toString != null ? toString.length() : 0);
            Log.d(TAG, sb.toString());
            return;
        }
        StoryCallback storyCallback2 = this.storyCallback;
        if (storyCallback2 != null) {
            storyCallback2.onError(networkResponse.statusCode);
        }
    }

    /* JADX INFO: renamed from: lambda$getStoryRequest$39$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m718xa20f1944(VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverStoryCode = volleyError.networkResponse.statusCode;
            Log.e(TAG, "GET STORY ERROR = " + Control.serverStoryCode);
            StoryCallback storyCallback = this.storyCallback;
            if (storyCallback != null) {
                storyCallback.onError(Control.serverStoryCode);
            }
            if (Control.serverStoryCode == 401) {
                if (this.isDragonflyModem) {
                    sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
                    return;
                }
                return;
            } else {
                if (Control.serverStoryCode == 409 && this.isDragonflyModem) {
                    sendBroadcastDragonFly409Error();
                    return;
                }
                return;
            }
        }
        Log.e(TAG, "GET STORY NETWORK ERROR");
        StoryCallback storyCallback2 = this.storyCallback;
        if (storyCallback2 != null) {
            storyCallback2.onError(-1);
        }
    }

    public void getStoryRequest(String str, int i) {
        getStoryRequest(str + "?days=" + i);
    }

    public void getPhonesRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda46
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m713x82043c7c(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda47
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m714x6745ab3d(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.17
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET PHONES: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getPhonesRequest$40$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m713x82043c7c(String str, NetworkResponse networkResponse) {
        Control.serverPhonesCode = networkResponse.statusCode;
        Control.isFirstPhonesPOST = false;
        sendBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET PHONES CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getPhonesRequest$41$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m714x6745ab3d(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverPhonesCode = volleyError.networkResponse.statusCode;
            Control.isFirstPhonesPOST = true;
            if (Control.serverPhonesCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            if (Control.serverPhonesCode == 409 && this.isDragonflyModem) {
                sendBroadcastDragonFly409Error();
            }
            Log.e(TAG, "TEST REQUEST BAD GET PHONES = " + Control.serverPhonesCode + " on link " + str);
        }
    }

    public void getModemVersionRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda19
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m711x925cd647(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda20
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m712x779e4508(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.18
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET MODEM VERSION: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getModemVersionRequest$42$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m711x925cd647(String str, NetworkResponse networkResponse) {
        Control.serverVersionModemCode = networkResponse.statusCode;
        Control.isFirstModemVersionPOST = false;
        sendBroadcast(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET MODEM VERSIONS CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    /* JADX INFO: renamed from: lambda$getModemVersionRequest$43$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m712x779e4508(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverVersionModemCode = volleyError.networkResponse.statusCode;
            Control.isFirstModemVersionPOST = true;
            if (Control.serverVersionModemCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            if (Control.serverVersionModemCode == 409 && this.isDragonflyModem) {
                sendBroadcastDragonFly409Error();
            }
            Log.e(TAG, "TEST REQUEST BAD GET MODEM VERSIONS = " + Control.serverVersionModemCode + " on link " + str);
        }
    }

    public void getDragonflyUpdateRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda66
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                HelperHttp.lambda$getDragonflyUpdateRequest$44(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda68
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$getDragonflyUpdateRequest$45(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.19
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                String string = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                map.put("Pairing", string);
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET DRAGONFLY UPDATE: " + string);
                return map;
            }
        });
    }

    static /* synthetic */ void lambda$getDragonflyUpdateRequest$44(String str, NetworkResponse networkResponse) {
        Control.serverDragonFlyModemUpdateCode = networkResponse.statusCode;
        Log.d(TAG, "TEST REQUEST HURRAY GET UPDATE CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    static /* synthetic */ void lambda$getDragonflyUpdateRequest$45(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverDragonFlyModemUpdateCode = volleyError.networkResponse.statusCode;
            Log.e(TAG, "TEST REQUEST BAD GET GET UPDATE = " + Control.serverDragonFlyModemUpdateCode + " on link " + str);
        }
    }

    public void getDragonflyUpdateResultRequest(final String str) {
        Volley.newRequestQueue(this.context).add(new NetworkResponseGet(0, str, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda37
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m704xb248a0d1(str, (NetworkResponse) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda38
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$getDragonflyUpdateResultRequest$47(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.20
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                String string = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                map.put("Pairing", string);
                Log.i(HelperHttp.TAG, "PAIRING TOKEN GET DRAGONFLY UPDATE RESULT: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getDragonflyUpdateResultRequest$46$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m704xb248a0d1(String str, NetworkResponse networkResponse) {
        Control.serverDragonFlyModemUpdateResultCode = networkResponse.statusCode;
        sendBroadcastGetUpdateResult(NetworkResponseGet.parseToString(networkResponse));
        Log.d(TAG, "TEST REQUEST HURRAY GET UPDATE RESULT CODE = " + networkResponse.statusCode + " AND " + NetworkResponseGet.parseToString(networkResponse) + " on link " + str);
    }

    static /* synthetic */ void lambda$getDragonflyUpdateResultRequest$47(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Control.serverDragonFlyModemUpdateResultCode = volleyError.networkResponse.statusCode;
            Log.e(TAG, "TEST REQUEST BAD GET UPDATE RESULT = " + Control.serverDragonFlyModemUpdateResultCode + " on link " + str);
        }
    }

    public void setHeaterInfo(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda43
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m749xcfc4d866(str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda45
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$setHeaterInfo$50(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.21
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET HEATER INFO: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setHeaterInfo$49$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m749xcfc4d866(String str, JSONObject jSONObject) {
        Log.d(TAG, "TEST REQUEST HURRAY PATCH EDIT HEATER INFO = " + jSONObject.toString() + " on link " + str);
        Control.serverPatchHeaterInfoCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        sendBroadcastEditHeaterInfo(Intents.INTENT_PATCH_HEATER_INFO);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m748xea8369a5();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: lambda$setHeaterInfo$48$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m748xea8369a5() {
        if (Objects.equals(Control.globalHeadToken, "")) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences("user", 0).edit();
        editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
        editorEdit.apply();
        Log.i(TAG, "LET SHOW MAIN SCREEN");
    }

    static /* synthetic */ void lambda$setHeaterInfo$50(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD EDIT HEATER INFO = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH EDIT HEATER INFO = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverPatchHeaterInfoCode = volleyError.networkResponse.statusCode;
            int i2 = Control.serverPatchHeaterInfoCode;
            int i3 = Control.serverPatchHeaterInfoCode;
        }
    }

    public void setSettingsRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda50
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m752x57dadc6(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda51
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m753xeabf1c87(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.22
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET SETTINGS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setSettingsRequest$51$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m752x57dadc6(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST HURRAY POST SETTINGS = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH SETTINGS = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setSettingsRequest$52$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m753xeabf1c87(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST SETTINGS = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH SETTINGS = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverSettingsCode = volleyError.networkResponse.statusCode;
            if (Control.serverSettingsCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverSettingsCode;
            return;
        }
        Control.serverSettingsCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        Log.d(TAG, "TEST REQUEST HURRAY POST SETTINGS = " + Control.serverSettingsCode + " on link " + str);
        Toast.makeText(this.context.getApplicationContext(), R.string.toast_settings_saved, 0).show();
        Control.isSettingsChanged = false;
    }

    public void resetSettingsRequest(int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda52
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m739x5e1d45f5(str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda53
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m740x435eb4b6(str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.23
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    map.put("Pairing", HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue));
                    map.put("Reset", String.valueOf(true));
                }
                Log.i(HelperHttp.TAG, "HEADERS RESET: " + map);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$resetSettingsRequest$53$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m739x5e1d45f5(String str, JSONObject jSONObject) {
        Log.i(TAG, "TEST REQUEST HURRAY RESET SETTINGS = " + jSONObject.toString() + " on link " + str);
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$resetSettingsRequest$54$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m740x435eb4b6(String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            Log.e(TAG, "TEST REQUEST BAD RESET SETTINGS = " + volleyError.networkResponse.statusCode + " on link " + str);
            Control.serverResetSettingsCode = volleyError.networkResponse.statusCode;
            if (Control.serverResetSettingsCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i = Control.serverResetSettingsCode;
            return;
        }
        Control.serverResetSettingsCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        Log.d(TAG, "TEST REQUEST HURRAY RESET SETTINGS = " + Control.serverResetSettingsCode + " on link " + str);
        Toast.makeText(this.context.getApplicationContext(), R.string.toast_settings_saved, 0).show();
    }

    public void setFirstTimersRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda30
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m744xe2be025b(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda31
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m745xc7ff711c(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.24
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET FIRST TIMERS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setFirstTimersRequest$55$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m744xe2be025b(int i, String str, JSONObject jSONObject) {
        Control.serverTimersCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        if (i == 1) {
            Log.d(TAG, "TEST REQUEST HURRAY POST FIRST TIMERS = " + Control.serverTimersCode + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH FIRST TIMERS = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setFirstTimersRequest$56$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m745xc7ff711c(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST FIRST TIMERS = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH FIRST TIMERS = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverTimersCode = volleyError.networkResponse.statusCode;
            if (Control.serverTimersCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverTimersCode;
        }
    }

    public void setTimersRequest(int i, final String str, JSONObject jSONObject, final TimersResult timersResult) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda17
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m756x7d8861b7(str, timersResult, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda18
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m757x62c9d078(str, timersResult, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.25
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET TIMERS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setTimersRequest$57$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m756x7d8861b7(String str, TimersResult timersResult, JSONObject jSONObject) {
        Control.serverTimersCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        Log.d(TAG, "TEST REQUEST HURRAY POST TIMERS = " + Control.serverTimersCode + " on link " + str);
        sendBroadcast(jSONObject.toString());
        timersResult.onSaved();
    }

    /* JADX INFO: renamed from: lambda$setTimersRequest$58$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m757x62c9d078(String str, TimersResult timersResult, VolleyError volleyError) {
        int i = volleyError.networkResponse != null ? volleyError.networkResponse.statusCode : 0;
        if (i >= 200 && i < 300) {
            Control.serverTimersCode = i;
            Log.d(TAG, "TEST REQUEST HURRAY POST TIMERS (без тела) = " + i + " on link " + str);
            timersResult.onSaved();
            return;
        }
        Log.e(TAG, "TEST REQUEST BAD POST TIMERS = " + i + " on link " + str);
        if (i != 0) {
            Control.serverTimersCode = i;
        }
        if (i == 401 && this.isDragonflyModem) {
            sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
        }
        timersResult.onFailed(i);
    }

    public void setTimersRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda9
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m758x480b3f39(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda10
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m759xfbaac3cf(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.26
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET TIMERS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setTimersRequest$59$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m758x480b3f39(int i, String str, JSONObject jSONObject) {
        Control.serverTimersCode = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        if (i == 1) {
            Log.d(TAG, "TEST REQUEST HURRAY POST TIMERS = " + Control.serverTimersCode + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH TIMERS = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setTimersRequest$60$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m759xfbaac3cf(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST TIMERS = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH TIMERS = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverTimersCode = volleyError.networkResponse.statusCode;
            if (Control.serverTimersCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverTimersCode;
        }
    }

    public void setBleGraphs(long j, long j2, long j3, long j4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unix", j);
            jSONObject.put("voltage", j2);
            jSONObject.put("temp1", j3);
            jSONObject.put("temp2", j4);
        } catch (JSONException e) {
            Log.e(TAG, "vt_graphs, exception: " + e);
        }
        setBleGraphsRequest(Control.isFirstGraphPOST ? 1 : 7, URL.GRAPH + Control.globalBleHeaterSerialNumber + "/", jSONObject);
    }

    public void setBleGraphsRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda60
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m741x9204abf8(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda61
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                HelperHttp.lambda$setBleGraphsRequest$62(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.27
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                map.put("Pairing", HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0).getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue));
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setBleGraphsRequest$61$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m741x9204abf8(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST BLE HURRAY POST GRAPH = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST BLE HURRAY PATCH GRAPH = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    static /* synthetic */ void lambda$setBleGraphsRequest$62(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BLE BAD POST GRAPH = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BLE BAD PATCH GRAPH = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverGraphCode = volleyError.networkResponse.statusCode;
        }
    }

    public void setGraphRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda39
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m746x3662c328(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda40
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m747x1ba431e9(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.28
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET GRAPHS: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setGraphRequest$63$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m746x3662c328(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST HURRAY POST GRAPH = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH GRAPH = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setGraphRequest$64$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m747x1ba431e9(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST GRAPH = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH GRAPH = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverGraphCode = volleyError.networkResponse.statusCode;
            if (this.isDragonflyModem) {
                if (Control.serverGraphCode == 401) {
                    sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
                }
            } else if (Control.serverGraphCode == 401) {
                sendBroadcastBle401Error(Intents.INTENT_401_BLE);
            }
            int i2 = Control.serverGraphCode;
        }
    }

    public void setStoryRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda62
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m754x9dfc22d1(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda63
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m755x833d9192(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.29
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET STORY: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setStoryRequest$65$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m754x9dfc22d1(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST HURRAY POST STORY = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH STORY = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setStoryRequest$66$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m755x833d9192(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST STORY = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH STORY = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverStoryCode = volleyError.networkResponse.statusCode;
            if (Control.serverStoryCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverStoryCode;
        }
    }

    public void setPhonesRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda6
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m750xa2a9c8d(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda7
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m751xef6c0b4e(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.30
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET PHONES: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setPhonesRequest$67$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m750xa2a9c8d(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST HURRAY POST PHONES = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH PHONES = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setPhonesRequest$68$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m751xef6c0b4e(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST PHONES = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH PHONES = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverPhonesCode = volleyError.networkResponse.statusCode;
            if (Control.serverPhonesCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverPhonesCode;
        }
    }

    public void setFirmwareRequest(final int i, final String str, JSONObject jSONObject) {
        Volley.newRequestQueue(this.context).add(new JsonObjectRequest(i, str, jSONObject, new Response.Listener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda21
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.f$0.m742x23ddeec5(i, str, (JSONObject) obj);
            }
        }, new Response.ErrorListener() { // from class: com.ddinform.advers.server.api.HelperHttp$$ExternalSyntheticLambda23
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.f$0.m743xd77d735b(i, str, volleyError);
            }
        }) { // from class: com.ddinform.advers.server.api.HelperHttp.31
            @Override // com.android.volley.Request
            public Map<String, String> getHeaders() throws AuthFailureError {
                String string;
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Headers", HttpHeaderParser.HEADER_CONTENT_TYPE);
                map.put(HttpHeaderParser.HEADER_CONTENT_TYPE, "application/json");
                SharedPreferences sharedPreferences = HelperHttp.this.context.getSharedPreferences(HelperHttp.this.context.getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice), 0);
                if (HelperHttp.this.isDragonflyModem) {
                    Control.globalHeadSessionTokenValue = Control.globalHeadSessionToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_SESSION, Control.globalHeadSessionTokenValue);
                    map.put("Pairing", string);
                } else {
                    Control.globalHeadTokenValue = Control.globalHeadToken.replace("\"", "").trim();
                    string = sharedPreferences.getString(Preferences.KEY_HELPER_HTTP_TOKEN_BLE, Control.globalHeadTokenValue);
                    map.put("Pairing", string);
                }
                Log.i(HelperHttp.TAG, "PAIRING TOKEN SET FIRMWARE: " + string);
                return map;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setFirmwareRequest$69$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m742x23ddeec5(int i, String str, JSONObject jSONObject) {
        if (i == 1) {
            Log.i(TAG, "TEST REQUEST HURRAY POST FIRMWARE = " + jSONObject.toString() + " on link " + str);
        } else if (i == 7) {
            Log.i(TAG, "TEST REQUEST HURRAY PATCH FIRMWARE = " + jSONObject.toString() + " on link " + str);
        }
        sendBroadcast(jSONObject.toString());
    }

    /* JADX INFO: renamed from: lambda$setFirmwareRequest$70$com-ddinform-advers-server-api-HelperHttp, reason: not valid java name */
    /* synthetic */ void m743xd77d735b(int i, String str, VolleyError volleyError) {
        if (volleyError.networkResponse != null) {
            if (i == 1) {
                Log.e(TAG, "TEST REQUEST BAD POST FIRMWARE = " + volleyError.networkResponse.statusCode + " on link " + str);
            } else if (i == 7) {
                Log.e(TAG, "TEST REQUEST BAD PATCH FIRMWARE = " + volleyError.networkResponse.statusCode + " on link " + str);
            }
            Control.serverFirmwaresCode = volleyError.networkResponse.statusCode;
            if (Control.serverFirmwaresCode == 401 && this.isDragonflyModem) {
                sendBroadcastDragonFly401Error(Intents.INTENT_401_DRAGONFLY);
            }
            int i2 = Control.serverFirmwaresCode;
        }
    }

    public void sendBroadcast(String str) {
        Intent intent = new Intent(this.byActon);
        intent.putExtra(this.byMode, str);
        this.context.sendBroadcast(intent);
    }

    public void getDragonflyTimersBroadcast(String str) {
        Intent intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_GET_DRAGONFLY_TIMERS_ENDPOINT, str);
        this.context.sendBroadcast(intent);
    }

    public void sendUserAcceptedSessionServiceBroadcast() {
        Intent intent = new Intent(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT_DIALOG);
        intent.putExtra(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT, true);
        this.context.sendBroadcast(intent);
    }

    public void sendHeadSessionBroadcast(String str) {
        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        intent.putExtra(Intents.INTENT_HEAD_SESSION, str);
        this.context.sendBroadcast(intent);
    }

    public void sendHeadSessionServiceBroadcast(String str) {
        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        intent.putExtra(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER, str);
        this.context.sendBroadcast(intent);
    }

    public void sendHeadTokenServiceBroadcast() {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_HEAD_TOKEN_NO_SERIAL_NUMBER, true);
        this.context.sendBroadcast(intent);
    }

    public void sendVehicleBrandsBroadcast(String str) {
        Intent intent = new Intent(Intents.INTENT_INSTALLATION_LOCATION);
        intent.putExtra(Intents.INTENT_VEHICLE_BRANDS, str);
        this.context.sendBroadcast(intent);
        Intent intent2 = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        intent2.putExtra(Intents.INTENT_VEHICLE_BRANDS, str);
        this.context.sendBroadcast(intent2);
    }

    public void sendVehicleModelsBroadcast(String str) {
        Intent intent = new Intent(Intents.INTENT_INSTALLATION_LOCATION);
        intent.putExtra(Intents.INTENT_VEHICLE_MODELS, str);
        this.context.sendBroadcast(intent);
        Intent intent2 = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        intent2.putExtra(Intents.INTENT_VEHICLE_MODELS, str);
        this.context.sendBroadcast(intent2);
    }

    public void sendBroadcastEditHeaterInfo(String str) {
        Intent intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_PATCH_HEATER_INFO, str);
        this.context.sendBroadcast(intent);
    }

    public void sendHeaterFormBroadcast(String str) {
        Intent intent = new Intent(Intents.INTENT_INSTALLATION_LOCATION);
        intent.putExtra(Intents.INTENT_VEHICLE_INSTALLATION_FORM, str);
        this.context.sendBroadcast(intent);
        Intent intent2 = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        intent2.putExtra(Intents.INTENT_VEHICLE_INSTALLATION_FORM, str);
        this.context.sendBroadcast(intent2);
    }

    public void sendHeaterInfoBroadcast(String str) {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        if (z) {
            Intent intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_HEATER_INFO_DRAGONFLY, str);
            BroadcastManager.getInstance().sendBroadcastIfNeeded(this.context, intent);
        } else if (z2) {
            if (MainActivity.isAction) {
                Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent2.putExtra(Intents.INTENT_HEATER_INFO_BLE_MAIN, str);
                this.context.sendBroadcast(intent2);
            } else if (InstallationHeaterActivity.isAction) {
                Intent intent3 = new Intent(Intents.INTENT_INSTALLATION_LOCATION);
                intent3.putExtra(Intents.INTENT_HEATER_INFO_BLE_INSTALLATION, str);
                this.context.sendBroadcast(intent3);
            }
        }
    }

    public void sendBroadcastDragonFly401Error(String str) {
        Intent intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_401_DRAGONFLY, str);
        this.context.sendBroadcast(intent);
    }

    public void sendBroadcastBle401Error(String str) {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_401_BLE, str);
        this.context.sendBroadcast(intent);
        Intent intent2 = new Intent(Intents.INTENT_INSTALLATION_LOCATION);
        intent2.putExtra(Intents.INTENT_401_BLE, str);
        this.context.sendBroadcast(intent2);
    }

    public void sendBroadcastDragonFly409Error() {
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_DELETE_FINISHED_SESSION, true);
        this.context.sendBroadcast(intent);
    }

    public void sendBroadcastGetSettings(String str) {
        Intent intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_GET_SERVER_SETTINGS, str);
        this.context.sendBroadcast(intent);
    }

    public void sendBroadcastGetUpdateResult(String str) {
        Intent intent = new Intent(Intents.INTENT_DRAGONFLY_UPDATE_RESULT_SCREEN);
        intent.putExtra(Intents.INTENT_DRAGONFLY_UPDATE_RESULT, str);
        this.context.sendBroadcast(intent);
    }

    public void sendBroadcastGetAnnotationsSettings(String str) {
        Intent intent;
        if (this.context.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            intent = new Intent(Intents.DRAGONFLY_BROADCAST_ACTION);
        } else {
            intent = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        }
        intent.putExtra(Intents.INTENT_GET_ANNOTATIONS_SETTINGS, str);
        this.context.sendBroadcast(intent);
    }
}
