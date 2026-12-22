package com.ddinform.advers.onboarding;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.ddinform.advers.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class OnBoardAdapter extends PagerAdapter {
    private final Context mContext;
    ArrayList<OnBoardItem> onBoardItems;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public OnBoardAdapter(Context context, ArrayList<OnBoardItem> arrayList) {
        this.mContext = context;
        this.onBoardItems = arrayList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.onBoardItems.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.on_board_item, viewGroup, false);
        OnBoardItem onBoardItem = this.onBoardItems.get(i);
        ((ImageView) viewInflate.findViewById(R.id.iv_onboard)).setImageResource(onBoardItem.getImageID());
        ((TextView) viewInflate.findViewById(R.id.tv_header)).setText(onBoardItem.getTitle());
        ((TextView) viewInflate.findViewById(R.id.tv_desc)).setText(onBoardItem.getDescription());
        viewGroup.addView(viewInflate);
        return viewInflate;
    }
}
