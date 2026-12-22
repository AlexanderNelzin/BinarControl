package com.ddinform.advers.activities.offline;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.selection.SelectionDeviceActivity;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.ddinform.advers.utils.network.NetworkUtils;

/* JADX INFO: loaded from: classes.dex */
public class NoInternetActivity extends AppCompatActivity {
    boolean isDragonflyModem;
    Button tryAgainButton;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_no_internet);
        this.isDragonflyModem = getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        Button button = (Button) findViewById(R.id.try_connect_again_button);
        this.tryAgainButton = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.offline.NoInternetActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m351x1c748af9(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-offline-NoInternetActivity, reason: not valid java name */
    /* synthetic */ void m351x1c748af9(View view) {
        checkInternetConnection();
    }

    private void checkInternetConnection() {
        Intent intent;
        if (NetworkUtils.isInternetAvailable(this)) {
            if (this.isDragonflyModem) {
                intent = new Intent(this, (Class<?>) MainActivity.class);
                Control.isRecreateDragonflyAfterInternetResumed = true;
            } else {
                intent = new Intent(this, (Class<?>) SelectionDeviceActivity.class);
            }
            startActivity(intent);
            return;
        }
        Toast.makeText(this, R.string.auth_no_internet_again, 0).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.isDragonflyModem) {
            Control.isShowDevicesListOnceOffline = true;
        }
    }
}
