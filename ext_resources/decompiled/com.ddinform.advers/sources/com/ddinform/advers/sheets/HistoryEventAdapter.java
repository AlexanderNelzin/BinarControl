package com.ddinform.advers.sheets;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class HistoryEventAdapter extends RecyclerView.Adapter<EventViewHolder> {
    private static final int PAGE_SIZE = 30;
    private boolean isDarkMode;
    private List<HistoryEvent> allEvents = new ArrayList();
    private List<HistoryEvent> visibleEvents = new ArrayList();
    private boolean hasMore = false;

    public HistoryEventAdapter(Context context) {
        this.isDarkMode = (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public void setEvents(List<HistoryEvent> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.allEvents = list;
        this.visibleEvents = new ArrayList();
        int iMin = Math.min(30, this.allEvents.size());
        if (iMin > 0) {
            this.visibleEvents.addAll(this.allEvents.subList(0, iMin));
        }
        this.hasMore = this.allEvents.size() > iMin;
        notifyDataSetChanged();
    }

    public boolean loadNextPage() {
        if (!this.hasMore || this.allEvents == null) {
            return false;
        }
        int size = this.visibleEvents.size();
        int iMin = Math.min(size + 30, this.allEvents.size());
        if (size >= iMin) {
            this.hasMore = false;
            return false;
        }
        ArrayList arrayList = new ArrayList(this.allEvents.subList(size, iMin));
        this.visibleEvents.addAll(arrayList);
        this.hasMore = iMin < this.allEvents.size();
        notifyItemRangeInserted(size, arrayList.size());
        return true;
    }

    public boolean hasMorePages() {
        return this.hasMore;
    }

    public int getTotalCount() {
        List<HistoryEvent> list = this.allEvents;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public EventViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new EventViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_history_event, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(EventViewHolder eventViewHolder, int i) {
        HistoryEvent historyEvent;
        if (i < 0 || i >= this.visibleEvents.size() || (historyEvent = this.visibleEvents.get(i)) == null) {
            return;
        }
        eventViewHolder.bind(historyEvent, this.isDarkMode);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.visibleEvents.size();
    }

    static class EventViewHolder extends RecyclerView.ViewHolder {
        ImageView boltIcon;
        TextView commandText;
        TextView dateText;
        LinearLayout errorContainer;
        TextView errorText;
        ImageView faultIcon;
        ImageView iconView;
        TextView stageText;
        ImageView tempIcon;
        TextView tempText;
        TextView voltageText;

        EventViewHolder(View view) {
            super(view);
            this.commandText = (TextView) view.findViewById(R.id.commandText);
            this.stageText = (TextView) view.findViewById(R.id.stageText);
            this.errorText = (TextView) view.findViewById(R.id.errorText);
            this.voltageText = (TextView) view.findViewById(R.id.voltageText);
            this.tempText = (TextView) view.findViewById(R.id.tempText);
            this.dateText = (TextView) view.findViewById(R.id.dateText);
            this.iconView = (ImageView) view.findViewById(R.id.iconView);
            this.boltIcon = (ImageView) view.findViewById(R.id.boltIcon);
            this.tempIcon = (ImageView) view.findViewById(R.id.tempIcon);
            this.faultIcon = (ImageView) view.findViewById(R.id.faultIcon);
            this.errorContainer = (LinearLayout) view.findViewById(R.id.errorContainer);
        }

        void bind(HistoryEvent historyEvent, boolean z) {
            float f;
            float f2;
            Context context = this.itemView.getContext();
            int color = Color.parseColor(z ? "#FFFFFF" : "#000000");
            if (this.commandText != null) {
                String displayCommand = historyEvent.getDisplayCommand(context);
                TextView textView = this.commandText;
                if (displayCommand == null) {
                    displayCommand = "";
                }
                textView.setText(displayCommand);
                this.commandText.setTextSize(16.0f);
                this.commandText.setTypeface(null, 1);
            }
            if (this.stageText != null) {
                String displayStage = historyEvent.getDisplayStage(context);
                this.stageText.setText(displayStage != null ? displayStage : "");
                this.stageText.setTextSize(14.0f);
                this.stageText.setTextColor(color);
                this.stageText.setTypeface(null, 1);
                if (displayStage != null && displayStage.length() > 15) {
                    f = context.getResources().getDisplayMetrics().density;
                    f2 = 4.0f;
                } else {
                    f = context.getResources().getDisplayMetrics().density;
                    f2 = 12.0f;
                }
                int i = (int) (f * f2);
                LinearLayout linearLayout = this.errorContainer;
                if (linearLayout != null) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                    layoutParams.setMarginEnd(i);
                    this.errorContainer.setLayoutParams(layoutParams);
                }
                TextView textView2 = this.voltageText;
                if (textView2 != null) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                    layoutParams2.setMarginEnd(i);
                    this.voltageText.setLayoutParams(layoutParams2);
                }
            }
            bindCommandStyle(historyEvent, z);
            bindError(historyEvent);
            boolean z2 = this.itemView.getContext().getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false);
            TextView textView3 = this.voltageText;
            if (textView3 != null) {
                if (z2) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(String.format(Locale.US, "%.1f B", Double.valueOf(((double) historyEvent.voltage) / 10.0d)));
                    this.voltageText.setTextColor(color);
                    this.voltageText.setTextSize(14.0f);
                    this.voltageText.setVisibility(0);
                }
            }
            ImageView imageView = this.boltIcon;
            if (imageView != null) {
                if (z2) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                    this.boltIcon.setColorFilter(Color.parseColor(z ? "#93C5FD" : "#1D4ED8"));
                }
            }
            TextView textView4 = this.tempText;
            if (textView4 != null) {
                if (z2) {
                    textView4.setVisibility(8);
                } else {
                    textView4.setText(historyEvent.tempIn + "°");
                    this.tempText.setTextColor(color);
                    this.tempText.setTextSize(14.0f);
                    this.tempText.setVisibility(0);
                }
            }
            ImageView imageView2 = this.tempIcon;
            if (imageView2 != null) {
                if (z2) {
                    imageView2.setVisibility(8);
                } else {
                    imageView2.setVisibility(0);
                    this.tempIcon.setColorFilter(Color.parseColor("#B91C1C"));
                }
            }
            TextView textView5 = this.dateText;
            if (textView5 != null) {
                textView5.setText(historyEvent.getFormattedDateTime());
                this.dateText.setTextColor(color);
                this.dateText.setTextSize(13.0f);
            }
            if (this.itemView instanceof CardView) {
                ((CardView) this.itemView).setCardBackgroundColor(Color.parseColor(z ? "#262626" : "#F4F4F5"));
            }
        }

        private void bindCommandStyle(HistoryEvent historyEvent, boolean z) {
            if (this.commandText == null) {
                return;
            }
            boolean z2 = this.itemView.getContext().getSharedPreferences("user", 0).getBoolean(Preferences.KEY_BLE_DEVICE, false);
            if (historyEvent.isGrouped) {
                this.commandText.setTextColor(z ? Color.parseColor("#22C55E") : Color.parseColor("#166534"));
                ImageView imageView = this.iconView;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                return;
            }
            String str = historyEvent.command != null ? historyEvent.command : "";
            str.hashCode();
            switch (str) {
                case "ble_standby":
                case "ble_heating":
                    this.commandText.setTextColor(z ? Color.parseColor("#22C55E") : Color.parseColor("#166534"));
                    ImageView imageView2 = this.iconView;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                        break;
                    }
                    break;
                case "ble_pump":
                case "ble_ventilation":
                case "ble_blowout":
                    this.commandText.setTextColor(z ? Color.parseColor("#93C5FD") : Color.parseColor("#1D4ED8"));
                    ImageView imageView3 = this.iconView;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                        break;
                    }
                    break;
                case "start_circulation":
                    this.commandText.setTextColor(z ? Color.parseColor("#93C5FD") : Color.parseColor("#1D4ED8"));
                    ImageView imageView4 = this.iconView;
                    if (imageView4 != null) {
                        if (z2) {
                            imageView4.setVisibility(8);
                        } else {
                            imageView4.setImageResource(historyEvent.isAirHeater() ? R.drawable.new_story_vent_icon : R.drawable.active_pump_icon);
                            this.iconView.setColorFilter(z ? Color.parseColor("#93C5FD") : Color.parseColor("#1D4ED8"));
                            this.iconView.setVisibility(0);
                        }
                        break;
                    }
                    break;
                case "start_heater":
                    this.commandText.setTextColor(Color.parseColor("#F97316"));
                    ImageView imageView5 = this.iconView;
                    if (imageView5 != null) {
                        if (z2) {
                            imageView5.setVisibility(8);
                        } else {
                            imageView5.setImageResource(R.drawable.new_story_heat_icon);
                            this.iconView.setColorFilter(Color.parseColor("#F97316"));
                            this.iconView.setVisibility(0);
                        }
                        break;
                    }
                    break;
                case "stop":
                    this.commandText.setTextColor(Color.parseColor("#B91C1C"));
                    ImageView imageView6 = this.iconView;
                    if (imageView6 != null) {
                        if (z2) {
                            imageView6.setVisibility(8);
                        } else {
                            this.iconView.setImageResource((historyEvent.error == null || historyEvent.error.isEmpty() || "null".equals(historyEvent.error)) ? false : true ? R.drawable.red_alert_icon : R.drawable.new_story_stop_icon);
                            this.iconView.setColorFilter(Color.parseColor("#B91C1C"));
                            this.iconView.setVisibility(0);
                        }
                        break;
                    }
                    break;
                default:
                    ImageView imageView7 = this.iconView;
                    if (imageView7 != null) {
                        imageView7.setVisibility(8);
                        break;
                    }
                    break;
            }
        }

        private void bindError(HistoryEvent historyEvent) {
            if (this.errorContainer == null) {
                return;
            }
            if (historyEvent.error != null && !historyEvent.error.isEmpty() && !"null".equals(historyEvent.error)) {
                this.errorContainer.setVisibility(0);
                TextView textView = this.errorText;
                if (textView != null) {
                    textView.setText("Код: " + historyEvent.error);
                    this.errorText.setTextColor(Color.parseColor("#B91C1C"));
                    this.errorText.setTextSize(13.0f);
                }
                ImageView imageView = this.faultIcon;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.red_alert_icon);
                    this.faultIcon.setColorFilter(Color.parseColor("#B91C1C"));
                    return;
                }
                return;
            }
            this.errorContainer.setVisibility(8);
        }
    }
}
