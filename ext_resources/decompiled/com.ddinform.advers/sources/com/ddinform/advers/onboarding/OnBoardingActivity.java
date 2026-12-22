package com.ddinform.advers.onboarding;

import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class OnBoardingActivity extends AppCompatActivity {
    public static final int BLUETOOTH_REQ_CODE = 1;
    private static String[] PERMISSIONS_LOCATION = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_PRIVILEGED"};
    private static final String TAG = "OnBoardingActivity";
    BluetoothAdapter bluetoothAdapter;
    private Button btnGetStarted;
    private ImageView[] dots;
    private int dotsCount;
    boolean isFirstLaunch;
    private OnBoardAdapter mAdapter;
    private ViewPager onBoardPager;
    private LinearLayout paderIndicator;
    View view;
    int previous_pos = 0;
    ArrayList<OnBoardItem> onBoardItems = new ArrayList<>();

    public void handler() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.black));
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.black));
        setRequestedOrientation(1);
        setContentView(R.layout.activity_on_boarding);
        this.btnGetStarted = (Button) findViewById(R.id.btn_get_started);
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.onBoardPager = (ViewPager) findViewById(R.id.pager_introduction);
        this.paderIndicator = (LinearLayout) findViewById(R.id.viewPagerCountDots);
        loadData();
        OnBoardAdapter onBoardAdapter = new OnBoardAdapter(this, this.onBoardItems);
        this.mAdapter = onBoardAdapter;
        this.onBoardPager.setAdapter(onBoardAdapter);
        this.onBoardPager.setCurrentItem(0);
        this.onBoardPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.ddinform.advers.onboarding.OnBoardingActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                for (int i2 = 0; i2 < OnBoardingActivity.this.dotsCount; i2++) {
                    OnBoardingActivity.this.dots[i2].setImageDrawable(ContextCompat.getDrawable(OnBoardingActivity.this, R.drawable.non_selected_item_dot));
                }
                OnBoardingActivity.this.dots[i].setImageDrawable(ContextCompat.getDrawable(OnBoardingActivity.this, R.drawable.selected_item_dot));
                int i3 = i + 1;
                if (i3 != OnBoardingActivity.this.dotsCount || OnBoardingActivity.this.previous_pos != OnBoardingActivity.this.dotsCount - 1) {
                    if (i3 == OnBoardingActivity.this.dotsCount - 1 && OnBoardingActivity.this.previous_pos == OnBoardingActivity.this.dotsCount) {
                        OnBoardingActivity.this.hideAnimation();
                    }
                } else {
                    OnBoardingActivity.this.showAnimation();
                }
                OnBoardingActivity.this.previous_pos = i3;
            }
        });
        this.btnGetStarted.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.onboarding.OnBoardingActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m701xb94184fa(view);
            }
        });
        setUiPageViewController();
        if (checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(R.string.location_permission_title);
            builder.setMessage(R.string.location_permission_message);
            builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.ddinform.advers.onboarding.OnBoardingActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m702xfccca2bb(dialogInterface, i);
                }
            });
            builder.show();
        }
    }

    /* JADX INFO: renamed from: lambda$onCreate$0$com-ddinform-advers-onboarding-OnBoardingActivity, reason: not valid java name */
    /* synthetic */ void m701xb94184fa(View view) {
        onClickMain(this.view);
    }

    /* JADX INFO: renamed from: lambda$onCreate$1$com-ddinform-advers-onboarding-OnBoardingActivity, reason: not valid java name */
    /* synthetic */ void m702xfccca2bb(DialogInterface dialogInterface, int i) {
        checkPermissions();
    }

    public void loadData() {
        int[] iArr = {R.string.ob_header1, R.string.ob_header2, R.string.ob_header3};
        int[] iArr2 = {R.string.ob_desc1, R.string.ob_desc2, R.string.ob_desc3};
        int[] iArr3 = {R.drawable.ble_icon_vector, R.drawable.vector_active_gsm_icon, R.drawable.swipe_to_search_vector};
        for (int i = 0; i < 3; i++) {
            OnBoardItem onBoardItem = new OnBoardItem();
            onBoardItem.setImageID(iArr3[i]);
            onBoardItem.setTitle(getResources().getString(iArr[i]));
            onBoardItem.setDescription(getResources().getString(iArr2[i]));
            this.onBoardItems.add(onBoardItem);
        }
    }

    public void showAnimation() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_up_anim);
        this.btnGetStarted.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.ddinform.advers.onboarding.OnBoardingActivity.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                OnBoardingActivity.this.btnGetStarted.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnBoardingActivity.this.btnGetStarted.clearAnimation();
            }
        });
    }

    public void hideAnimation() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.slide_down_anim);
        this.btnGetStarted.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.ddinform.advers.onboarding.OnBoardingActivity.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnBoardingActivity.this.btnGetStarted.clearAnimation();
                OnBoardingActivity.this.btnGetStarted.setVisibility(8);
            }
        });
    }

    private void setUiPageViewController() {
        int count = this.mAdapter.getCount();
        this.dotsCount = count;
        this.dots = new ImageView[count];
        for (int i = 0; i < this.dotsCount; i++) {
            this.dots[i] = new ImageView(this);
            this.dots[i].setImageDrawable(ContextCompat.getDrawable(this, R.drawable.non_selected_item_dot));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(6, 0, 6, 0);
            this.paderIndicator.addView(this.dots[i], layoutParams);
        }
        this.dots[0].setImageDrawable(ContextCompat.getDrawable(this, R.drawable.selected_item_dot));
    }

    public void onClickMain(View view) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        Control.onBoardingFinished = true;
        intent.putExtra(Intents.INTENT_FIRST_LAUNCH, this.isFirstLaunch);
        startActivity(intent);
    }

    public void checkPermissions() {
        int iCheckSelfPermission = ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN");
        int iCheckSelfPermission2 = ActivityCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT");
        int iCheckSelfPermission3 = ActivityCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION");
        if (iCheckSelfPermission != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission2 != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        } else if (iCheckSelfPermission3 != 0) {
            ActivityCompat.requestPermissions(this, PERMISSIONS_LOCATION, 1);
        }
    }
}
