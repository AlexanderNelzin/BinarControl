package com.ddinform.advers.dialogs.modal.action;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.ddinform.advers.Control;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DialogResetSettings extends BottomSheetDialogFragment {
    private static final String TAG = "DialogResetSettings";
    Button actionNo;
    Button actionYes;
    private BlurLayout blurLayout;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_reset_settings, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.settings_bg_blur_view);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_no_btn);
        this.actionNo = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogResetSettings$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m679xbc8668d2(view);
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.modal_dialog_yes_btn);
        this.actionYes = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogResetSettings$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClickResetSettings(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-action-DialogResetSettings, reason: not valid java name */
    /* synthetic */ void m679xbc8668d2(View view) {
        dismiss();
    }

    public void onClickResetSettings(View view) {
        Control.onClickCloseSettings = true;
        Control.isResetSettings = true;
        resetServerSettings();
        resetSettingsVariables();
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BlurLayout blurLayout = this.blurLayout;
        if (blurLayout != null) {
            blurLayout.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    public void resetServerSettings() {
        HelperHttp helperHttp = new HelperHttp(MyApplication.getAppContext(), Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_SETTINGS_ENDPOINT, "parameters", null);
        JSONObject jSONObject = new JSONObject();
        Log.i(TAG, "RESET JSON: " + jSONObject);
        helperHttp.resetSettingsRequest(1, URL.SETTINGS, jSONObject);
    }

    public void resetSettingsVariables() {
        Intent intent = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        intent.putExtra(Intents.INTENT_RESET_SETTINGS_VARIABLES, true);
        MyApplication.getAppContext().sendBroadcast(intent);
    }
}
