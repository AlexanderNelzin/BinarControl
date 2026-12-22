package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;

/* JADX INFO: loaded from: classes.dex */
public final class ActivitySelectionDeviceBinding implements ViewBinding {
    public final LinearLayout backToConnection;
    public final Button btnDevicesDone;
    public final Button btnSelectBleAdapter;
    public final Button btnSelectModemDragonfly;
    public final Button btnSelectModemEco;
    public final ImageView leftBackChevron;
    private final LinearLayout rootView;
    public final BlurLayout selectionBgBlurView;
    public final LinearLayout selectionDevice;
    public final TextView textAppVersion;
    public final TextView textDevicesBack;
    public final TextView tvHeader;

    private ActivitySelectionDeviceBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Button button2, Button button3, Button button4, ImageView imageView, BlurLayout blurLayout, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.backToConnection = linearLayout2;
        this.btnDevicesDone = button;
        this.btnSelectBleAdapter = button2;
        this.btnSelectModemDragonfly = button3;
        this.btnSelectModemEco = button4;
        this.leftBackChevron = imageView;
        this.selectionBgBlurView = blurLayout;
        this.selectionDevice = linearLayout3;
        this.textAppVersion = textView;
        this.textDevicesBack = textView2;
        this.tvHeader = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySelectionDeviceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySelectionDeviceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_selection_device, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivitySelectionDeviceBinding bind(View view) {
        int i = R.id.back_to_connection;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.btn_devices_done;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.btn_select_ble_adapter;
                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                if (button2 != null) {
                    i = R.id.btn_select_modem_dragonfly;
                    Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                    if (button3 != null) {
                        i = R.id.btn_select_modem_eco;
                        Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button4 != null) {
                            i = R.id.left_back_chevron;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.selection_bg_blur_view;
                                BlurLayout blurLayout = (BlurLayout) ViewBindings.findChildViewById(view, i);
                                if (blurLayout != null) {
                                    i = R.id.selection_device;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.text_app_version;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.text_devices_back;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_header;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    return new ActivitySelectionDeviceBinding((LinearLayout) view, linearLayout, button, button2, button3, button4, imageView, blurLayout, linearLayout2, textView, textView2, textView3);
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
