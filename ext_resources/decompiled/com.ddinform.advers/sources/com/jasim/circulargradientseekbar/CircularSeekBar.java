package com.jasim.circulargradientseekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes.dex */
public class CircularSeekBar extends View {
    protected static final int DEFAULT_CIRCLE_COLOR = -12303292;
    protected static final int DEFAULT_CIRCLE_FILL_COLOR = 0;
    protected static final float DEFAULT_CIRCLE_STROKE_WIDTH = 5.0f;
    protected static final float DEFAULT_CIRCLE_X_RADIUS = 30.0f;
    protected static final float DEFAULT_CIRCLE_Y_RADIUS = 30.0f;
    protected static final float DEFAULT_END_ANGLE = 270.0f;
    protected static final int DEFAULT_GRADIENT_ANGLE = -1;
    protected static final boolean DEFAULT_LOCK_ENABLED = true;
    protected static final boolean DEFAULT_MAINTAIN_EQUAL_CIRCLE = true;
    protected static final int DEFAULT_MAX = 100;
    protected static final boolean DEFAULT_MOVE_OUTSIDE_CIRCLE = false;
    protected static final int DEFAULT_POINTER_ALPHA = 135;
    protected static final int DEFAULT_POINTER_ALPHA_ONTOUCH = 100;
    protected static final int DEFAULT_POINTER_COLOR = -1;
    protected static final float DEFAULT_POINTER_HALO_BORDER_WIDTH = 2.0f;
    protected static final int DEFAULT_POINTER_HALO_COLOR = -1;
    protected static final int DEFAULT_POINTER_HALO_COLOR_ONTOUCH = -1;
    protected static final int DEFAULT_POINTER_HALO_STYLE = 0;
    protected static final float DEFAULT_POINTER_HALO_WIDTH = 6.0f;
    protected static final float DEFAULT_POINTER_RADIUS = 7.0f;
    protected static final int DEFAULT_PROGRESS = 0;
    protected static final float DEFAULT_START_ANGLE = 270.0f;
    protected static final boolean DEFAULT_USE_CUSTOM_RADII = false;
    protected final float DPTOPX_SCALE;
    protected final float MIN_TOUCH_TARGET_DP;
    protected float ccwDistanceFromEnd;
    protected float ccwDistanceFromPointer;
    protected float ccwDistanceFromStart;
    protected float cwDistanceFromEnd;
    protected float cwDistanceFromPointer;
    protected float cwDistanceFromStart;
    protected boolean isTouchEnabled;
    protected float lastCWDistanceFromStart;
    protected boolean lockAtEnd;
    protected boolean lockAtStart;
    protected boolean lockEnabled;
    protected int mCircleColor;
    protected int mCircleFillColor;
    protected Paint mCircleFillPaint;
    protected int mCircleGradientAngle;
    protected int mCircleGradientEndColor;
    protected int mCircleGradientStartColor;
    protected float mCircleHeight;
    protected Paint mCirclePaint;
    protected Path mCirclePath;
    protected int mCircleProgressColor;
    protected Paint mCircleProgressGlowPaint;
    protected int mCircleProgressGradientAngle;
    protected int mCircleProgressGradientEndColor;
    protected int mCircleProgressGradientStartColor;
    protected Paint mCircleProgressPaint;
    protected Path mCircleProgressPath;
    protected RectF mCircleRectF;
    protected float mCircleStrokeWidth;
    protected float mCircleWidth;
    protected float mCircleXRadius;
    protected float mCircleYRadius;
    protected boolean mCustomRadii;
    protected float mEndAngle;
    protected boolean mIsMovingCW;
    protected boolean mMaintainEqualCircle;
    protected int mMax;
    protected boolean mMoveOutsideCircle;
    protected OnCircularSeekBarChangeListener mOnCircularSeekBarChangeListener;
    protected int mPointerAlpha;
    protected int mPointerAlphaOnTouch;
    protected int mPointerColor;
    protected Paint mPointerHaloBorderPaint;
    protected float mPointerHaloBorderWidth;
    protected int mPointerHaloColor;
    protected int mPointerHaloColorOnTouch;
    protected Paint mPointerHaloPaint;
    protected int mPointerHaloStyle;
    protected float mPointerHaloWidth;
    protected Paint mPointerPaint;
    protected float mPointerPosition;
    protected float[] mPointerPositionXY;
    protected float mPointerRadius;
    protected int mProgress;
    protected float mProgressDegrees;
    protected float mStartAngle;
    protected float mTotalCircleDegrees;
    protected boolean mUserIsMovingPointer;
    protected static final int DEFAULT_CIRCLE_PROGRESS_COLOR = Color.argb(255, 74, 138, 255);
    protected static final int DEFAULT_CIRCLE_PROGRESS_START_COLOR = Color.argb(255, 161, 238, 245);
    protected static final int DEFAULT_CIRCLE_PROGRESS_END_COLOR = Color.argb(255, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 213, 147);

    public interface OnCircularSeekBarChangeListener {
        void onProgressChanged(CircularSeekBar circularSeekBar, int progress, boolean fromUser);

        void onStartTrackingTouch(CircularSeekBar seekBar);

        void onStopTrackingTouch(CircularSeekBar seekBar);
    }

    protected void initAttributes(TypedArray attrArray) {
        this.mCircleXRadius = attrArray.getDimension(R.styleable.CircularSeekBar_circle_x_radius, this.DPTOPX_SCALE * 30.0f);
        this.mCircleYRadius = attrArray.getDimension(R.styleable.CircularSeekBar_circle_y_radius, this.DPTOPX_SCALE * 30.0f);
        this.mPointerRadius = attrArray.getDimension(R.styleable.CircularSeekBar_pointer_radius, this.DPTOPX_SCALE * DEFAULT_POINTER_RADIUS);
        this.mPointerHaloWidth = attrArray.getDimension(R.styleable.CircularSeekBar_pointer_halo_width, this.DPTOPX_SCALE * DEFAULT_POINTER_HALO_WIDTH);
        this.mPointerHaloBorderWidth = attrArray.getDimension(R.styleable.CircularSeekBar_pointer_halo_border_width, this.DPTOPX_SCALE * 2.0f);
        this.mCircleStrokeWidth = attrArray.getDimension(R.styleable.CircularSeekBar_circle_stroke_width, this.DPTOPX_SCALE * DEFAULT_CIRCLE_STROKE_WIDTH);
        this.mPointerColor = attrArray.getColor(R.styleable.CircularSeekBar_pointer_color, -1);
        this.mPointerHaloColor = attrArray.getColor(R.styleable.CircularSeekBar_pointer_halo_color, -1);
        this.mPointerHaloColorOnTouch = attrArray.getColor(R.styleable.CircularSeekBar_pointer_halo_color_ontouch, -1);
        this.mCircleColor = attrArray.getColor(R.styleable.CircularSeekBar_circle_color, DEFAULT_CIRCLE_COLOR);
        this.mCircleProgressColor = attrArray.getColor(R.styleable.CircularSeekBar_circle_progress_color, DEFAULT_CIRCLE_PROGRESS_COLOR);
        this.mCircleFillColor = attrArray.getColor(R.styleable.CircularSeekBar_circle_fill, 0);
        int i = R.styleable.CircularSeekBar_circle_gradient_start_color;
        int i2 = DEFAULT_CIRCLE_PROGRESS_START_COLOR;
        this.mCircleGradientStartColor = attrArray.getColor(i, i2);
        int i3 = R.styleable.CircularSeekBar_circle_gradient_end_color;
        int i4 = DEFAULT_CIRCLE_PROGRESS_END_COLOR;
        this.mCircleGradientEndColor = attrArray.getColor(i3, i4);
        this.mCircleProgressGradientStartColor = attrArray.getColor(R.styleable.CircularSeekBar_circle_progress_gradient_end_color, i4);
        this.mCircleProgressGradientEndColor = attrArray.getColor(R.styleable.CircularSeekBar_circle_progress_gradient_start_color, i2);
        this.mPointerHaloStyle = attrArray.getInt(R.styleable.CircularSeekBar_pointer_halo_style, 0);
        this.mPointerAlpha = Color.alpha(this.mPointerHaloColor);
        this.mCircleGradientAngle = attrArray.getInt(R.styleable.CircularSeekBar_circle_gradient_angle, -1);
        this.mCircleProgressGradientAngle = attrArray.getInt(R.styleable.CircularSeekBar_circle_progress_gradient_angle, -1);
        int i5 = attrArray.getInt(R.styleable.CircularSeekBar_pointer_alpha_ontouch, 100);
        this.mPointerAlphaOnTouch = i5;
        if (i5 > 255 || i5 < 0) {
            this.mPointerAlphaOnTouch = 100;
        }
        this.mMax = attrArray.getInt(R.styleable.CircularSeekBar_max, 100);
        this.mProgress = attrArray.getInt(R.styleable.CircularSeekBar_progress, 0);
        this.mCustomRadii = attrArray.getBoolean(R.styleable.CircularSeekBar_use_custom_radii, false);
        this.mMaintainEqualCircle = attrArray.getBoolean(R.styleable.CircularSeekBar_maintain_equal_circle, true);
        this.mMoveOutsideCircle = attrArray.getBoolean(R.styleable.CircularSeekBar_move_outside_circle, false);
        this.lockEnabled = attrArray.getBoolean(R.styleable.CircularSeekBar_lock_enabled, true);
        this.mStartAngle = ((attrArray.getFloat(R.styleable.CircularSeekBar_start_angle, 270.0f) % 360.0f) + 360.0f) % 360.0f;
        float f = ((attrArray.getFloat(R.styleable.CircularSeekBar_end_angle, 270.0f) % 360.0f) + 360.0f) % 360.0f;
        this.mEndAngle = f;
        if (this.mStartAngle == f) {
            this.mEndAngle = f - 0.1f;
        }
    }

    protected void initPaints() {
        Paint paint = new Paint();
        this.mCirclePaint = paint;
        paint.setAntiAlias(true);
        this.mCirclePaint.setDither(true);
        this.mCirclePaint.setColor(this.mCircleColor);
        this.mCirclePaint.setStrokeWidth(this.mCircleStrokeWidth);
        this.mCirclePaint.setStyle(Paint.Style.STROKE);
        this.mCirclePaint.setStrokeJoin(Paint.Join.ROUND);
        this.mCirclePaint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.mCircleFillPaint = paint2;
        paint2.setAntiAlias(true);
        this.mCircleFillPaint.setDither(true);
        this.mCircleFillPaint.setColor(this.mCircleFillColor);
        this.mCircleFillPaint.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.mCircleProgressPaint = paint3;
        paint3.setAntiAlias(true);
        this.mCircleProgressPaint.setDither(true);
        this.mCircleProgressPaint.setColor(this.mCircleProgressColor);
        this.mCircleProgressPaint.setStrokeWidth(this.mCircleStrokeWidth);
        this.mCircleProgressPaint.setStyle(Paint.Style.STROKE);
        this.mCircleProgressPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mCircleProgressPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint4 = new Paint();
        this.mCircleProgressGlowPaint = paint4;
        paint4.set(this.mCircleProgressPaint);
        this.mCircleProgressGlowPaint.setMaskFilter(new BlurMaskFilter(this.DPTOPX_SCALE * DEFAULT_CIRCLE_STROKE_WIDTH, BlurMaskFilter.Blur.NORMAL));
        Paint paint5 = new Paint();
        this.mPointerPaint = paint5;
        paint5.setAntiAlias(true);
        this.mPointerPaint.setDither(true);
        this.mPointerPaint.setStyle(Paint.Style.FILL);
        this.mPointerPaint.setColor(this.mPointerColor);
        this.mPointerPaint.setStrokeWidth(this.mPointerRadius);
        Paint paint6 = new Paint();
        this.mPointerHaloPaint = paint6;
        paint6.set(this.mPointerPaint);
        this.mPointerHaloPaint.setColor(-1);
        this.mPointerHaloPaint.setAlpha(this.mPointerAlpha);
        int i = this.mPointerHaloStyle;
        if (i == 0) {
            this.mPointerHaloPaint.setStyle(Paint.Style.STROKE);
        } else if (i == 1) {
            this.mPointerHaloPaint.setStyle(Paint.Style.FILL);
        }
        Paint paint7 = new Paint();
        this.mPointerHaloBorderPaint = paint7;
        paint7.set(this.mPointerPaint);
        this.mPointerHaloBorderPaint.setStrokeWidth(this.mPointerHaloBorderWidth);
        this.mPointerHaloBorderPaint.setStyle(Paint.Style.STROKE);
        Log.d("Color123", this.mCircleProgressGradientStartColor + "Next Value : " + DEFAULT_CIRCLE_PROGRESS_END_COLOR);
    }

    protected void calculateTotalDegrees() {
        float f = (360.0f - (this.mStartAngle - this.mEndAngle)) % 360.0f;
        this.mTotalCircleDegrees = f;
        if (f <= 0.0f) {
            this.mTotalCircleDegrees = 360.0f;
        }
    }

    protected void calculateProgressDegrees() {
        float f = this.mPointerPosition - this.mStartAngle;
        this.mProgressDegrees = f;
        if (f < 0.0f) {
            f += 360.0f;
        }
        this.mProgressDegrees = f;
    }

    protected void calculatePointerAngle() {
        this.mPointerPosition = (((this.mProgress / this.mMax) * this.mTotalCircleDegrees) + this.mStartAngle) % 360.0f;
    }

    protected void calculatePointerXYPosition() {
        PathMeasure pathMeasure = new PathMeasure(this.mCircleProgressPath, false);
        if (pathMeasure.getPosTan(pathMeasure.getLength(), this.mPointerPositionXY, null)) {
            return;
        }
        new PathMeasure(this.mCirclePath, false).getPosTan(0.0f, this.mPointerPositionXY, null);
    }

    protected void initPaths() {
        Path path = new Path();
        this.mCirclePath = path;
        path.addArc(this.mCircleRectF, this.mStartAngle, this.mTotalCircleDegrees);
        Path path2 = new Path();
        this.mCircleProgressPath = path2;
        path2.addArc(this.mCircleRectF, this.mStartAngle, this.mProgressDegrees);
    }

    protected void initRects() {
        RectF rectF = this.mCircleRectF;
        float f = this.mCircleWidth;
        float f2 = this.mCircleHeight;
        rectF.set(-f, -f2, f, f2);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getWidth() / 2, getHeight() / 2);
        int i = this.mCircleGradientStartColor;
        int i2 = DEFAULT_CIRCLE_PROGRESS_START_COLOR;
        if (i != i2 && this.mCircleGradientEndColor != DEFAULT_CIRCLE_PROGRESS_END_COLOR) {
            if (this.mCircleGradientAngle != -1) {
                this.mCirclePaint.setShader(new LinearGradient((getHeight() / 144) * this.mCircleGradientAngle * 2, 0.0f, 0.0f, 0.0f, this.mCircleGradientEndColor, this.mCircleGradientStartColor, Shader.TileMode.CLAMP));
            } else {
                this.mCirclePaint.setShader(new LinearGradient(getHeight() / 144, 0.0f, 0.0f, 0.0f, this.mCircleGradientEndColor, this.mCircleGradientStartColor, Shader.TileMode.CLAMP));
            }
        }
        if (this.mCircleProgressGradientStartColor != i2 && this.mCircleProgressGradientEndColor != DEFAULT_CIRCLE_PROGRESS_END_COLOR) {
            if (this.mCircleProgressGradientAngle != -1) {
                this.mCircleProgressPaint.setShader(new LinearGradient((getHeight() / 144) * this.mCircleProgressGradientAngle * 2, 0.0f, 0.0f, 0.0f, this.mCircleProgressGradientEndColor, this.mCircleProgressGradientStartColor, Shader.TileMode.CLAMP));
            } else {
                this.mCircleProgressPaint.setShader(new LinearGradient(getHeight() / 144, 0.0f, 0.0f, 0.0f, this.mCircleProgressGradientEndColor, this.mCircleProgressGradientStartColor, Shader.TileMode.CLAMP));
            }
        }
        canvas.drawPath(this.mCirclePath, this.mCirclePaint);
        canvas.drawPath(this.mCircleProgressPath, this.mCircleProgressGlowPaint);
        canvas.drawPath(this.mCircleProgressPath, this.mCircleProgressPaint);
        Log.d("position1", String.valueOf(getHeight()));
        canvas.drawPath(this.mCirclePath, this.mCircleFillPaint);
        float[] fArr = this.mPointerPositionXY;
        canvas.drawCircle(fArr[0], fArr[1], this.mPointerRadius + this.mPointerHaloWidth, this.mPointerHaloPaint);
        if (this.mUserIsMovingPointer) {
            float[] fArr2 = this.mPointerPositionXY;
            canvas.drawCircle(fArr2[0], fArr2[1], this.mPointerRadius + this.mPointerHaloWidth + (this.mPointerHaloBorderWidth / 2.0f), this.mPointerHaloBorderPaint);
        }
    }

    public int getProgress() {
        return Math.round((this.mMax * this.mProgressDegrees) / this.mTotalCircleDegrees);
    }

    public void setProgress(int progress) {
        if (this.mProgress != progress) {
            this.mProgress = progress;
            OnCircularSeekBarChangeListener onCircularSeekBarChangeListener = this.mOnCircularSeekBarChangeListener;
            if (onCircularSeekBarChangeListener != null) {
                onCircularSeekBarChangeListener.onProgressChanged(this, progress, false);
            }
            recalculateAll();
            invalidate();
        }
    }

    protected void setProgressBasedOnAngle(float angle) {
        this.mPointerPosition = angle;
        calculateProgressDegrees();
        this.mProgress = Math.round((this.mMax * this.mProgressDegrees) / this.mTotalCircleDegrees);
    }

    protected void recalculateAll() {
        calculateTotalDegrees();
        calculatePointerAngle();
        calculateProgressDegrees();
        initRects();
        initPaths();
        calculatePointerXYPosition();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        int defaultSize2 = getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        if (this.mMaintainEqualCircle) {
            int iMin = Math.min(defaultSize2, defaultSize);
            setMeasuredDimension(iMin, iMin);
        } else {
            setMeasuredDimension(defaultSize2, defaultSize);
        }
        float f = this.mCircleStrokeWidth;
        float f2 = this.mPointerRadius;
        float f3 = this.mPointerHaloBorderWidth;
        float f4 = (((defaultSize / 2.0f) - f) - f2) - (f3 * 1.5f);
        this.mCircleHeight = f4;
        float f5 = (((defaultSize2 / 2.0f) - f) - f2) - (f3 * 1.5f);
        this.mCircleWidth = f5;
        if (this.mCustomRadii) {
            float f6 = this.mCircleYRadius;
            if (((f6 - f) - f2) - f3 < f4) {
                this.mCircleHeight = ((f6 - f) - f2) - (f3 * 1.5f);
            }
            float f7 = this.mCircleXRadius;
            if (((f7 - f) - f2) - f3 < f5) {
                this.mCircleWidth = ((f7 - f) - f2) - (f3 * 1.5f);
            }
        }
        if (this.mMaintainEqualCircle) {
            float fMin = Math.min(this.mCircleHeight, this.mCircleWidth);
            this.mCircleHeight = fMin;
            this.mCircleWidth = fMin;
        }
        recalculateAll();
    }

    public boolean isLockEnabled() {
        return this.lockEnabled;
    }

    public void setLockEnabled(boolean lockEnabled) {
        this.lockEnabled = lockEnabled;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.isTouchEnabled) {
            return false;
        }
        float x = event.getX() - (getWidth() / 2);
        float y = event.getY() - (getHeight() / 2);
        float fSqrt = (float) Math.sqrt(Math.pow(this.mCircleRectF.centerX() - x, 2.0d) + Math.pow(this.mCircleRectF.centerY() - y, 2.0d));
        float f = this.DPTOPX_SCALE * 48.0f;
        float f2 = this.mCircleStrokeWidth;
        float f3 = f2 < f ? f / 2.0f : f2 / 2.0f;
        float fMax = Math.max(this.mCircleHeight, this.mCircleWidth) + f3;
        float fMin = Math.min(this.mCircleHeight, this.mCircleWidth) - f3;
        float fAtan2 = (float) (((Math.atan2(y, x) / 3.141592653589793d) * 180.0d) % 360.0d);
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        }
        float f4 = fAtan2 - this.mStartAngle;
        this.cwDistanceFromStart = f4;
        if (f4 < 0.0f) {
            f4 += 360.0f;
        }
        this.cwDistanceFromStart = f4;
        this.ccwDistanceFromStart = 360.0f - f4;
        float f5 = fAtan2 - this.mEndAngle;
        this.cwDistanceFromEnd = f5;
        if (f5 < 0.0f) {
            f5 += 360.0f;
        }
        this.cwDistanceFromEnd = f5;
        this.ccwDistanceFromEnd = 360.0f - f5;
        int action = event.getAction();
        if (action == 0) {
            float fMax2 = (float) (((double) (this.mPointerRadius * 180.0f)) / (((double) Math.max(this.mCircleHeight, this.mCircleWidth)) * 3.141592653589793d));
            float f6 = this.mPointerPosition;
            float f7 = fAtan2 - f6;
            this.cwDistanceFromPointer = f7;
            if (f7 < 0.0f) {
                f7 += 360.0f;
            }
            this.cwDistanceFromPointer = f7;
            float f8 = 360.0f - f7;
            this.ccwDistanceFromPointer = f8;
            if (fSqrt >= fMin && fSqrt <= fMax && (f7 <= fMax2 || f8 <= fMax2)) {
                setProgressBasedOnAngle(f6);
                this.lastCWDistanceFromStart = this.cwDistanceFromStart;
                this.mIsMovingCW = true;
                this.mPointerHaloPaint.setAlpha(this.mPointerAlphaOnTouch);
                this.mPointerHaloPaint.setColor(this.mPointerHaloColorOnTouch);
                recalculateAll();
                invalidate();
                OnCircularSeekBarChangeListener onCircularSeekBarChangeListener = this.mOnCircularSeekBarChangeListener;
                if (onCircularSeekBarChangeListener != null) {
                    onCircularSeekBarChangeListener.onStartTrackingTouch(this);
                }
                this.mUserIsMovingPointer = true;
                this.lockAtEnd = false;
                this.lockAtStart = false;
            } else {
                if (this.cwDistanceFromStart > this.mTotalCircleDegrees) {
                    this.mUserIsMovingPointer = false;
                    return false;
                }
                if (fSqrt >= fMin && fSqrt <= fMax) {
                    setProgressBasedOnAngle(fAtan2);
                    this.lastCWDistanceFromStart = this.cwDistanceFromStart;
                    this.mIsMovingCW = true;
                    this.mPointerHaloPaint.setAlpha(this.mPointerAlphaOnTouch);
                    this.mPointerHaloPaint.setColor(this.mPointerHaloColorOnTouch);
                    recalculateAll();
                    invalidate();
                    OnCircularSeekBarChangeListener onCircularSeekBarChangeListener2 = this.mOnCircularSeekBarChangeListener;
                    if (onCircularSeekBarChangeListener2 != null) {
                        onCircularSeekBarChangeListener2.onStartTrackingTouch(this);
                        this.mOnCircularSeekBarChangeListener.onProgressChanged(this, this.mProgress, true);
                    }
                    this.mUserIsMovingPointer = true;
                    this.lockAtEnd = false;
                    this.lockAtStart = false;
                } else {
                    this.mUserIsMovingPointer = false;
                    return false;
                }
            }
        } else if (action == 1) {
            this.mPointerHaloPaint.setAlpha(this.mPointerAlpha);
            this.mPointerHaloPaint.setColor(this.mPointerHaloColor);
            if (!this.mUserIsMovingPointer) {
                return false;
            }
            this.mUserIsMovingPointer = false;
            invalidate();
            OnCircularSeekBarChangeListener onCircularSeekBarChangeListener3 = this.mOnCircularSeekBarChangeListener;
            if (onCircularSeekBarChangeListener3 != null) {
                onCircularSeekBarChangeListener3.onStopTrackingTouch(this);
            }
        } else if (action != 2) {
            if (action == 3) {
                this.mPointerHaloPaint.setAlpha(this.mPointerAlpha);
                this.mPointerHaloPaint.setColor(this.mPointerHaloColor);
                this.mUserIsMovingPointer = false;
                invalidate();
            }
        } else {
            if (!this.mUserIsMovingPointer) {
                return false;
            }
            float f9 = this.lastCWDistanceFromStart;
            float f10 = this.cwDistanceFromStart;
            if (f9 < f10) {
                if (f10 - f9 > 180.0f && !this.mIsMovingCW) {
                    this.lockAtStart = true;
                    this.lockAtEnd = false;
                } else {
                    this.mIsMovingCW = true;
                }
            } else if (f9 - f10 > 180.0f && this.mIsMovingCW) {
                this.lockAtEnd = true;
                this.lockAtStart = false;
            } else {
                this.mIsMovingCW = false;
            }
            if (this.lockAtStart && this.mIsMovingCW) {
                this.lockAtStart = false;
            }
            if (this.lockAtEnd && !this.mIsMovingCW) {
                this.lockAtEnd = false;
            }
            if (this.lockAtStart && !this.mIsMovingCW && this.ccwDistanceFromStart > 90.0f) {
                this.lockAtStart = false;
            }
            if (this.lockAtEnd && this.mIsMovingCW && this.cwDistanceFromEnd > 90.0f) {
                this.lockAtEnd = false;
            }
            if (!this.lockAtEnd) {
                float f11 = this.mTotalCircleDegrees;
                if (f10 > f11 && this.mIsMovingCW && f9 < f11) {
                    this.lockAtEnd = true;
                }
            }
            if (this.lockAtStart && this.lockEnabled) {
                this.mProgress = 0;
                recalculateAll();
                invalidate();
                OnCircularSeekBarChangeListener onCircularSeekBarChangeListener4 = this.mOnCircularSeekBarChangeListener;
                if (onCircularSeekBarChangeListener4 != null) {
                    onCircularSeekBarChangeListener4.onProgressChanged(this, this.mProgress, true);
                }
            } else if (this.lockAtEnd && this.lockEnabled) {
                this.mProgress = this.mMax;
                recalculateAll();
                invalidate();
                OnCircularSeekBarChangeListener onCircularSeekBarChangeListener5 = this.mOnCircularSeekBarChangeListener;
                if (onCircularSeekBarChangeListener5 != null) {
                    onCircularSeekBarChangeListener5.onProgressChanged(this, this.mProgress, true);
                }
            } else if (this.mMoveOutsideCircle || fSqrt <= fMax) {
                if (f10 <= this.mTotalCircleDegrees) {
                    setProgressBasedOnAngle(fAtan2);
                }
                recalculateAll();
                invalidate();
                OnCircularSeekBarChangeListener onCircularSeekBarChangeListener6 = this.mOnCircularSeekBarChangeListener;
                if (onCircularSeekBarChangeListener6 != null) {
                    onCircularSeekBarChangeListener6.onProgressChanged(this, this.mProgress, true);
                }
            }
            this.lastCWDistanceFromStart = this.cwDistanceFromStart;
        }
        if (event.getAction() == 2 && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    protected void init(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.CircularSeekBar, defStyle, 0);
        initAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        initPaints();
    }

    public CircularSeekBar(Context context) {
        super(context);
        this.DPTOPX_SCALE = getResources().getDisplayMetrics().density;
        this.MIN_TOUCH_TARGET_DP = 48.0f;
        this.mCircleRectF = new RectF();
        this.mPointerColor = -1;
        this.mPointerHaloColor = -1;
        this.mPointerHaloColorOnTouch = -1;
        this.mCircleColor = DEFAULT_CIRCLE_COLOR;
        this.mCircleFillColor = 0;
        this.mCircleProgressColor = DEFAULT_CIRCLE_PROGRESS_COLOR;
        int i = DEFAULT_CIRCLE_PROGRESS_START_COLOR;
        this.mCircleProgressGradientStartColor = i;
        int i2 = DEFAULT_CIRCLE_PROGRESS_END_COLOR;
        this.mCircleProgressGradientEndColor = i2;
        this.mCircleGradientStartColor = i;
        this.mCircleGradientEndColor = i2;
        this.mCircleGradientAngle = -1;
        this.mCircleProgressGradientAngle = -1;
        this.mPointerHaloStyle = 0;
        this.mPointerAlpha = DEFAULT_POINTER_ALPHA;
        this.mPointerAlphaOnTouch = 100;
        this.lockEnabled = true;
        this.lockAtStart = true;
        this.lockAtEnd = false;
        this.mUserIsMovingPointer = false;
        this.mPointerPositionXY = new float[2];
        this.isTouchEnabled = true;
        init(null, 0);
    }

    public CircularSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.DPTOPX_SCALE = getResources().getDisplayMetrics().density;
        this.MIN_TOUCH_TARGET_DP = 48.0f;
        this.mCircleRectF = new RectF();
        this.mPointerColor = -1;
        this.mPointerHaloColor = -1;
        this.mPointerHaloColorOnTouch = -1;
        this.mCircleColor = DEFAULT_CIRCLE_COLOR;
        this.mCircleFillColor = 0;
        this.mCircleProgressColor = DEFAULT_CIRCLE_PROGRESS_COLOR;
        int i = DEFAULT_CIRCLE_PROGRESS_START_COLOR;
        this.mCircleProgressGradientStartColor = i;
        int i2 = DEFAULT_CIRCLE_PROGRESS_END_COLOR;
        this.mCircleProgressGradientEndColor = i2;
        this.mCircleGradientStartColor = i;
        this.mCircleGradientEndColor = i2;
        this.mCircleGradientAngle = -1;
        this.mCircleProgressGradientAngle = -1;
        this.mPointerHaloStyle = 0;
        this.mPointerAlpha = DEFAULT_POINTER_ALPHA;
        this.mPointerAlphaOnTouch = 100;
        this.lockEnabled = true;
        this.lockAtStart = true;
        this.lockAtEnd = false;
        this.mUserIsMovingPointer = false;
        this.mPointerPositionXY = new float[2];
        this.isTouchEnabled = true;
        init(attrs, 0);
    }

    public CircularSeekBar(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.DPTOPX_SCALE = getResources().getDisplayMetrics().density;
        this.MIN_TOUCH_TARGET_DP = 48.0f;
        this.mCircleRectF = new RectF();
        this.mPointerColor = -1;
        this.mPointerHaloColor = -1;
        this.mPointerHaloColorOnTouch = -1;
        this.mCircleColor = DEFAULT_CIRCLE_COLOR;
        this.mCircleFillColor = 0;
        this.mCircleProgressColor = DEFAULT_CIRCLE_PROGRESS_COLOR;
        int i = DEFAULT_CIRCLE_PROGRESS_START_COLOR;
        this.mCircleProgressGradientStartColor = i;
        int i2 = DEFAULT_CIRCLE_PROGRESS_END_COLOR;
        this.mCircleProgressGradientEndColor = i2;
        this.mCircleGradientStartColor = i;
        this.mCircleGradientEndColor = i2;
        this.mCircleGradientAngle = -1;
        this.mCircleProgressGradientAngle = -1;
        this.mPointerHaloStyle = 0;
        this.mPointerAlpha = DEFAULT_POINTER_ALPHA;
        this.mPointerAlphaOnTouch = 100;
        this.lockEnabled = true;
        this.lockAtStart = true;
        this.lockAtEnd = false;
        this.mUserIsMovingPointer = false;
        this.mPointerPositionXY = new float[2];
        this.isTouchEnabled = true;
        init(attrs, defStyle);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("PARENT", parcelableOnSaveInstanceState);
        bundle.putInt("MAX", this.mMax);
        bundle.putInt("PROGRESS", this.mProgress);
        bundle.putInt("mCircleColor", this.mCircleColor);
        bundle.putInt("mCircleProgressColor", this.mCircleProgressColor);
        bundle.putInt("mCircleGradientStartColor", this.mCircleGradientStartColor);
        bundle.putInt("mCircleGradientEndColor", this.mCircleGradientEndColor);
        bundle.putInt("mCircleProgressGradientStartColor", this.mCircleProgressGradientStartColor);
        bundle.putInt("mCircleProgressGradientEndColor", this.mCircleProgressGradientEndColor);
        bundle.putInt("mPointerColor", this.mPointerColor);
        bundle.putInt("mPointerHaloColor", this.mPointerHaloColor);
        bundle.putInt("mPointerHaloColorOnTouch", this.mPointerHaloColorOnTouch);
        bundle.putInt("mPointerAlpha", this.mPointerAlpha);
        bundle.putInt("mPointerAlphaOnTouch", this.mPointerAlphaOnTouch);
        bundle.putBoolean("lockEnabled", this.lockEnabled);
        bundle.putBoolean("isTouchEnabled", this.isTouchEnabled);
        bundle.putInt("mPointerHaloStyle", this.mPointerHaloStyle);
        bundle.putInt("mCircleGradientAngle", this.mCircleGradientAngle);
        bundle.putInt("mCircleProgressGradientAngle", this.mCircleProgressGradientAngle);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable state) {
        Bundle bundle = (Bundle) state;
        super.onRestoreInstanceState(bundle.getParcelable("PARENT"));
        this.mMax = bundle.getInt("MAX");
        this.mProgress = bundle.getInt("PROGRESS");
        this.mCircleColor = bundle.getInt("mCircleColor");
        this.mCircleProgressColor = bundle.getInt("mCircleProgressColor");
        this.mCircleGradientStartColor = bundle.getInt("mCircleGradientStartColor");
        this.mCircleGradientEndColor = bundle.getInt("mCircleGradientEndColor");
        this.mCircleProgressGradientStartColor = bundle.getInt("mCircleProgressGradientStartColor");
        this.mCircleProgressGradientEndColor = bundle.getInt("mCircleProgressGradientEndColor");
        this.mPointerColor = bundle.getInt("mPointerColor");
        this.mPointerHaloColor = bundle.getInt("mPointerHaloColor");
        this.mPointerHaloColorOnTouch = bundle.getInt("mPointerHaloColorOnTouch");
        this.mPointerAlpha = bundle.getInt("mPointerAlpha");
        this.mPointerAlphaOnTouch = bundle.getInt("mPointerAlphaOnTouch");
        this.lockEnabled = bundle.getBoolean("lockEnabled");
        this.isTouchEnabled = bundle.getBoolean("isTouchEnabled");
        this.mPointerHaloStyle = bundle.getInt("mPointerHaloStyle");
        this.mCircleGradientAngle = bundle.getInt("mCircleGradientAngle");
        this.mCircleProgressGradientAngle = bundle.getInt("mCircleProgressGradientAngle");
        initPaints();
        recalculateAll();
    }

    public void setOnSeekBarChangeListener(OnCircularSeekBarChangeListener l) {
        this.mOnCircularSeekBarChangeListener = l;
    }

    public void setCircleColor(int color) {
        this.mCircleColor = color;
        this.mCirclePaint.setColor(color);
        invalidate();
    }

    public int getCircleColor() {
        return this.mCircleColor;
    }

    public void setCircleProgressColor(int color) {
        this.mCircleProgressColor = color;
        this.mCircleProgressPaint.setColor(color);
        invalidate();
    }

    public int getCircleProgressColor() {
        return this.mCircleProgressColor;
    }

    public void setCircleGradientStartAndEndColor(int startColor, int endColor) {
        this.mCircleGradientStartColor = startColor;
        this.mCircleGradientEndColor = endColor;
        if (this.mCircleGradientAngle != -1) {
            this.mCirclePaint.setShader(new LinearGradient((getHeight() / 144) * this.mCircleGradientAngle * 2, 0.0f, 0.0f, 0.0f, this.mCircleGradientEndColor, this.mCircleGradientStartColor, Shader.TileMode.CLAMP));
        } else {
            this.mCirclePaint.setShader(new LinearGradient(getHeight() / 144, 0.0f, 0.0f, 0.0f, this.mCircleGradientEndColor, this.mCircleGradientStartColor, Shader.TileMode.CLAMP));
        }
        invalidate();
    }

    public int getCircleGradientStartColor() {
        return this.mCircleGradientStartColor;
    }

    public int getCircleGradientEndColor() {
        return this.mCircleGradientEndColor;
    }

    public void setCircleProgressGradientStartAndEndColor(int startColor, int endColor) {
        this.mCircleProgressGradientStartColor = startColor;
        this.mCircleProgressGradientEndColor = endColor;
        if (this.mCircleProgressGradientAngle != -1) {
            this.mCircleProgressPaint.setShader(new LinearGradient((getHeight() / 144) * this.mCircleProgressGradientAngle * 2, 0.0f, 0.0f, 0.0f, this.mCircleProgressGradientEndColor, this.mCircleProgressGradientStartColor, Shader.TileMode.CLAMP));
        } else {
            this.mCircleProgressPaint.setShader(new LinearGradient(getHeight() / 144, 0.0f, 0.0f, 0.0f, this.mCircleProgressGradientEndColor, this.mCircleProgressGradientStartColor, Shader.TileMode.CLAMP));
        }
        invalidate();
    }

    public int getCircleProgressGradientStartColor() {
        return this.mCircleProgressGradientStartColor;
    }

    public int getCircleProgressGradientEndColor() {
        return this.mCircleProgressGradientEndColor;
    }

    public void setCircleProgressGradientAngle(int angle) {
        this.mCircleProgressGradientAngle = angle;
        invalidate();
    }

    public void setCircleGradientAngle(int angle) {
        this.mCircleGradientAngle = angle;
        invalidate();
    }

    public int getCircleProgressGradientAngle() {
        return this.mCircleProgressGradientAngle;
    }

    public int getCircleGradientAngle() {
        return this.mCircleGradientAngle;
    }

    public void setPointerColor(int color) {
        this.mPointerColor = color;
        this.mPointerPaint.setColor(color);
        invalidate();
    }

    public int getPointerColor() {
        return this.mPointerColor;
    }

    public void setPointerHaloColor(int color) {
        this.mPointerHaloColor = color;
        this.mPointerHaloPaint.setColor(color);
        invalidate();
    }

    public int getPointerHaloColor() {
        return this.mPointerHaloColor;
    }

    public void setPointerAlpha(int alpha) {
        if (alpha < 0 || alpha > 255) {
            return;
        }
        this.mPointerAlpha = alpha;
        this.mPointerHaloPaint.setAlpha(alpha);
        invalidate();
    }

    public int getPointerAlpha() {
        return this.mPointerAlpha;
    }

    public void setPointerAlphaOnTouch(int alpha) {
        if (alpha < 0 || alpha > 255) {
            return;
        }
        this.mPointerAlphaOnTouch = alpha;
    }

    public int getPointerAlphaOnTouch() {
        return this.mPointerAlphaOnTouch;
    }

    public void setCircleFillColor(int color) {
        this.mCircleFillColor = color;
        this.mCircleFillPaint.setColor(color);
        invalidate();
    }

    public int getCircleFillColor() {
        return this.mCircleFillColor;
    }

    public void setMax(int max) {
        if (max > 0) {
            if (max <= this.mProgress) {
                this.mProgress = 0;
                OnCircularSeekBarChangeListener onCircularSeekBarChangeListener = this.mOnCircularSeekBarChangeListener;
                if (onCircularSeekBarChangeListener != null) {
                    onCircularSeekBarChangeListener.onProgressChanged(this, 0, false);
                }
            }
            this.mMax = max;
            recalculateAll();
            invalidate();
        }
    }

    public void setPointerHaloStyle(int style) {
        if (style == 0 || style == 1) {
            this.mPointerHaloStyle = style;
            if (style == 0) {
                this.mPointerHaloPaint.setStyle(Paint.Style.STROKE);
            } else {
                this.mPointerHaloPaint.setStyle(Paint.Style.FILL);
            }
        }
        invalidate();
    }

    public synchronized int getMax() {
        return this.mMax;
    }

    public void setIsTouchEnabled(boolean isTouchEnabled) {
        this.isTouchEnabled = isTouchEnabled;
    }

    public boolean getIsTouchEnabled() {
        return this.isTouchEnabled;
    }
}
