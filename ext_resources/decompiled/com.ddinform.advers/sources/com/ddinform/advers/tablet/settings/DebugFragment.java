package com.ddinform.advers.tablet.settings;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;

/* JADX INFO: loaded from: classes.dex */
public class DebugFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.settings.DebugFragment";
    private static final String TAG = "DebugFragment";
    public static boolean isAction;
    Activity activity;
    BroadcastReceiver br;
    String debugName;
    long debugVal;
    View rootView;
    int typeDevice;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_debug, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.typeDevice = arguments.getInt(Intents.INTENT_TYPE_DEVICE, 0);
        }
        Log.e(TAG, "DEBUG TYPE DEVICE: " + this.typeDevice);
        setBroadcast();
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.typeDevice = arguments.getInt(Intents.INTENT_TYPE_DEVICE);
        }
        ((ImageButton) this.rootView.findViewById(R.id.icon_back_fragment_debug)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m902x5ceff7cd(view2);
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.btn_read_fragment_debug);
        TextView textView2 = (TextView) view.findViewById(R.id.btn_write_fragment_debug);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m903xa07b158e(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m904xe406334f(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m902x5ceff7cd(View view) {
        onClickCancel();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m903xa07b158e(View view) {
        onClickRead();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m904xe406334f(View view) {
        onClickWrite();
    }

    public DebugFragment(Activity activity) {
        this.activity = activity;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.tablet.settings.DebugFragment.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Log.i(DebugFragment.TAG, "Answer... debug_name=" + extras.getString("debug_name"));
                    Log.i(DebugFragment.TAG, "Answer... debug_val=" + extras.getLong("debug_val"));
                    DebugFragment.this.debugName = extras.getString("debug_name");
                    DebugFragment.this.debugVal = extras.getLong("debug_val");
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            this.activity.registerReceiver(this.br, intentFilter, 2);
        } else {
            this.activity.registerReceiver(this.br, intentFilter);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            this.activity.unregisterReceiver(broadcastReceiver);
        }
        getActivity().getSupportFragmentManager().beginTransaction().remove(this).commit();
    }

    public void onClickRead() {
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m900xedbf514b();
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$onClickRead$3$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m900xedbf514b() {
        getSetup("SWTL", R.id.edit_debug_worktimeSet_fragment_debug);
        getSetup("SWTH", R.id.edit_debug_worktimeSet_fragment_debug);
        getSetup("SSWT", R.id.edit_debug_worktimeSet_fragment_debug);
        getSetup("SPSL", R.id.edit_debug_preheaterSet_fragment_debug);
        getSetup("SPSH", R.id.edit_debug_preheaterSet_fragment_debug);
        getSetup("SPST", R.id.edit_debug_preheaterSet_fragment_debug);
        getSetup("SWSL", R.id.edit_debug_warmingSet_fragment_debug);
        getSetup("SWSH", R.id.edit_debug_warmingSet_fragment_debug);
        getSetup("SWST", R.id.edit_debug_warmingSet_fragment_debug);
        getSetup("SFST", R.id.edit_debug_furnaceSet_fragment_debug);
    }

    public void onClickWrite() {
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m901x73a4c1fd();
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$onClickWrite$4$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m901x73a4c1fd() {
        setSetup("SWTL", R.id.edit_debug_worktimeSet_fragment_debug, 5);
        setSetup("SWTH", R.id.edit_debug_worktimeSet_fragment_debug, 5);
        setSetup("SSWT", R.id.edit_debug_worktimeSet_fragment_debug, 5);
        setSetup("SPSL", R.id.edit_debug_preheaterSet_fragment_debug, 2);
        setSetup("SPSH", R.id.edit_debug_preheaterSet_fragment_debug, 2);
        setSetup("SPST", R.id.edit_debug_preheaterSet_fragment_debug, 2);
        setSetup("SWSL", R.id.edit_debug_warmingSet_fragment_debug, 2);
        setSetup("SWSH", R.id.edit_debug_warmingSet_fragment_debug, 2);
        setSetup("SWST", R.id.edit_debug_warmingSet_fragment_debug, 2);
        setSetup("SFST", R.id.edit_debug_furnaceSet_fragment_debug, 2);
    }

    private void getSetup(String str, int i) {
        final EditText editText = (EditText) this.rootView.findViewById(i);
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                editText.setText("--");
            }
        });
        for (int i2 = 10; i2 > 0; i2--) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_READ_DEBUG, true);
            intent.putExtra(Intents.INTENT_DEBUG_NANE, str);
            this.activity.sendBroadcast(intent);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 500 && !str.equals(this.debugName)) {
            }
            if (str.equals(this.debugName)) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m899x54b2f7d0(editText);
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: renamed from: lambda$getSetup$6$com-ddinform-advers-tablet-settings-DebugFragment, reason: not valid java name */
    /* synthetic */ void m899x54b2f7d0(EditText editText) {
        editText.setText(Long.toString(this.debugVal));
    }

    private void setSetup(String str, int i, int i2) {
        final EditText editText = (EditText) this.rootView.findViewById(i);
        final long jStringToLong = stringToLong(String.valueOf(editText.getText()));
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                editText.setText("--");
            }
        });
        for (int i3 = 10; i3 > 0; i3--) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_WRITE_DEBUG, true);
            intent.putExtra(Intents.INTENT_DEBUG_NANE, str);
            intent.putExtra(Intents.INTENT_DEBUG_VAL, jStringToLong);
            intent.putExtra(Intents.INTENT_DEBUG_TYPE, i2);
            this.activity.sendBroadcast(intent);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 500 && !str.equals(this.debugName)) {
            }
            if (str.equals(this.debugName)) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.settings.DebugFragment$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.setText(Long.toString(jStringToLong));
                    }
                });
                return;
            }
        }
    }

    private long stringToLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void onClickCancel() {
        DebugFragment debugFragment = (DebugFragment) getActivity().getSupportFragmentManager().findFragmentByTag("DEBUG_FRAGMENT");
        if (debugFragment != null) {
            hideFragment(debugFragment);
        }
        getActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}
