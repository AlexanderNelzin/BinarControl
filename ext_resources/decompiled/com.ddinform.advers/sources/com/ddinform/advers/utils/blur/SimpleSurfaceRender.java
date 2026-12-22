package com.ddinform.advers.utils.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public class SimpleSurfaceRender extends SurfaceRender {
    @Override // com.ddinform.advers.utils.blur.SurfaceRender, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    SimpleSurfaceRender(Context context) {
        this.context = context;
    }

    @Override // com.ddinform.advers.utils.blur.SurfaceRender
    public void drawFrame(SurfaceHolder surfaceHolder) {
        final Paint paint = new Paint();
        HandlerThread handlerThread = new HandlerThread("BlurThread");
        handlerThread.start();
        this.blurHandler = new Handler(handlerThread.getLooper()) { // from class: com.ddinform.advers.utils.blur.SimpleSurfaceRender.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Bitmap bitmap = (Bitmap) message.obj;
                if (bitmap == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Canvas canvasLockCanvas = SimpleSurfaceRender.this.lockCanvas();
                if (canvasLockCanvas != null) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                    Bitmap bitmapBlurBitmap = SimpleSurfaceRender.this.blurRenderScript.blurBitmap(SimpleSurfaceRender.this.context, bitmapCreateBitmap, 10.0f);
                    canvasLockCanvas.drawBitmap(bitmapBlurBitmap, (Rect) null, SimpleSurfaceRender.this.dst, paint);
                    bitmapBlurBitmap.recycle();
                    bitmapCreateBitmap.recycle();
                }
                SimpleSurfaceRender.this.unlockCanvasAndPost(canvasLockCanvas);
                Log.i("BlurLayout", (System.currentTimeMillis() - jCurrentTimeMillis) + " draw surfaceView ");
            }
        };
    }

    @Override // com.ddinform.advers.utils.blur.SurfaceRender, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.surfaceWidth = i2;
        this.surfaceHeight = i3;
        this.dst = new Rect(0, 0, this.surfaceWidth, this.surfaceHeight);
    }

    @Override // com.ddinform.advers.utils.blur.SurfaceRender
    void release() {
        if (this.blurHandler != null) {
            this.blurHandler.getLooper().quit();
        }
    }
}
