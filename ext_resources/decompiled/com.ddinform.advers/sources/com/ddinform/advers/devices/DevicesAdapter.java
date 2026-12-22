package com.ddinform.advers.devices;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ddinform.advers.Control;
import com.ddinform.advers.MainActivity;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DevicesAdapter extends RecyclerView.Adapter<DeviceCardViewHolder> {
    public static final String TAG = "DevicesAdapter";
    Activity activity;
    int counterListDevices;
    private final Devices devices;
    public DeviceCardViewHolder holderNull;
    public DeviceCardViewHolder[] holders;
    boolean isBLE;
    boolean isCachedEco;
    boolean isContrast;
    boolean isDragonflyModem;
    boolean isECO;
    boolean isHideActiveConnection;
    private final Set<Integer> mHiddenItems;
    private final List<String> originalItemsList;
    private final int selectedPosition = -1;
    public boolean stateDeleted;

    public DevicesAdapter(int i, Activity activity, Devices devices, boolean z) {
        this.originalItemsList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.originalItemsList.add(String.valueOf(i2));
        }
        this.mHiddenItems = new HashSet();
        this.activity = activity;
        this.devices = devices;
        this.isHideActiveConnection = true;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("user", 0);
        this.isDragonflyModem = sharedPreferences.getBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
        this.isBLE = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        this.isECO = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        this.holders = new DeviceCardViewHolder[i];
        this.isContrast = z;
    }

    private boolean isActivityAlive() {
        Activity activity = this.activity;
        return (activity == null || activity.isFinishing() || this.activity.isDestroyed()) ? false : true;
    }

    private boolean isValidListDrawerIndex(int i) {
        Devices devices = this.devices;
        return devices != null && devices.listDrawer != null && i >= 0 && i < this.devices.listDrawer.size();
    }

    private ViewGroup.MarginLayoutParams getMarginParams(View view) {
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return (ViewGroup.MarginLayoutParams) layoutParams;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DeviceCardViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate;
        if (this.isECO) {
            if ((isActivityAlive() ? (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices) : null) == null) {
                viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_device, viewGroup, false);
            } else {
                viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.new_list_device, viewGroup, false);
            }
        } else {
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.new_list_device, viewGroup, false);
        }
        return new DeviceCardViewHolder(viewInflate, this.isContrast);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final DeviceCardViewHolder deviceCardViewHolder, int i) {
        View viewFindViewById;
        LinearLayout linearLayout;
        DeviceCardViewHolder deviceCardViewHolder2;
        int adapterPosition = deviceCardViewHolder.getAdapterPosition();
        if (adapterPosition != -1 && isActivityAlive()) {
            DeviceCardViewHolder[] deviceCardViewHolderArr = this.holders;
            if (adapterPosition < deviceCardViewHolderArr.length) {
                deviceCardViewHolderArr[adapterPosition] = deviceCardViewHolder;
            } else if (adapterPosition == deviceCardViewHolderArr.length || deviceCardViewHolderArr.length == 0) {
                this.holderNull = deviceCardViewHolder;
                if (Control.isAddingDeviceInSearchBleMode && (linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) != null) {
                    linearLayout.setVisibility(8);
                }
                Log.i(TAG, "onBindViewHolder...");
                Log.i(TAG, "HOLDERS LENGTH: " + this.holders.length);
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
                SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
                for (int i2 = 0; i2 < 10; i2++) {
                    String string = sharedPreferences2.getString(Preferences.KEY_DEVICES_ADDRESS + i2, "");
                    Log.i(TAG, "isCachedAddress: " + string + " and length: " + string.length());
                    if (string.equals("0:0:0:0") && !this.isDragonflyModem && !this.isBLE) {
                        this.isCachedEco = true;
                    }
                }
                if (this.isCachedEco) {
                    if (!Control.isAddingDeviceInSearchBleMode) {
                        this.holderNull.layout.setVisibility(0);
                    }
                    if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) != null) {
                        this.holderNull.layout.setBackgroundResource(R.drawable.inactive_add_btn);
                    } else {
                        this.holderNull.layout.setBackgroundResource(R.drawable.new_add_btn);
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, true);
                    editorEdit.putBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, true);
                    editorEdit.apply();
                } else if (this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false) && !Control.isAddingDeviceInSearchBleMode) {
                    this.holderNull.layout.setVisibility(0);
                    if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) != null) {
                        this.holderNull.layout.setBackgroundResource(R.drawable.new_add_btn);
                    } else {
                        this.holderNull.layout.setBackgroundResource(R.drawable.inactive_add_btn);
                    }
                } else {
                    this.holderNull.layout.setVisibility(8);
                }
                if (Control.isAddingDeviceInSearchBleMode) {
                    TextView textView = (TextView) this.activity.findViewById(R.id.devices_title);
                    LinearLayout linearLayout2 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                    if (this.isBLE) {
                        if (textView != null) {
                            textView.setText(R.string.search_devices);
                            View viewFindViewById2 = this.activity.findViewById(R.id.layout_down);
                            if (viewFindViewById2 != null) {
                                viewFindViewById2.setVisibility(8);
                            }
                        }
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(8);
                        }
                    }
                }
                if (sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false)) {
                    if (!Control.isAddingDeviceInSearchBleMode) {
                        this.holderNull.layout.setVisibility(0);
                    }
                    LinearLayout linearLayout3 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                    if (linearLayout3 == null) {
                        this.holderNull.layout.setBackgroundResource(R.drawable.inactive_add_btn);
                    } else {
                        this.holderNull.layout.setBackgroundResource(R.drawable.new_add_btn);
                    }
                    TextView textView2 = (TextView) this.activity.findViewById(R.id.devices_title);
                    TextView textView3 = (TextView) this.activity.findViewById(R.id.devices_edit);
                    if (this.isBLE) {
                        if (textView2 != null) {
                            if (Control.isAddingDeviceInSearchBleMode) {
                                textView2.setText(R.string.search_devices);
                                View viewFindViewById3 = this.activity.findViewById(R.id.layout_down);
                                if (viewFindViewById3 != null) {
                                    viewFindViewById3.setVisibility(8);
                                }
                            } else {
                                textView2.setText(R.string.device);
                                if (!this.isECO && (viewFindViewById = this.activity.findViewById(R.id.layout_down)) != null) {
                                    viewFindViewById.setVisibility(0);
                                }
                            }
                        }
                        if (linearLayout3 != null) {
                            if (Control.isAddingDeviceInSearchBleMode) {
                                linearLayout3.setVisibility(8);
                            } else {
                                linearLayout3.setVisibility(0);
                            }
                        }
                    }
                    if (this.isECO && textView3 != null) {
                        textView3.setVisibility(0);
                    }
                }
                deviceCardViewHolder.layout.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m670x9e5ff472(view);
                    }
                });
            }
            if (this.holders.length == 0) {
                SharedPreferences sharedPreferences3 = this.activity.getSharedPreferences("user", 0);
                SharedPreferences.Editor editorEdit2 = sharedPreferences3.edit();
                editorEdit2.putBoolean(Preferences.KEY_FIRST_LAUNCH, true);
                editorEdit2.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
                editorEdit2.apply();
                TextView textView4 = (TextView) this.activity.findViewById(R.id.devices_title);
                TextView textView5 = (TextView) this.activity.findViewById(R.id.devices_edit);
                LinearLayout linearLayout4 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                boolean z = sharedPreferences3.getBoolean(Preferences.KEY_BLE_DEVICE, false);
                boolean z2 = sharedPreferences3.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
                if (z) {
                    if (textView4 != null && Control.isAddingDeviceInSearchBleMode) {
                        textView4.setText(R.string.search_devices);
                        View viewFindViewById4 = this.activity.findViewById(R.id.layout_down);
                        if (viewFindViewById4 != null) {
                            viewFindViewById4.setVisibility(8);
                        }
                    }
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(8);
                    }
                }
                if (z2 && textView5 != null) {
                    textView5.setVisibility(8);
                }
            }
            if (adapterPosition < this.originalItemsList.size()) {
                deviceCardViewHolder.layout.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m671x614c5dd1(deviceCardViewHolder, view);
                    }
                });
                for (int i3 = 0; i3 < this.holders.length; i3++) {
                    SharedPreferences sharedPreferences4 = this.activity.getSharedPreferences("user", 0);
                    if (!sharedPreferences4.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) && (deviceCardViewHolder2 = this.holders[i3]) != null && deviceCardViewHolder2.button_delete != null) {
                        this.holders[i3].layout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda2
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                return this.f$0.m672x2438c730(view);
                            }
                        });
                        View viewFindViewById5 = this.activity.findViewById(R.id.devices_clickable_area);
                        if (viewFindViewById5 != null) {
                            boolean z3 = sharedPreferences4.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
                            boolean z4 = sharedPreferences4.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
                            if (z3 && z4) {
                                viewFindViewById5.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda3
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        return this.f$0.m673xe725308f(view);
                                    }
                                });
                            }
                        }
                        if (viewFindViewById5 != null) {
                            viewFindViewById5.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda4
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    this.f$0.m674xaa1199ee(view);
                                }
                            });
                        }
                    }
                }
                final SharedPreferences sharedPreferences5 = this.activity.getSharedPreferences("user", 0);
                LinearLayout linearLayout5 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                if (deviceCardViewHolder.button_delete != null) {
                    if (linearLayout5 != null) {
                        deviceCardViewHolder.button_delete.setBackgroundResource(R.drawable.new_inactive_delete_btn);
                    } else {
                        deviceCardViewHolder.button_delete.setBackgroundResource(R.drawable.inactive_delete_btn);
                    }
                }
                final TextView textView6 = (TextView) this.activity.findViewById(R.id.devices_edit);
                if (textView6 != null) {
                    textView6.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m675x6cfe034d(sharedPreferences5, textView6, view);
                        }
                    });
                }
                if (deviceCardViewHolder.button_delete != null) {
                    deviceCardViewHolder.button_delete.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.devices.DevicesAdapter$$ExternalSyntheticLambda6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.f$0.m676x2fea6cac(deviceCardViewHolder, view);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$0$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ void m670x9e5ff472(View view) {
        if (isActivityAlive()) {
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_ADD_NEW_DEVICE_FROM_LIST, true);
            intent.putExtra(Intents.INTENT_ADD_ECO_DEVICE, false);
            this.activity.sendBroadcast(intent);
            Control.isShowHeaterFormOnce = false;
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$1$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ void m671x614c5dd1(DeviceCardViewHolder deviceCardViewHolder, View view) {
        TextView textView;
        int adapterPosition = deviceCardViewHolder.getAdapterPosition();
        if (adapterPosition == -1 || !isActivityAlive() || !isValidListDrawerIndex(adapterPosition)) {
            return;
        }
        String str = this.devices.listDrawer.get(adapterPosition).heaterControlDevice;
        SharedPreferences.Editor editorEdit = this.activity.getSharedPreferences("user", 0).edit();
        if (Objects.equals(str, "DragonFly")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, true);
            editorEdit.apply();
            Log.i(TAG, "SELECT DEVICE POSITION CLICK: " + adapterPosition + " and device DRAGONFLY");
        }
        if (Objects.equals(str, "BLE")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
            Log.i(TAG, "SELECT DEVICE POSITION CLICK: " + adapterPosition + " and device BLE");
        }
        if (Objects.equals(str, "ECO")) {
            editorEdit.putBoolean(Preferences.KEY_MODEM_ECO_DEVICE, true);
            editorEdit.putBoolean(Preferences.KEY_BLE_DEVICE, false);
            editorEdit.putBoolean(Preferences.KEY_MODEM_DRAGONFLY, false);
            editorEdit.apply();
            Log.i(TAG, "SELECT DEVICE POSITION CLICK: " + adapterPosition + " and device ECO");
        }
        SharedPreferences.Editor editorEdit2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0).edit();
        editorEdit2.putInt(Preferences.KEY_PRIORITY_POSITION, adapterPosition);
        editorEdit2.apply();
        SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
        boolean z = sharedPreferences.getBoolean(Preferences.KEY_BLE_DEVICE, false);
        boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false);
        if (z) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.putInt(Preferences.KEY_BLE_POSITION, adapterPosition);
            editorEdit3.apply();
        }
        this.devices.chooseSelectDevice(adapterPosition, true);
        if (z) {
            Control.connectedBleName = deviceCardViewHolder.text_name.getText().toString();
        }
        if (!Control.isWaitingForAcceptBle && this.stateDeleted) {
            this.stateDeleted = false;
            setStateDeleted();
            if (z2 && (textView = (TextView) this.activity.findViewById(R.id.devices_edit)) != null) {
                textView.setText(R.string.devices_edit);
            }
        }
        boolean z3 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
        if (isValidListDrawerIndex(this.devices.listDrawerPosition) && getItemCount() > 2 && z3 && !this.devices.listDrawer.get(this.devices.listDrawerPosition).isNewDevice) {
            Control.isChangedSavedDevice = true;
            MainActivity.isAction = true;
            SharedPreferences sharedPreferences2 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
            SharedPreferences.Editor editorEdit4 = sharedPreferences2.edit();
            if (Objects.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).address, "0:0:0:0")) {
                editorEdit4.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId);
            } else {
                editorEdit4.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).id);
            }
            editorEdit4.apply();
            Log.i(TAG, "savedSelectedId: " + sharedPreferences2.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice));
            Log.i(TAG, "RELOAD AFTER CHANGE DEVICE...");
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_CHANGED_DEVICES_LIST, true);
            this.activity.sendBroadcast(intent);
        }
        boolean z4 = sharedPreferences.getBoolean(Preferences.KEY_HAS_SESSION_DELETED, false);
        if (getItemCount() == 2 && z4 && isValidListDrawerIndex(this.devices.listDrawerPosition)) {
            Control.isChangedSavedDevice = true;
            MainActivity.isAction = true;
            SharedPreferences sharedPreferences3 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
            SharedPreferences.Editor editorEdit5 = sharedPreferences3.edit();
            if (Objects.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).address, "0:0:0:0")) {
                editorEdit5.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId);
            } else {
                editorEdit5.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).id);
            }
            editorEdit5.apply();
            Log.i(TAG, "savedSelectedId: " + sharedPreferences3.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice));
            Log.i(TAG, "RELOAD AFTER CHANGE DEVICE...");
            Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent2.putExtra(Intents.INTENT_CHANGED_DEVICES_LIST, true);
            this.activity.sendBroadcast(intent2);
        }
        if (getItemCount() == 2 && Control.isChangedSavedDeviceAfterDelete && isValidListDrawerIndex(this.devices.listDrawerPosition)) {
            Control.isChangedSavedDevice = true;
            MainActivity.isAction = true;
            SharedPreferences sharedPreferences4 = this.activity.getSharedPreferences(Terminal.APP_PREFERENCES, 0);
            SharedPreferences.Editor editorEdit6 = sharedPreferences4.edit();
            if (Objects.equals(this.devices.listDrawer.get(this.devices.listDrawerPosition).address, "0:0:0:0")) {
                editorEdit6.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).heaterId);
            } else {
                editorEdit6.putString(Preferences.KEY_SELECTED_DEVICE, this.devices.listDrawer.get(this.devices.listDrawerPosition).id);
            }
            editorEdit6.apply();
            Log.i(TAG, "savedSelectedId: " + sharedPreferences4.getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice));
            Log.i(TAG, "RELOAD AFTER CHANGE DEVICE...");
            Intent intent3 = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent3.putExtra(Intents.INTENT_CHANGED_DEVICES_LIST, true);
            this.activity.sendBroadcast(intent3);
        }
        int i = 0;
        while (true) {
            DeviceCardViewHolder[] deviceCardViewHolderArr = this.holders;
            if (i >= deviceCardViewHolderArr.length) {
                return;
            }
            if (deviceCardViewHolderArr[i] != null && isValidListDrawerIndex(i)) {
                if (i == this.devices.listDrawerPosition) {
                    if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) == null) {
                        this.holders[i].layout.setBackgroundResource(R.drawable.active_device_card_png);
                    } else {
                        if (z && Objects.equals(this.devices.listDrawer.get(i).heaterControlDevice, "BLE") && this.holders[i].image_state2 != null) {
                            ViewGroup.MarginLayoutParams marginParams = getMarginParams(this.holders[i].image_state2);
                            if (marginParams != null) {
                                marginParams.setMargins(0, 25, 0, 0);
                            }
                            this.holders[i].image_state2.setBackgroundResource(R.drawable.new_active_bluetooth_icon);
                        }
                        if (!z2 && this.holders[i].text_name != null) {
                            this.holders[i].text_name.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                        this.holders[i].layout.setBackgroundResource(R.drawable.new_active_device_list_bg);
                    }
                    Control.isAddNewDevice = false;
                } else {
                    if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) == null) {
                        this.holders[i].layout.setBackgroundResource(R.drawable.inactive_device_card_png);
                    } else {
                        if (z != 0 && Objects.equals(this.devices.listDrawer.get(i).heaterControlDevice, "BLE") && this.holders[i].image_state2 != null) {
                            ViewGroup.MarginLayoutParams marginParams2 = getMarginParams(this.holders[i].image_state2);
                            if (marginParams2 != null) {
                                marginParams2.setMargins(0, 25, 0, 0);
                            }
                            this.holders[i].image_state2.setBackgroundResource(R.drawable.new_device_list_bluetooth_icon);
                        }
                        this.holders[i].layout.setBackgroundResource(R.drawable.new_device_item_background);
                        if (!z2 && this.holders[i].text_name != null) {
                            this.holders[i].text_name.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                    }
                    Control.tempLiq = -127;
                    Control.tempAir = -127;
                    Log.i("DevicesList", "position click, listDrawerPosition:" + this.devices.listDrawerPosition);
                    Log.i("DevicesList", "position click, terminal:" + this.devices.terminal);
                }
                Control.tempLiq = -127;
                Control.tempAir = -127;
                Log.i("DevicesList", "position click, listDrawerPosition:" + this.devices.listDrawerPosition);
                Log.i("DevicesList", "position click, terminal:" + this.devices.terminal);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$2$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ boolean m672x2438c730(View view) {
        this.stateDeleted = !this.stateDeleted;
        setStateDeleted();
        return true;
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$3$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ boolean m673xe725308f(View view) {
        this.stateDeleted = !this.stateDeleted;
        setStateDeleted();
        return true;
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$4$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ void m674xaa1199ee(View view) {
        this.stateDeleted = false;
        setStateDeleted();
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$5$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ void m675x6cfe034d(SharedPreferences sharedPreferences, TextView textView, View view) {
        if (isActivityAlive() && sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false) && this.holders.length != 0) {
            this.stateDeleted = !this.stateDeleted;
            setStateDeleted();
            if (this.isECO) {
                if (this.stateDeleted) {
                    textView.setText(R.string.dialog_done);
                    return;
                } else {
                    textView.setText(R.string.devices_edit);
                    return;
                }
            }
            if (this.stateDeleted) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onBindViewHolder$6$com-ddinform-advers-devices-DevicesAdapter, reason: not valid java name */
    /* synthetic */ void m676x2fea6cac(DeviceCardViewHolder deviceCardViewHolder, View view) {
        Devices devices;
        int adapterPosition = deviceCardViewHolder.getAdapterPosition();
        if (adapterPosition == -1 || (devices = this.devices) == null) {
            return;
        }
        devices.deleteDevice(adapterPosition);
    }

    public void setStateDeleted() {
        if (!isActivityAlive()) {
            return;
        }
        int i = 0;
        while (true) {
            DeviceCardViewHolder[] deviceCardViewHolderArr = this.holders;
            if (i >= deviceCardViewHolderArr.length) {
                return;
            }
            DeviceCardViewHolder deviceCardViewHolder = deviceCardViewHolderArr[i];
            if (deviceCardViewHolder != null && deviceCardViewHolder.button_delete != null) {
                TextView textView = (TextView) this.activity.findViewById(R.id.devices_edit);
                if (this.stateDeleted) {
                    View viewFindViewById = this.activity.findViewById(R.id.relative_main);
                    if (this.isECO) {
                        this.holders[i].button_delete.setVisibility(0);
                    } else if (viewFindViewById != null) {
                        if (viewFindViewById.getVisibility() == 0) {
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                            this.stateDeleted = false;
                        } else {
                            if (textView != null) {
                                textView.setVisibility(0);
                            }
                            this.holders[i].button_delete.setVisibility(0);
                        }
                    }
                } else {
                    this.holders[i].button_delete.setVisibility(8);
                    if (!this.activity.getSharedPreferences("user", 0).getBoolean(Preferences.KEY_MODEM_ECO_DEVICE, false) && textView != null) {
                        textView.setVisibility(8);
                    }
                }
            }
            i++;
        }
    }

    public void updateState() {
        View viewFindViewById;
        View viewFindViewById2;
        if (!isActivityAlive()) {
            return;
        }
        int i = this.counterListDevices;
        if (i > 0) {
            this.counterListDevices = i - 1;
        }
        int i2 = 0;
        while (true) {
            DeviceCardViewHolder[] deviceCardViewHolderArr = this.holders;
            if (i2 >= deviceCardViewHolderArr.length) {
                return;
            }
            DeviceCardViewHolder deviceCardViewHolder = deviceCardViewHolderArr[i2];
            if (deviceCardViewHolder != null && deviceCardViewHolder.image_state != null && this.holders[i2].switch_state != null && i2 < this.devices.listDrawer.size()) {
                SharedPreferences sharedPreferences = this.activity.getSharedPreferences("user", 0);
                boolean z = sharedPreferences.getBoolean(Preferences.KEY_HAS_SAVED_CONNECTION, false);
                boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_SET_HEATER_INSTALLATION_FORM_FINISHED, false);
                if (this.isHideActiveConnection) {
                    if (z && z2) {
                        ViewGroup.LayoutParams layoutParams = this.holders[i2].itemView.getLayoutParams();
                        if (this.devices.listDrawerPosition == -1) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            if (Control.isAddingDeviceInSearchBleMode) {
                                editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, false);
                                editorEdit.apply();
                                layoutParams.width = 0;
                                layoutParams.height = 0;
                                this.holders[i2].itemView.setLayoutParams(layoutParams);
                                this.holders[i2].itemView.setVisibility(8);
                                DeviceCardViewHolder deviceCardViewHolder2 = this.holderNull;
                                if (deviceCardViewHolder2 != null && deviceCardViewHolder2.layout != null) {
                                    this.holderNull.layout.setVisibility(8);
                                }
                                LinearLayout linearLayout = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                }
                            } else {
                                editorEdit.putBoolean(Preferences.KEY_IS_LET_SHOW_MAIN_SCREEN, true);
                                editorEdit.apply();
                                layoutParams.height = -2;
                                layoutParams.width = -1;
                                this.holders[i2].itemView.setLayoutParams(layoutParams);
                                this.holders[i2].itemView.setVisibility(0);
                                DeviceCardViewHolder deviceCardViewHolder3 = this.holderNull;
                                if (deviceCardViewHolder3 != null && deviceCardViewHolder3.layout != null) {
                                    this.holderNull.layout.setVisibility(0);
                                }
                                View viewFindViewById3 = this.activity.findViewById(R.id.image_searchDevice);
                                if (viewFindViewById3 != null) {
                                    viewFindViewById3.setVisibility(8);
                                }
                                LinearLayout linearLayout2 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                                if (linearLayout2 != null) {
                                    linearLayout2.setVisibility(0);
                                }
                                TextView textView = (TextView) this.activity.findViewById(R.id.devices_title);
                                if (textView != null) {
                                    textView.setText(R.string.device);
                                }
                                if (!this.isECO && (viewFindViewById2 = this.activity.findViewById(R.id.layout_down)) != null) {
                                    viewFindViewById2.setVisibility(0);
                                }
                            }
                        } else if (Control.isAddingDeviceInSearchBleMode) {
                            layoutParams.height = 0;
                            layoutParams.width = 0;
                            this.holders[i2].itemView.setLayoutParams(layoutParams);
                            this.holders[i2].itemView.setVisibility(8);
                            DeviceCardViewHolder deviceCardViewHolder4 = this.holderNull;
                            if (deviceCardViewHolder4 != null && deviceCardViewHolder4.layout != null) {
                                this.holderNull.layout.setVisibility(8);
                            }
                            LinearLayout linearLayout3 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(8);
                            }
                        } else {
                            layoutParams.height = -2;
                            layoutParams.width = -1;
                            this.holders[i2].itemView.setLayoutParams(layoutParams);
                            this.holders[i2].itemView.setVisibility(0);
                            DeviceCardViewHolder deviceCardViewHolder5 = this.holderNull;
                            if (deviceCardViewHolder5 != null && deviceCardViewHolder5.layout != null) {
                                this.holderNull.layout.setVisibility(0);
                            }
                            View viewFindViewById4 = this.activity.findViewById(R.id.image_searchDevice);
                            if (viewFindViewById4 != null) {
                                viewFindViewById4.setVisibility(8);
                            }
                            LinearLayout linearLayout4 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                            if (linearLayout4 != null) {
                                linearLayout4.setVisibility(0);
                            }
                            if (!this.isECO && (viewFindViewById = this.activity.findViewById(R.id.layout_down)) != null) {
                                viewFindViewById.setVisibility(0);
                            }
                            TextView textView2 = (TextView) this.activity.findViewById(R.id.devices_title);
                            if (textView2 != null) {
                                textView2.setText(R.string.device);
                            }
                        }
                    }
                    this.isHideActiveConnection = false;
                }
                if (this.devices.listDrawerPosition == i2) {
                    Log.i(TAG, "HEATER CONTROLLER SELECTED: [" + i2 + "]: " + this.devices.listDrawer.get(i2).heaterControlDevice);
                } else {
                    Log.i(TAG, "HEATER CONTROLLER NOT SELECTED: [" + i2 + "]: " + this.devices.listDrawer.get(i2).heaterControlDevice);
                }
                if (this.devices.listDrawerPosition == i2) {
                    if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE")) {
                        Control.currentDevice = "BLE";
                    } else if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "ECO")) {
                        Control.currentDevice = "ECO";
                    } else if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "DragonFly")) {
                        Control.currentDevice = "DragonFly";
                    }
                    Log.i(TAG, "Control.currentDevice: " + Control.currentDevice);
                    LinearLayout linearLayout5 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                    if (linearLayout5 == null) {
                        this.holders[i2].layout.setBackgroundResource(R.drawable.active_device_card_png);
                    } else {
                        if (this.isBLE && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                            ViewGroup.MarginLayoutParams marginParams = getMarginParams(this.holders[i2].image_state2);
                            if (marginParams != null) {
                                marginParams.setMargins(0, 25, 0, 0);
                            }
                            this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_active_bluetooth_icon);
                        }
                        if (linearLayout5 != null && this.holders[i2].text_name != null) {
                            this.holders[i2].text_name.setTextColor(ContextCompat.getColor(this.activity, R.color.active_device_color));
                        }
                        this.holders[i2].layout.setBackgroundResource(R.drawable.new_active_device_list_bg);
                    }
                } else {
                    LinearLayout linearLayout6 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                    if (linearLayout6 == null) {
                        this.holders[i2].layout.setBackgroundResource(R.drawable.inactive_device_card_png);
                    } else {
                        if (this.isBLE && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                            ViewGroup.MarginLayoutParams marginParams2 = getMarginParams(this.holders[i2].image_state2);
                            if (marginParams2 != null) {
                                marginParams2.setMargins(0, 25, 0, 0);
                            }
                            this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_device_list_bluetooth_icon);
                        }
                        this.holders[i2].layout.setBackgroundResource(R.drawable.new_device_item_background);
                        if (linearLayout6 != null && this.holders[i2].text_name != null) {
                            this.holders[i2].text_name.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                    }
                }
                if ((this.isBLE || this.isCachedEco) && this.holders[i2].text_name != null) {
                    this.holders[i2].text_name.setText(this.devices.listDrawer.get(i2).name);
                }
                if (this.devices.listDrawer.get(i2).isNewDevice) {
                    if (this.isBLE && this.holders[i2].text_gsm != null) {
                        if (this.devices.listDrawer.get(i2).rssi == -10000) {
                            Log.i(TAG, "Control.currentRSSI: " + Control.currentRSSI);
                            this.holders[i2].text_gsm.setText(Control.currentRSSI + "dB");
                        } else {
                            this.holders[i2].text_gsm.setText(this.devices.listDrawer.get(i2).rssi + "dB");
                        }
                        this.holders[i2].text_gsm.setScaleX(1.5f);
                        this.holders[i2].text_gsm.setScaleY(1.5f);
                        if (this.devices.listDrawerPosition == i2) {
                            this.holders[i2].text_gsm.setTextColor(ContextCompat.getColor(this.activity, R.color.active_device_color));
                        } else {
                            this.holders[i2].text_gsm.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                        ViewGroup.MarginLayoutParams marginParams3 = getMarginParams(this.holders[i2].text_gsm);
                        if (marginParams3 != null) {
                            marginParams3.setMargins(0, 25, 0, 0);
                        }
                    }
                } else {
                    this.holders[i2].switch_state.setAlpha(0.0f);
                    if (this.isCachedEco && this.holders[i2].linear_image_state != null) {
                        this.holders[i2].linear_image_state.setVisibility(0);
                    }
                    if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "ECO") || Objects.equals(this.devices.listDrawer.get(i2).address, "0:0:0:0")) {
                        ViewGroup.LayoutParams layoutParams2 = this.holders[i2].itemView.getLayoutParams();
                        if (Control.isAddingDeviceInSearchBleMode) {
                            layoutParams2.height = 0;
                            layoutParams2.width = 0;
                            this.holders[i2].itemView.setLayoutParams(layoutParams2);
                            this.holders[i2].itemView.setVisibility(8);
                        } else {
                            layoutParams2.height = -2;
                            layoutParams2.width = -1;
                            this.holders[i2].itemView.setLayoutParams(layoutParams2);
                            this.holders[i2].itemView.setVisibility(0);
                        }
                        if (this.holders[i2].text_name != null) {
                            this.holders[i2].text_name.setText(this.devices.listDrawer.get(i2).name);
                        }
                        if (!this.isECO) {
                            if (this.holders[i2].text_state != null) {
                                this.holders[i2].text_state.setText("2G");
                                this.holders[i2].text_state.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                                ViewGroup.MarginLayoutParams marginParams4 = getMarginParams(this.holders[i2].text_state);
                                if (marginParams4 != null) {
                                    marginParams4.setMargins(0, 65, 0, 0);
                                }
                            }
                            if (this.holders[i2].image_dragonfly_gsm != null) {
                                this.holders[i2].image_dragonfly_gsm.setVisibility(0);
                                int i3 = this.activity.getResources().getConfiguration().uiMode & 48;
                                if (i3 == 16) {
                                    this.holders[i2].image_dragonfly_gsm.setImageResource(R.drawable.inactive_dragonfly_gsm_icon);
                                } else if (i3 == 32) {
                                    this.holders[i2].image_dragonfly_gsm.setImageResource(R.drawable.active_dragonfly_gsm_icon);
                                }
                                ViewGroup.MarginLayoutParams marginParams5 = getMarginParams(this.holders[i2].image_dragonfly_gsm);
                                if (marginParams5 != null) {
                                    marginParams5.setMargins(0, 65, 0, 0);
                                }
                            }
                        }
                        if (this.holders[i2].linear_image_state != null) {
                            this.holders[i2].linear_image_state.setVisibility(0);
                        }
                        if (this.devices.listDrawer.get(i2).isOnlineWeb) {
                            if (this.holders[i2].image_state3 != null) {
                                if (this.devices.listDrawer.get(i2).levelGsm < -105) {
                                    this.holders[i2].image_state3.setBackgroundResource(R.drawable.gsm1_icon);
                                } else if (this.devices.listDrawer.get(i2).levelGsm < -95) {
                                    this.holders[i2].image_state3.setBackgroundResource(R.drawable.gsm2_icon);
                                } else if (this.devices.listDrawer.get(i2).levelGsm < -85) {
                                    this.holders[i2].image_state3.setBackgroundResource(R.drawable.gsm3_icon);
                                } else {
                                    this.holders[i2].image_state3.setBackgroundResource(R.drawable.active_gsm_icon);
                                }
                                this.holders[i2].image_state3.setVisibility(0);
                            }
                            if (this.holders[i2].text_gsm != null) {
                                if (this.devices.listDrawer.get(i2).levelGsm != 0) {
                                    this.holders[i2].text_gsm.setText(this.devices.listDrawer.get(i2).levelGsm + "dB");
                                    this.holders[i2].text_gsm.setVisibility(0);
                                    if (this.holders[i2].linear_image_state != null) {
                                        this.holders[i2].linear_image_state.setVisibility(0);
                                    }
                                } else {
                                    this.holders[i2].text_gsm.setVisibility(8);
                                    if (this.holders[i2].linear_image_state != null) {
                                        this.holders[i2].linear_image_state.setVisibility(8);
                                    }
                                }
                            }
                        } else if (this.devices.listDrawer.get(i2).isOnlineWebToday) {
                            if (this.holders[i2].image_state3 != null) {
                                this.holders[i2].image_state3.setBackgroundResource(R.drawable.inactive_gsm_icon);
                                this.holders[i2].image_state3.setVisibility(0);
                            }
                            if (this.holders[i2].text_gsm != null) {
                                if (this.devices.listDrawer.get(i2).levelGsm != 0) {
                                    this.holders[i2].text_gsm.setText(this.devices.listDrawer.get(i2).levelGsm + "dB");
                                    if (this.holders[i2].linear_image_state != null) {
                                        this.holders[i2].linear_image_state.setVisibility(0);
                                    }
                                    this.holders[i2].text_gsm.setVisibility(0);
                                } else {
                                    if (this.holders[i2].linear_image_state != null) {
                                        this.holders[i2].linear_image_state.setVisibility(8);
                                    }
                                    this.holders[i2].text_gsm.setVisibility(8);
                                }
                            }
                        } else {
                            if (this.holders[i2].image_state3 != null) {
                                this.holders[i2].image_state3.setVisibility(8);
                            }
                            if (this.devices.listDrawer.get(i2).isOnlineBle) {
                                if (i2 != this.devices.listDrawerPosition) {
                                    if (this.isBLE) {
                                        if (this.holders[i2].text_gsm != null) {
                                            this.holders[i2].text_gsm.setText(this.devices.listDrawer.get(i2).rssi + "dB");
                                            this.holders[i2].text_gsm.setVisibility(0);
                                        }
                                        if (this.holders[i2].linear_image_state != null) {
                                            this.holders[i2].linear_image_state.setVisibility(0);
                                        }
                                    } else {
                                        if (this.holders[i2].linear_image_state != null) {
                                            this.holders[i2].linear_image_state.setVisibility(8);
                                        }
                                        if (this.holders[i2].text_gsm != null) {
                                            this.holders[i2].text_gsm.setVisibility(8);
                                        }
                                    }
                                } else {
                                    if (this.holders[i2].linear_image_state != null) {
                                        this.holders[i2].linear_image_state.setVisibility(8);
                                    }
                                    if (this.holders[i2].text_gsm != null) {
                                        this.holders[i2].text_gsm.setVisibility(8);
                                    }
                                }
                            } else {
                                if (this.holders[i2].linear_image_state != null) {
                                    this.holders[i2].linear_image_state.setVisibility(8);
                                }
                                if (this.holders[i2].text_gsm != null) {
                                    this.holders[i2].text_gsm.setVisibility(8);
                                }
                            }
                        }
                    } else if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE")) {
                        ViewGroup.LayoutParams layoutParams3 = this.holders[i2].itemView.getLayoutParams();
                        if (!Control.isAddingDeviceInSearchBleMode || this.devices.listDrawer.get(i2).isNewDevice) {
                            layoutParams3.height = -2;
                            layoutParams3.width = -1;
                            this.holders[i2].itemView.setLayoutParams(layoutParams3);
                            this.holders[i2].itemView.setVisibility(0);
                        } else {
                            layoutParams3.height = 0;
                            layoutParams3.width = 0;
                            this.holders[i2].itemView.setLayoutParams(layoutParams3);
                            this.holders[i2].itemView.setVisibility(8);
                        }
                        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                        if (this.devices.listDrawer.get(i2).isOnlineBle) {
                            if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                                if (this.devices.listDrawerPosition == i2) {
                                    if (!this.isECO && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                                        ViewGroup.MarginLayoutParams marginParams6 = getMarginParams(this.holders[i2].image_state2);
                                        if (marginParams6 != null) {
                                            marginParams6.setMargins(0, 25, 0, 0);
                                        }
                                        this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_active_bluetooth_icon);
                                    }
                                } else if (!this.isECO && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                                    ViewGroup.MarginLayoutParams marginParams7 = getMarginParams(this.holders[i2].image_state2);
                                    if (marginParams7 != null) {
                                        marginParams7.setMargins(0, 25, 0, 0);
                                    }
                                    this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_device_list_bluetooth_icon);
                                }
                            } else if (!this.isECO && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                                ViewGroup.MarginLayoutParams marginParams8 = getMarginParams(this.holders[i2].image_state2);
                                if (marginParams8 != null) {
                                    marginParams8.setMargins(0, 25, 0, 0);
                                }
                                this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_device_list_bluetooth_icon);
                            }
                        } else if (!this.isECO && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "BLE") && this.holders[i2].image_state2 != null) {
                            if (this.devices.listDrawerPosition == i2) {
                                ViewGroup.MarginLayoutParams marginParams9 = getMarginParams(this.holders[i2].image_state2);
                                if (marginParams9 != null) {
                                    marginParams9.setMargins(0, 25, 0, 0);
                                }
                                this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_active_bluetooth_icon);
                            } else {
                                ViewGroup.MarginLayoutParams marginParams10 = getMarginParams(this.holders[i2].image_state2);
                                if (marginParams10 != null) {
                                    marginParams10.setMargins(0, 25, 0, 0);
                                }
                                this.holders[i2].image_state2.setBackgroundResource(R.drawable.new_device_list_bluetooth_icon);
                            }
                        }
                        if (this.holders[i2].text_name != null) {
                            this.holders[i2].text_name.setText(this.devices.listDrawer.get(i2).name);
                        }
                        if (i2 == this.devices.listDrawerPosition) {
                            if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) != null && this.holders[i2].text_state != null) {
                                this.holders[i2].text_state.setTextColor(ContextCompat.getColor(this.activity, R.color.active_device_color));
                            }
                        } else if (((LinearLayout) this.activity.findViewById(R.id.linear_saved_devices)) != null && this.holders[i2].text_state != null) {
                            this.holders[i2].text_state.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                        if (this.holders[i2].linear_image_state != null) {
                            this.holders[i2].linear_image_state.setVisibility(0);
                        }
                    } else if (Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "DragonFly")) {
                        ViewGroup.LayoutParams layoutParams4 = this.holders[i2].itemView.getLayoutParams();
                        if (Control.isAddingDeviceInSearchBleMode) {
                            layoutParams4.height = 0;
                            layoutParams4.width = 0;
                            this.holders[i2].itemView.setLayoutParams(layoutParams4);
                            this.holders[i2].itemView.setVisibility(8);
                        } else {
                            layoutParams4.height = -2;
                            layoutParams4.width = -1;
                            this.holders[i2].itemView.setLayoutParams(layoutParams4);
                            this.holders[i2].itemView.setVisibility(0);
                        }
                        if (this.holders[i2].text_name != null) {
                            this.holders[i2].text_name.setText(this.devices.listDrawer.get(i2).name);
                        }
                        if (this.holders[i2].linear_image_state != null) {
                            this.holders[i2].linear_image_state.setVisibility(0);
                        }
                        LinearLayout linearLayout7 = (LinearLayout) this.activity.findViewById(R.id.linear_saved_devices);
                        if (linearLayout7 != null && this.holders[i2].text_state != null) {
                            this.holders[i2].text_state.setText("4G");
                        }
                        if (this.holders[i2].image_dragonfly_gsm != null) {
                            if (i2 == this.devices.listDrawerPosition) {
                                this.holders[i2].image_dragonfly_gsm.setVisibility(0);
                                this.holders[i2].image_dragonfly_gsm.setImageResource(R.drawable.active_dragonfly_gsm_icon);
                            } else {
                                this.holders[i2].image_dragonfly_gsm.setVisibility(0);
                                int i4 = this.activity.getResources().getConfiguration().uiMode & 48;
                                if (i4 == 16) {
                                    this.holders[i2].image_dragonfly_gsm.setImageResource(R.drawable.inactive_dragonfly_gsm_icon);
                                } else if (i4 == 32) {
                                    this.holders[i2].image_dragonfly_gsm.setImageResource(R.drawable.active_dragonfly_gsm_icon);
                                }
                            }
                        }
                        if (i2 == this.devices.listDrawerPosition) {
                            if (linearLayout7 != null && this.holders[i2].text_state != null) {
                                this.holders[i2].text_state.setTextColor(ContextCompat.getColor(this.activity, R.color.active_device_color));
                            }
                        } else if (linearLayout7 != null && this.holders[i2].text_state != null) {
                            this.holders[i2].text_state.setTextColor(ContextCompat.getColor(this.activity, R.color.inactive_device_color));
                        }
                    }
                }
                if (this.isECO && Objects.equals(this.devices.listDrawer.get(i2).heaterControlDevice, "ECO") && this.holders[i2].image_state1 != null) {
                    if (this.devices.listDrawer.get(i2).isTimersOn) {
                        this.holders[i2].image_state1.setBackgroundResource(R.drawable.active_timers_icon);
                        this.holders[i2].image_state1.setVisibility(0);
                    } else {
                        this.holders[i2].image_state1.setVisibility(8);
                    }
                }
                if (this.holders[i2].button_delete != null) {
                    if (this.stateDeleted) {
                        this.holders[i2].button_delete.setVisibility(0);
                    } else {
                        this.holders[i2].button_delete.setVisibility(8);
                    }
                }
            }
            i2++;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        Log.i(TAG, "getItemCount: " + (this.originalItemsList.size() + 1));
        return this.originalItemsList.size() + 1;
    }
}
