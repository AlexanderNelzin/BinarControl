package com.ddinform.advers.utils.extensions;

import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class CoreUtils {
    public static void showToastMessage(Context context, String str, int i) {
        Toast.makeText(context, str, i).show();
    }

    public static void showToastMessage(Context context, String str, int i, int i2) {
        Toast toastMakeText = Toast.makeText(context, str, i);
        toastMakeText.setGravity(i2, 0, 0);
        toastMakeText.show();
    }

    public static void showAlertDialog(Context context, String str, String str2, int i) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setPositiveButton(i, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.utils.extensions.CoreUtils.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public static void showAlertDialog(Context context, String str, String str2, int i, int i2, DialogInterface.OnClickListener onClickListener) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setPositiveButton(i, onClickListener).setNegativeButton(i2, onClickListener).create().show();
    }

    public static void startActivityForResult(AppCompatActivity appCompatActivity, String str, int i, String str2) {
        try {
            appCompatActivity.startActivityForResult(new Intent(str), i);
        } catch (ActivityNotFoundException unused) {
            showToastMessage(appCompatActivity.getApplicationContext(), str2, 1);
        }
    }

    public static void startActivityForResult(Fragment fragment, String str, int i, String str2) {
        try {
            fragment.startActivityForResult(new Intent(str), i);
        } catch (IllegalStateException unused) {
            showToastMessage(fragment.getActivity().getApplicationContext(), str2, 1);
        }
    }

    public static void startActivityForResult(AppCompatActivity appCompatActivity, String str, Uri uri, int i) {
        appCompatActivity.startActivityForResult(new Intent(str, uri), i);
    }

    public static void startActivityForResult(Fragment fragment, String str, Uri uri, int i) {
        fragment.startActivityForResult(new Intent(str, uri), i);
    }

    public static void startActivityWithImplicitIntent(AppCompatActivity appCompatActivity, String str, Uri uri) {
        appCompatActivity.startActivity(new Intent(str, uri));
    }

    public static void startActivityWithImplicitIntent(Fragment fragment, String str, Uri uri) {
        fragment.startActivity(new Intent(str, uri));
    }

    public static boolean isViewVisible(View view) {
        return view.getVisibility() == 0;
    }

    public static void showView(View view) {
        view.setVisibility(0);
    }

    public static void hideView(View view) {
        view.setVisibility(8);
    }

    public static String getVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static void setEditTextError(EditText editText, String str) {
        editText.setError(str);
        editText.requestFocus();
    }

    public static SpannableString createSpannableString(String str, int i, int i2, float f, int i3) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new RelativeSizeSpan(f), i, i2, 0);
        spannableString.setSpan(new ForegroundColorSpan(i3), i, i2, 0);
        return spannableString;
    }
}
