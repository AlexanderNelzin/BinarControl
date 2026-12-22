package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityDebugBinding implements ViewBinding {
    public final TextView btnRead;
    public final TextView btnWrite;
    public final EditText editDebugFurnaceMax;
    public final EditText editDebugFurnaceMin;
    public final EditText editDebugFurnaceSet;
    public final EditText editDebugPreheaterMax;
    public final EditText editDebugPreheaterMin;
    public final EditText editDebugPreheaterSet;
    public final EditText editDebugWarmingMax;
    public final EditText editDebugWarmingMin;
    public final EditText editDebugWarmingSet;
    public final EditText editDebugWorktimeMax;
    public final EditText editDebugWorktimeMin;
    public final EditText editDebugWorktimeSet;
    public final ImageButton iconBack;
    private final LinearLayout rootView;

    private ActivityDebugBinding(LinearLayout linearLayout, TextView textView, TextView textView2, EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6, EditText editText7, EditText editText8, EditText editText9, EditText editText10, EditText editText11, EditText editText12, ImageButton imageButton) {
        this.rootView = linearLayout;
        this.btnRead = textView;
        this.btnWrite = textView2;
        this.editDebugFurnaceMax = editText;
        this.editDebugFurnaceMin = editText2;
        this.editDebugFurnaceSet = editText3;
        this.editDebugPreheaterMax = editText4;
        this.editDebugPreheaterMin = editText5;
        this.editDebugPreheaterSet = editText6;
        this.editDebugWarmingMax = editText7;
        this.editDebugWarmingMin = editText8;
        this.editDebugWarmingSet = editText9;
        this.editDebugWorktimeMax = editText10;
        this.editDebugWorktimeMin = editText11;
        this.editDebugWorktimeSet = editText12;
        this.iconBack = imageButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDebugBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDebugBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_debug, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDebugBinding bind(View view) {
        int i = R.id.btn_read;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_write;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.edit_debug_furnaceMax;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText != null) {
                    i = R.id.edit_debug_furnaceMin;
                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText2 != null) {
                        i = R.id.edit_debug_furnaceSet;
                        EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText3 != null) {
                            i = R.id.edit_debug_preheaterMax;
                            EditText editText4 = (EditText) ViewBindings.findChildViewById(view, i);
                            if (editText4 != null) {
                                i = R.id.edit_debug_preheaterMin;
                                EditText editText5 = (EditText) ViewBindings.findChildViewById(view, i);
                                if (editText5 != null) {
                                    i = R.id.edit_debug_preheaterSet;
                                    EditText editText6 = (EditText) ViewBindings.findChildViewById(view, i);
                                    if (editText6 != null) {
                                        i = R.id.edit_debug_warmingMax;
                                        EditText editText7 = (EditText) ViewBindings.findChildViewById(view, i);
                                        if (editText7 != null) {
                                            i = R.id.edit_debug_warmingMin;
                                            EditText editText8 = (EditText) ViewBindings.findChildViewById(view, i);
                                            if (editText8 != null) {
                                                i = R.id.edit_debug_warmingSet;
                                                EditText editText9 = (EditText) ViewBindings.findChildViewById(view, i);
                                                if (editText9 != null) {
                                                    i = R.id.edit_debug_worktimeMax;
                                                    EditText editText10 = (EditText) ViewBindings.findChildViewById(view, i);
                                                    if (editText10 != null) {
                                                        i = R.id.edit_debug_worktimeMin;
                                                        EditText editText11 = (EditText) ViewBindings.findChildViewById(view, i);
                                                        if (editText11 != null) {
                                                            i = R.id.edit_debug_worktimeSet;
                                                            EditText editText12 = (EditText) ViewBindings.findChildViewById(view, i);
                                                            if (editText12 != null) {
                                                                i = R.id.icon_back;
                                                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton != null) {
                                                                    return new ActivityDebugBinding((LinearLayout) view, textView, textView2, editText, editText2, editText3, editText4, editText5, editText6, editText7, editText8, editText9, editText10, editText11, editText12, imageButton);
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
