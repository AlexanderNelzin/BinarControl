package com.ddinform.advers.activities.installation.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.ddinform.advers.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class InstallationTypeCheckmarkAdapter extends ArrayAdapter<String> {
    private int selectedPosition;

    public InstallationTypeCheckmarkAdapter(Context context, List<String> list) {
        super(context, R.layout.installation_type_list_item_with_checkmark, list);
        this.selectedPosition = -1;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.installation_type_list_item_with_checkmark, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.textView = (TextView) view.findViewById(R.id.installation_type_item_text);
            viewHolder.checkmark = (ImageView) view.findViewById(R.id.installation_type_checkmark);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.textView.setText(getItem(i));
        if (i == this.selectedPosition) {
            viewHolder.checkmark.setVisibility(0);
            view.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.selected_item_color));
            return view;
        }
        viewHolder.checkmark.setVisibility(4);
        view.setBackgroundColor(0);
        return view;
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    private class ViewHolder {
        ImageView checkmark;
        TextView textView;

        private ViewHolder() {
        }
    }
}
