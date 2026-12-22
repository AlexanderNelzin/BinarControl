package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentUpdateBinding implements ViewBinding {
    public final TextView btnTestFragmentUpdate;
    public final Button btnUpdateFragmentUpdate;
    public final ImageButton iconBackFragmentUpdate;
    public final ListView listPanelFragmentUpdate;
    private final LinearLayout rootView;
    public final SeekBar seekUpdateInfoFragmentUpdate;
    public final TextView textUpdateInfo1FragmentUpdate;
    public final TextView textUpdateInfo2FragmentUpdate;
    public final TextView textUpdateInfo3FragmentUpdate;
    public final TextView textUpdateInfo4FragmentUpdate;
    public final TextView textUpdateInfoFragmentUpdate;
    public final TextView textUpdatePanelNameFragmentUpdate;

    private FragmentUpdateBinding(LinearLayout linearLayout, TextView textView, Button button, ImageButton imageButton, ListView listView, SeekBar seekBar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = linearLayout;
        this.btnTestFragmentUpdate = textView;
        this.btnUpdateFragmentUpdate = button;
        this.iconBackFragmentUpdate = imageButton;
        this.listPanelFragmentUpdate = listView;
        this.seekUpdateInfoFragmentUpdate = seekBar;
        this.textUpdateInfo1FragmentUpdate = textView2;
        this.textUpdateInfo2FragmentUpdate = textView3;
        this.textUpdateInfo3FragmentUpdate = textView4;
        this.textUpdateInfo4FragmentUpdate = textView5;
        this.textUpdateInfoFragmentUpdate = textView6;
        this.textUpdatePanelNameFragmentUpdate = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentUpdateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentUpdateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_update, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentUpdateBinding bind(View view) {
        int i = R.id.btn_test_fragment_update;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.btn_update_fragment_update;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.icon_back_fragment_update;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton != null) {
                    i = R.id.list_panel_fragment_update;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
                    if (listView != null) {
                        i = R.id.seek_updateInfo_fragment_update;
                        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar != null) {
                            i = R.id.text_updateInfo1_fragment_update;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.text_updateInfo2_fragment_update;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.text_updateInfo3_fragment_update;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.text_updateInfo4_fragment_update;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView5 != null) {
                                            i = R.id.text_updateInfo_fragment_update;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView6 != null) {
                                                i = R.id.text_updatePanelName_fragment_update;
                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView7 != null) {
                                                    return new FragmentUpdateBinding((LinearLayout) view, textView, button, imageButton, listView, seekBar, textView2, textView3, textView4, textView5, textView6, textView7);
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
