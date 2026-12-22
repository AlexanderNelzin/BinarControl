package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityProfileBinding implements ViewBinding {
    public final TextView appVersion;
    public final ImageButton iconBack;
    public final LinearLayout linearDarkMode;
    public final LinearLayout linearLightMode;
    public final LinearLayout linearModemNumbers;
    public final LinearLayout linearSystemTheme;
    public final ImageButton notificationSetup;
    public final TextView profileBalance;
    private final RelativeLayout rootView;
    public final ImageButton showAppTheme;
    public final ImageButton showContacts;
    public final ImageButton showPolitics;
    public final Switch switchContrastMode;
    public final Switch switchDarkTheme;
    public final Switch switchEasyMode;
    public final Switch switchInfiniteScreen;
    public final Switch switchLightTheme;
    public final Switch switchShort;
    public final Switch switchSystemTheme;
    public final EditTextWithPrefix textPhone1;
    public final EditTextWithPrefix textPhone2;
    public final EditTextWithPrefix textPhone3;
    public final EditTextWithPrefix textPhone4;
    public final EditTextWithPrefix textPhone5;
    public final EditText textPhoneBalance;
    public final EditText textPhoneModem;
    public final Spinner timeZonePicker;

    private ActivityProfileBinding(RelativeLayout relativeLayout, TextView textView, ImageButton imageButton, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ImageButton imageButton2, TextView textView2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, Switch r13, Switch r14, Switch r15, Switch r16, Switch r17, Switch r18, Switch r19, EditTextWithPrefix editTextWithPrefix, EditTextWithPrefix editTextWithPrefix2, EditTextWithPrefix editTextWithPrefix3, EditTextWithPrefix editTextWithPrefix4, EditTextWithPrefix editTextWithPrefix5, EditText editText, EditText editText2, Spinner spinner) {
        this.rootView = relativeLayout;
        this.appVersion = textView;
        this.iconBack = imageButton;
        this.linearDarkMode = linearLayout;
        this.linearLightMode = linearLayout2;
        this.linearModemNumbers = linearLayout3;
        this.linearSystemTheme = linearLayout4;
        this.notificationSetup = imageButton2;
        this.profileBalance = textView2;
        this.showAppTheme = imageButton3;
        this.showContacts = imageButton4;
        this.showPolitics = imageButton5;
        this.switchContrastMode = r13;
        this.switchDarkTheme = r14;
        this.switchEasyMode = r15;
        this.switchInfiniteScreen = r16;
        this.switchLightTheme = r17;
        this.switchShort = r18;
        this.switchSystemTheme = r19;
        this.textPhone1 = editTextWithPrefix;
        this.textPhone2 = editTextWithPrefix2;
        this.textPhone3 = editTextWithPrefix3;
        this.textPhone4 = editTextWithPrefix4;
        this.textPhone5 = editTextWithPrefix5;
        this.textPhoneBalance = editText;
        this.textPhoneModem = editText2;
        this.timeZonePicker = spinner;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityProfileBinding bind(View view) {
        int i = R.id.app_version;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.icon_back;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.linear_dark_mode;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.linear_light_mode;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.linear_modem_numbers;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout3 != null) {
                            i = R.id.linear_system_theme;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout4 != null) {
                                i = R.id.notificationSetup;
                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton2 != null) {
                                    i = R.id.profileBalance;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        i = R.id.showAppTheme;
                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton3 != null) {
                                            i = R.id.showContacts;
                                            ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton4 != null) {
                                                i = R.id.showPolitics;
                                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton5 != null) {
                                                    i = R.id.switch_contrast_mode;
                                                    Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r16 != null) {
                                                        i = R.id.switch_dark_theme;
                                                        Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r17 != null) {
                                                            i = R.id.switch_easy_mode;
                                                            Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                            if (r18 != null) {
                                                                i = R.id.switch_infinite_screen;
                                                                Switch r19 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                if (r19 != null) {
                                                                    i = R.id.switch_light_theme;
                                                                    Switch r20 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                    if (r20 != null) {
                                                                        i = R.id.switch_short;
                                                                        Switch r21 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                        if (r21 != null) {
                                                                            i = R.id.switch_system_theme;
                                                                            Switch r22 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                            if (r22 != null) {
                                                                                i = R.id.text_phone_1;
                                                                                EditTextWithPrefix editTextWithPrefix = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                if (editTextWithPrefix != null) {
                                                                                    i = R.id.text_phone_2;
                                                                                    EditTextWithPrefix editTextWithPrefix2 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                    if (editTextWithPrefix2 != null) {
                                                                                        i = R.id.text_phone_3;
                                                                                        EditTextWithPrefix editTextWithPrefix3 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                        if (editTextWithPrefix3 != null) {
                                                                                            i = R.id.text_phone_4;
                                                                                            EditTextWithPrefix editTextWithPrefix4 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                            if (editTextWithPrefix4 != null) {
                                                                                                i = R.id.text_phone_5;
                                                                                                EditTextWithPrefix editTextWithPrefix5 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                                if (editTextWithPrefix5 != null) {
                                                                                                    i = R.id.text_phone_balance;
                                                                                                    EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                    if (editText != null) {
                                                                                                        i = R.id.text_phone_modem;
                                                                                                        EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                                        if (editText2 != null) {
                                                                                                            i = R.id.time_zone_picker;
                                                                                                            Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, i);
                                                                                                            if (spinner != null) {
                                                                                                                return new ActivityProfileBinding((RelativeLayout) view, textView, imageButton, linearLayout, linearLayout2, linearLayout3, linearLayout4, imageButton2, textView2, imageButton3, imageButton4, imageButton5, r16, r17, r18, r19, r20, r21, r22, editTextWithPrefix, editTextWithPrefix2, editTextWithPrefix3, editTextWithPrefix4, editTextWithPrefix5, editText, editText2, spinner);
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
