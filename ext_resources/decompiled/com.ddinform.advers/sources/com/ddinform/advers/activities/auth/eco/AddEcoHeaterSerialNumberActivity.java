package com.ddinform.advers.activities.auth.eco;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AddEcoHeaterSerialNumberActivity extends AppCompatActivity {
    public static final String TAG = "AddEcoHeaterSerialNumberActivity";
    public TextView actionEnterCancel;
    public Button actionEnterDone;
    public LinearLayout authAddSerialNumberCard;
    public EditText editSerialNumber;
    public LinearLayout linearAddSerialNumber;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_add_eco_heater_serial_number);
        this.linearAddSerialNumber = (LinearLayout) findViewById(R.id.linear_enter_serial_number);
        this.authAddSerialNumberCard = (LinearLayout) findViewById(R.id.enter_serial_number_card);
        this.actionEnterDone = (Button) findViewById(R.id.btn_enter_serial_number_done);
        this.actionEnterCancel = (TextView) findViewById(R.id.btn_enter_serial_number_cancel);
        EditText editText = (EditText) findViewById(R.id.edit_serial_number);
        this.editSerialNumber = editText;
        editText.addTextChangedListener(new TextWatcher() { // from class: com.ddinform.advers.activities.auth.eco.AddEcoHeaterSerialNumberActivity.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                try {
                    if (charSequence.length() < 10) {
                        AddEcoHeaterSerialNumberActivity.this.actionEnterDone.setClickable(false);
                        AddEcoHeaterSerialNumberActivity.this.actionEnterDone.setAlpha(0.3f);
                    } else if (charSequence.length() >= 10) {
                        AddEcoHeaterSerialNumberActivity.this.actionEnterDone.setClickable(true);
                        AddEcoHeaterSerialNumberActivity.this.actionEnterDone.setAlpha(1.0f);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        viewInputIdHeater();
    }

    public void viewInputIdHeater() {
        LinearLayout linearLayout = this.linearAddSerialNumber;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        EditText editText = this.editSerialNumber;
        if (editText != null) {
            editText.requestFocus();
        }
        ((Window) Objects.requireNonNull(getWindow())).setSoftInputMode(16);
        Button button = this.actionEnterDone;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.eco.AddEcoHeaterSerialNumberActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m325xc6d22c94(view);
                }
            });
        }
        TextView textView = this.actionEnterCancel;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.auth.eco.AddEcoHeaterSerialNumberActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m326xe14325b3(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$viewInputIdHeater$0$com-ddinform-advers-activities-auth-eco-AddEcoHeaterSerialNumberActivity, reason: not valid java name */
    /* synthetic */ void m325xc6d22c94(View view) {
        if (this.editSerialNumber.getText().length() != 0) {
            if (this.editSerialNumber.getText().length() >= 10 && this.editSerialNumber.getText().length() <= 12) {
                this.editSerialNumber.clearFocus();
                this.editSerialNumber.getText().toString();
                Control.globalEcoSerialNumber = this.editSerialNumber.getText().toString();
                View currentFocus = getCurrentFocus();
                if (currentFocus != null) {
                    ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
                Toast.makeText(getApplicationContext(), R.string.toast_serial_number_added, 0).show();
                Control.isHeaterSerialNumberChanged = true;
                Control.isNewIdConnection = true;
                Control.isHideAuthBackground = false;
                Control.isGoingAuth = true;
                Control.serverAuthPhoneCode = 0;
                Control.currentUserPhone = "0";
                SharedPreferences sharedPreferences = getSharedPreferences("user", 0);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(Preferences.KEY_CURRENT_PHONE, "0");
                editorEdit.putString(Preferences.KEY_USER_PIN, "0");
                editorEdit.putBoolean(Preferences.KEY_SEND_HEADER, false);
                editorEdit.apply();
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putBoolean(Preferences.KEY_ADDING_ECO, true);
                editorEdit2.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, true);
                editorEdit2.apply();
                Control.globalSelectedIdDevice = this.editSerialNumber.getText().toString();
                SharedPreferences.Editor editorEdit3 = getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
                editorEdit3.putString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
                editorEdit3.apply();
                Intent intent = new Intent(this, (Class<?>) MainActivity.class);
                intent.putExtra(Intents.INTENT_ADD_ECO_DEVICE, true);
                intent.putExtra(Intents.INTENT_ECO_ID_DEVICE, this.editSerialNumber.getText().toString());
                startActivity(intent);
                return;
            }
            Toast.makeText(getApplicationContext(), R.string.toast_invalid_format_serial_number, 0).show();
            return;
        }
        Toast.makeText(getApplicationContext(), R.string.toast_enter_serial_number, 0).show();
    }

    /* JADX INFO: renamed from: lambda$viewInputIdHeater$1$com-ddinform-advers-activities-auth-eco-AddEcoHeaterSerialNumberActivity, reason: not valid java name */
    /* synthetic */ void m326xe14325b3(View view) {
        startActivity(new Intent(this, (Class<?>) SelectionDeviceActivity.class));
        Control.isAddNewDevice = true;
        Control.isHideAuthBackground = false;
        EditText editText = this.editSerialNumber;
        if (editText != null) {
            editText.setText("");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.editSerialNumber.setText("");
    }
}
