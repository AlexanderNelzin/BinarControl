package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityDragonflyModemUpdateBinding implements ViewBinding {
    public final ImageView animatedUpdateLogo1;
    public final ImageView animatedUpdateLogo2;
    public final ImageView animatedUpdateLogo3;
    public final Button backToWorkButton;
    public final ImageView closeUpdateButton;
    public final LinearLayout linearUpdateResult;
    public final TextView modemSuccessSoftwareText;
    public final ImageView modemUpdateFailedMark;
    public final TextView modemUpdateStatus;
    public final ImageView modemUpdateSuccessMark;
    private final ConstraintLayout rootView;
    public final Button tryAgainButton;
    public final LinearLayout updateAnimationLayout;
    public final ImageView updateImageBottom;
    public final ImageView updateImageTop;
    public final TextView waitingUpdateHeading1;
    public final TextView waitingUpdateHeading2;

    private ActivityDragonflyModemUpdateBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, Button button, ImageView imageView4, LinearLayout linearLayout, TextView textView, ImageView imageView5, TextView textView2, ImageView imageView6, Button button2, LinearLayout linearLayout2, ImageView imageView7, ImageView imageView8, TextView textView3, TextView textView4) {
        this.rootView = constraintLayout;
        this.animatedUpdateLogo1 = imageView;
        this.animatedUpdateLogo2 = imageView2;
        this.animatedUpdateLogo3 = imageView3;
        this.backToWorkButton = button;
        this.closeUpdateButton = imageView4;
        this.linearUpdateResult = linearLayout;
        this.modemSuccessSoftwareText = textView;
        this.modemUpdateFailedMark = imageView5;
        this.modemUpdateStatus = textView2;
        this.modemUpdateSuccessMark = imageView6;
        this.tryAgainButton = button2;
        this.updateAnimationLayout = linearLayout2;
        this.updateImageBottom = imageView7;
        this.updateImageTop = imageView8;
        this.waitingUpdateHeading1 = textView3;
        this.waitingUpdateHeading2 = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDragonflyModemUpdateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDragonflyModemUpdateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_dragonfly_modem_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDragonflyModemUpdateBinding bind(View view) {
        int i = R.id.animated_update_logo_1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.animated_update_logo_2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.animated_update_logo_3;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.back_to_work_button;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.close_update_button;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView4 != null) {
                            i = R.id.linear_update_result;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.modem_success_software_text;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.modem_update_failed_mark;
                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView5 != null) {
                                        i = R.id.modem_update_status;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            i = R.id.modem_update_success_mark;
                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView6 != null) {
                                                i = R.id.try_again_button;
                                                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                if (button2 != null) {
                                                    i = R.id.update_animation_layout;
                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout2 != null) {
                                                        i = R.id.update_image_bottom;
                                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView7 != null) {
                                                            i = R.id.update_image_top;
                                                            ImageView imageView8 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView8 != null) {
                                                                i = R.id.waiting_update_heading_1;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.waiting_update_heading_2;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView4 != null) {
                                                                        return new ActivityDragonflyModemUpdateBinding((ConstraintLayout) view, imageView, imageView2, imageView3, button, imageView4, linearLayout, textView, imageView5, textView2, imageView6, button2, linearLayout2, imageView7, imageView8, textView3, textView4);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
