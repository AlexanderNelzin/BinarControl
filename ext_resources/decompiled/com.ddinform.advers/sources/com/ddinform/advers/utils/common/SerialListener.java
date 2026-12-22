package com.ddinform.advers.utils.common;

/* JADX INFO: loaded from: classes.dex */
public interface SerialListener {
    void onSerialConnect();

    void onSerialConnectError(Exception exc);

    void onSerialIoError(Exception exc);

    void onSerialRead(byte[] bArr);
}
