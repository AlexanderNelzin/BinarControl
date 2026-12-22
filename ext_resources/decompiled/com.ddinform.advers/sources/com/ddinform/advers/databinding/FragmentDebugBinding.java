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
public final class FragmentDebugBinding implements ViewBinding {
    public final TextView btnReadFragmentDebug;
    public final TextView btnWriteFragmentDebug;
    public final EditText editDebugFurnaceMaxFragmentDebug;
    public final EditText editDebugFurnaceMinFragmentDebug;
    public final EditText editDebugFurnaceSetFragmentDebug;
    public final EditText editDebugPreheaterMaxFragmentDebug;
    public final EditText editDebugPreheaterMinFragmentDebug;
    public final EditText editDebugPreheaterSetFragmentDebug;
    public final EditText editDebugWarmingMaxFragmentDebug;
    public final EditText editDebugWarmingMinFragmentDebug;
    public final EditText editDebugWarmingSetFragmentDebug;
    public final EditText editDebugWorktimeMaxFragmentDebug;
    public final EditText editDebugWorktimeMinFragmentDebug;
    public final EditText editDebugWorktimeSetFragmentDebug;
    public final ImageButton iconBackFragmentDebug;
    private final LinearLayout rootView;

    private FragmentDebugBinding(LinearLayout linearLayout, TextView textView, TextView textView2, EditText editText, EditText editText2, EditText editText3, EditText editText4, EditText editText5, EditText editText6, EditText editText7, EditText editText8, EditText editText9, EditText editText10, EditText editText11, EditText editText12, ImageButton imageButton) {
        this.rootView = linearLayout;
        this.btnReadFragmentDebug = textView;
        this.btnWriteFragmentDebug = textView2;
        this.editDebugFurnaceMaxFragmentDebug = editText;
        this.editDebugFurnaceMinFragmentDebug = editText2;
        this.editDebugFurnaceSetFragmentDebug = editText3;
        this.editDebugPreheaterMaxFragmentDebug = editText4;
        this.editDebugPreheaterMinFragmentDebug = editText5;
        this.editDebugPreheaterSetFragmentDebug = editText6;
        this.editDebugWarmingMaxFragmentDebug = editText7;
        this.editDebugWarmingMinFragmentDebug = editText8;
        this.editDebugWarmingSetFragmentDebug = editText9;
        this.editDebugWorktimeMaxFragmentDebug = editText10;
        this.editDebugWorktimeMinFragmentDebug = editText11;
        this.editDebugWorktimeSetFragmentDebug = editText12;
        this.iconBackFragmentDebug = imageButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentDebugBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDebugBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_debug, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentDebugBinding bind(View view) {
        int i = R.id.btn_read_fragment_debug;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_write_fragment_debug;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.edit_debug_furnaceMax_fragment_debug;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                if (editText != null) {
                    i = R.id.edit_debug_furnaceMin_fragment_debug;
                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                    if (editText2 != null) {
                        i = R.id.edit_debug_furnaceSet_fragment_debug;
                        EditText editText3 = (EditText) ViewBindings.findChildViewById(view, i);
                        if (editText3 != null) {
                            i = R.id.edit_debug_preheaterMax_fragment_debug;
                            EditText editText4 = (EditText) ViewBindings.findChildViewById(view, i);
                            if (editText4 != null) {
                                i = R.id.edit_debug_preheaterMin_fragment_debug;
                                EditText editText5 = (EditText) ViewBindings.findChildViewById(view, i);
                                if (editText5 != null) {
                                    i = R.id.edit_debug_preheaterSet_fragment_debug;
                                    EditText editText6 = (EditText) ViewBindings.findChildViewById(view, i);
                                    if (editText6 != null) {
                                        i = R.id.edit_debug_warmingMax_fragment_debug;
                                        EditText editText7 = (EditText) ViewBindings.findChildViewById(view, i);
                                        if (editText7 != null) {
                                            i = R.id.edit_debug_warmingMin_fragment_debug;
                                            EditText editText8 = (EditText) ViewBindings.findChildViewById(view, i);
                                            if (editText8 != null) {
                                                i = R.id.edit_debug_warmingSet_fragment_debug;
                                                EditText editText9 = (EditText) ViewBindings.findChildViewById(view, i);
                                                if (editText9 != null) {
                                                    i = R.id.edit_debug_worktimeMax_fragment_debug;
                                                    EditText editText10 = (EditText) ViewBindings.findChildViewById(view, i);
                                                    if (editText10 != null) {
                                                        i = R.id.edit_debug_worktimeMin_fragment_debug;
                                                        EditText editText11 = (EditText) ViewBindings.findChildViewById(view, i);
                                                        if (editText11 != null) {
                                                            i = R.id.edit_debug_worktimeSet_fragment_debug;
                                                            EditText editText12 = (EditText) ViewBindings.findChildViewById(view, i);
                                                            if (editText12 != null) {
                                                                i = R.id.icon_back_fragment_debug;
                                                                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton != null) {
                                                                    return new FragmentDebugBinding((LinearLayout) view, textView, textView2, editText, editText2, editText3, editText4, editText5, editText6, editText7, editText8, editText9, editText10, editText11, editText12, imageButton);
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
