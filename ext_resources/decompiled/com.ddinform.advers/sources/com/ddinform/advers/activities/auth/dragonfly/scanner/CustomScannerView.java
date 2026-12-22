package com.ddinform.advers.activities.auth.dragonfly.scanner;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomScannerView extends FrameLayout {
    private static final String TAG = "CustomScannerView";
    private DecoratedBarcodeView barcodeView;
    private boolean isFlashOn;
    private boolean isScanning;
    private ScannerListener scannerListener;

    public interface ScannerListener {
        void onFocusTriggered();

        void onQRCodeScanned(String str);

        void onScannerError(String str);

        void onScannerStarted();
    }

    public CustomScannerView(Context context) {
        super(context);
        this.isScanning = true;
        this.isFlashOn = false;
        init(context);
    }

    public CustomScannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isScanning = true;
        this.isFlashOn = false;
        init(context);
    }

    public CustomScannerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isScanning = true;
        this.isFlashOn = false;
        init(context);
    }

    private void init(Context context) {
        DecoratedBarcodeView decoratedBarcodeView = new DecoratedBarcodeView(context);
        this.barcodeView = decoratedBarcodeView;
        decoratedBarcodeView.setStatusText("");
        setupCameraSettings();
        addView(this.barcodeView);
        setupScanner();
    }

    private void setupCameraSettings() {
        try {
            CameraSettings cameraSettings = new CameraSettings();
            cameraSettings.setFocusMode(CameraSettings.FocusMode.AUTO);
            cameraSettings.setAutoFocusEnabled(true);
            this.barcodeView.getBarcodeView().setCameraSettings(cameraSettings);
        } catch (Exception e) {
            Log.e(TAG, "Error setting up camera settings: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView$1, reason: invalid class name */
    class AnonymousClass1 implements BarcodeCallback {
        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public /* synthetic */ void possibleResultPoints(List list) {
            BarcodeCallback.CC.$default$possibleResultPoints(this, list);
        }

        AnonymousClass1() {
        }

        @Override // com.journeyapps.barcodescanner.BarcodeCallback
        public void barcodeResult(BarcodeResult barcodeResult) {
            if (!CustomScannerView.this.isScanning || CustomScannerView.this.scannerListener == null) {
                return;
            }
            CustomScannerView.this.isScanning = false;
            CustomScannerView.this.scannerListener.onQRCodeScanned(barcodeResult.getText());
            CustomScannerView.this.postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m324xc9bb3404();
                }
            }, 3000L);
        }

        /* JADX INFO: renamed from: lambda$barcodeResult$0$com-ddinform-advers-activities-auth-dragonfly-scanner-CustomScannerView$1, reason: not valid java name */
        /* synthetic */ void m324xc9bb3404() {
            CustomScannerView.this.isScanning = true;
            CustomScannerView.this.barcodeView.decodeSingle(this);
        }
    }

    private void setupScanner() {
        this.barcodeView.decodeSingle(new AnonymousClass1());
    }

    public void setScannerListener(ScannerListener scannerListener) {
        this.scannerListener = scannerListener;
    }

    public void startScanner() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.resume();
            ScannerListener scannerListener = this.scannerListener;
            if (scannerListener != null) {
                scannerListener.onScannerStarted();
            }
        }
    }

    public void stopScanner() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.pause();
        }
    }

    public void toggleFlash() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            try {
                boolean z = this.isFlashOn;
                this.isFlashOn = !z;
                if (z) {
                    decoratedBarcodeView.setTorchOff();
                } else {
                    decoratedBarcodeView.setTorchOn();
                }
                Log.d(TAG, "Flash toggled: ".concat(this.isFlashOn ? "ON" : "OFF"));
            } catch (Exception e) {
                Log.e(TAG, "Error toggling flash: " + e.getMessage());
                ScannerListener scannerListener = this.scannerListener;
                if (scannerListener != null) {
                    scannerListener.onScannerError("Flash not available");
                }
            }
        }
    }

    public void triggerFocus() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            try {
                CameraSettings cameraSettings = decoratedBarcodeView.getBarcodeView().getCameraSettings();
                if (cameraSettings != null) {
                    cameraSettings.setFocusMode(CameraSettings.FocusMode.CONTINUOUS);
                    this.barcodeView.getBarcodeView().setCameraSettings(cameraSettings);
                    ScannerListener scannerListener = this.scannerListener;
                    if (scannerListener != null) {
                        scannerListener.onFocusTriggered();
                    }
                    Log.d(TAG, "Focus triggered");
                }
            } catch (Exception e) {
                Log.e(TAG, "Error triggering focus: " + e.getMessage());
                ScannerListener scannerListener2 = this.scannerListener;
                if (scannerListener2 != null) {
                    scannerListener2.onScannerError("Focus not available");
                }
            }
        }
    }

    public void triggerTouchFocus(float f, float f2) {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            try {
                decoratedBarcodeView.pause();
                this.barcodeView.resume();
                ScannerListener scannerListener = this.scannerListener;
                if (scannerListener != null) {
                    scannerListener.onFocusTriggered();
                }
                Log.d(TAG, "Touch focus triggered at: " + f + ", " + f2);
            } catch (Exception e) {
                Log.e(TAG, "Error triggering touch focus: " + e.getMessage());
            }
        }
    }

    public void setFlash(boolean z) {
        if (this.barcodeView == null || this.isFlashOn == z) {
            return;
        }
        toggleFlash();
    }

    public boolean isFlashOn() {
        return this.isFlashOn;
    }

    public boolean hasFlash() {
        try {
            return getContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
        } catch (Exception unused) {
            return false;
        }
    }

    public void resumeScanner() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.resume();
        }
    }

    public void pauseScanner() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.pause();
            setFlash(false);
        }
    }

    public void destroyScanner() {
        DecoratedBarcodeView decoratedBarcodeView = this.barcodeView;
        if (decoratedBarcodeView != null) {
            decoratedBarcodeView.pause();
            setFlash(false);
        }
    }

    public boolean isAutoFocusAvailable() {
        try {
            return getContext().getPackageManager().hasSystemFeature("android.hardware.camera.autofocus");
        } catch (Exception unused) {
            return false;
        }
    }
}
