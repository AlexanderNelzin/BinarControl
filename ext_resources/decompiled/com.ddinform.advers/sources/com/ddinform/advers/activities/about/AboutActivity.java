package com.ddinform.advers.activities.about;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.BuildConfig;
import com.ddinform.advers.R;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;

/* JADX INFO: loaded from: classes.dex */
public class AboutActivity extends AppCompatActivity {
    public static final String TAG = "AboutActivity";
    TextView appVersion;
    TextView backBtn;
    ImageView chevronBack;
    LinearLayout linearTelegramBot;
    TextView privacyPolicy;
    TextView supportLinkText;
    TextView techSupportText;
    TextView telegramBotLinkText;
    TextView websiteLinkText;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_app_about);
        this.backBtn = (TextView) findViewById(R.id.about_btn_cancel);
        this.privacyPolicy = (TextView) findViewById(R.id.about_privacy_policy);
        this.chevronBack = (ImageView) findViewById(R.id.chevron_back);
        this.linearTelegramBot = (LinearLayout) findViewById(R.id.linear_telegram_bot);
        this.telegramBotLinkText = (TextView) findViewById(R.id.text_telegram_bot_link);
        this.supportLinkText = (TextView) findViewById(R.id.text_link_support_email);
        this.websiteLinkText = (TextView) findViewById(R.id.text_link_website);
        if (getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false)) {
            this.linearTelegramBot.setVisibility(0);
        } else {
            this.linearTelegramBot.setVisibility(8);
        }
        this.supportLinkText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m299x40219bbe(view);
            }
        });
        this.websiteLinkText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m300x6dfa361d(view);
            }
        });
        this.privacyPolicy.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m301x9bd2d07c(view);
            }
        });
        this.telegramBotLinkText.setText(URL.LINK.equals("rds2.advers.ru") ? "@adversmodembot" : "@modemadversbot");
        this.telegramBotLinkText.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m302xc9ab6adb(view);
            }
        });
        TextView textView = (TextView) findViewById(R.id.tech_support_text);
        this.techSupportText = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m303xf784053a(view);
            }
        });
        TextView textView2 = (TextView) findViewById(R.id.about_app_version);
        this.appVersion = textView2;
        textView2.setText(BuildConfig.VERSION_NAME);
        this.backBtn.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m304x255c9f99(view);
            }
        });
        this.chevronBack.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.activities.about.AboutActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m305x533539f8(view);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m299x40219bbe(View view) {
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:support@advers.ru"));
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"support@advers.ru"});
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m300x6dfa361d(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://advers.ru/")));
    }

    /* JADX INFO: renamed from: lambda$onCreate$2$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m301x9bd2d07c(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://advers.ru/storage/app/media/certificate/privacy_policy.pdf")));
    }

    /* JADX INFO: renamed from: lambda$onCreate$3$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m302xc9ab6adb(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://t.me/".concat(URL.LINK.equals("rds2.advers.ru") ? "adversmodembot" : "modemadversbot"))));
    }

    /* JADX INFO: renamed from: lambda$onCreate$4$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m303xf784053a(View view) {
        Intent intent = new Intent(this, (Class<?>) WebBrowserActivity.class);
        intent.putExtra("url", "https://support.redheadone.ru/test123456790.html");
        startActivity(intent);
    }

    /* JADX INFO: renamed from: lambda$onCreate$5$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m304x255c9f99(View view) {
        finish();
    }

    /* JADX INFO: renamed from: lambda$onCreate$6$com-ddinform-advers-activities-about-AboutActivity, reason: not valid java name */
    /* synthetic */ void m305x533539f8(View view) {
        finish();
    }
}
