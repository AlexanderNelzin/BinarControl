package com.ddinform.advers.dialogs.modal.action;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.ddinform.advers.MyApplication;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DialogExitTimers extends BottomSheetDialogFragment {
    Button actionNo;
    Button actionYes;
    private BlurLayout blurLayout;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_exit_timers, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(false);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.timers_blur_view);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_no_btn);
        this.actionNo = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogExitTimers$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m678x1b1df64c(view);
            }
        });
        Button button2 = (Button) viewInflate.findViewById(R.id.modal_dialog_yes_btn);
        this.actionYes = button2;
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.action.DialogExitTimers$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onClickExit(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-action-DialogExitTimers, reason: not valid java name */
    /* synthetic */ void m678x1b1df64c(View view) {
        dismiss();
    }

    public void onClickExit(View view) {
        Intent intent = new Intent(Intents.INTENT_HEATER_TIMERS_SCREEN);
        intent.putExtra(Intents.INTENT_ACCEPT_EXIT_FROM_EDIT_TIMERS, true);
        MyApplication.getAppContext().sendBroadcast(intent);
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
        return R.style.DefaultBackgroundDialogTheme;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }
}
