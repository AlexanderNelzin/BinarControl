package com.ddinform.advers.dialogs.modal.update;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public class DragonFlyNewModemVersionDialog extends BottomSheetDialogFragment {
    public static final String TAG = "DialogNewModemVersion";
    public Button actionCancel;
    public Button actionDone;
    private BlurLayout blurLayout;
    ImageView cancelTopLine;
    TextView updateMessageText;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_dragonfly_new_modem_version, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(Control.isDragonflyUpdateCancellable);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.main_bg_blur_view);
        TextView textView = (TextView) viewInflate.findViewById(R.id.dragonfly_update_dialog_message);
        this.updateMessageText = textView;
        if (textView != null) {
            if (Control.isDragonflyUpdateCancellable) {
                this.updateMessageText.setText(R.string.dialog_update_modem_message_optional);
            } else {
                this.updateMessageText.setText(R.string.dialog_update_modem_message_force);
            }
        }
        this.cancelTopLine = (ImageView) viewInflate.findViewById(R.id.modem_update_cancel_line);
        if (Control.isDragonflyUpdateCancellable) {
            this.cancelTopLine.setVisibility(0);
        } else {
            this.cancelTopLine.setVisibility(8);
        }
        this.actionDone = (Button) viewInflate.findViewById(R.id.btn_done);
        this.actionCancel = (Button) viewInflate.findViewById(R.id.btn_cancel);
        this.actionDone.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.update.DragonFlyNewModemVersionDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m699x914534db(view);
            }
        });
        if (Control.isDragonflyUpdateCancellable) {
            this.actionCancel.setVisibility(0);
        } else {
            this.actionCancel.setVisibility(8);
        }
        this.actionCancel.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.update.DragonFlyNewModemVersionDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m700x58511bdc(view);
            }
        });
        return viewInflate;
    }

    /* JADX INFO: renamed from: lambda$onCreateView$0$com-ddinform-advers-dialogs-modal-update-DragonFlyNewModemVersionDialog, reason: not valid java name */
    /* synthetic */ void m699x914534db(View view) {
        getDragonflyUpdate();
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_DRAGONFLY_START_RESULT_SCREEN, true);
        if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            requireActivity().sendBroadcast(intent);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateView$1$com-ddinform-advers-dialogs-modal-update-DragonFlyNewModemVersionDialog, reason: not valid java name */
    /* synthetic */ void m700x58511bdc(View view) {
        Control.isShowDragonflyModemUpdate = false;
        dismiss();
    }

    private void getDragonflyUpdate() {
        new HelperHttp(requireActivity(), "", "", "", null).getDragonflyUpdateRequest(URL.DRAGONFLY_UPDATE);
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
