package com.ddinform.advers.sheets;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.installation.adapters.InstallationTypeCheckmarkAdapter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InstallationTypeBottomSheet extends BottomSheetDialogFragment {
    private InstallationTypeCheckmarkAdapter adapter;
    private OnItemSelectedListener listener;
    private String selectedInstallationType = "";
    private int selectedInstallationTypePosition = -1;

    public interface OnItemSelectedListener {
        void onItemSelected(String str);
    }

    public void setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        this.listener = onItemSelectedListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        super.onCreateDialog(bundle);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        final List listAsList = Arrays.asList(getResources().getStringArray(R.array.installation_types));
        ListView listView = new ListView(requireContext());
        InstallationTypeCheckmarkAdapter installationTypeCheckmarkAdapter = new InstallationTypeCheckmarkAdapter(requireContext(), listAsList);
        this.adapter = installationTypeCheckmarkAdapter;
        listView.setAdapter((ListAdapter) installationTypeCheckmarkAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.ddinform.advers.sheets.InstallationTypeBottomSheet$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.f$0.m870xc87f5821(listAsList, adapterView, view, i, j);
            }
        });
        ConstraintLayout constraintLayout = new ConstraintLayout(requireContext());
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        Button button = new Button(requireContext());
        button.setTransformationMethod(null);
        button.setText(R.string.auth_installation_back_button_text);
        button.setBackgroundColor(0);
        button.setTextColor(ContextCompat.getColor(requireContext(), R.color.spinner_selected_color));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.InstallationTypeBottomSheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m871xc9b5ab00(view);
            }
        });
        Button button2 = new Button(requireContext());
        button2.setTransformationMethod(null);
        button2.setText(R.string.auth_installation_select_button_text);
        button2.setBackgroundColor(0);
        button2.setTextColor(ContextCompat.getColor(requireContext(), R.color.spinner_selected_color));
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.InstallationTypeBottomSheet$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m872xcaebfddf(view);
            }
        });
        constraintLayout.addView(button);
        constraintLayout.addView(button2);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) button.getLayoutParams();
        layoutParams.startToStart = 0;
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) button2.getLayoutParams();
        layoutParams2.endToEnd = 0;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        linearLayout.setOrientation(1);
        linearLayout.addView(constraintLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(listView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.setBackgroundResource(R.drawable.rounded_dialog);
        bottomSheetDialog.setContentView(linearLayout);
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ddinform.advers.sheets.InstallationTypeBottomSheet$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.m873xcc2250be(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$0$com-ddinform-advers-sheets-InstallationTypeBottomSheet, reason: not valid java name */
    /* synthetic */ void m870xc87f5821(List list, AdapterView adapterView, View view, int i, long j) {
        if (this.listener != null) {
            this.selectedInstallationTypePosition = i;
            this.adapter.setSelectedPosition(i);
            this.selectedInstallationType = (String) list.get(i);
        }
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$1$com-ddinform-advers-sheets-InstallationTypeBottomSheet, reason: not valid java name */
    /* synthetic */ void m871xc9b5ab00(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$2$com-ddinform-advers-sheets-InstallationTypeBottomSheet, reason: not valid java name */
    /* synthetic */ void m872xcaebfddf(View view) {
        OnItemSelectedListener onItemSelectedListener;
        if (!this.selectedInstallationType.isEmpty() && this.selectedInstallationTypePosition != -1 && (onItemSelectedListener = this.listener) != null) {
            onItemSelectedListener.onItemSelected(this.selectedInstallationType);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$3$com-ddinform-advers-sheets-InstallationTypeBottomSheet, reason: not valid java name */
    /* synthetic */ void m873xcc2250be(DialogInterface dialogInterface) {
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.drawable.rounded_dialog);
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.ddinform.advers.sheets.InstallationTypeBottomSheet.1
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(View view, float f) {
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(View view, int i) {
                    if (i == 1) {
                        bottomSheetBehaviorFrom.setState(3);
                    }
                }
            });
            bottomSheetBehaviorFrom.setHideable(false);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }
}
