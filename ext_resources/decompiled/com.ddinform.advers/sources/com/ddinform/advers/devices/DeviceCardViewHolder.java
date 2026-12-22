package com.ddinform.advers.devices;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public class DeviceCardViewHolder extends RecyclerView.ViewHolder {
    public ImageButton button_delete;
    public ImageView image_dragonfly_gsm;
    public ImageView image_state;
    public ImageView image_state1;
    public ImageView image_state2;
    public ImageView image_state3;
    boolean isECO;
    public LinearLayout layout;
    public LinearLayout linear_image_state;
    public Switch switch_state;
    public TextView text_gsm;
    public TextView text_name;
    public TextView text_state;
    public TextView text_temp;

    public DeviceCardViewHolder(View view, boolean z) {
        super(view);
        this.layout = (LinearLayout) view.findViewById(R.id.layout);
        this.linear_image_state = (LinearLayout) view.findViewById(R.id.linear_image_state);
        this.text_temp = (TextView) view.findViewById(R.id.text_temp);
        this.text_name = (TextView) view.findViewById(R.id.text_name);
        this.text_state = (TextView) view.findViewById(R.id.text_state);
        this.text_gsm = (TextView) view.findViewById(R.id.text_gsm);
        this.image_state = (ImageView) view.findViewById(R.id.image_state);
        this.image_state1 = (ImageView) view.findViewById(R.id.image_state1);
        this.image_state2 = (ImageView) view.findViewById(R.id.image_state2);
        this.image_state3 = (ImageView) view.findViewById(R.id.image_state3);
        this.image_dragonfly_gsm = (ImageView) view.findViewById(R.id.image_dragonfly_gsm);
        this.switch_state = (Switch) view.findViewById(R.id.switch_state);
        this.button_delete = (ImageButton) view.findViewById(R.id.button_delete);
    }
}
