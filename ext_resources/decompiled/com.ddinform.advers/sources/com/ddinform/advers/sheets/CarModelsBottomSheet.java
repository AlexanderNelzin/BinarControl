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
import com.ddinform.advers.activities.installation.adapters.InstallationCarModelCheckmarkAdapter;
import com.ddinform.advers.activities.installation.model.CarModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CarModelsBottomSheet extends BottomSheetDialogFragment {
    private InstallationCarModelCheckmarkAdapter adapter;
    private OnItemSelectedListener listener;
    private String selectedModelLabel = "";
    private int selectedModelValue = -1;
    List<CarModel> vehicleCarModels;

    public interface OnItemSelectedListener {
        void onItemSelected(String str, int i);
    }

    public void setOnItemSelectedListener(OnItemSelectedListener onItemSelectedListener) {
        this.listener = onItemSelectedListener;
    }

    public CarModelsBottomSheet() {
    }

    public CarModelsBottomSheet(List<CarModel> list) {
        this.vehicleCarModels = list;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        super.onCreateDialog(bundle);
        if (this.vehicleCarModels == null) {
            this.vehicleCarModels = new ArrayList();
        }
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        ListView listView = new ListView(requireContext());
        InstallationCarModelCheckmarkAdapter installationCarModelCheckmarkAdapter = new InstallationCarModelCheckmarkAdapter(requireContext(), this.vehicleCarModels);
        this.adapter = installationCarModelCheckmarkAdapter;
        listView.setAdapter((ListAdapter) installationCarModelCheckmarkAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.ddinform.advers.sheets.CarModelsBottomSheet$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.f$0.m858x33119775(adapterView, view, i, j);
            }
        });
        ConstraintLayout constraintLayout = new ConstraintLayout(requireContext());
        constraintLayout.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        Button button = new Button(requireContext());
        button.setTransformationMethod(null);
        button.setText(R.string.auth_installation_back_button_text);
        button.setBackgroundColor(0);
        button.setTextColor(ContextCompat.getColor(requireContext(), R.color.spinner_selected_color));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.CarModelsBottomSheet$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m859x329b3176(view);
            }
        });
        Button button2 = new Button(requireContext());
        button2.setTransformationMethod(null);
        button2.setText(R.string.auth_installation_select_button_text);
        button2.setBackgroundColor(0);
        button2.setTextColor(ContextCompat.getColor(requireContext(), R.color.spinner_selected_color));
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.CarModelsBottomSheet$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m860x3224cb77(view);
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
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ddinform.advers.sheets.CarModelsBottomSheet$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.m861x31ae6578(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$0$com-ddinform-advers-sheets-CarModelsBottomSheet, reason: not valid java name */
    /* synthetic */ void m858x33119775(AdapterView adapterView, View view, int i, long j) {
        if (this.listener != null) {
            this.adapter.setSelectedPosition(i);
            this.selectedModelLabel = this.vehicleCarModels.get(i).getLabel();
            this.selectedModelValue = this.vehicleCarModels.get(i).getValue();
        }
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$1$com-ddinform-advers-sheets-CarModelsBottomSheet, reason: not valid java name */
    /* synthetic */ void m859x329b3176(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$2$com-ddinform-advers-sheets-CarModelsBottomSheet, reason: not valid java name */
    /* synthetic */ void m860x3224cb77(View view) {
        int i;
        OnItemSelectedListener onItemSelectedListener;
        if (!this.selectedModelLabel.isEmpty() && (i = this.selectedModelValue) != -1 && (onItemSelectedListener = this.listener) != null) {
            onItemSelectedListener.onItemSelected(this.selectedModelLabel, i);
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$onCreateDialog$3$com-ddinform-advers-sheets-CarModelsBottomSheet, reason: not valid java name */
    /* synthetic */ void m861x31ae6578(DialogInterface dialogInterface) {
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.drawable.rounded_dialog);
            final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setPeekHeight(600);
            bottomSheetBehaviorFrom.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.ddinform.advers.sheets.CarModelsBottomSheet.1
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.RoundedCornersDialog;
    }
}
