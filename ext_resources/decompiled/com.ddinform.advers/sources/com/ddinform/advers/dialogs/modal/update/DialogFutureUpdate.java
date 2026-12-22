package com.ddinform.advers.dialogs.modal.update;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DialogFutureUpdate extends BottomSheetDialogFragment {
    private BlurLayout blurLayout;
    Button modalButton;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_future_update, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        Button button = (Button) viewInflate.findViewById(R.id.modal_dialog_future_ok);
        this.modalButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.update.DialogFutureUpdate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m698xbb3300b9(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-update-DialogFutureUpdate, reason: not valid java name */
    /* synthetic */ void m698xbb3300b9(View view) {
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
}
