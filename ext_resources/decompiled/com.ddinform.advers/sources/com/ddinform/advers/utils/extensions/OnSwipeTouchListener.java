package com.ddinform.advers.utils.extensions;

import android.content.Context;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class OnSwipeTouchListener implements View.OnTouchListener {
    private int diffCount;
    private float diffSum;
    private float diffYOld;
    private final GestureDetector gestureDetector;
    View imageView;
    private float touchY;

    public void onSwipeBottom() {
    }

    public void onSwipeLeft() {
    }

    public void onSwipeRight() {
    }

    public void onSwipeTop() {
    }

    public OnSwipeTouchListener(Context context, View view) {
        this.imageView = view;
        this.gestureDetector = new GestureDetector(context, new GestureListener());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float y = motionEvent.getY() - this.touchY;
        if (y > this.diffYOld) {
            this.diffYOld = y;
            float f = this.diffSum + y;
            this.diffSum = f;
            int i = this.diffCount + 1;
            this.diffCount = i;
            if (i >= 1) {
                this.imageView.setTranslationY((f / i) / 2.0f);
                this.diffCount = 0;
                this.diffSum = 0.0f;
            }
        }
        return this.gestureDetector.onTouchEvent(motionEvent);
    }

    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private static final int SWIPE_THRESHOLD = 100;
        private static final int SWIPE_VELOCITY_THRESHOLD = 100;

        private GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            OnSwipeTouchListener.this.touchY = motionEvent.getY();
            OnSwipeTouchListener.this.diffYOld = 0.0f;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            boolean z = false;
            try {
                float y = motionEvent2.getY() - motionEvent.getY();
                float x = motionEvent2.getX() - motionEvent.getX();
                if (Math.abs(y) > 100.0f && Math.abs(f2) > 100.0f) {
                    if (y > 0.0f) {
                        OnSwipeTouchListener.this.onSwipeBottom();
                    } else {
                        OnSwipeTouchListener.this.onSwipeTop();
                    }
                    z = true;
                }
                OnSwipeTouchListener.this.imageView.setTranslationY(0.0f);
                Log.i("OnSwipeTouchListener", "diffY:" + y + ", diffX:" + x);
                return z;
            } catch (Exception e) {
                e.printStackTrace();
                return z;
            }
        }
    }
}
