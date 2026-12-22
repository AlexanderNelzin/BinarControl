package com.ddinform.advers.utils.extensions;

import android.app.Activity;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class StatusBarUtils {
    private static final String TAG = "StatusBarUtils";

    public static void setupTransparentStatusBar(Activity activity) {
        WindowInsetsController insetsController;
        WindowInsetsController insetsController2;
        if (activity == null || activity.isFinishing() || activity.getWindow() == null) {
            return;
        }
        try {
            Window window = activity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            int i = activity.getResources().getConfiguration().uiMode & 48;
            View decorView = window.getDecorView();
            if (i == 32) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
                if (Build.VERSION.SDK_INT < 30 || (insetsController2 = window.getInsetsController()) == null) {
                    return;
                }
                insetsController2.setSystemBarsAppearance(0, 8);
                return;
            }
            decorView.setSystemUiVisibility(8192);
            if (Build.VERSION.SDK_INT < 30 || (insetsController = window.getInsetsController()) == null) {
                return;
            }
            insetsController.setSystemBarsAppearance(8, 8);
        } catch (Throwable th) {
            Log.e(TAG, "setupTransparentStatusBar failed", th);
        }
    }

    public static void setupStatusBar(Activity activity, int i, boolean z) {
        WindowInsetsController insetsController;
        if (activity == null || activity.isFinishing() || activity.getWindow() == null) {
            return;
        }
        try {
            Window window = activity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
            View decorView = window.getDecorView();
            if (z) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            } else {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            if (Build.VERSION.SDK_INT < 30 || (insetsController = window.getInsetsController()) == null) {
                return;
            }
            insetsController.setSystemBarsAppearance(z ? 0 : 8, 8);
        } catch (Throwable th) {
            Log.e(TAG, "setupStatusBar failed", th);
        }
    }
}
