package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentProfileBinding implements ViewBinding {
    public final TextView appVersionFragmentProfile;
    public final ConstraintLayout fragmentProfile;
    public final ImageButton iconBackFragmentProfile;
    public final ImageButton notificationSetupFragmentProfile;
    public final TextView profileBalanceFragmentProfile;
    private final ConstraintLayout rootView;
    public final ImageButton showAppThemeFragmentProfile;
    public final ImageButton showContactsFragmentProfile;
    public final ImageButton showPoliticsFragmentProfile;
    public final Switch switchContrastModeFragmentProfile;
    public final Switch switchDarkThemeFragmentProfile;
    public final Switch switchEasyModeFragmentProfile;
    public final Switch switchLightThemeFragmentProfile;
    public final Switch switchShortFragmentProfile;
    public final Switch switchSystemThemeFragmentProfile;
    public final EditTextWithPrefix textPhone1FragmentProfile;
    public final EditTextWithPrefix textPhone2FragmentProfile;
    public final EditTextWithPrefix textPhone3FragmentProfile;
    public final EditTextWithPrefix textPhone4FragmentProfile;
    public final EditTextWithPrefix textPhone5FragmentProfile;
    public final EditText textPhoneBalanceFragmentProfile;
    public final EditText textPhoneModemFragmentProfile;
    public final Spinner timeZonePickerFragmentProfile;

    private FragmentProfileBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ImageButton imageButton, ImageButton imageButton2, TextView textView2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, Switch r10, Switch r11, Switch r12, Switch r13, Switch r14, Switch r15, EditTextWithPrefix editTextWithPrefix, EditTextWithPrefix editTextWithPrefix2, EditTextWithPrefix editTextWithPrefix3, EditTextWithPrefix editTextWithPrefix4, EditTextWithPrefix editTextWithPrefix5, EditText editText, EditText editText2, Spinner spinner) {
        this.rootView = constraintLayout;
        this.appVersionFragmentProfile = textView;
        this.fragmentProfile = constraintLayout2;
        this.iconBackFragmentProfile = imageButton;
        this.notificationSetupFragmentProfile = imageButton2;
        this.profileBalanceFragmentProfile = textView2;
        this.showAppThemeFragmentProfile = imageButton3;
        this.showContactsFragmentProfile = imageButton4;
        this.showPoliticsFragmentProfile = imageButton5;
        this.switchContrastModeFragmentProfile = r10;
        this.switchDarkThemeFragmentProfile = r11;
        this.switchEasyModeFragmentProfile = r12;
        this.switchLightThemeFragmentProfile = r13;
        this.switchShortFragmentProfile = r14;
        this.switchSystemThemeFragmentProfile = r15;
        this.textPhone1FragmentProfile = editTextWithPrefix;
        this.textPhone2FragmentProfile = editTextWithPrefix2;
        this.textPhone3FragmentProfile = editTextWithPrefix3;
        this.textPhone4FragmentProfile = editTextWithPrefix4;
        this.textPhone5FragmentProfile = editTextWithPrefix5;
        this.textPhoneBalanceFragmentProfile = editText;
        this.textPhoneModemFragmentProfile = editText2;
        this.timeZonePickerFragmentProfile = spinner;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentProfileBinding bind(View view) {
        int i = R.id.app_version_fragment_profile;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.icon_back_fragment_profile;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.notificationSetup_fragment_profile;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.profileBalance_fragment_profile;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.showAppTheme_fragment_profile;
                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton3 != null) {
                            i = R.id.showContacts_fragment_profile;
                            ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton4 != null) {
                                i = R.id.showPolitics_fragment_profile;
                                ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton5 != null) {
                                    i = R.id.switch_contrast_mode_fragment_profile;
                                    Switch r13 = (Switch) ViewBindings.findChildViewById(view, i);
                                    if (r13 != null) {
                                        i = R.id.switch_dark_theme_fragment_profile;
                                        Switch r14 = (Switch) ViewBindings.findChildViewById(view, i);
                                        if (r14 != null) {
                                            i = R.id.switch_easy_mode_fragment_profile;
                                            Switch r15 = (Switch) ViewBindings.findChildViewById(view, i);
                                            if (r15 != null) {
                                                i = R.id.switch_light_theme_fragment_profile;
                                                Switch r16 = (Switch) ViewBindings.findChildViewById(view, i);
                                                if (r16 != null) {
                                                    i = R.id.switch_short_fragment_profile;
                                                    Switch r17 = (Switch) ViewBindings.findChildViewById(view, i);
                                                    if (r17 != null) {
                                                        i = R.id.switch_system_theme_fragment_profile;
                                                        Switch r18 = (Switch) ViewBindings.findChildViewById(view, i);
                                                        if (r18 != null) {
                                                            i = R.id.text_phone_1_fragment_profile;
                                                            EditTextWithPrefix editTextWithPrefix = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                            if (editTextWithPrefix != null) {
                                                                i = R.id.text_phone_2_fragment_profile;
                                                                EditTextWithPrefix editTextWithPrefix2 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                if (editTextWithPrefix2 != null) {
                                                                    i = R.id.text_phone_3_fragment_profile;
                                                                    EditTextWithPrefix editTextWithPrefix3 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                    if (editTextWithPrefix3 != null) {
                                                                        i = R.id.text_phone_4_fragment_profile;
                                                                        EditTextWithPrefix editTextWithPrefix4 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                        if (editTextWithPrefix4 != null) {
                                                                            i = R.id.text_phone_5_fragment_profile;
                                                                            EditTextWithPrefix editTextWithPrefix5 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                            if (editTextWithPrefix5 != null) {
                                                                                i = R.id.text_phone_balance_fragment_profile;
                                                                                EditText editText = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                if (editText != null) {
                                                                                    i = R.id.text_phone_modem_fragment_profile;
                                                                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i);
                                                                                    if (editText2 != null) {
                                                                                        i = R.id.time_zone_picker_fragment_profile;
                                                                                        Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, i);
                                                                                        if (spinner != null) {
                                                                                            return new FragmentProfileBinding(constraintLayout, textView, constraintLayout, imageButton, imageButton2, textView2, imageButton3, imageButton4, imageButton5, r13, r14, r15, r16, r17, r18, editTextWithPrefix, editTextWithPrefix2, editTextWithPrefix3, editTextWithPrefix4, editTextWithPrefix5, editText, editText2, spinner);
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
