package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;
import com.shawnlin.numberpicker.NumberPicker;

/* JADX INFO: loaded from: classes.dex */
public final class NewActivitySetupAirBinding implements ViewBinding {
    public final View activeTabDevicesIndicator;
    public final View activeTabIndicator;
    public final View activeTabSettingsIndicator;
    public final View activeTabTimersIndicator;
    public final ImageButton annotationAirCirculationWait;
    public final ImageButton annotationWorkModeAir;
    public final ImageButton annotationWorkTimeBtn;
    public final Button boatDecrementButton;
    public final Button boatIncrementButton;
    public final ImageButton btnDevicesTab;
    public final ImageButton btnHome;
    public final ImageButton btnSetup;
    public final TextView btnTextSetup;
    public final TextView btnTextTimers;
    public final ImageButton btnTimer;
    public final EditTextWithPrefix editInstallationBoatNumber;
    public final EditTextWithPrefix editInstallationSpaceNumber;
    public final Button heaterInfoCarBrandPicker;
    public final Button heaterInfoCarModelPicker;
    public final Button heaterInfoInstallationTypePicker;
    public final LinearLayout layoutDown;
    public final LinearLayout linearBoatNumber;
    public final LinearLayout linearBtnSetup;
    public final LinearLayout linearBtnTimers;
    public final LinearLayout linearCarBrand;
    public final LinearLayout linearCarModel;
    public final LinearLayout linearDragonflySerialNumber;
    public final LinearLayout linearHeaterProfileInstallationContent;
    public final LinearLayout linearHeaterProfileTab;
    public final LinearLayout linearHeaterSettingsTab;
    public final LinearLayout linearModemVersion;
    public final LinearLayout linearModemVersionHeading;
    public final LinearLayout linearPanelVersion;
    public final LinearLayout linearPanelVersionHeading;
    public final LinearLayout linearResetSettings;
    public final LinearLayout linearSetupWorkByDragonflySelected;
    public final LinearLayout linearSetupWorkByHeater;
    public final LinearLayout linearSetupWorkByOutside;
    public final LinearLayout linearSetupWorkByPanel;
    public final LinearLayout linearSpaceNumber;
    public final ProgressBar progressBarHeaterProfile;
    public final RadioButton radioButtonSetupVentilationOnStandby;
    public final RadioButton radioButtonSetupWorkByDragonflySelectedSensor;
    public final RadioButton radioButtonSetupWorkByHeater;
    public final RadioButton radioButtonSetupWorkByOutside;
    public final RadioButton radioButtonSetupWorkByPanel;
    public final RadioButton radioButtonSetupWorkByPower;
    public final RelativeLayout relativeWorkTime;
    public final TextView resetSettingsTextButton;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final TextView saveProfileTextButton;
    public final TextView saveSettingsTextButton;
    public final BlurLayout settingsBgBlurView;
    public final TextView setupHeaterModeText;
    public final TextView setupInfoHeaterId;
    public final TextView setupInfoHeaterProduct;
    public final TextView setupInfoHeaterProductType;
    public final TextView setupInfoHeaterSv;
    public final TextView setupInfoModemSv;
    public final TextView setupInfoPanelSv;
    public final ScrollView setupScrollView;
    public final TextView setupWorkTime;
    public final TextView setupWorkUnlimited;
    public final Button spaceDecrementButton;
    public final Button spaceIncrementButton;
    public final Switch switchSetupSystem12Hour;
    public final Switch switchSetupSystemCelsius;
    public final Switch switchSetupSystemFahrenheit;
    public final RadioButton switchSetupWorkTimeLimit;
    public final RadioButton switchSetupWorkUnlimited;
    public final TextView tabDevicesText;
    public final TextView tabHomeText;
    public final TextView tabProfile;
    public final TextView tabSettings;
    public final TextView textSetupInfoDragonflySerialNumber;
    public final TextView textSetupInfoHeaterId;
    public final TextView textSetupInfoHeaterProduct;
    public final TextView textSetupInfoHeaterProductType;
    public final TextView textSetupInfoHeaterSv;
    public final TextView textSetupInfoModemSv;
    public final TextView textSetupInfoPanelSv;
    public final NumberPicker workTimeHourPicker;
    public final NumberPicker workTimeMinutesPicker;
    public final TextView workTimeText;

    private NewActivitySetupAirBinding(RelativeLayout relativeLayout, View view, View view2, View view3, View view4, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, Button button, Button button2, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, TextView textView, TextView textView2, ImageButton imageButton7, EditTextWithPrefix editTextWithPrefix, EditTextWithPrefix editTextWithPrefix2, Button button3, Button button4, Button button5, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, LinearLayout linearLayout15, LinearLayout linearLayout16, LinearLayout linearLayout17, LinearLayout linearLayout18, LinearLayout linearLayout19, LinearLayout linearLayout20, ProgressBar progressBar, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, RelativeLayout relativeLayout2, TextView textView3, RelativeLayout relativeLayout3, TextView textView4, TextView textView5, BlurLayout blurLayout, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, ScrollView scrollView, TextView textView13, TextView textView14, Button button6, Button button7, Switch r67, Switch r68, Switch r69, RadioButton radioButton7, RadioButton radioButton8, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, TextView textView25, NumberPicker numberPicker, NumberPicker numberPicker2, TextView textView26) {
        this.rootView = relativeLayout;
        this.activeTabDevicesIndicator = view;
        this.activeTabIndicator = view2;
        this.activeTabSettingsIndicator = view3;
        this.activeTabTimersIndicator = view4;
        this.annotationAirCirculationWait = imageButton;
        this.annotationWorkModeAir = imageButton2;
        this.annotationWorkTimeBtn = imageButton3;
        this.boatDecrementButton = button;
        this.boatIncrementButton = button2;
        this.btnDevicesTab = imageButton4;
        this.btnHome = imageButton5;
        this.btnSetup = imageButton6;
        this.btnTextSetup = textView;
        this.btnTextTimers = textView2;
        this.btnTimer = imageButton7;
        this.editInstallationBoatNumber = editTextWithPrefix;
        this.editInstallationSpaceNumber = editTextWithPrefix2;
        this.heaterInfoCarBrandPicker = button3;
        this.heaterInfoCarModelPicker = button4;
        this.heaterInfoInstallationTypePicker = button5;
        this.layoutDown = linearLayout;
        this.linearBoatNumber = linearLayout2;
        this.linearBtnSetup = linearLayout3;
        this.linearBtnTimers = linearLayout4;
        this.linearCarBrand = linearLayout5;
        this.linearCarModel = linearLayout6;
        this.linearDragonflySerialNumber = linearLayout7;
        this.linearHeaterProfileInstallationContent = linearLayout8;
        this.linearHeaterProfileTab = linearLayout9;
        this.linearHeaterSettingsTab = linearLayout10;
        this.linearModemVersion = linearLayout11;
        this.linearModemVersionHeading = linearLayout12;
        this.linearPanelVersion = linearLayout13;
        this.linearPanelVersionHeading = linearLayout14;
        this.linearResetSettings = linearLayout15;
        this.linearSetupWorkByDragonflySelected = linearLayout16;
        this.linearSetupWorkByHeater = linearLayout17;
        this.linearSetupWorkByOutside = linearLayout18;
        this.linearSetupWorkByPanel = linearLayout19;
        this.linearSpaceNumber = linearLayout20;
        this.progressBarHeaterProfile = progressBar;
        this.radioButtonSetupVentilationOnStandby = radioButton;
        this.radioButtonSetupWorkByDragonflySelectedSensor = radioButton2;
        this.radioButtonSetupWorkByHeater = radioButton3;
        this.radioButtonSetupWorkByOutside = radioButton4;
        this.radioButtonSetupWorkByPanel = radioButton5;
        this.radioButtonSetupWorkByPower = radioButton6;
        this.relativeWorkTime = relativeLayout2;
        this.resetSettingsTextButton = textView3;
        this.rootLayout = relativeLayout3;
        this.saveProfileTextButton = textView4;
        this.saveSettingsTextButton = textView5;
        this.settingsBgBlurView = blurLayout;
        this.setupHeaterModeText = textView6;
        this.setupInfoHeaterId = textView7;
        this.setupInfoHeaterProduct = textView8;
        this.setupInfoHeaterProductType = textView9;
        this.setupInfoHeaterSv = textView10;
        this.setupInfoModemSv = textView11;
        this.setupInfoPanelSv = textView12;
        this.setupScrollView = scrollView;
        this.setupWorkTime = textView13;
        this.setupWorkUnlimited = textView14;
        this.spaceDecrementButton = button6;
        this.spaceIncrementButton = button7;
        this.switchSetupSystem12Hour = r67;
        this.switchSetupSystemCelsius = r68;
        this.switchSetupSystemFahrenheit = r69;
        this.switchSetupWorkTimeLimit = radioButton7;
        this.switchSetupWorkUnlimited = radioButton8;
        this.tabDevicesText = textView15;
        this.tabHomeText = textView16;
        this.tabProfile = textView17;
        this.tabSettings = textView18;
        this.textSetupInfoDragonflySerialNumber = textView19;
        this.textSetupInfoHeaterId = textView20;
        this.textSetupInfoHeaterProduct = textView21;
        this.textSetupInfoHeaterProductType = textView22;
        this.textSetupInfoHeaterSv = textView23;
        this.textSetupInfoModemSv = textView24;
        this.textSetupInfoPanelSv = textView25;
        this.workTimeHourPicker = numberPicker;
        this.workTimeMinutesPicker = numberPicker2;
        this.workTimeText = textView26;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static NewActivitySetupAirBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewActivitySetupAirBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.new_activity_setup_air, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NewActivitySetupAirBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.active_tab_devices_indicator;
        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.active_tab_indicator))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_settings_indicator))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_timers_indicator))) != null) {
            i = R.id.annotation_air_circulation_wait;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.annotation_work_mode_air;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.annotation_work_time_btn;
                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton3 != null) {
                        i = R.id.boat_decrement_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.boat_increment_button;
                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button2 != null) {
                                i = R.id.btn_devices_tab;
                                ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton4 != null) {
                                    i = R.id.btn_home;
                                    ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton5 != null) {
                                        i = R.id.btn_setup;
                                        ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton6 != null) {
                                            i = R.id.btn_text_setup;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView != null) {
                                                i = R.id.btn_text_timers;
                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView2 != null) {
                                                    i = R.id.btn_timer;
                                                    ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                    if (imageButton7 != null) {
                                                        i = R.id.edit_installation_boat_number;
                                                        EditTextWithPrefix editTextWithPrefix = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                        if (editTextWithPrefix != null) {
                                                            i = R.id.edit_installation_space_number;
                                                            EditTextWithPrefix editTextWithPrefix2 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                            if (editTextWithPrefix2 != null) {
                                                                i = R.id.heater_info_car_brand_picker;
                                                                Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                                                                if (button3 != null) {
                                                                    i = R.id.heater_info_car_model_picker;
                                                                    Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                                                                    if (button4 != null) {
                                                                        i = R.id.heater_info_installation_type_picker;
                                                                        Button button5 = (Button) ViewBindings.findChildViewById(view, i);
                                                                        if (button5 != null) {
                                                                            i = R.id.layout_down;
                                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                            if (linearLayout != null) {
                                                                                i = R.id.linear_boat_number;
                                                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                if (linearLayout2 != null) {
                                                                                    i = R.id.linear_btn_setup;
                                                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                    if (linearLayout3 != null) {
                                                                                        i = R.id.linear_btn_timers;
                                                                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                        if (linearLayout4 != null) {
                                                                                            i = R.id.linear_car_brand;
                                                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (linearLayout5 != null) {
                                                                                                i = R.id.linear_car_model;
                                                                                                LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                if (linearLayout6 != null) {
                                                                                                    i = R.id.linear_dragonfly_serial_number;
                                                                                                    LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                    if (linearLayout7 != null) {
                                                                                                        i = R.id.linear_heater_profile_installation_content;
                                                                                                        LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                        if (linearLayout8 != null) {
                                                                                                            i = R.id.linear_heater_profile_tab;
                                                                                                            LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                            if (linearLayout9 != null) {
                                                                                                                i = R.id.linear_heater_settings_tab;
                                                                                                                LinearLayout linearLayout10 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                if (linearLayout10 != null) {
                                                                                                                    i = R.id.linear_modem_version;
                                                                                                                    LinearLayout linearLayout11 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (linearLayout11 != null) {
                                                                                                                        i = R.id.linear_modem_version_heading;
                                                                                                                        LinearLayout linearLayout12 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (linearLayout12 != null) {
                                                                                                                            i = R.id.linear_panel_version;
                                                                                                                            LinearLayout linearLayout13 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (linearLayout13 != null) {
                                                                                                                                i = R.id.linear_panel_version_heading;
                                                                                                                                LinearLayout linearLayout14 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (linearLayout14 != null) {
                                                                                                                                    i = R.id.linear_reset_settings;
                                                                                                                                    LinearLayout linearLayout15 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (linearLayout15 != null) {
                                                                                                                                        i = R.id.linear_setupWorkByDragonflySelected;
                                                                                                                                        LinearLayout linearLayout16 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (linearLayout16 != null) {
                                                                                                                                            i = R.id.linear_setupWorkByHeater;
                                                                                                                                            LinearLayout linearLayout17 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (linearLayout17 != null) {
                                                                                                                                                i = R.id.linear_setupWorkByOutside;
                                                                                                                                                LinearLayout linearLayout18 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (linearLayout18 != null) {
                                                                                                                                                    i = R.id.linear_setupWorkByPanel;
                                                                                                                                                    LinearLayout linearLayout19 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (linearLayout19 != null) {
                                                                                                                                                        i = R.id.linear_space_number;
                                                                                                                                                        LinearLayout linearLayout20 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (linearLayout20 != null) {
                                                                                                                                                            i = R.id.progress_bar_heater_profile;
                                                                                                                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (progressBar != null) {
                                                                                                                                                                i = R.id.radio_button_setupVentilationOnStandby;
                                                                                                                                                                RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (radioButton != null) {
                                                                                                                                                                    i = R.id.radio_button_setupWorkByDragonflySelectedSensor;
                                                                                                                                                                    RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (radioButton2 != null) {
                                                                                                                                                                        i = R.id.radio_button_setupWorkByHeater;
                                                                                                                                                                        RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (radioButton3 != null) {
                                                                                                                                                                            i = R.id.radio_button_setupWorkByOutside;
                                                                                                                                                                            RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (radioButton4 != null) {
                                                                                                                                                                                i = R.id.radio_button_setupWorkByPanel;
                                                                                                                                                                                RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (radioButton5 != null) {
                                                                                                                                                                                    i = R.id.radio_button_setupWorkByPower;
                                                                                                                                                                                    RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (radioButton6 != null) {
                                                                                                                                                                                        i = R.id.relative_work_time;
                                                                                                                                                                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (relativeLayout != null) {
                                                                                                                                                                                            i = R.id.reset_settings_text_button;
                                                                                                                                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (textView3 != null) {
                                                                                                                                                                                                RelativeLayout relativeLayout2 = (RelativeLayout) view;
                                                                                                                                                                                                i = R.id.save_profile_text_button;
                                                                                                                                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (textView4 != null) {
                                                                                                                                                                                                    i = R.id.save_settings_text_button;
                                                                                                                                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (textView5 != null) {
                                                                                                                                                                                                        i = R.id.settings_bg_blur_view;
                                                                                                                                                                                                        BlurLayout blurLayout = (BlurLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (blurLayout != null) {
                                                                                                                                                                                                            i = R.id.setup_heater_mode_text;
                                                                                                                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                                                                i = R.id.setupInfoHeaterId;
                                                                                                                                                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (textView7 != null) {
                                                                                                                                                                                                                    i = R.id.setupInfoHeaterProduct;
                                                                                                                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (textView8 != null) {
                                                                                                                                                                                                                        i = R.id.setupInfoHeaterProductType;
                                                                                                                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (textView9 != null) {
                                                                                                                                                                                                                            i = R.id.setupInfoHeaterSv;
                                                                                                                                                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                            if (textView10 != null) {
                                                                                                                                                                                                                                i = R.id.setupInfoModemSv;
                                                                                                                                                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                if (textView11 != null) {
                                                                                                                                                                                                                                    i = R.id.setupInfoPanelSv;
                                                                                                                                                                                                                                    TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                    if (textView12 != null) {
                                                                                                                                                                                                                                        i = R.id.setup_scrollView;
                                                                                                                                                                                                                                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                        if (scrollView != null) {
                                                                                                                                                                                                                                            i = R.id.setupWorkTime;
                                                                                                                                                                                                                                            TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (textView13 != null) {
                                                                                                                                                                                                                                                i = R.id.setupWorkUnlimited;
                                                                                                                                                                                                                                                TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (textView14 != null) {
                                                                                                                                                                                                                                                    i = R.id.space_decrement_button;
                                                                                                                                                                                                                                                    Button button6 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (button6 != null) {
                                                                                                                                                                                                                                                        i = R.id.space_increment_button;
                                                                                                                                                                                                                                                        Button button7 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (button7 != null) {
                                                                                                                                                                                                                                                            i = R.id.switch_setupSystem12Hour;
                                                                                                                                                                                                                                                            Switch r69 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (r69 != null) {
                                                                                                                                                                                                                                                                i = R.id.switch_setupSystemCelsius;
                                                                                                                                                                                                                                                                Switch r70 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (r70 != null) {
                                                                                                                                                                                                                                                                    i = R.id.switch_setupSystemFahrenheit;
                                                                                                                                                                                                                                                                    Switch r71 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (r71 != null) {
                                                                                                                                                                                                                                                                        i = R.id.switch_setupWorkTimeLimit;
                                                                                                                                                                                                                                                                        RadioButton radioButton7 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                        if (radioButton7 != null) {
                                                                                                                                                                                                                                                                            i = R.id.switch_setupWorkUnlimited;
                                                                                                                                                                                                                                                                            RadioButton radioButton8 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                            if (radioButton8 != null) {
                                                                                                                                                                                                                                                                                i = R.id.tab_devices_text;
                                                                                                                                                                                                                                                                                TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                if (textView15 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.tab_home_text;
                                                                                                                                                                                                                                                                                    TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.tab_profile;
                                                                                                                                                                                                                                                                                        TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                        if (textView17 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.tab_settings;
                                                                                                                                                                                                                                                                                            TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                            if (textView18 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.text_setupInfoDragonflySerialNumber;
                                                                                                                                                                                                                                                                                                TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                if (textView19 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.text_setupInfoHeaterId;
                                                                                                                                                                                                                                                                                                    TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                    if (textView20 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.text_setupInfoHeaterProduct;
                                                                                                                                                                                                                                                                                                        TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                        if (textView21 != null) {
                                                                                                                                                                                                                                                                                                            i = R.id.text_setupInfoHeaterProductType;
                                                                                                                                                                                                                                                                                                            TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                            if (textView22 != null) {
                                                                                                                                                                                                                                                                                                                i = R.id.text_setupInfoHeaterSv;
                                                                                                                                                                                                                                                                                                                TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                if (textView23 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.text_setupInfoModemSv;
                                                                                                                                                                                                                                                                                                                    TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                    if (textView24 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.text_setupInfoPanelSv;
                                                                                                                                                                                                                                                                                                                        TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                        if (textView25 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.work_time_hour_picker;
                                                                                                                                                                                                                                                                                                                            NumberPicker numberPicker = (NumberPicker) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                            if (numberPicker != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.work_time_minutes_picker;
                                                                                                                                                                                                                                                                                                                                NumberPicker numberPicker2 = (NumberPicker) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                if (numberPicker2 != null) {
                                                                                                                                                                                                                                                                                                                                    i = R.id.work_time_text;
                                                                                                                                                                                                                                                                                                                                    TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                    if (textView26 != null) {
                                                                                                                                                                                                                                                                                                                                        return new NewActivitySetupAirBinding(relativeLayout2, viewFindChildViewById4, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageButton, imageButton2, imageButton3, button, button2, imageButton4, imageButton5, imageButton6, textView, textView2, imageButton7, editTextWithPrefix, editTextWithPrefix2, button3, button4, button5, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, progressBar, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6, relativeLayout, textView3, relativeLayout2, textView4, textView5, blurLayout, textView6, textView7, textView8, textView9, textView10, textView11, textView12, scrollView, textView13, textView14, button6, button7, r69, r70, r71, radioButton7, radioButton8, textView15, textView16, textView17, textView18, textView19, textView20, textView21, textView22, textView23, textView24, textView25, numberPicker, numberPicker2, textView26);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
