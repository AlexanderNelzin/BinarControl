package com.ddinform.advers.dialogs.modal.auth;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.dialogs.modal.dragonfly.NoDragonflyHeaterSerialNumberDialog;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.blur.BlurLayout;
import com.ddinform.advers.utils.domain.Intents;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AddManualDragonflySerialNumberDialog extends BottomSheetDialogFragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog";
    private static final String TAG = "AddManualDragonflySerialNumberDialog";
    public TextView actionEnterCancel;
    public ImageView actionEnterCancelChevron;
    public Button actionEnterDone;
    public LinearLayout authAddModemSerialNumberCard;
    private BlurLayout blurLayout;
    BroadcastReceiver br;
    public EditText editModemSerialNumber;
    boolean isDismissManualDialog = false;
    public LinearLayout linearAddModemSerialNumber;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_add_manual_dragonfly_serial_number, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        this.blurLayout = (BlurLayout) requireActivity().findViewById(R.id.scan_bg_blur_view);
        this.linearAddModemSerialNumber = (LinearLayout) viewInflate.findViewById(R.id.linear_enter_dragonfly_serial_number);
        this.authAddModemSerialNumberCard = (LinearLayout) viewInflate.findViewById(R.id.enter_dragonfly_serial_number_card);
        this.actionEnterDone = (Button) viewInflate.findViewById(R.id.btn_enter_dragonfly_serial_number_done);
        this.actionEnterCancel = (TextView) viewInflate.findViewById(R.id.btn_enter_dragonfly_serial_number_cancel);
        this.actionEnterCancelChevron = (ImageView) viewInflate.findViewById(R.id.dialog_chevron_back);
        EditText editText = (EditText) viewInflate.findViewById(R.id.edit_dragonfly_serial_number);
        this.editModemSerialNumber = editText;
        editText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    if (charSequence.length() < 12) {
                        AddManualDragonflySerialNumberDialog.this.actionEnterDone.setClickable(false);
                        AddManualDragonflySerialNumberDialog.this.actionEnterDone.setAlpha(0.3f);
                    } else if (charSequence.length() == 12) {
                        AddManualDragonflySerialNumberDialog.this.actionEnterDone.setClickable(true);
                        AddManualDragonflySerialNumberDialog.this.actionEnterDone.setAlpha(1.0f);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        viewInputIdModem();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.BlurBackgroundDialogTheme;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setBroadcast();
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras == null || !AddManualDragonflySerialNumberDialog.this.isAdded() || AddManualDragonflySerialNumberDialog.this.getActivity() == null) {
                    return;
                }
                String string = extras.getString(Intents.INTENT_HEAD_SESSION, null);
                if (string != null) {
                    AddManualDragonflySerialNumberDialog.this.parsingDragonFlyConnectAnswer(string);
                }
                if (extras.getString(Intents.INTENT_HEAD_SESSION_NO_SERIAL_NUMBER, null) != null) {
                    NoDragonflyHeaterSerialNumberDialog noDragonflyHeaterSerialNumberDialog = new NoDragonflyHeaterSerialNumberDialog();
                    if (AddManualDragonflySerialNumberDialog.this.getActivity() != null && !AddManualDragonflySerialNumberDialog.this.getActivity().isFinishing() && !AddManualDragonflySerialNumberDialog.this.getActivity().isDestroyed()) {
                        AddManualDragonflySerialNumberDialog addManualDragonflySerialNumberDialog = AddManualDragonflySerialNumberDialog.this;
                        addManualDragonflySerialNumberDialog.viewAuthManualBottomSheetDialog(addManualDragonflySerialNumberDialog.requireActivity().getSupportFragmentManager(), noDragonflyHeaterSerialNumberDialog, "NoDragonflyHeaterSerialNumberDialog");
                    }
                    if (AddManualDragonflySerialNumberDialog.this.isDismissManualDialog) {
                        AddManualDragonflySerialNumberDialog.this.dismiss();
                    }
                }
                if (extras.getBoolean(Intents.INTENT_USER_SERVICE_DRAGONFLY_MODEM_ACCEPT_FROM_DIALOG, false)) {
                    DragonflyAcceptConnectionDialog dragonflyAcceptConnectionDialog = new DragonflyAcceptConnectionDialog();
                    if (AddManualDragonflySerialNumberDialog.this.getActivity() != null && !AddManualDragonflySerialNumberDialog.this.getActivity().isFinishing() && !AddManualDragonflySerialNumberDialog.this.getActivity().isDestroyed()) {
                        AddManualDragonflySerialNumberDialog addManualDragonflySerialNumberDialog2 = AddManualDragonflySerialNumberDialog.this;
                        addManualDragonflySerialNumberDialog2.viewAuthManualBottomSheetDialog(addManualDragonflySerialNumberDialog2.requireActivity().getSupportFragmentManager(), dragonflyAcceptConnectionDialog, "DragonflyAcceptConnectionDialog");
                    }
                    if (AddManualDragonflySerialNumberDialog.this.isDismissManualDialog) {
                        AddManualDragonflySerialNumberDialog.this.dismiss();
                    }
                }
                if (extras.getBoolean(Intents.INTENT_BACK_TO_SELECTION, false)) {
                    AddManualDragonflySerialNumberDialog.this.comeBackToSelection();
                }
                if (extras.getBoolean(Intents.INTENT_DRAGONFLY_MODEM_WAIT_CONNECTION_OVER, false)) {
                    AddManualDragonflySerialNumberDialog.this.comeBackToSelection();
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(Intents.INTENT_DRAGONFLY_ENTER_CODE);
        if (Build.VERSION.SDK_INT >= 34) {
            requireActivity().registerReceiver(this.br, intentFilter, 2);
        } else {
            requireActivity().registerReceiver(this.br, intentFilter);
        }
    }

    public void parsingDragonFlyConnectAnswer(String str) {
        if (Control.serverAuthHeadSessionCode == 200 && !Control.globalHeadSessionIsService) {
            DragonflyAcceptConnectionDialog dragonflyAcceptConnectionDialog = new DragonflyAcceptConnectionDialog();
            if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
                viewAuthManualBottomSheetDialog(requireActivity().getSupportFragmentManager(), dragonflyAcceptConnectionDialog, "DragonflyAcceptConnectionDialog");
            }
            if (this.isDismissManualDialog) {
                dismiss();
            }
            Control.isNewIdConnection = true;
            Control.isHideAuthBackground = false;
            Control.isGoingAuth = true;
            Control.isAddDeviceOnce = true;
            return;
        }
        if (Control.serverAuthHeadSessionCode == 409) {
            DragonflyModemNotConnectedDialog dragonflyModemNotConnectedDialog = new DragonflyModemNotConnectedDialog();
            if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
                viewAuthManualBottomSheetDialog(requireActivity().getSupportFragmentManager(), dragonflyModemNotConnectedDialog, "DragonflyModemNotConnectedDialog");
            }
            if (this.isDismissManualDialog) {
                dismiss();
            }
        }
    }

    public void viewAuthManualBottomSheetDialog(final FragmentManager fragmentManager, final DialogFragment dialogFragment, final String str) {
        if (fragmentManager == null || dialogFragment == null) {
            return;
        }
        try {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            if (fragmentManager.isStateSaved()) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m681xb2cc2873(fragmentManager, dialogFragment, str);
                    }
                });
                return;
            }
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag(str);
                if (fragmentFindFragmentByTag2 != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                }
                fragmentTransactionBeginTransaction.addToBackStack(null);
                dialogFragment.show(fragmentTransactionBeginTransaction, str);
                this.isDismissManualDialog = true;
            }
        } catch (Exception e) {
            Log.e("DialogUtils", "Error showing dialog: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: lambda$viewAuthManualBottomSheetDialog$0$com-ddinform-advers-dialogs-modal-auth-AddManualDragonflySerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m681xb2cc2873(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        if (fragmentManager.isDestroyed() || fragmentManager.isStateSaved()) {
            return;
        }
        viewAuthManualBottomSheetDialog(fragmentManager, dialogFragment, str);
    }

    public void viewInputIdModem() {
        LinearLayout linearLayout = this.linearAddModemSerialNumber;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        EditText editText = this.editModemSerialNumber;
        if (editText != null) {
            editText.requestFocus();
        }
        ((Window) Objects.requireNonNull(((Dialog) Objects.requireNonNull(getDialog())).getWindow())).setSoftInputMode(16);
        Button button = this.actionEnterDone;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m682x3603722f(view);
                }
            });
        }
        TextView textView = this.actionEnterCancel;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m683x36d1f0b0(view);
                }
            });
        }
        ImageView imageView = this.actionEnterCancelChevron;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.dialogs.modal.auth.AddManualDragonflySerialNumberDialog$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m684x37a06f31(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$viewInputIdModem$1$com-ddinform-advers-dialogs-modal-auth-AddManualDragonflySerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m682x3603722f(View view) {
        if (this.editModemSerialNumber.getText().length() != 0) {
            if (this.editModemSerialNumber.getText().length() == 12) {
                this.editModemSerialNumber.clearFocus();
                Control.globalDragonflySerialNumber = this.editModemSerialNumber.getText().toString();
                new HelperHttp(requireActivity(), BROADCAST_ACTION, Intents.INTENT_HEAD_SESSION_ENDPOINT, Intents.INTENT_HEAD_SESSION_ENDPOINT, null).headModemSerialNumberRequest(URL.HEAD_SESSION);
                View currentFocus = requireActivity().getCurrentFocus();
                if (currentFocus != null) {
                    ((InputMethodManager) requireActivity().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
                Control.isNewIdConnection = true;
                Control.isHideAuthBackground = false;
                Control.isGoingAuth = true;
                Control.isAddDeviceOnce = true;
                return;
            }
            Toast.makeText(requireActivity(), R.string.toast_invalid_format_serial_number, 0).show();
            return;
        }
        Toast.makeText(requireActivity(), R.string.toast_enter_serial_number, 0).show();
    }

    /* JADX INFO: renamed from: lambda$viewInputIdModem$2$com-ddinform-advers-dialogs-modal-auth-AddManualDragonflySerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m683x36d1f0b0(View view) {
        Control.isAddNewDevice = true;
        Control.isHideAuthBackground = false;
        EditText editText = this.editModemSerialNumber;
        if (editText != null) {
            editText.setText("");
        }
        dismiss();
    }

    /* JADX INFO: renamed from: lambda$viewInputIdModem$3$com-ddinform-advers-dialogs-modal-auth-AddManualDragonflySerialNumberDialog, reason: not valid java name */
    /* synthetic */ void m684x37a06f31(View view) {
        Control.isAddNewDevice = true;
        Control.isHideAuthBackground = false;
        EditText editText = this.editModemSerialNumber;
        if (editText != null) {
            editText.setText("");
        }
        dismiss();
    }

    public void comeBackToSelection() {
        if (getActivity() == null || getActivity().isFinishing() || getActivity().isDestroyed()) {
            return;
        }
        startActivity(new Intent(requireActivity(), (Class<?>) SelectionDeviceActivity.class));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        setBroadcast();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BlurLayout blurLayout = this.blurLayout;
        if (blurLayout != null) {
            blurLayout.setVisibility(8);
        }
        if (this.br != null && getActivity() != null) {
            try {
                getActivity().unregisterReceiver(this.br);
            } catch (IllegalArgumentException e) {
                Log.w(TAG, "Receiver already unregistered: " + e.getMessage());
            }
        }
        Intent intent = new Intent(Intents.INTENT_MODEM_NOT_CONNECTED_DIALOG);
        intent.putExtra(Intents.INTENT_MODEM_CLOSE_NOT_CONNECTED_MODEM_DIALOG, true);
        if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            requireActivity().sendBroadcast(intent);
        }
        Intent intent2 = new Intent(Intents.INTENT_MODEM_CLOSE_WARNING_DENIED_ACCEPT);
        intent2.putExtra(Intents.INTENT_MODEM_CLOSE_WARNING_DENIED_DIALOG, true);
        if (getActivity() != null && !getActivity().isFinishing() && !getActivity().isDestroyed()) {
            requireActivity().sendBroadcast(intent2);
        }
        Control.serverAuthHeadSessionCode = 0;
        Control.serverAuthHeadSessionWithFKCode = 0;
        Control.globalHeadSessionToken = "0";
        Control.globalOpenAcceptDialogOnce = true;
        Control.globalHeadSessionDenied = false;
    }
}
