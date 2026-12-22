package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityDiagnosticBinding implements ViewBinding {
    public final ConstraintLayout bottomSheetDiagnostic;
    public final ImageButton iconBack;
    public final LinearLayout linearDiagnosticCard;
    public final ListView listDiagnostic;
    public final ProgressBar progressBar;
    public final RelativeLayout relativeLayoutLoadingDiagnostic;
    private final ConstraintLayout rootView;
    public final TextView storyMonth;
    public final ImageButton storyMonthLeft;
    public final ImageButton storyMonthRight;
    public final TextView storyMonthText;

    private ActivityDiagnosticBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageButton imageButton, LinearLayout linearLayout, ListView listView, ProgressBar progressBar, RelativeLayout relativeLayout, TextView textView, ImageButton imageButton2, ImageButton imageButton3, TextView textView2) {
        this.rootView = constraintLayout;
        this.bottomSheetDiagnostic = constraintLayout2;
        this.iconBack = imageButton;
        this.linearDiagnosticCard = linearLayout;
        this.listDiagnostic = listView;
        this.progressBar = progressBar;
        this.relativeLayoutLoadingDiagnostic = relativeLayout;
        this.storyMonth = textView;
        this.storyMonthLeft = imageButton2;
        this.storyMonthRight = imageButton3;
        this.storyMonthText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDiagnosticBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDiagnosticBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_diagnostic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDiagnosticBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.icon_back;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.linear_diagnostic_card;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.list_diagnostic;
                ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
                if (listView != null) {
                    i = R.id.progressBar;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                    if (progressBar != null) {
                        i = R.id.relative_layout_loading_diagnostic;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout != null) {
                            i = R.id.story_month;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.story_month_left;
                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton2 != null) {
                                    i = R.id.story_month_right;
                                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton3 != null) {
                                        i = R.id.story_month_text;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            return new ActivityDiagnosticBinding(constraintLayout, constraintLayout, imageButton, linearLayout, listView, progressBar, relativeLayout, textView, imageButton2, imageButton3, textView2);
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
