package com.budiyev.android.codescanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class ViewFinderView extends View {
    private int mFrameCornersRadius;
    private int mFrameCornersSize;
    private final Paint mFramePaint;
    private float mFrameRatioHeight;
    private float mFrameRatioWidth;
    private Rect mFrameRect;
    private float mFrameSize;
    private float mFrameVerticalBias;
    private final Paint mMaskPaint;
    private final Path mPath;

    public ViewFinderView(Context context) {
        super(context);
        this.mFrameCornersSize = 0;
        this.mFrameCornersRadius = 0;
        this.mFrameRatioWidth = 1.0f;
        this.mFrameRatioHeight = 1.0f;
        this.mFrameSize = 0.75f;
        this.mFrameVerticalBias = 0.5f;
        Paint paint = new Paint(1);
        this.mMaskPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mFramePaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        this.mPath = path;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        invalidateFrameRect(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        invalidateFrameRect(i3 - i, i4 - i2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect = this.mFrameRect;
        if (rect == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float top = rect.getTop();
        float left = rect.getLeft();
        float right = rect.getRight();
        float bottom = rect.getBottom();
        float f = this.mFrameCornersSize;
        float f2 = this.mFrameCornersRadius;
        Path path = this.mPath;
        if (f2 > 0.0f) {
            float fMin = Math.min(f2, Math.max(f - 1.0f, 0.0f));
            path.reset();
            float f3 = top + fMin;
            path.moveTo(left, f3);
            float f4 = left + fMin;
            path.quadTo(left, top, f4, top);
            float f5 = right - fMin;
            path.lineTo(f5, top);
            path.quadTo(right, top, right, f3);
            float f6 = bottom - fMin;
            path.lineTo(right, f6);
            path.quadTo(right, bottom, f5, bottom);
            path.lineTo(f4, bottom);
            path.quadTo(left, bottom, left, f6);
            path.lineTo(left, f3);
            path.moveTo(0.0f, 0.0f);
            float f7 = width;
            path.lineTo(f7, 0.0f);
            float f8 = height;
            path.lineTo(f7, f8);
            path.lineTo(0.0f, f8);
            path.lineTo(0.0f, 0.0f);
            canvas.drawPath(path, this.mMaskPaint);
            path.reset();
            float f9 = top + f;
            path.moveTo(left, f9);
            path.lineTo(left, f3);
            path.quadTo(left, top, f4, top);
            float f10 = left + f;
            path.lineTo(f10, top);
            float f11 = right - f;
            path.moveTo(f11, top);
            path.lineTo(f5, top);
            path.quadTo(right, top, right, f3);
            path.lineTo(right, f9);
            float f12 = bottom - f;
            path.moveTo(right, f12);
            path.lineTo(right, f6);
            path.quadTo(right, bottom, f5, bottom);
            path.lineTo(f11, bottom);
            path.moveTo(f10, bottom);
            path.lineTo(f4, bottom);
            path.quadTo(left, bottom, left, f6);
            path.lineTo(left, f12);
            canvas.drawPath(path, this.mFramePaint);
            return;
        }
        path.reset();
        path.moveTo(left, top);
        path.lineTo(right, top);
        path.lineTo(right, bottom);
        path.lineTo(left, bottom);
        path.lineTo(left, top);
        path.moveTo(0.0f, 0.0f);
        float f13 = width;
        path.lineTo(f13, 0.0f);
        float f14 = height;
        path.lineTo(f13, f14);
        path.lineTo(0.0f, f14);
        path.lineTo(0.0f, 0.0f);
        canvas.drawPath(path, this.mMaskPaint);
        path.reset();
        float f15 = top + f;
        path.moveTo(left, f15);
        path.lineTo(left, top);
        float f16 = left + f;
        path.lineTo(f16, top);
        float f17 = right - f;
        path.moveTo(f17, top);
        path.lineTo(right, top);
        path.lineTo(right, f15);
        float f18 = bottom - f;
        path.moveTo(right, f18);
        path.lineTo(right, bottom);
        path.lineTo(f17, bottom);
        path.moveTo(f16, bottom);
        path.lineTo(left, bottom);
        path.lineTo(left, f18);
        canvas.drawPath(path, this.mFramePaint);
    }

    Rect getFrameRect() {
        return this.mFrameRect;
    }

    void setFrameAspectRatio(float f, float f2) {
        this.mFrameRatioWidth = f;
        this.mFrameRatioHeight = f2;
        invalidateFrameRect();
        if (isLaidOut()) {
            invalidate();
        }
    }

    float getFrameAspectRatioWidth() {
        return this.mFrameRatioWidth;
    }

    void setFrameAspectRatioWidth(float f) {
        this.mFrameRatioWidth = f;
        invalidateFrameRect();
        if (isLaidOut()) {
            invalidate();
        }
    }

    float getFrameAspectRatioHeight() {
        return this.mFrameRatioHeight;
    }

    void setFrameAspectRatioHeight(float f) {
        this.mFrameRatioHeight = f;
        invalidateFrameRect();
        if (isLaidOut()) {
            invalidate();
        }
    }

    int getMaskColor() {
        return this.mMaskPaint.getColor();
    }

    void setMaskColor(int i) {
        this.mMaskPaint.setColor(i);
        if (isLaidOut()) {
            invalidate();
        }
    }

    int getFrameColor() {
        return this.mFramePaint.getColor();
    }

    void setFrameColor(int i) {
        this.mFramePaint.setColor(i);
        if (isLaidOut()) {
            invalidate();
        }
    }

    int getFrameThickness() {
        return (int) this.mFramePaint.getStrokeWidth();
    }

    void setFrameThickness(int i) {
        this.mFramePaint.setStrokeWidth(i);
        if (isLaidOut()) {
            invalidate();
        }
    }

    int getFrameCornersSize() {
        return this.mFrameCornersSize;
    }

    void setFrameCornersSize(int i) {
        this.mFrameCornersSize = i;
        if (isLaidOut()) {
            invalidate();
        }
    }

    int getFrameCornersRadius() {
        return this.mFrameCornersRadius;
    }

    void setFrameCornersRadius(int i) {
        this.mFrameCornersRadius = i;
        if (isLaidOut()) {
            invalidate();
        }
    }

    public float getFrameSize() {
        return this.mFrameSize;
    }

    void setFrameSize(float f) {
        this.mFrameSize = f;
        invalidateFrameRect();
        if (isLaidOut()) {
            invalidate();
        }
    }

    public float getFrameVerticalBias() {
        return this.mFrameVerticalBias;
    }

    public void setFrameVerticalBias(float f) {
        this.mFrameVerticalBias = f;
        invalidateFrameRect();
        if (isLaidOut()) {
            invalidate();
        }
    }

    private void invalidateFrameRect() {
        invalidateFrameRect(getWidth(), getHeight());
    }

    private void invalidateFrameRect(int i, int i2) {
        int iRound;
        int iRound2;
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f = i;
        float f2 = i2;
        float f3 = f / f2;
        float f4 = this.mFrameRatioWidth / this.mFrameRatioHeight;
        float f5 = this.mFrameSize;
        if (f3 <= f4) {
            iRound2 = Math.round(f * f5);
            iRound = Math.round(iRound2 / f4);
        } else {
            iRound = Math.round(f2 * f5);
            iRound2 = Math.round(iRound * f4);
        }
        int i3 = (i - iRound2) / 2;
        int iRound3 = Math.round((i2 - iRound) * this.mFrameVerticalBias);
        this.mFrameRect = new Rect(i3, iRound3, iRound2 + i3, iRound + iRound3);
    }
}
