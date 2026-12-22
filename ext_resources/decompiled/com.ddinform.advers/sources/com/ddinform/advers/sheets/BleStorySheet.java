package com.ddinform.advers.sheets;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.socket.commands.HeaterCommands;
import com.ddinform.advers.server.socket.stages.HeaterStages;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class BleStorySheet extends BottomSheetDialogFragment {
    private static final String ARG_DEVICE_TYPE = "device_type";
    private static final int DEVICE_TYPE_AIR = 0;
    private static final int STORY_MAX = 8192;
    private static final String TAG = "BleStorySheet";
    private HistoryEventAdapter adapter;
    private Button closeButton;
    private FrameLayout emptyContainer;
    private TextView emptyTextView;
    private boolean isDarkMode;
    private ExecutorService parseExecutor;
    private RecyclerView recyclerView;
    private SharedPreferences sPrefDevice;
    private String savedSelectedId;
    private SwipeRefreshLayout swipeRefreshLayout;
    private boolean isLoadingPage = false;
    private int deviceType = 0;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean isDestroyed = false;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.StorySheetDialogTheme);
        setCancelable(true);
        if (getArguments() != null) {
            this.deviceType = getArguments().getInt(ARG_DEVICE_TYPE, 0);
        }
        try {
            this.savedSelectedId = requireContext().getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
            Context contextRequireContext = requireContext();
            String str = this.savedSelectedId;
            if (str == null) {
                str = "default";
            }
            this.sPrefDevice = contextRequireContext.getSharedPreferences(str, 0);
            this.isDarkMode = (getResources().getConfiguration().uiMode & 48) == 32;
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate", e);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        bottomSheetDialog.setCancelable(true);
        bottomSheetDialog.setCanceledOnTouchOutside(true);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_story_sheet, viewGroup, false);
        viewInflate.setBackgroundResource(R.drawable.rounded_dialog);
        setCancelable(true);
        initViews(viewInflate);
        setupSwipeRefresh();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        super.onViewCreated(view, bundle);
        if (getDialog() == null || (frameLayout = (FrameLayout) ((BottomSheetDialog) getDialog()).findViewById(com.google.android.material.R.id.design_bottom_sheet)) == null) {
            return;
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        bottomSheetBehaviorFrom.setPeekHeight(0);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        bottomSheetBehaviorFrom.setDraggable(false);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = -1;
        frameLayout.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.isDestroyed = false;
        loadHistory();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isDestroyed = true;
        this.mainHandler.removeCallbacksAndMessages(null);
        ExecutorService executorService = this.parseExecutor;
        if (executorService != null && !executorService.isShutdown()) {
            this.parseExecutor.shutdownNow();
            this.parseExecutor = null;
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.StorySheetDialogTheme;
    }

    private void initViews(View view) {
        TextView textView = (TextView) view.findViewById(R.id.titleText);
        if (textView != null) {
            textView.setText("История");
        }
        Button button = (Button) view.findViewById(R.id.closeButton);
        this.closeButton = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.BleStorySheet$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m849lambda$initViews$0$comddinformadverssheetsBleStorySheet(view2);
                }
            });
        }
        this.swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.swipeRefreshLayout);
        this.emptyContainer = (FrameLayout) view.findViewById(R.id.emptyContainer);
        TextView textView2 = (TextView) view.findViewById(R.id.emptyTextView);
        this.emptyTextView = textView2;
        if (textView2 != null) {
            textView2.setText("История пока пуста");
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            this.recyclerView.setItemAnimator(null);
            this.recyclerView.setHasFixedSize(false);
            HistoryEventAdapter historyEventAdapter = new HistoryEventAdapter(requireContext());
            this.adapter = historyEventAdapter;
            this.recyclerView.setAdapter(historyEventAdapter);
            this.recyclerView.addOnScrollListener(new AnonymousClass1());
        }
    }

    /* JADX INFO: renamed from: lambda$initViews$0$com-ddinform-advers-sheets-BleStorySheet, reason: not valid java name */
    /* synthetic */ void m849lambda$initViews$0$comddinformadverssheetsBleStorySheet(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: com.ddinform.advers.sheets.BleStorySheet$1, reason: invalid class name */
    class AnonymousClass1 extends RecyclerView.OnScrollListener {
        AnonymousClass1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager linearLayoutManager;
            if (i2 <= 0 || BleStorySheet.this.isLoadingPage || BleStorySheet.this.adapter == null || !BleStorySheet.this.adapter.hasMorePages() || (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) == null) {
                return;
            }
            if (linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 5) {
                BleStorySheet.this.isLoadingPage = true;
                BleStorySheet.this.mainHandler.postDelayed(new Runnable() { // from class: com.ddinform.advers.sheets.BleStorySheet$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m853lambda$onScrolled$0$comddinformadverssheetsBleStorySheet$1();
                    }
                }, 30L);
            }
        }

        /* JADX INFO: renamed from: lambda$onScrolled$0$com-ddinform-advers-sheets-BleStorySheet$1, reason: not valid java name */
        /* synthetic */ void m853lambda$onScrolled$0$comddinformadverssheetsBleStorySheet$1() {
            if (!BleStorySheet.this.isDestroyed && BleStorySheet.this.adapter != null) {
                BleStorySheet.this.adapter.loadNextPage();
            }
            BleStorySheet.this.isLoadingPage = false;
        }
    }

    private void setupSwipeRefresh() {
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setColorSchemeColors(ContextCompat.getColor(requireContext(), R.color.primary));
        this.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.ddinform.advers.sheets.BleStorySheet$$ExternalSyntheticLambda4
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.f$0.m851xd8637e64();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSwipeRefresh$1$com-ddinform-advers-sheets-BleStorySheet, reason: not valid java name */
    /* synthetic */ void m851xd8637e64() {
        if (this.isDestroyed) {
            return;
        }
        loadHistory();
    }

    private void loadHistory() {
        if (this.isDestroyed || this.sPrefDevice == null) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout != null && !swipeRefreshLayout.isRefreshing()) {
            this.swipeRefreshLayout.setRefreshing(true);
        }
        ExecutorService executorService = this.parseExecutor;
        if (executorService == null || executorService.isShutdown()) {
            this.parseExecutor = Executors.newSingleThreadExecutor();
        }
        this.parseExecutor.execute(new Runnable() { // from class: com.ddinform.advers.sheets.BleStorySheet$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m850lambda$loadHistory$2$comddinformadverssheetsBleStorySheet();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$loadHistory$2$com-ddinform-advers-sheets-BleStorySheet, reason: not valid java name */
    /* synthetic */ void m850lambda$loadHistory$2$comddinformadverssheetsBleStorySheet() {
        if (this.isDestroyed) {
            return;
        }
        try {
            List<HistoryEvent> listFilterEvents = filterEvents(convertToHistoryEvents(readEventsFromPrefs()));
            if (listFilterEvents == null) {
                listFilterEvents = new ArrayList<>();
            }
            Collections.reverse(listFilterEvents);
            displayEvents(listFilterEvents);
        } catch (Exception e) {
            Log.e(TAG, "Error loading BLE history: " + e.getMessage());
            showEmptyState("Ошибка загрузки");
        }
    }

    private List<BleRawEvent> readEventsFromPrefs() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8192; i++) {
            long j = this.sPrefDevice.getLong(Preferences.KEY_STORY_UNIX + i, -1L);
            if (j == -1) {
                break;
            }
            int i2 = this.sPrefDevice.getInt(Preferences.KEY_STORY_CODE + i, -1);
            if (i2 == -1) {
                break;
            }
            BleRawEvent bleRawEvent = new BleRawEvent(null);
            bleRawEvent.unix = j;
            bleRawEvent.code = i2;
            arrayList.add(bleRawEvent);
        }
        Log.d(TAG, "Read " + arrayList.size() + " BLE events from prefs");
        return arrayList;
    }

    private List<HistoryEvent> convertToHistoryEvents(List<BleRawEvent> list) {
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.US);
        for (BleRawEvent bleRawEvent : list) {
            HistoryEvent historyEvent = new HistoryEvent();
            historyEvent.setDeviceType(this.deviceType);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(bleRawEvent.unix * 1000);
            historyEvent.time = calendar.getTime();
            historyEvent.timeStr = simpleDateFormat.format(historyEvent.time);
            historyEvent.tempIn = 0;
            historyEvent.voltage = 0;
            historyEvent.error = null;
            if (bleRawEvent.code >= 128) {
                historyEvent.command = "stop";
                historyEvent.stage = HeaterStages.WORK;
                historyEvent.error = String.valueOf(bleRawEvent.code - 128);
            } else {
                switch (bleRawEvent.code) {
                    case 0:
                        historyEvent.command = "power_on";
                        historyEvent.stage = HeaterStages.READY;
                        break;
                    case 1:
                        historyEvent.command = HeaterCommands.START_HEATER;
                        historyEvent.stage = HeaterStages.READY;
                        break;
                    case 2:
                        historyEvent.command = "stop";
                        historyEvent.stage = HeaterStages.WORK;
                        break;
                    case 3:
                    case 4:
                        historyEvent.command = HeaterCommands.START_CIRCULATION;
                        historyEvent.stage = HeaterStages.READY;
                        break;
                    case 5:
                    case 6:
                        historyEvent.command = "ble_heating";
                        historyEvent.stage = HeaterStages.WORK;
                        break;
                    case 7:
                        historyEvent.command = "ble_standby";
                        historyEvent.stage = HeaterStages.WAIT;
                        break;
                    case 8:
                        historyEvent.command = "ble_blowout";
                        historyEvent.stage = HeaterStages.CIRCULATION;
                        break;
                    case 9:
                        historyEvent.command = "stop";
                        historyEvent.stage = HeaterStages.WORK;
                        break;
                    case 10:
                        historyEvent.command = "ble_ventilation";
                        historyEvent.stage = HeaterStages.CIRCULATION;
                        break;
                    case 11:
                        historyEvent.command = "ble_pump";
                        historyEvent.stage = HeaterStages.CIRCULATION;
                        break;
                    case 12:
                        historyEvent.command = "settings_change";
                        historyEvent.stage = "";
                        break;
                    default:
                        historyEvent.command = HeaterCommands.RECEIVED;
                        historyEvent.stage = HeaterStages.READY;
                        break;
                }
            }
            arrayList.add(historyEvent);
        }
        return arrayList;
    }

    private List<HistoryEvent> filterEvents(List<HistoryEvent> list) {
        if (list == null) {
            return new ArrayList();
        }
        String[] strArr = {HeaterCommands.GET_SETTINGS, "get_timers", "auth_requested", "power_on", "settings_change", "ble_blowout"};
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HistoryEvent historyEvent = null;
        for (HistoryEvent historyEvent2 : list) {
            if (historyEvent2 != null && !isIgnoredCommand(historyEvent2.command, strArr) && (!HeaterCommands.RECEIVED.equals(historyEvent2.command) || !HeaterStages.READY.equals(historyEvent2.stage))) {
                if (!"stop".equals(historyEvent2.command) || !HeaterStages.READY.equals(historyEvent2.stage)) {
                    if (HeaterCommands.RECEIVED.equals(historyEvent2.command)) {
                        if (historyEvent != null) {
                            arrayList.add(historyEvent);
                            historyEvent = null;
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2.add(historyEvent2);
                        } else {
                            HistoryEvent historyEvent3 = arrayList2.get(arrayList2.size() - 1);
                            if (historyEvent3.stage != null && historyEvent3.stage.equals(historyEvent2.stage)) {
                                arrayList2.add(historyEvent2);
                            } else {
                                processReceivedGroup(arrayList2, arrayList);
                                arrayList2.clear();
                                arrayList2.add(historyEvent2);
                            }
                        }
                    } else if (isStartStopCommand(historyEvent2.command)) {
                        if (!arrayList2.isEmpty()) {
                            processReceivedGroup(arrayList2, arrayList);
                            arrayList2.clear();
                        }
                        if ((historyEvent == null || !isSameCommandStage(historyEvent, historyEvent2)) && historyEvent != null) {
                            arrayList.add(historyEvent);
                        }
                        historyEvent = historyEvent2;
                    } else {
                        if (!arrayList2.isEmpty()) {
                            processReceivedGroup(arrayList2, arrayList);
                            arrayList2.clear();
                        }
                        if (historyEvent != null) {
                            arrayList.add(historyEvent);
                            historyEvent = null;
                        }
                        arrayList.add(historyEvent2);
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            processReceivedGroup(arrayList2, arrayList);
        }
        if (historyEvent != null) {
            arrayList.add(historyEvent);
        }
        return arrayList;
    }

    private boolean isSameCommandStage(HistoryEvent historyEvent, HistoryEvent historyEvent2) {
        if (historyEvent != null && historyEvent2 != null) {
            boolean z = (historyEvent.command == null && historyEvent2.command == null) || (historyEvent.command != null && historyEvent.command.equals(historyEvent2.command));
            boolean z2 = (historyEvent.stage == null && historyEvent2.stage == null) || (historyEvent.stage != null && historyEvent.stage.equals(historyEvent2.stage));
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    private void processReceivedGroup(List<HistoryEvent> list, List<HistoryEvent> list2) {
        HistoryEvent historyEventCreateGroupedEvent;
        if (list == null || list.isEmpty() || list.size() <= 2 || (historyEventCreateGroupedEvent = createGroupedEvent(list)) == null) {
            return;
        }
        list2.add(historyEventCreateGroupedEvent);
    }

    private HistoryEvent createGroupedEvent(List<HistoryEvent> list) {
        if (list != null && list.size() >= 3) {
            try {
                HistoryEvent historyEvent = list.get(0);
                HistoryEvent historyEvent2 = list.get(list.size() - 1);
                if (historyEvent != null && historyEvent2 != null) {
                    HistoryEvent historyEvent3 = new HistoryEvent();
                    historyEvent3.command = HeaterCommands.RECEIVED;
                    historyEvent3.stage = historyEvent.stage;
                    historyEvent3.tempIn = historyEvent2.tempIn;
                    historyEvent3.voltage = historyEvent2.voltage;
                    historyEvent3.time = historyEvent.time;
                    historyEvent3.timeStr = historyEvent.timeStr;
                    historyEvent3.error = historyEvent2.error;
                    historyEvent3.duration = calculateDuration(historyEvent.time, historyEvent2.time);
                    historyEvent3.isGrouped = true;
                    historyEvent3.setDeviceType(this.deviceType);
                    return historyEvent3;
                }
                return null;
            } catch (Exception e) {
                Log.e(TAG, "Error creating grouped event: " + e.getMessage());
            }
        }
        return null;
    }

    private boolean isStartStopCommand(String str) {
        return HeaterCommands.START_CIRCULATION.equals(str) || HeaterCommands.START_HEATER.equals(str) || "stop".equals(str);
    }

    private boolean isIgnoredCommand(String str, String[] strArr) {
        if (str == null) {
            return true;
        }
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private String calculateDuration(Date date, Date date2) {
        if (date != null && date2 != null) {
            try {
                long jAbs = Math.abs(date2.getTime() - date.getTime());
                long hours = TimeUnit.MILLISECONDS.toHours(jAbs);
                long minutes = TimeUnit.MILLISECONDS.toMinutes(jAbs) % 60;
                if (hours <= 0) {
                    if (minutes > 0) {
                        return minutes + " мин";
                    }
                    return "< 1 мин";
                }
                if (minutes <= 0) {
                    return hours + " ч";
                }
                return hours + " ч " + minutes + " мин";
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private void displayEvents(final List<HistoryEvent> list) {
        if (this.isDestroyed) {
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.ddinform.advers.sheets.BleStorySheet$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m848lambda$displayEvents$3$comddinformadverssheetsBleStorySheet(list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$displayEvents$3$com-ddinform-advers-sheets-BleStorySheet, reason: not valid java name */
    /* synthetic */ void m848lambda$displayEvents$3$comddinformadverssheetsBleStorySheet(List list) {
        if (this.isDestroyed || getActivity() == null) {
            return;
        }
        try {
            SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
            if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
                this.swipeRefreshLayout.setRefreshing(false);
            }
            if (list != null && !list.isEmpty()) {
                FrameLayout frameLayout = this.emptyContainer;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                RecyclerView recyclerView = this.recyclerView;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                HistoryEventAdapter historyEventAdapter = this.adapter;
                if (historyEventAdapter != null) {
                    historyEventAdapter.setEvents(list);
                }
                Button button = this.closeButton;
                if (button != null) {
                    button.setVisibility(0);
                }
                Log.d(TAG, "Displayed " + list.size() + " BLE events");
                return;
            }
            showEmptyState("История пока пуста");
        } catch (Exception e) {
            Log.e(TAG, "Error displaying events: " + e.getMessage());
        }
    }

    private void showEmptyState(final String str) {
        if (this.isDestroyed) {
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.ddinform.advers.sheets.BleStorySheet$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m852lambda$showEmptyState$4$comddinformadverssheetsBleStorySheet(str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showEmptyState$4$com-ddinform-advers-sheets-BleStorySheet, reason: not valid java name */
    /* synthetic */ void m852lambda$showEmptyState$4$comddinformadverssheetsBleStorySheet(String str) {
        if (this.isDestroyed || getActivity() == null) {
            return;
        }
        try {
            SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
            if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
                this.swipeRefreshLayout.setRefreshing(false);
            }
            FrameLayout frameLayout = this.emptyContainer;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView = this.emptyTextView;
            if (textView != null) {
                textView.setText(str);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            Button button = this.closeButton;
            if (button != null) {
                button.setVisibility(0);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error showing empty state: " + e.getMessage());
        }
    }

    private static class BleRawEvent {
        int code;
        long unix;

        private BleRawEvent() {
        }

        /* synthetic */ BleRawEvent(AnonymousClass1 anonymousClass1) {
            this();
        }
    }
}
