package com.ddinform.advers.utils.snackbar;

import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SnackBarMaker {
    public static void snackWithCustomTiming(View view, String str, int i) {
        final Snackbar snackbarMake = Snackbar.make(view, str, -2);
        snackbarMake.setAction("X", new View.OnClickListener() { // from class: com.ddinform.advers.utils.snackbar.SnackBarMaker$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                snackbarMake.dismiss();
            }
        });
        View view2 = snackbarMake.getView();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        layoutParams.gravity = 48;
        view2.setLayoutParams(layoutParams);
        ((TextView) view2.findViewById(R.id.snackbar_text)).setLines(3);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        layoutParams2.gravity = 48;
        layoutParams2.bottomMargin = 10;
        view2.setLayoutParams(layoutParams);
        snackbarMake.show();
        Handler handler = new Handler();
        Objects.requireNonNull(snackbarMake);
        handler.postDelayed(new Runnable() { // from class: com.ddinform.advers.utils.snackbar.SnackBarMaker$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                snackbarMake.dismiss();
            }
        }, i);
    }
}
