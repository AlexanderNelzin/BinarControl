package com.ddinform.advers.utils.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class SurfaceRender implements SurfaceHolder.Callback {
    Handler blurHandler;
    BlurRenderScript blurRenderScript = new BlurRenderScript();
    Context context;
    int coverColor;
    Rect dst;
    SurfaceHolder holder;
    int surfaceHeight;
    int surfaceWidth;

    abstract void drawFrame(SurfaceHolder surfaceHolder);

    abstract void release();

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.holder = surfaceHolder;
        drawFrame(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.surfaceWidth = i2;
        this.surfaceHeight = i3;
        this.dst = new Rect(0, 0, this.surfaceWidth, this.surfaceHeight);
    }

    Canvas lockCanvas() {
        if (this.holder == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return this.holder.lockHardwareCanvas();
        }
        return this.holder.lockCanvas();
    }

    void unlockCanvasAndPost(Canvas canvas) {
        try {
            this.holder.unlockCanvasAndPost(canvas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void updateBackground(Bitmap bitmap) {
        if (this.blurHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = bitmap;
            this.blurHandler.sendMessage(messageObtain);
        }
    }

    public void setCoverColor(int i) {
        this.coverColor = i;
    }
}
