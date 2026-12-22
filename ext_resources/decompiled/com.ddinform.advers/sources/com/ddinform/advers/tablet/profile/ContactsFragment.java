package com.ddinform.advers.tablet.profile;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Devices;

/* JADX INFO: loaded from: classes.dex */
public class ContactsFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.profile.ContactsFragment";
    private static final String TAG = "ContactsFragment";
    Activity activity;
    Devices devices;
    String idSelectedDevice;
    View rootView;

    public ContactsFragment(Activity activity, String str) {
        this.activity = activity;
        this.idSelectedDevice = str;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_contacts, viewGroup, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((ImageButton) this.rootView.findViewById(R.id.icon_back_fragment_contacts)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.profile.ContactsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m886x269bc0db(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-profile-ContactsFragment, reason: not valid java name */
    /* synthetic */ void m886x269bc0db(View view) {
        onClickCancel();
    }

    public void onClickCancel() {
        ContactsFragment contactsFragment = (ContactsFragment) getActivity().getSupportFragmentManager().findFragmentByTag("CONTACTS_FRAGMENT");
        if (contactsFragment != null) {
            hideFragment(contactsFragment);
        }
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }

    public void showFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.show(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}
