package com.ddinform.advers.utils.extensions;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public class CompatibilityUtil {
    private static final String TAG = "CompatibilityUtil";

    public static int getSdkVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static boolean isFroyo() {
        return getSdkVersion() >= 8;
    }

    public static boolean isHoneycomb() {
        return getSdkVersion() >= 11;
    }

    public static boolean isTablet(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = i / displayMetrics.xdpi;
        float f2 = i2 / displayMetrics.ydpi;
        int i3 = displayMetrics.heightPixels;
        float f3 = displayMetrics.ydpi;
        int i4 = displayMetrics.widthPixels;
        float f4 = displayMetrics.xdpi;
        Math.sqrt((f * f) + (f2 * f2));
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public static boolean is7InchesTablet(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
        double dSqrt = Math.sqrt((f2 * f2) + (f * f));
        return dSqrt >= 7.0d && dSqrt < 10.0d;
    }

    public static double getPixels(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
        return Math.sqrt((f2 * f2) + (f * f));
    }

    public static boolean is10InchesTablet(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f = displayMetrics.heightPixels / displayMetrics.ydpi;
        float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
        return Math.sqrt((double) ((f2 * f2) + (f * f))) >= 10.0d;
    }

    public static boolean isHoneycombTablet(Context context) {
        return isHoneycomb() && isTablet(context);
    }

    private CompatibilityUtil() {
    }
}
