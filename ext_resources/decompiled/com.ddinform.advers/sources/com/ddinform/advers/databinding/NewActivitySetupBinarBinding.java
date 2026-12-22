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
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.extensions.EditTextWithPrefix;
import com.shawnlin.numberpicker.NumberPicker;

/* JADX INFO: loaded from: classes.dex */
public final class NewActivitySetupBinarBinding implements ViewBinding {
    public final View activeTabDevicesIndicator;
    public final View activeTabIndicator;
    public final View activeTabSettingsIndicator;
    public final View activeTabTimersIndicator;
    public final ImageButton annotationEngineInputBtn;
    public final ImageButton annotationExternalBtn;
    public final ImageButton annotationFurnaceBtn;
    public final ImageButton annotationFurnaceTempBtn;
    public final ImageButton annotationPreheaterModeBtn;
    public final ImageButton annotationPreheaterTempBtn;
    public final ImageButton annotationPumpEngineBtn;
    public final ImageButton annotationPumpStandbyBtn;
    public final ImageButton annotationWarmupTempBtn;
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
    public final LinearLayout furnaceOnExpandedContent;
    public final Button furnaceTempSetpointDecrementButton;
    public final Button furnaceTempSetpointIncrementButton;
    public final Button heaterInfoCarBrandPicker;
    public final Button heaterInfoCarModelPicker;
    public final Button heaterInfoInstallationTypePicker;
    public final LinearLayout layoutDown;
    public final LinearLayout linearAdvancedSettingsLayout;
    public final LinearLayout linearBoatNumber;
    public final LinearLayout linearBtnSetup;
    public final LinearLayout linearBtnTimers;
    public final LinearLayout linearCarBrand;
    public final LinearLayout linearCarModel;
    public final LinearLayout linearDragonflySerialNumber;
    public final LinearLayout linearFurnaceCard;
    public final LinearLayout linearHeaterProfileInstallationContent;
    public final LinearLayout linearHeaterProfileTab;
    public final LinearLayout linearHeaterSettingsTab;
    public final LinearLayout linearLayoutExternalOperating;
    public final LinearLayout linearLayoutInputEngineCondition;
    public final LinearLayout linearModemVersion;
    public final LinearLayout linearModemVersionHeading;
    public final LinearLayout linearPanelVersion;
    public final LinearLayout linearPanelVersionHeading;
    public final LinearLayout linearPreheaterModeCard;
    public final LinearLayout linearPreheaterModeContent;
    public final LinearLayout linearPumpWithEngine;
    public final LinearLayout linearResetSettings;
    public final LinearLayout linearSpaceNumber;
    public final Button preheaterTempSetpointDecrementButton;
    public final Button preheaterTempSetpointIncrementButton;
    public final ProgressBar progressBarHeaterProfile;
    public final RelativeLayout relativeWorkTime;
    public final TextView resetSettingsTextButton;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final TextView saveProfileTextButton;
    public final TextView saveSettingsTextButton;
    public final SeekBar seekSetupFurnaceTempSetpoint;
    public final SeekBar seekSetupPreheaterTempSetpoint;
    public final SeekBar seekSetupWarmUpTempSetpoint;
    public final BlurLayout settingsBgBlurView;
    public final TextView setupEngineInputByLead;
    public final RadioButton setupEngineInputByLeadRadioButton;
    public final TextView setupEngineInputByVolt;
    public final RadioButton setupEngineInputByVoltRadioButton;
    public final TextView setupFurnaceTSetPoint;
    public final TextView setupHeaterModeText;
    public final TextView setupInfoHeaterId;
    public final TextView setupInfoHeaterProduct;
    public final TextView setupInfoHeaterProductType;
    public final TextView setupInfoHeaterSv;
    public final TextView setupInfoModemSv;
    public final TextView setupInfoPanelSv;
    public final TextView setupPreheaterModeText;
    public final TextView setupPreheaterTSetPoint;
    public final TextView setupPumpAndVehicleHeater;
    public final TextView setupPumpInStandby;
    public final TextView setupPumpOnEngine;
    public final ScrollView setupScrollView;
    public final TextView setupTurnOnFurnace;
    public final TextView setupWarmUpTSetPoint;
    public final TextView setupWorkTime;
    public final TextView setupWorkUnlimited;
    public final Button spaceDecrementButton;
    public final Button spaceIncrementButton;
    public final Switch switchFurnaceOn;
    public final Switch switchSetupExternalOperating;
    public final Switch switchSetupPreheaterMode;
    public final Switch switchSetupPumpInStandby;
    public final Switch switchSetupPumpOnEngine;
    public final Switch switchSetupSystem12Hour;
    public final Switch switchSetupSystemCelsius;
    public final TextView switchSetupWarmUpAutoCard;
    public final RadioButton switchSetupWarmUpAutoCardRadioButton;
    public final TextView switchSetupWarmUpManualCard;
    public final RadioButton switchSetupWarmUpManualCardRadioButton;
    public final RadioButton switchSetupWorkTimeLimit;
    public final RadioButton switchSetupWorkUnlimited;
    public final TextView tabDevicesText;
    public final TextView tabHomeText;
    public final TextView tabProfile;
    public final TextView tabSettings;
    public final TextView textSetupFurnaceTempSetpoint;
    public final TextView textSetupInfoDragonflySerialNumber;
    public final TextView textSetupInfoHeaterId;
    public final TextView textSetupInfoHeaterProduct;
    public final TextView textSetupInfoHeaterProductType;
    public final TextView textSetupInfoHeaterSv;
    public final TextView textSetupInfoModemSv;
    public final TextView textSetupInfoPanelSv;
    public final TextView textSetupPreheaterTempSetpoint;
    public final TextView textSetupWarmUpTempSetpoint;
    public final LinearLayout viewPreheaterMode;
    public final Button warmupTempSetpointDecrementButton;
    public final Button warmupTempSetpointIncrementButton;
    public final NumberPicker workTimeHourPicker;
    public final NumberPicker workTimeMinutesPicker;
    public final TextView workTimeText;

    private NewActivitySetupBinarBinding(RelativeLayout relativeLayout, View view, View view2, View view3, View view4, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, ImageButton imageButton9, ImageButton imageButton10, Button button, Button button2, ImageButton imageButton11, ImageButton imageButton12, ImageButton imageButton13, TextView textView, TextView textView2, ImageButton imageButton14, EditTextWithPrefix editTextWithPrefix, EditTextWithPrefix editTextWithPrefix2, LinearLayout linearLayout, Button button3, Button button4, Button button5, Button button6, Button button7, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LinearLayout linearLayout9, LinearLayout linearLayout10, LinearLayout linearLayout11, LinearLayout linearLayout12, LinearLayout linearLayout13, LinearLayout linearLayout14, LinearLayout linearLayout15, LinearLayout linearLayout16, LinearLayout linearLayout17, LinearLayout linearLayout18, LinearLayout linearLayout19, LinearLayout linearLayout20, LinearLayout linearLayout21, LinearLayout linearLayout22, LinearLayout linearLayout23, LinearLayout linearLayout24, Button button8, Button button9, ProgressBar progressBar, RelativeLayout relativeLayout2, TextView textView3, RelativeLayout relativeLayout3, TextView textView4, TextView textView5, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, BlurLayout blurLayout, TextView textView6, RadioButton radioButton, TextView textView7, RadioButton radioButton2, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, ScrollView scrollView, TextView textView21, TextView textView22, TextView textView23, TextView textView24, Button button10, Button button11, Switch r91, Switch r92, Switch r93, Switch r94, Switch r95, Switch r96, Switch r97, TextView textView25, RadioButton radioButton3, TextView textView26, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, TextView textView27, TextView textView28, TextView textView29, TextView textView30, TextView textView31, TextView textView32, TextView textView33, TextView textView34, TextView textView35, TextView textView36, TextView textView37, TextView textView38, TextView textView39, TextView textView40, LinearLayout linearLayout25, Button button12, Button button13, NumberPicker numberPicker, NumberPicker numberPicker2, TextView textView41) {
        this.rootView = relativeLayout;
        this.activeTabDevicesIndicator = view;
        this.activeTabIndicator = view2;
        this.activeTabSettingsIndicator = view3;
        this.activeTabTimersIndicator = view4;
        this.annotationEngineInputBtn = imageButton;
        this.annotationExternalBtn = imageButton2;
        this.annotationFurnaceBtn = imageButton3;
        this.annotationFurnaceTempBtn = imageButton4;
        this.annotationPreheaterModeBtn = imageButton5;
        this.annotationPreheaterTempBtn = imageButton6;
        this.annotationPumpEngineBtn = imageButton7;
        this.annotationPumpStandbyBtn = imageButton8;
        this.annotationWarmupTempBtn = imageButton9;
        this.annotationWorkTimeBtn = imageButton10;
        this.boatDecrementButton = button;
        this.boatIncrementButton = button2;
        this.btnDevicesTab = imageButton11;
        this.btnHome = imageButton12;
        this.btnSetup = imageButton13;
        this.btnTextSetup = textView;
        this.btnTextTimers = textView2;
        this.btnTimer = imageButton14;
        this.editInstallationBoatNumber = editTextWithPrefix;
        this.editInstallationSpaceNumber = editTextWithPrefix2;
        this.furnaceOnExpandedContent = linearLayout;
        this.furnaceTempSetpointDecrementButton = button3;
        this.furnaceTempSetpointIncrementButton = button4;
        this.heaterInfoCarBrandPicker = button5;
        this.heaterInfoCarModelPicker = button6;
        this.heaterInfoInstallationTypePicker = button7;
        this.layoutDown = linearLayout2;
        this.linearAdvancedSettingsLayout = linearLayout3;
        this.linearBoatNumber = linearLayout4;
        this.linearBtnSetup = linearLayout5;
        this.linearBtnTimers = linearLayout6;
        this.linearCarBrand = linearLayout7;
        this.linearCarModel = linearLayout8;
        this.linearDragonflySerialNumber = linearLayout9;
        this.linearFurnaceCard = linearLayout10;
        this.linearHeaterProfileInstallationContent = linearLayout11;
        this.linearHeaterProfileTab = linearLayout12;
        this.linearHeaterSettingsTab = linearLayout13;
        this.linearLayoutExternalOperating = linearLayout14;
        this.linearLayoutInputEngineCondition = linearLayout15;
        this.linearModemVersion = linearLayout16;
        this.linearModemVersionHeading = linearLayout17;
        this.linearPanelVersion = linearLayout18;
        this.linearPanelVersionHeading = linearLayout19;
        this.linearPreheaterModeCard = linearLayout20;
        this.linearPreheaterModeContent = linearLayout21;
        this.linearPumpWithEngine = linearLayout22;
        this.linearResetSettings = linearLayout23;
        this.linearSpaceNumber = linearLayout24;
        this.preheaterTempSetpointDecrementButton = button8;
        this.preheaterTempSetpointIncrementButton = button9;
        this.progressBarHeaterProfile = progressBar;
        this.relativeWorkTime = relativeLayout2;
        this.resetSettingsTextButton = textView3;
        this.rootLayout = relativeLayout3;
        this.saveProfileTextButton = textView4;
        this.saveSettingsTextButton = textView5;
        this.seekSetupFurnaceTempSetpoint = seekBar;
        this.seekSetupPreheaterTempSetpoint = seekBar2;
        this.seekSetupWarmUpTempSetpoint = seekBar3;
        this.settingsBgBlurView = blurLayout;
        this.setupEngineInputByLead = textView6;
        this.setupEngineInputByLeadRadioButton = radioButton;
        this.setupEngineInputByVolt = textView7;
        this.setupEngineInputByVoltRadioButton = radioButton2;
        this.setupFurnaceTSetPoint = textView8;
        this.setupHeaterModeText = textView9;
        this.setupInfoHeaterId = textView10;
        this.setupInfoHeaterProduct = textView11;
        this.setupInfoHeaterProductType = textView12;
        this.setupInfoHeaterSv = textView13;
        this.setupInfoModemSv = textView14;
        this.setupInfoPanelSv = textView15;
        this.setupPreheaterModeText = textView16;
        this.setupPreheaterTSetPoint = textView17;
        this.setupPumpAndVehicleHeater = textView18;
        this.setupPumpInStandby = textView19;
        this.setupPumpOnEngine = textView20;
        this.setupScrollView = scrollView;
        this.setupTurnOnFurnace = textView21;
        this.setupWarmUpTSetPoint = textView22;
        this.setupWorkTime = textView23;
        this.setupWorkUnlimited = textView24;
        this.spaceDecrementButton = button10;
        this.spaceIncrementButton = button11;
        this.switchFurnaceOn = r91;
        this.switchSetupExternalOperating = r92;
        this.switchSetupPreheaterMode = r93;
        this.switchSetupPumpInStandby = r94;
        this.switchSetupPumpOnEngine = r95;
        this.switchSetupSystem12Hour = r96;
        this.switchSetupSystemCelsius = r97;
        this.switchSetupWarmUpAutoCard = textView25;
        this.switchSetupWarmUpAutoCardRadioButton = radioButton3;
        this.switchSetupWarmUpManualCard = textView26;
        this.switchSetupWarmUpManualCardRadioButton = radioButton4;
        this.switchSetupWorkTimeLimit = radioButton5;
        this.switchSetupWorkUnlimited = radioButton6;
        this.tabDevicesText = textView27;
        this.tabHomeText = textView28;
        this.tabProfile = textView29;
        this.tabSettings = textView30;
        this.textSetupFurnaceTempSetpoint = textView31;
        this.textSetupInfoDragonflySerialNumber = textView32;
        this.textSetupInfoHeaterId = textView33;
        this.textSetupInfoHeaterProduct = textView34;
        this.textSetupInfoHeaterProductType = textView35;
        this.textSetupInfoHeaterSv = textView36;
        this.textSetupInfoModemSv = textView37;
        this.textSetupInfoPanelSv = textView38;
        this.textSetupPreheaterTempSetpoint = textView39;
        this.textSetupWarmUpTempSetpoint = textView40;
        this.viewPreheaterMode = linearLayout25;
        this.warmupTempSetpointDecrementButton = button12;
        this.warmupTempSetpointIncrementButton = button13;
        this.workTimeHourPicker = numberPicker;
        this.workTimeMinutesPicker = numberPicker2;
        this.workTimeText = textView41;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static NewActivitySetupBinarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NewActivitySetupBinarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.new_activity_setup_binar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NewActivitySetupBinarBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.active_tab_devices_indicator;
        View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.active_tab_indicator))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_settings_indicator))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.active_tab_timers_indicator))) != null) {
            i = R.id.annotation_engine_input_btn;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
            if (imageButton != null) {
                i = R.id.annotation_external_btn;
                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                if (imageButton2 != null) {
                    i = R.id.annotation_furnace_btn;
                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton3 != null) {
                        i = R.id.annotation_furnace_temp_btn;
                        ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton4 != null) {
                            i = R.id.annotation_preheater_mode_btn;
                            ImageButton imageButton5 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton5 != null) {
                                i = R.id.annotation_preheater_temp_btn;
                                ImageButton imageButton6 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton6 != null) {
                                    i = R.id.annotation_pump_engine_btn;
                                    ImageButton imageButton7 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                    if (imageButton7 != null) {
                                        i = R.id.annotation_pump_standby_btn;
                                        ImageButton imageButton8 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                        if (imageButton8 != null) {
                                            i = R.id.annotation_warmup_temp_btn;
                                            ImageButton imageButton9 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                            if (imageButton9 != null) {
                                                i = R.id.annotation_work_time_btn;
                                                ImageButton imageButton10 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                if (imageButton10 != null) {
                                                    i = R.id.boat_decrement_button;
                                                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                                                    if (button != null) {
                                                        i = R.id.boat_increment_button;
                                                        Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                        if (button2 != null) {
                                                            i = R.id.btn_devices_tab;
                                                            ImageButton imageButton11 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                            if (imageButton11 != null) {
                                                                i = R.id.btn_home;
                                                                ImageButton imageButton12 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                if (imageButton12 != null) {
                                                                    i = R.id.btn_setup;
                                                                    ImageButton imageButton13 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                    if (imageButton13 != null) {
                                                                        i = R.id.btn_text_setup;
                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                        if (textView != null) {
                                                                            i = R.id.btn_text_timers;
                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                            if (textView2 != null) {
                                                                                i = R.id.btn_timer;
                                                                                ImageButton imageButton14 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                if (imageButton14 != null) {
                                                                                    i = R.id.edit_installation_boat_number;
                                                                                    EditTextWithPrefix editTextWithPrefix = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                    if (editTextWithPrefix != null) {
                                                                                        i = R.id.edit_installation_space_number;
                                                                                        EditTextWithPrefix editTextWithPrefix2 = (EditTextWithPrefix) ViewBindings.findChildViewById(view, i);
                                                                                        if (editTextWithPrefix2 != null) {
                                                                                            i = R.id.furnace_on_expanded_content;
                                                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                            if (linearLayout != null) {
                                                                                                i = R.id.furnace_temp_setpoint_decrement_button;
                                                                                                Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                if (button3 != null) {
                                                                                                    i = R.id.furnace_temp_setpoint_increment_button;
                                                                                                    Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                    if (button4 != null) {
                                                                                                        i = R.id.heater_info_car_brand_picker;
                                                                                                        Button button5 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                        if (button5 != null) {
                                                                                                            i = R.id.heater_info_car_model_picker;
                                                                                                            Button button6 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                            if (button6 != null) {
                                                                                                                i = R.id.heater_info_installation_type_picker;
                                                                                                                Button button7 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                if (button7 != null) {
                                                                                                                    i = R.id.layout_down;
                                                                                                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (linearLayout2 != null) {
                                                                                                                        i = R.id.linear_advanced_settings_layout;
                                                                                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (linearLayout3 != null) {
                                                                                                                            i = R.id.linear_boat_number;
                                                                                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (linearLayout4 != null) {
                                                                                                                                i = R.id.linear_btn_setup;
                                                                                                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (linearLayout5 != null) {
                                                                                                                                    i = R.id.linear_btn_timers;
                                                                                                                                    LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (linearLayout6 != null) {
                                                                                                                                        i = R.id.linear_car_brand;
                                                                                                                                        LinearLayout linearLayout7 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (linearLayout7 != null) {
                                                                                                                                            i = R.id.linear_car_model;
                                                                                                                                            LinearLayout linearLayout8 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (linearLayout8 != null) {
                                                                                                                                                i = R.id.linear_dragonfly_serial_number;
                                                                                                                                                LinearLayout linearLayout9 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (linearLayout9 != null) {
                                                                                                                                                    i = R.id.linear_furnace_card;
                                                                                                                                                    LinearLayout linearLayout10 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (linearLayout10 != null) {
                                                                                                                                                        i = R.id.linear_heater_profile_installation_content;
                                                                                                                                                        LinearLayout linearLayout11 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (linearLayout11 != null) {
                                                                                                                                                            i = R.id.linear_heater_profile_tab;
                                                                                                                                                            LinearLayout linearLayout12 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (linearLayout12 != null) {
                                                                                                                                                                i = R.id.linear_heater_settings_tab;
                                                                                                                                                                LinearLayout linearLayout13 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (linearLayout13 != null) {
                                                                                                                                                                    i = R.id.linear_layout_external_operating;
                                                                                                                                                                    LinearLayout linearLayout14 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (linearLayout14 != null) {
                                                                                                                                                                        i = R.id.linear_layout_input_engine_condition;
                                                                                                                                                                        LinearLayout linearLayout15 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (linearLayout15 != null) {
                                                                                                                                                                            i = R.id.linear_modem_version;
                                                                                                                                                                            LinearLayout linearLayout16 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                            if (linearLayout16 != null) {
                                                                                                                                                                                i = R.id.linear_modem_version_heading;
                                                                                                                                                                                LinearLayout linearLayout17 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                if (linearLayout17 != null) {
                                                                                                                                                                                    i = R.id.linear_panel_version;
                                                                                                                                                                                    LinearLayout linearLayout18 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                    if (linearLayout18 != null) {
                                                                                                                                                                                        i = R.id.linear_panel_version_heading;
                                                                                                                                                                                        LinearLayout linearLayout19 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                        if (linearLayout19 != null) {
                                                                                                                                                                                            i = R.id.linear_preheater_mode_card;
                                                                                                                                                                                            LinearLayout linearLayout20 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                            if (linearLayout20 != null) {
                                                                                                                                                                                                i = R.id.linear_preheater_mode_content;
                                                                                                                                                                                                LinearLayout linearLayout21 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                if (linearLayout21 != null) {
                                                                                                                                                                                                    i = R.id.linear_pump_with_engine;
                                                                                                                                                                                                    LinearLayout linearLayout22 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                    if (linearLayout22 != null) {
                                                                                                                                                                                                        i = R.id.linear_reset_settings;
                                                                                                                                                                                                        LinearLayout linearLayout23 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                        if (linearLayout23 != null) {
                                                                                                                                                                                                            i = R.id.linear_space_number;
                                                                                                                                                                                                            LinearLayout linearLayout24 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                            if (linearLayout24 != null) {
                                                                                                                                                                                                                i = R.id.preheater_temp_setpoint_decrement_button;
                                                                                                                                                                                                                Button button8 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                if (button8 != null) {
                                                                                                                                                                                                                    i = R.id.preheater_temp_setpoint_increment_button;
                                                                                                                                                                                                                    Button button9 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                    if (button9 != null) {
                                                                                                                                                                                                                        i = R.id.progress_bar_heater_profile;
                                                                                                                                                                                                                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                        if (progressBar != null) {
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
                                                                                                                                                                                                                                            i = R.id.seek_setupFurnaceTempSetpoint;
                                                                                                                                                                                                                                            SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                            if (seekBar != null) {
                                                                                                                                                                                                                                                i = R.id.seek_setupPreheaterTempSetpoint;
                                                                                                                                                                                                                                                SeekBar seekBar2 = (SeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                if (seekBar2 != null) {
                                                                                                                                                                                                                                                    i = R.id.seek_setupWarmUpTempSetpoint;
                                                                                                                                                                                                                                                    SeekBar seekBar3 = (SeekBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                    if (seekBar3 != null) {
                                                                                                                                                                                                                                                        i = R.id.settings_bg_blur_view;
                                                                                                                                                                                                                                                        BlurLayout blurLayout = (BlurLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                        if (blurLayout != null) {
                                                                                                                                                                                                                                                            i = R.id.setupEngineInputByLead;
                                                                                                                                                                                                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                            if (textView6 != null) {
                                                                                                                                                                                                                                                                i = R.id.setupEngineInputByLead_radio_button;
                                                                                                                                                                                                                                                                RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                if (radioButton != null) {
                                                                                                                                                                                                                                                                    i = R.id.setupEngineInputByVolt;
                                                                                                                                                                                                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                    if (textView7 != null) {
                                                                                                                                                                                                                                                                        i = R.id.setupEngineInputByVolt_radio_button;
                                                                                                                                                                                                                                                                        RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                        if (radioButton2 != null) {
                                                                                                                                                                                                                                                                            i = R.id.setupFurnaceTSetPoint;
                                                                                                                                                                                                                                                                            TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                                                                                                                i = R.id.setup_heater_mode_text;
                                                                                                                                                                                                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.setupInfoHeaterId;
                                                                                                                                                                                                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.setupInfoHeaterProduct;
                                                                                                                                                                                                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.setupInfoHeaterProductType;
                                                                                                                                                                                                                                                                                            TextView textView12 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.setupInfoHeaterSv;
                                                                                                                                                                                                                                                                                                TextView textView13 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                if (textView13 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.setupInfoModemSv;
                                                                                                                                                                                                                                                                                                    TextView textView14 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                    if (textView14 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.setupInfoPanelSv;
                                                                                                                                                                                                                                                                                                        TextView textView15 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                        if (textView15 != null) {
                                                                                                                                                                                                                                                                                                            i = R.id.setup_preheater_mode_text;
                                                                                                                                                                                                                                                                                                            TextView textView16 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                            if (textView16 != null) {
                                                                                                                                                                                                                                                                                                                i = R.id.setupPreheaterTSetPoint;
                                                                                                                                                                                                                                                                                                                TextView textView17 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                if (textView17 != null) {
                                                                                                                                                                                                                                                                                                                    i = R.id.setupPumpAndVehicleHeater;
                                                                                                                                                                                                                                                                                                                    TextView textView18 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                    if (textView18 != null) {
                                                                                                                                                                                                                                                                                                                        i = R.id.setupPumpInStandby;
                                                                                                                                                                                                                                                                                                                        TextView textView19 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                        if (textView19 != null) {
                                                                                                                                                                                                                                                                                                                            i = R.id.setupPumpOnEngine;
                                                                                                                                                                                                                                                                                                                            TextView textView20 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                            if (textView20 != null) {
                                                                                                                                                                                                                                                                                                                                i = R.id.setup_scrollView;
                                                                                                                                                                                                                                                                                                                                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                if (scrollView != null) {
                                                                                                                                                                                                                                                                                                                                    i = R.id.setupTurnOnFurnace;
                                                                                                                                                                                                                                                                                                                                    TextView textView21 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                    if (textView21 != null) {
                                                                                                                                                                                                                                                                                                                                        i = R.id.setupWarmUpTSetPoint;
                                                                                                                                                                                                                                                                                                                                        TextView textView22 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                        if (textView22 != null) {
                                                                                                                                                                                                                                                                                                                                            i = R.id.setupWorkTime;
                                                                                                                                                                                                                                                                                                                                            TextView textView23 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                            if (textView23 != null) {
                                                                                                                                                                                                                                                                                                                                                i = R.id.setupWorkUnlimited;
                                                                                                                                                                                                                                                                                                                                                TextView textView24 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                if (textView24 != null) {
                                                                                                                                                                                                                                                                                                                                                    i = R.id.space_decrement_button;
                                                                                                                                                                                                                                                                                                                                                    Button button10 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                    if (button10 != null) {
                                                                                                                                                                                                                                                                                                                                                        i = R.id.space_increment_button;
                                                                                                                                                                                                                                                                                                                                                        Button button11 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                        if (button11 != null) {
                                                                                                                                                                                                                                                                                                                                                            i = R.id.switch_furnace_on;
                                                                                                                                                                                                                                                                                                                                                            Switch r93 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                            if (r93 != null) {
                                                                                                                                                                                                                                                                                                                                                                i = R.id.switch_setupExternalOperating;
                                                                                                                                                                                                                                                                                                                                                                Switch r94 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                if (r94 != null) {
                                                                                                                                                                                                                                                                                                                                                                    i = R.id.switch_setupPreheaterMode;
                                                                                                                                                                                                                                                                                                                                                                    Switch r95 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                    if (r95 != null) {
                                                                                                                                                                                                                                                                                                                                                                        i = R.id.switch_setupPumpInStandby;
                                                                                                                                                                                                                                                                                                                                                                        Switch r96 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                        if (r96 != null) {
                                                                                                                                                                                                                                                                                                                                                                            i = R.id.switch_setupPumpOnEngine;
                                                                                                                                                                                                                                                                                                                                                                            Switch r97 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                            if (r97 != null) {
                                                                                                                                                                                                                                                                                                                                                                                i = R.id.switch_setupSystem12Hour;
                                                                                                                                                                                                                                                                                                                                                                                Switch r98 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                if (r98 != null) {
                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.switch_setupSystemCelsius;
                                                                                                                                                                                                                                                                                                                                                                                    Switch r99 = (Switch) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                    if (r99 != null) {
                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.switch_setupWarmUpAutoCard;
                                                                                                                                                                                                                                                                                                                                                                                        TextView textView25 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                        if (textView25 != null) {
                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.switch_setupWarmUpAutoCard_radio_button;
                                                                                                                                                                                                                                                                                                                                                                                            RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                            if (radioButton3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.switch_setupWarmUpManualCard;
                                                                                                                                                                                                                                                                                                                                                                                                TextView textView26 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                if (textView26 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.switch_setupWarmUpManualCard_radio_button;
                                                                                                                                                                                                                                                                                                                                                                                                    RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                    if (radioButton4 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.switch_setupWorkTimeLimit;
                                                                                                                                                                                                                                                                                                                                                                                                        RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                        if (radioButton5 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.switch_setupWorkUnlimited;
                                                                                                                                                                                                                                                                                                                                                                                                            RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                            if (radioButton6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.tab_devices_text;
                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView27 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                if (textView27 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.tab_home_text;
                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView28 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView28 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.tab_profile;
                                                                                                                                                                                                                                                                                                                                                                                                                        TextView textView29 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                        if (textView29 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.tab_settings;
                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView30 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView30 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.text_setupFurnaceTempSetpoint;
                                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView31 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                if (textView31 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.text_setupInfoDragonflySerialNumber;
                                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView32 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView32 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.text_setupInfoHeaterId;
                                                                                                                                                                                                                                                                                                                                                                                                                                        TextView textView33 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                        if (textView33 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.text_setupInfoHeaterProduct;
                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView34 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView34 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.text_setupInfoHeaterProductType;
                                                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView35 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                if (textView35 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.text_setupInfoHeaterSv;
                                                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView36 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView36 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.text_setupInfoModemSv;
                                                                                                                                                                                                                                                                                                                                                                                                                                                        TextView textView37 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (textView37 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.text_setupInfoPanelSv;
                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView38 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView38 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.text_setupPreheaterTempSetpoint;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                TextView textView39 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (textView39 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.text_setupWarmUpTempSetpoint;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    TextView textView40 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (textView40 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.view_preheater_mode;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        LinearLayout linearLayout25 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (linearLayout25 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.warmup_temp_setpoint_decrement_button;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            Button button12 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (button12 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                i = R.id.warmup_temp_setpoint_increment_button;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                Button button13 = (Button) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (button13 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    i = R.id.work_time_hour_picker;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    NumberPicker numberPicker = (NumberPicker) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (numberPicker != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        i = R.id.work_time_minutes_picker;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        NumberPicker numberPicker2 = (NumberPicker) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (numberPicker2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            i = R.id.work_time_text;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            TextView textView41 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (textView41 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                return new NewActivitySetupBinarBinding(relativeLayout2, viewFindChildViewById4, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageButton, imageButton2, imageButton3, imageButton4, imageButton5, imageButton6, imageButton7, imageButton8, imageButton9, imageButton10, button, button2, imageButton11, imageButton12, imageButton13, textView, textView2, imageButton14, editTextWithPrefix, editTextWithPrefix2, linearLayout, button3, button4, button5, button6, button7, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, linearLayout19, linearLayout20, linearLayout21, linearLayout22, linearLayout23, linearLayout24, button8, button9, progressBar, relativeLayout, textView3, relativeLayout2, textView4, textView5, seekBar, seekBar2, seekBar3, blurLayout, textView6, radioButton, textView7, radioButton2, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, textView20, scrollView, textView21, textView22, textView23, textView24, button10, button11, r93, r94, r95, r96, r97, r98, r99, textView25, radioButton3, textView26, radioButton4, radioButton5, radioButton6, textView27, textView28, textView29, textView30, textView31, textView32, textView33, textView34, textView35, textView36, textView37, textView38, textView39, textView40, linearLayout25, button12, button13, numberPicker, numberPicker2, textView41);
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
