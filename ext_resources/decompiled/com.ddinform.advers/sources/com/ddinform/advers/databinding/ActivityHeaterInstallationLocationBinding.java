package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityHeaterInstallationLocationBinding implements ViewBinding {
    public final Button boatDecrementButton;
    public final Button boatIncrementButton;
    public final Button btnEnterInstallationData;
    public final EditTextWithPrefix editInstallationBoatNumber;
    public final EditTextWithPrefix editInstallationSpaceNumber;
    public final Button installationCarBrandPicker;
    public final Button installationCarModelPicker;
    public final Button installationTypePicker;
    public final LinearLayout linearBoatNumber;
    public final LinearLayout linearCarBrand;
    public final LinearLayout linearCarModel;
    public final LinearLayout linearInstallationContent;
    public final LinearLayout linearSpaceNumber;
    public final ProgressBar progressBar;
    public final RelativeLayout relativeDoneButton;
    private final RelativeLayout rootView;
    public final Button spaceDecrementButton;
    public final Button spaceIncrementButton;

    private ActivityHeaterInstallationLocationBinding(RelativeLayout relativeLayout, Button button, Button button2, Button button3, EditTextWithPrefix editTextWithPrefix, EditTextWithPrefix editTextWithPrefix2, Button button4, Button button5, Button button6, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, ProgressBar progressBar, RelativeLayout relativeLayout2, Button button7, Button button8) {
        this.rootView = relativeLayout;
        this.boatDecrementButton = button;
        this.boatIncrementButton = button2;
        this.btnEnterInstallationData = button3;
        this.editInstallationBoatNumber = editTextWithPrefix;
        this.editInstallationSpaceNumber = editTextWithPrefix2;
        this.installationCarBrandPicker = button4;
        this.installationCarModelPicker = button5;
        this.installationTypePicker = button6;
        this.linearBoatNumber = linearLayout;
        this.linearCarBrand = linearLayout2;
        this.linearCarModel = linearLayout3;
        this.linearInstallationContent = linearLayout4;
        this.linearSpaceNumber = linearLayout5;
        this.progressBar = progressBar;
        this.relativeDoneButton = relativeLayout2;
        this.spaceDecrementButton = button7;
        this.spaceIncrementButton = button8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivityHeaterInstallationLocationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityHeaterInstallationLocationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_heater_installation_location, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityHeaterInstallationLocationBinding bind(View view) {
        int i = R.id.boat_decrement_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.boat_increment_button;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
            if (button2 != null) {
                i = R.id.btn_enter_installation_data;
                Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                if (button3 != null) {
                    i = R.id.edit_installation_boat_number;
                    EditTextWithPrefix editTextWithPrefix = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                    if (editTextWithPrefix != null) {
                        i = R.id.edit_installation_space_number;
                        EditTextWithPrefix editTextWithPrefix2 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                        if (editTextWithPrefix2 != null) {
                            i = R.id.installation_car_brand_picker;
                            Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button4 != null) {
                                i = R.id.installation_car_model_picker;
                                Button button5 = (Button) ViewBindings.findChildViewById(view, i);
                                if (button5 != null) {
                                    i = R.id.installation_type_picker;
                                    Button button6 = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button6 != null) {
                                        i = R.id.linear_boat_number;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.linear_car_brand;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.linear_car_model;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.linear_installation_content;
                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout4 != null) {
                                                        i = R.id.linear_space_number;
                                                        LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout5 != null) {
                                                            i = R.id.progressBar;
                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                            if (progressBar != null) {
                                                                i = R.id.relative_done_button;
                                                                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                if (relativeLayout != null) {
                                                                    i = R.id.space_decrement_button;
                                                                    Button button7 = (Button) ViewBindings.findChildViewById(view, i);
                                                                    if (button7 != null) {
                                                                        i = R.id.space_increment_button;
                                                                        Button button8 = (Button) ViewBindings.findChildViewById(view, i);
                                                                        if (button8 != null) {
                                                                            return new ActivityHeaterInstallationLocationBinding((RelativeLayout) view, button, button2, button3, editTextWithPrefix, editTextWithPrefix2, button4, button5, button6, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, progressBar, relativeLayout, button7, button8);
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
