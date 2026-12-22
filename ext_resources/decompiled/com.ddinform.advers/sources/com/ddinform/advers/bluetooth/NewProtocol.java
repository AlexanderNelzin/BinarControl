package com.ddinform.advers.bluetooth;

import android.util.Log;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class NewProtocol {
    public long[] index;
    public boolean[] isEmpty;
    public boolean[] isSetter;
    public boolean[] isWait;
    public int[] numParam;
    public byte[] packet;
    public long[] param;
    public long[] time;
    public int[] typeParam;

    public NewProtocol(boolean[] zArr, int[] iArr, int[] iArr2, long[] jArr) {
        this.isSetter = zArr;
        this.typeParam = iArr;
        this.numParam = iArr2;
        this.param = jArr;
    }

    public final boolean valToPacket() {
        String str;
        byte[] bArr = new byte[20];
        this.packet = bArr;
        bArr[0] = 1;
        Log.i("NewProtocol", "valToPacket, numParam:" + this.numParam[0] + ", typeParam:" + this.typeParam[0]);
        for (int i = 0; i <= 2; i++) {
            if (this.isSetter[i]) {
                this.packet[(i * 6) + 1] = ByteCompanionObject.MIN_VALUE;
            } else {
                this.packet[(i * 6) + 1] = 0;
            }
            byte[] bArr2 = this.packet;
            int i2 = i * 6;
            int i3 = i2 + 1;
            byte b = bArr2[i3];
            int i4 = this.typeParam[i];
            bArr2[i3] = (byte) (b + i4);
            bArr2[i2 + 2] = (byte) this.numParam[i];
            long j = this.param[i];
            bArr2[i2 + 3] = (byte) ((j >> 24) & 255);
            bArr2[i2 + 4] = (byte) ((j >> 16) & 255);
            bArr2[i2 + 5] = (byte) ((j >> 8) & 255);
            bArr2[i2 + 6] = (byte) (j & 255);
            if (i4 == 1) {
                str = "F";
            } else if (i4 == 2) {
                str = "R";
            } else if (i4 == 3) {
                str = "A";
            } else if (i4 == 4) {
                str = "C";
            } else {
                str = i4 == 5 ? "G" : "";
            }
            Log.i(Terminal.TAG, "sendData: " + str + ", numParam: " + this.numParam[i] + ", isSetter: " + this.isSetter[i] + ", param: " + this.param[i]);
        }
        this.packet[19] = calcCrc8();
        return true;
    }

    public final boolean packetToVal() {
        byte bCalcCrc8 = calcCrc8();
        boolean z = false;
        if (bCalcCrc8 != this.packet[19]) {
            Log.e("NewProtocol", "Bad CRC: " + ((int) bCalcCrc8) + "!=" + ((int) this.packet[19]));
            return false;
        }
        Log.i("NewProtocol", "packetToVal: " + ((int) this.packet[0]));
        byte[] bArr = this.packet;
        byte b = bArr[0];
        byte b2 = 32;
        byte b3 = 64;
        byte b4 = ByteCompanionObject.MIN_VALUE;
        if (b == 2) {
            this.isSetter = new boolean[3];
            this.isEmpty = new boolean[3];
            this.isWait = new boolean[3];
            this.typeParam = new int[3];
            this.numParam = new int[3];
            this.param = new long[3];
            int i = 0;
            while (i < 3) {
                boolean[] zArr = this.isSetter;
                byte[] bArr2 = this.packet;
                int i2 = i * 6;
                int i3 = i2 + 1;
                zArr[i] = (bArr2[i3] & b4) == b4 ? true : z;
                this.isEmpty[i] = (bArr2[i3] & b3) == b3 ? true : z;
                this.isWait[i] = (bArr2[i3] & b2) == b2 ? true : z;
                this.typeParam[i] = bArr2[i3] & 15;
                this.numParam[i] = bArr2[i2 + 2];
                this.param[i] = (((long) (bArr2[i2 + 3] & UByte.MAX_VALUE)) << 24) + (((long) (bArr2[i2 + 4] & UByte.MAX_VALUE)) << 16) + (((long) (bArr2[i2 + 5] & UByte.MAX_VALUE)) << 8) + ((long) (bArr2[i2 + 6] & UByte.MAX_VALUE));
                i++;
                z = z;
                b2 = 32;
                b3 = 64;
                b4 = ByteCompanionObject.MIN_VALUE;
            }
            return true;
        }
        if (b == 3) {
            boolean[] zArr2 = new boolean[1];
            this.isSetter = zArr2;
            boolean[] zArr3 = new boolean[1];
            this.isEmpty = zArr3;
            boolean[] zArr4 = new boolean[1];
            this.isWait = zArr4;
            int[] iArr = new int[1];
            this.typeParam = iArr;
            int[] iArr2 = new int[1];
            this.numParam = iArr2;
            long[] jArr = new long[1];
            this.param = jArr;
            long[] jArr2 = new long[1];
            this.index = jArr2;
            long[] jArr3 = new long[1];
            this.time = jArr3;
            byte b5 = bArr[1];
            zArr2[0] = (b5 & ByteCompanionObject.MIN_VALUE) == 128;
            zArr3[0] = (b5 & 64) == 64;
            zArr4[0] = (b5 & 32) == 32;
            iArr[0] = b5 & 15;
            iArr2[0] = bArr[2];
            jArr2[0] = (((long) (bArr[3] & UByte.MAX_VALUE)) << 24) + (((long) (bArr[4] & UByte.MAX_VALUE)) << 16) + (((long) (bArr[5] & UByte.MAX_VALUE)) << 8) + ((long) (bArr[6] & UByte.MAX_VALUE));
            jArr3[0] = (((long) (bArr[7] & UByte.MAX_VALUE)) << 24) + (((long) (bArr[8] & UByte.MAX_VALUE)) << 16) + (((long) (bArr[9] & UByte.MAX_VALUE)) << 8) + ((long) (bArr[10] & UByte.MAX_VALUE));
            jArr[0] = (((long) (bArr[11] & UByte.MAX_VALUE)) << 24) + (((long) (bArr[12] & UByte.MAX_VALUE)) << 16) + (((long) (bArr[13] & UByte.MAX_VALUE)) << 8) + ((long) (bArr[14] & UByte.MAX_VALUE));
            return true;
        }
        if (b != 5) {
            return false;
        }
        this.isSetter = new boolean[1];
        this.isEmpty = new boolean[1];
        this.isWait = new boolean[1];
        this.typeParam = new int[]{6};
        this.numParam = new int[1];
        this.param = new long[bArr[1] + 2];
        this.index = new long[1];
        this.time = new long[1];
        String str = "Protocol answer: ";
        int i4 = 1;
        int i5 = 0;
        while (true) {
            byte[] bArr3 = this.packet;
            if (i4 < bArr3[1] + 1) {
                long[] jArr4 = this.param;
                if (i4 < jArr4.length && i4 < bArr3.length) {
                    jArr4[i4] = bArr3[i4] & UByte.MAX_VALUE;
                    str = str + (this.packet[i4] & UByte.MAX_VALUE) + ", ";
                }
                i5++;
                i4++;
            } else {
                Log.i(Terminal.TAG, str + "; " + i5);
                return true;
            }
        }
    }

    public byte calcCrc8() {
        byte b = -1;
        for (int i = 0; i < 19; i++) {
            b = (byte) (b ^ this.packet[i]);
            for (int i2 = 0; i2 < 8; i2++) {
                b = (byte) ((b & ByteCompanionObject.MIN_VALUE) != 0 ? (b << 1) ^ 49 : b << 1);
            }
        }
        return b;
    }
}
