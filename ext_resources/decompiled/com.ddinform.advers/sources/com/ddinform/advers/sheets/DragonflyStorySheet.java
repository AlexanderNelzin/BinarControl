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
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.server.api.HelperHttp;
import com.ddinform.advers.server.api.URL;
import com.ddinform.advers.server.socket.commands.HeaterCommands;
import com.ddinform.advers.server.socket.stages.HeaterStages;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DragonflyStorySheet extends BottomSheetDialogFragment {
    private static final String ARG_DEMO_MODE = "demo_mode";
    private static final String ARG_DEVICE_TYPE = "device_type";
    private static final String ARG_PAIRING = "pairing";
    private static final int DAYS_TO_LOAD = 7;
    private static final int DEVICE_TYPE_AIR = 0;
    private static final int DEVICE_TYPE_LIQUID = 1;
    private static final long FULL_LOAD_INTERVAL = 604800000;
    private static final long LOAD_TIMEOUT_MS = 30000;
    private static final String PREF_LAST_FULL_LOAD = "last_full_load";
    private static final String TAG = "DragonflyStorySheet";
    private HistoryEventAdapter adapter;
    private Button closeButton;
    private FrameLayout emptyContainer;
    private TextView emptyTextView;
    private HelperHttp helperHttp;
    private boolean isDarkMode;
    private String pairing;
    private ExecutorService parseExecutor;
    private RecyclerView recyclerView;
    private SharedPreferences sPrefDevice;
    private String savedSelectedId;
    private SwipeRefreshLayout swipeRefreshLayout;
    private Runnable timeoutRunnable;
    private boolean isLoadingPage = false;
    private int deviceType = 0;
    private boolean isDemoMode = false;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean isDestroyed = false;
    private boolean isRequestInFlight = false;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.StorySheetDialogTheme);
        setCancelable(true);
        if (getArguments() != null) {
            this.pairing = getArguments().getString("pairing");
            this.deviceType = getArguments().getInt(ARG_DEVICE_TYPE, 0);
            this.isDemoMode = getArguments().getBoolean(ARG_DEMO_MODE, false);
        }
        try {
            this.savedSelectedId = requireContext().getSharedPreferences(Terminal.APP_PREFERENCES, 0).getString(Preferences.KEY_SELECTED_DEVICE, Control.globalSelectedIdDevice);
            Context contextRequireContext = requireContext();
            String str = this.savedSelectedId;
            if (str == null) {
                str = "default";
            }
            this.sPrefDevice = contextRequireContext.getSharedPreferences(str, 0);
            this.helperHttp = new HelperHttp(requireContext(), Intents.DRAGONFLY_BROADCAST_ACTION, Intents.INTENT_GET_STORY, "story", this.savedSelectedId);
            this.isDarkMode = (getResources().getConfiguration().uiMode & 48) == 32;
            Log.d(TAG, "onCreate: device=" + this.savedSelectedId);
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
        if (!this.isDemoMode) {
            loadHistory(false);
        } else {
            showDemoData();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        cancelTimeout();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isDestroyed = true;
        this.mainHandler.removeCallbacksAndMessages(null);
        shutdownExecutor();
        HelperHttp helperHttp = this.helperHttp;
        if (helperHttp != null) {
            helperHttp.setStoryCallback(null);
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

    private ExecutorService getOrCreateExecutor() {
        if (this.isDestroyed) {
            return null;
        }
        ExecutorService executorService = this.parseExecutor;
        if (executorService == null || executorService.isShutdown()) {
            this.parseExecutor = Executors.newSingleThreadExecutor();
        }
        return this.parseExecutor;
    }

    private void shutdownExecutor() {
        ExecutorService executorService = this.parseExecutor;
        if (executorService == null || executorService.isShutdown()) {
            return;
        }
        this.parseExecutor.shutdownNow();
        this.parseExecutor = null;
    }

    private void startTimeout() {
        cancelTimeout();
        Runnable runnable = new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m868x9b46ddef();
            }
        };
        this.timeoutRunnable = runnable;
        this.mainHandler.postDelayed(runnable, LOAD_TIMEOUT_MS);
    }

    /* JADX INFO: renamed from: lambda$startTimeout$0$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m868x9b46ddef() {
        if (this.isDestroyed || !this.isRequestInFlight) {
            return;
        }
        this.isRequestInFlight = false;
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
            this.swipeRefreshLayout.setRefreshing(false);
        }
        HistoryEventAdapter historyEventAdapter = this.adapter;
        if (historyEventAdapter == null || historyEventAdapter.getItemCount() == 0) {
            showEmptyState("Нет ответа от сервера");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelTimeout() {
        Runnable runnable = this.timeoutRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
            this.timeoutRunnable = null;
        }
    }

    private void initViews(View view) {
        TextView textView = (TextView) view.findViewById(R.id.titleText);
        if (textView != null) {
            textView.setText("История");
        }
        Button button = (Button) view.findViewById(R.id.closeButton);
        this.closeButton = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m864x93802829(view2);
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

    /* JADX INFO: renamed from: lambda$initViews$1$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m864x93802829(View view) {
        dismiss();
    }

    /* JADX INFO: renamed from: com.ddinform.advers.sheets.DragonflyStorySheet$1, reason: invalid class name */
    class AnonymousClass1 extends RecyclerView.OnScrollListener {
        AnonymousClass1() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager linearLayoutManager;
            if (i2 <= 0 || DragonflyStorySheet.this.isLoadingPage || DragonflyStorySheet.this.adapter == null || !DragonflyStorySheet.this.adapter.hasMorePages() || (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) == null) {
                return;
            }
            if (linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 5) {
                DragonflyStorySheet.this.isLoadingPage = true;
                DragonflyStorySheet.this.mainHandler.postDelayed(new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m869xd7963370();
                    }
                }, 30L);
            }
        }

        /* JADX INFO: renamed from: lambda$onScrolled$0$com-ddinform-advers-sheets-DragonflyStorySheet$1, reason: not valid java name */
        /* synthetic */ void m869xd7963370() {
            if (!DragonflyStorySheet.this.isDestroyed && DragonflyStorySheet.this.adapter != null) {
                DragonflyStorySheet.this.adapter.loadNextPage();
            }
            DragonflyStorySheet.this.isLoadingPage = false;
        }
    }

    private void setupSwipeRefresh() {
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout == null) {
            return;
        }
        swipeRefreshLayout.setColorSchemeColors(ContextCompat.getColor(requireContext(), R.color.primary));
        this.swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda4
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.f$0.m866x8d5efee8();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setupSwipeRefresh$2$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m866x8d5efee8() {
        if (this.isDestroyed) {
            return;
        }
        if (this.isDemoMode) {
            this.swipeRefreshLayout.setRefreshing(false);
            showDemoData();
        } else {
            loadHistory(true);
        }
    }

    private void displayEvents(final List<HistoryEvent> list) {
        if (this.isDestroyed) {
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m862xbb897dca(list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$displayEvents$3$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m862xbb897dca(List list) {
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
                Log.d(TAG, "Displayed " + list.size() + " events for device=" + this.savedSelectedId);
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
        this.mainHandler.post(new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m867xb2f38d69(str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showEmptyState$4$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m867xb2f38d69(String str) {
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

    private void showDemoData() {
        try {
            if (this.isDestroyed) {
                return;
            }
            List<HistoryEvent> listFilterEvents = filterEvents(getDemoEvents());
            if (listFilterEvents == null) {
                listFilterEvents = new ArrayList<>();
            }
            displayEvents(listFilterEvents);
        } catch (Exception e) {
            Log.e(TAG, "Error in showDemoData: " + e.getMessage());
        }
    }

    private List<HistoryEvent> getDemoEvents() {
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        try {
            String[][] strArr = {new String[]{HeaterCommands.START_HEATER, HeaterStages.READY, "45", "212", "2026-03-19 16:05:03", null}, new String[]{HeaterCommands.START_HEATER, HeaterStages.READY, "45", "211", "2026-03-19 16:06:50", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WAIT, "45", "211", "2026-03-19 16:06:54", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WAIT, "45", "211", "2026-03-19 16:07:55", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WAIT, "45", "211", "2026-03-19 16:08:10", null}, new String[]{"stop", HeaterStages.WAIT, "45", "211", "2026-03-19 16:08:14", null}, new String[]{HeaterCommands.START_CIRCULATION, HeaterStages.READY, "45", "211", "2026-03-19 16:08:19", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.CIRCULATION, "37", "211", "2026-03-19 16:40:32", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.CIRCULATION, "37", "211", "2026-03-19 16:41:33", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.CIRCULATION, "37", "211", "2026-03-19 16:42:00", null}, new String[]{"stop", HeaterStages.CIRCULATION, "37", "211", "2026-03-19 16:41:59", null}, new String[]{HeaterCommands.START_HEATER, HeaterStages.READY, "41", "211", "2026-03-19 16:20:32", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WORK, "41", "211", "2026-03-19 16:21:29", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WORK, "41", "211", "2026-03-19 16:22:30", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WORK, "40", "211", "2026-03-19 16:23:31", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WORK, "40", "211", "2026-03-19 16:24:32", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.WORK, "40", "211", "2026-03-19 16:25:33", null}, new String[]{"stop", HeaterStages.WAIT, "40", "211", "2026-03-19 16:26:22", null}, new String[]{HeaterCommands.RECEIVED, HeaterStages.BLOCKING, "44", "210", "2026-03-19 16:03:04", "37"}, new String[]{HeaterCommands.RECEIVED, HeaterStages.BLOCKING, "44", "210", "2026-03-19 16:03:35", "37"}, new String[]{HeaterCommands.RECEIVED, HeaterStages.BLOCKING, "44", "210", "2026-03-19 16:03:55", "37"}};
            for (int i = 0; i < 21; i++) {
                String[] strArr2 = strArr[i];
                HistoryEvent historyEvent = new HistoryEvent();
                historyEvent.command = strArr2[0];
                historyEvent.stage = strArr2[1];
                historyEvent.tempIn = Integer.parseInt(strArr2[2]);
                historyEvent.voltage = Integer.parseInt(strArr2[3]);
                historyEvent.timeStr = strArr2[4] + ".000000";
                historyEvent.time = simpleDateFormat.parse(strArr2[4]);
                historyEvent.error = strArr2[5];
                try {
                    historyEvent.setDeviceType(this.deviceType);
                    arrayList.add(historyEvent);
                } catch (Exception e) {
                    e = e;
                    Log.e(TAG, "Error creating demo events: " + e.getMessage());
                    return arrayList;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return arrayList;
    }

    private void loadHistory(boolean z) {
        long j;
        try {
            if (!this.isDestroyed && this.helperHttp != null) {
                if (!this.isRequestInFlight || z) {
                    this.isRequestInFlight = true;
                    SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
                    if (swipeRefreshLayout != null && !swipeRefreshLayout.isRefreshing()) {
                        this.swipeRefreshLayout.setRefreshing(true);
                    }
                    FrameLayout frameLayout = this.emptyContainer;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                    startTimeout();
                    this.helperHttp.setStoryCallback(new HelperHttp.StoryCallback() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet.2
                        @Override // com.ddinform.advers.server.api.HelperHttp.StoryCallback
                        public void onSuccess(String str) {
                            DragonflyStorySheet.this.isRequestInFlight = false;
                            DragonflyStorySheet.this.cancelTimeout();
                            if (DragonflyStorySheet.this.isDemoMode) {
                                return;
                            }
                            DragonflyStorySheet.this.parseAndDisplayStory(str);
                        }

                        @Override // com.ddinform.advers.server.api.HelperHttp.StoryCallback
                        public void onError(int i) {
                            DragonflyStorySheet.this.isRequestInFlight = false;
                            DragonflyStorySheet.this.cancelTimeout();
                            if (DragonflyStorySheet.this.isDemoMode) {
                                return;
                            }
                            DragonflyStorySheet.this.handleError(i);
                        }
                    });
                    SharedPreferences sharedPreferences = this.sPrefDevice;
                    if (sharedPreferences != null) {
                        j = sharedPreferences.getLong("last_full_load_" + this.pairing, 0L);
                    } else {
                        j = 0;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (!z && j > 0 && jCurrentTimeMillis - j < FULL_LOAD_INTERVAL) {
                        this.helperHttp.getStoryRequest(URL.EVENT_HISTORY, 7);
                        return;
                    }
                    this.helperHttp.getStoryRequest(URL.EVENT_HISTORY);
                    SharedPreferences sharedPreferences2 = this.sPrefDevice;
                    if (sharedPreferences2 != null) {
                        sharedPreferences2.edit().putLong("last_full_load_" + this.pairing, jCurrentTimeMillis).apply();
                    }
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Error loading history: " + e.getMessage());
            this.isRequestInFlight = false;
            cancelTimeout();
            showEmptyState("Ошибка загрузки");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAndDisplayStory(final String str) {
        if (str == null || str.isEmpty() || this.isDestroyed) {
            showEmptyState("Нет данных");
            return;
        }
        ExecutorService orCreateExecutor = getOrCreateExecutor();
        if (orCreateExecutor == null) {
            return;
        }
        orCreateExecutor.execute(new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m865x3aa89452(str);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$parseAndDisplayStory$5$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m865x3aa89452(String str) {
        if (this.isDestroyed) {
            return;
        }
        try {
            List<HistoryEvent> events = parseEvents(str);
            List<HistoryEvent> listFilterEvents = filterEvents(events);
            events.clear();
            if (listFilterEvents == null) {
                listFilterEvents = new ArrayList<>();
            }
            displayEvents(listFilterEvents);
        } catch (Exception e) {
            Log.e(TAG, "Error parsing: " + e.getMessage());
            showEmptyState("Ошибка обработки данных");
        }
    }

    private List<HistoryEvent> parseEvents(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSS", Locale.US);
        simpleDateFormat3.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        simpleDateFormat4.setTimeZone(TimeZone.getTimeZone("UTC"));
        JSONArray jSONArray = new JSONArray(str);
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                HistoryEvent historyEvent = new HistoryEvent();
                historyEvent.command = jSONObject.optString("command", "");
                historyEvent.stage = jSONObject.optString("stage", "");
                historyEvent.tempIn = jSONObject.optInt("temp_in", 0);
                historyEvent.voltage = jSONObject.optInt("voltage", 0);
                historyEvent.timeStr = jSONObject.optString("time", "");
                String strOptString = jSONObject.optString("time_utc", "");
                historyEvent.error = null;
                if (jSONObject.has("error") && !jSONObject.isNull("error")) {
                    try {
                        historyEvent.error = String.valueOf(jSONObject.getInt("error"));
                    } catch (Exception unused) {
                        String strOptString2 = jSONObject.optString("error", "");
                        if (!"null".equals(strOptString2) && !strOptString2.isEmpty()) {
                            historyEvent.error = strOptString2;
                        }
                    }
                }
                historyEvent.setDeviceType(this.deviceType);
                historyEvent.time = null;
                if (!strOptString.isEmpty()) {
                    try {
                        try {
                            historyEvent.time = simpleDateFormat.parse(strOptString);
                        } catch (ParseException unused2) {
                        }
                    } catch (ParseException unused3) {
                        historyEvent.time = simpleDateFormat2.parse(strOptString);
                    }
                }
                if (historyEvent.time == null && !historyEvent.timeStr.isEmpty()) {
                    try {
                        try {
                            historyEvent.time = simpleDateFormat3.parse(historyEvent.timeStr);
                        } catch (ParseException unused4) {
                            historyEvent.time = simpleDateFormat4.parse(historyEvent.timeStr);
                        }
                    } catch (ParseException unused5) {
                        historyEvent.time = new Date();
                    }
                }
                if (historyEvent.time == null) {
                    historyEvent.time = new Date();
                }
                arrayList.add(historyEvent);
            } catch (Exception e) {
                Log.e(TAG, "Error parsing event at " + i + ": " + e.getMessage());
            }
        }
        return arrayList;
    }

    private List<HistoryEvent> filterEvents(List<HistoryEvent> list) {
        if (list == null) {
            return new ArrayList();
        }
        String[] strArr = {HeaterCommands.GET_SETTINGS, "get_timers", "auth_requested"};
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

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(final int i) {
        if (this.isDestroyed) {
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: com.ddinform.advers.sheets.DragonflyStorySheet$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m863x37b7e502(i);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleError$6$com-ddinform-advers-sheets-DragonflyStorySheet, reason: not valid java name */
    /* synthetic */ void m863x37b7e502(int i) {
        String str;
        if (this.isDestroyed) {
            return;
        }
        try {
            SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
            if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
                this.swipeRefreshLayout.setRefreshing(false);
            }
            if (i == 401) {
                str = "Ошибка авторизации";
            } else if (i == 409) {
                str = "Сессия истекла";
            } else if (i == -1) {
                str = "Ошибка сети";
            } else {
                str = "Ошибка сервера " + i;
            }
            if (getContext() != null) {
                Toast.makeText(requireContext(), str, 0).show();
            }
            HistoryEventAdapter historyEventAdapter = this.adapter;
            if (historyEventAdapter == null || historyEventAdapter.getItemCount() == 0) {
                showEmptyState(str);
            }
            Button button = this.closeButton;
            if (button != null) {
                button.setVisibility(0);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error in handleError: " + e.getMessage());
        }
    }
}
