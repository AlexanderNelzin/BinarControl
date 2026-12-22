package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.auth.dragonfly.scanner.CustomScannerView;
import com.ddinform.advers.utils.blur.BlurLayout;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityScanDragonflyBinding implements ViewBinding {
    public final Button btnEnterDragonflySerialNumberManually;
    public final FrameLayout centerSquare;
    public final ImageView chevronBack;
    public final LinearLayout enterDragonflySerialNumberCard;
    public final ImageButton flashButton;
    public final ImageButton focusButton;
    public final TextView modalDialogAcceptDragonflyText;
    private final RelativeLayout rootView;
    public final BlurLayout scanBgBlurView;
    public final RelativeLayout scannerContainer;
    public final CustomScannerView scannerView;
    public final TextView textBack;

    private ActivityScanDragonflyBinding(RelativeLayout relativeLayout, Button button, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, ImageButton imageButton, ImageButton imageButton2, TextView textView, BlurLayout blurLayout, RelativeLayout relativeLayout2, CustomScannerView customScannerView, TextView textView2) {
        this.rootView = relativeLayout;
        this.btnEnterDragonflySerialNumberManually = button;
        this.centerSquare = frameLayout;
        this.chevronBack = imageView;
        this.enterDragonflySerialNumberCard = linearLayout;
        this.flashButton = imageButton;
        this.focusButton = imageButton2;
        this.modalDialogAcceptDragonflyText = textView;
        this.scanBgBlurView = blurLayout;
        this.scannerContainer = relativeLayout2;
        this.scannerView = customScannerView;
        this.textBack = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityScanDragonflyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityScanDragonflyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_scan_dragonfly, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityScanDragonflyBinding bind(View view) {
        int i = R.id.btn_enter_dragonfly_serial_number_manually;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.center_square;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.chevron_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.enter_dragonfly_serial_number_card;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.flashButton;
                        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton != null) {
                            i = R.id.focusButton;
                            ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton2 != null) {
                                i = R.id.modal_dialog_accept_dragonfly_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.scan_bg_blur_view;
                                    BlurLayout blurLayout = (BlurLayout) ViewBindings.findChildViewById(view, i);
                                    if (blurLayout != null) {
                                        i = R.id.scanner_container;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                        if (relativeLayout != null) {
                                            i = R.id.scannerView;
                                            CustomScannerView customScannerView = (CustomScannerView) ViewBindings.findChildViewById(view, i);
                                            if (customScannerView != null) {
                                                i = R.id.text_back;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    return new ActivityScanDragonflyBinding((RelativeLayout) view, button, frameLayout, imageView, linearLayout, imageButton, imageButton2, textView, blurLayout, relativeLayout, customScannerView, textView2);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
