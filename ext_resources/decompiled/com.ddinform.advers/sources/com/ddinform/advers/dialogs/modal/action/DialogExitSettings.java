package com.ddinform.advers.dialogs.modal.action;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.ddinform.advers.Control;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DialogExitSettings extends BottomSheetDialogFragment {
    Button actionNo;
    Button actionYes;
    private BlurLayout blurLayout;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_exit_settings, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.settings_bg_blur_view);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_no_btn);
        this.actionNo = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogExitSettings$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m677x9cc0a921(view);
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.modal_dialog_yes_btn);
        this.actionYes = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogExitSettings$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClickExit(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-action-DialogExitSettings, reason: not valid java name */
    /* synthetic */ void m677x9cc0a921(View view) {
        dismiss();
    }

    public void onClickExit(View view) {
        Control.onClickCloseSettings = true;
        Intent intent = new Intent(Intents.INTENT_HEATER_SETUP_SCREEN);
        SharedPreferences sharedPreferences = MyApplication.getAppContext().getSharedPreferences("user", 0);
        if (sharedPreferences.getBoolean(Preferences.KEY_SETTINGS_TO_MAIN, false)) {
            intent.putExtra(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_MAIN, true);
        } else if (sharedPreferences.getBoolean(Preferences.KEY_SETTINGS_TO_TIMERS, false)) {
            intent.putExtra(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_TIMERS, true);
        } else if (sharedPreferences.getBoolean(Preferences.KEY_SETTINGS_TO_DEVICES, false)) {
            intent.putExtra(Intents.INTENT_ACCEPT_EXIT_FROM_SETTINGS_DEVICES, true);
        }
        if (getActivity() == null || getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        requireActivity().sendBroadcast(intent);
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
