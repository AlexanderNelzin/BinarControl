package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentDiagnosticBinding implements ViewBinding {
    public final ConstraintLayout bottomSheetDiagnostic;
    public final ImageButton iconBackFragmentDiagnostic;
    public final ListView listDiagnosticFragmentDiagnostic;
    private final ConstraintLayout rootView;
    public final TextView storyMonthFragmentDiagnostic;
    public final ImageButton storyMonthLeftFragmentDiagnostic;
    public final ImageButton storyMonthRightFragmentDiagnostic;
    public final TextView storyMonthTextFragmentDiagnostic;

    private FragmentDiagnosticBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageButton imageButton, ListView listView, TextView textView, ImageButton imageButton2, ImageButton imageButton3, TextView textView2) {
        this.rootView = constraintLayout;
        this.bottomSheetDiagnostic = constraintLayout2;
        this.iconBackFragmentDiagnostic = imageButton;
        this.listDiagnosticFragmentDiagnostic = listView;
        this.storyMonthFragmentDiagnostic = textView;
        this.storyMonthLeftFragmentDiagnostic = imageButton2;
        this.storyMonthRightFragmentDiagnostic = imageButton3;
        this.storyMonthTextFragmentDiagnostic = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDiagnosticBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDiagnosticBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_diagnostic, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDiagnosticBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.icon_back_fragment_diagnostic;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
        if (imageButton != null) {
            i = R.id.list_diagnostic_fragment_diagnostic;
            ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
            if (listView != null) {
                i = R.id.story_month_fragment_diagnostic;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.story_month_left_fragment_diagnostic;
                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton2 != null) {
                        i = R.id.story_month_right_fragment_diagnostic;
                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton3 != null) {
                            i = R.id.story_month_text_fragment_diagnostic;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                return new FragmentDiagnosticBinding(constraintLayout, constraintLayout, imageButton, listView, textView, imageButton2, imageButton3, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
