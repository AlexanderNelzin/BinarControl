package com.ddinform.advers.activities.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.extensions.StatusBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class ContactsActivity extends AppCompatActivity {
    boolean isInfiniteScreenPressed;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_contacts);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        ((ImageButton) findViewById(R.id.icon_back)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.profile.ContactsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m352x1be35524(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-profile-ContactsActivity, reason: not valid java name */
    /* synthetic */ void m352x1be35524(View view) {
        finish();
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }
}
