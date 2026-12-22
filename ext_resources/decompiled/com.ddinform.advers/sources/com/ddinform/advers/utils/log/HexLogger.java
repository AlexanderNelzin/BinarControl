package com.ddinform.advers.utils.log;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class HexLogger {
    private static final String TAG = "HexLogger";

    public static void logHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X ", Byte.valueOf(b)));
        }
        Log.d(TAG, "PU 28 HEX: " + sb.toString().trim());
    }

    public static void logHex(String str, byte[] bArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        for (byte b : bArr) {
            sb.append(String.format("%02X ", Byte.valueOf(b)));
        }
        Log.d(TAG, "PU 28 HEX: " + sb.toString().trim());
    }
}
