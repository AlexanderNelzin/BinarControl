package com.journeyapps.barcodescanner;

import com.google.zxing.ResultPoint;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface BarcodeCallback {

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeCallback$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$possibleResultPoints(BarcodeCallback _this, List list) {
        }
    }

    void barcodeResult(BarcodeResult barcodeResult);

    void possibleResultPoints(List<ResultPoint> list);
}
