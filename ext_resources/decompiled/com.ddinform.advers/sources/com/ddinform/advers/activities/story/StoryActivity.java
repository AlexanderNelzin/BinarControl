package com.ddinform.advers.activities.story;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatActivity;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.github.mikephil.charting.data.Entry;
import com.jasim.circulargradientseekbar.CircularSeekBar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class StoryActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.story.StoryActivity";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    public static final int STORY_MAX = 8192;
    private static final String TAG = "StoryActivity";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    static SimpleAdapter adapterList;
    public static boolean isAction;
    public static boolean isNewData;
    private static ArrayList<HashMap<String, Object>> mCatList;
    public static SharedPreferences sPrefClear;
    private static int startPointStory;
    public static StoryArray[] storyArray;
    private static StoryArray[] storyDayArray;
    private ToggleButton[] btnDays;
    Intent intentAll;
    boolean isInfiniteScreenPressed;
    LinearLayout linearStoryCardLayout;
    private ListView listStory;
    Timer mTimer;
    private int modeStory;
    RelativeLayout relativeStoryLoadingLayout;
    private HorizontalScrollView scrollDays;
    CircularSeekBar seekLoading;
    ArrayList<Entry> arrayData = new ArrayList<>();
    Calendar calendarMonth = Calendar.getInstance();
    Calendar calendarNow = Calendar.getInstance();

    private static class StoryArray {
        public long unix = -1;
        public int week = -1;
        public int hour = -1;
        public int minute = -1;
        public int code = -1;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        StatusBarUtils.setupTransparentStatusBar(this);
        setRequestedOrientation(1);
        setContentView(R.layout.activity_story);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        this.relativeStoryLoadingLayout = (RelativeLayout) findViewById(R.id.relative_layout_loading_story);
        this.linearStoryCardLayout = (LinearLayout) findViewById(R.id.linear_story_card);
        viewCreated();
        intentToStory(getIntent());
        viewStory();
        viewMonth();
        viewDays();
        setDays();
        this.intentAll = getIntent();
        setHandler();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new AnonymousClass1(), 100L, 1000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.story.StoryActivity$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (StoryActivity.isAction && StoryActivity.isNewData) {
                StoryActivity.isNewData = false;
                if (StoryActivity.sPrefClear != null) {
                    StoryActivity.this.intentAll = StoryActivity.preferencesToIntent(StoryActivity.sPrefClear);
                    Log.i(StoryActivity.TAG, "handlerStory, intentToStory...");
                    StoryActivity storyActivity = StoryActivity.this;
                    storyActivity.intentToStory(storyActivity.intentAll);
                    Log.i(StoryActivity.TAG, "handlerStory, intentToStory ok");
                    StoryActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.story.StoryActivity$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m535x1b903ca5();
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-activities-story-StoryActivity$1, reason: not valid java name */
        /* synthetic */ void m535x1b903ca5() {
            Log.i(StoryActivity.TAG, "handlerStory, viewStory...");
            StoryActivity.this.viewStory();
            Log.i(StoryActivity.TAG, "handlerStory, viewStory ok");
            StoryActivity.this.viewMonth();
            StoryActivity.this.viewDays();
            StoryActivity.this.setDays();
        }
    }

    public void onClickCancel(View view) {
        finish();
    }

    public void onClickClear(View view) {
        SharedPreferences sharedPreferences = sPrefClear;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (int i = 0; i < 8192; i++) {
                editorEdit.putLong(Preferences.KEY_STORY_UNIX + i, -1L);
            }
            editorEdit.apply();
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RELOAD_STORY, true);
            sendBroadcast(intent);
        }
    }

    public void viewDays() {
        ToggleButton[] toggleButtonArr = new ToggleButton[32];
        this.btnDays = toggleButtonArr;
        toggleButtonArr[1] = (ToggleButton) findViewById(R.id.btn_day_1);
        this.btnDays[2] = (ToggleButton) findViewById(R.id.btn_day_2);
        this.btnDays[3] = (ToggleButton) findViewById(R.id.btn_day_3);
        this.btnDays[4] = (ToggleButton) findViewById(R.id.btn_day_4);
        this.btnDays[5] = (ToggleButton) findViewById(R.id.btn_day_5);
        this.btnDays[6] = (ToggleButton) findViewById(R.id.btn_day_6);
        this.btnDays[7] = (ToggleButton) findViewById(R.id.btn_day_7);
        this.btnDays[8] = (ToggleButton) findViewById(R.id.btn_day_8);
        this.btnDays[9] = (ToggleButton) findViewById(R.id.btn_day_9);
        this.btnDays[10] = (ToggleButton) findViewById(R.id.btn_day_10);
        this.btnDays[11] = (ToggleButton) findViewById(R.id.btn_day_11);
        this.btnDays[12] = (ToggleButton) findViewById(R.id.btn_day_12);
        this.btnDays[13] = (ToggleButton) findViewById(R.id.btn_day_13);
        this.btnDays[14] = (ToggleButton) findViewById(R.id.btn_day_14);
        this.btnDays[15] = (ToggleButton) findViewById(R.id.btn_day_15);
        this.btnDays[16] = (ToggleButton) findViewById(R.id.btn_day_16);
        this.btnDays[17] = (ToggleButton) findViewById(R.id.btn_day_17);
        this.btnDays[18] = (ToggleButton) findViewById(R.id.btn_day_18);
        this.btnDays[19] = (ToggleButton) findViewById(R.id.btn_day_19);
        this.btnDays[20] = (ToggleButton) findViewById(R.id.btn_day_20);
        this.btnDays[21] = (ToggleButton) findViewById(R.id.btn_day_21);
        this.btnDays[22] = (ToggleButton) findViewById(R.id.btn_day_22);
        this.btnDays[23] = (ToggleButton) findViewById(R.id.btn_day_23);
        this.btnDays[24] = (ToggleButton) findViewById(R.id.btn_day_24);
        this.btnDays[25] = (ToggleButton) findViewById(R.id.btn_day_25);
        this.btnDays[26] = (ToggleButton) findViewById(R.id.btn_day_26);
        this.btnDays[27] = (ToggleButton) findViewById(R.id.btn_day_27);
        this.btnDays[28] = (ToggleButton) findViewById(R.id.btn_day_28);
        this.btnDays[29] = (ToggleButton) findViewById(R.id.btn_day_29);
        this.btnDays[30] = (ToggleButton) findViewById(R.id.btn_day_30);
        this.btnDays[31] = (ToggleButton) findViewById(R.id.btn_day_31);
    }

    public void setDays() {
        ToggleButton toggleButton;
        ToggleButton toggleButton2;
        int maxDaysInMonth = getMaxDaysInMonth(this.calendarMonth.get(2), this.calendarMonth.get(1));
        for (int i = 1; i <= maxDaysInMonth; i++) {
            ToggleButton[] toggleButtonArr = this.btnDays;
            if (i < toggleButtonArr.length && (toggleButton2 = toggleButtonArr[i]) != null) {
                toggleButton2.setVisibility(0);
                this.btnDays[i].setChecked(true);
            }
        }
        for (int i2 = maxDaysInMonth + 1; i2 <= 31; i2++) {
            ToggleButton[] toggleButtonArr2 = this.btnDays;
            if (i2 < toggleButtonArr2.length && (toggleButton = toggleButtonArr2[i2]) != null) {
                toggleButton.setVisibility(8);
                this.btnDays[i2].setChecked(false);
            }
        }
        Timer timer = new Timer();
        timer.schedule(new AnonymousClass2(timer), 500L, 1000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.story.StoryActivity$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        final /* synthetic */ Timer val$mTimer;

        AnonymousClass2(Timer timer) {
            this.val$mTimer = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            StoryActivity storyActivity = StoryActivity.this;
            final Timer timer = this.val$mTimer;
            storyActivity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.story.StoryActivity$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m536x1b903ca6(timer);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-activities-story-StoryActivity$2, reason: not valid java name */
        /* synthetic */ void m536x1b903ca6(Timer timer) {
            StoryActivity.this.scrollDays.smoothScrollTo(10000, 0);
            timer.cancel();
            timer.purge();
        }
    }

    public static int getMaxDaysInMonth(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        calendar.set(2, i + 1);
        calendar.set(1, i2);
        calendar.set(5, calendar.get(5) - 1);
        return calendar.get(5);
    }

    public void viewMonth() {
        ((TextView) findViewById(R.id.story_month)).setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
    }

    public void onClickMonthBack(View view) {
        if ((this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) - (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12)) < 5) {
            TextView textView = (TextView) findViewById(R.id.story_month);
            this.calendarMonth.add(2, -1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewStory();
        }
    }

    public void onClickMonthNext(View view) {
        if (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12) < this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) {
            TextView textView = (TextView) findViewById(R.id.story_month);
            this.calendarMonth.add(2, 1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewStory();
        }
    }

    public void viewCreated() {
        this.modeStory = -1;
        storyArray = new StoryArray[8192];
        startPointStory = 0;
        storyDayArray = new StoryArray[8192];
        mCatList = new ArrayList<>();
        this.listStory = (ListView) findViewById(R.id.list_story);
        this.scrollDays = (HorizontalScrollView) findViewById(R.id.scroll_days);
    }

    public static void oldProtocolStoryToPreferences(SharedPreferences sharedPreferences, int[] iArr) {
        int i;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Calendar calendar = Calendar.getInstance();
        int i2 = 0;
        while (i2 < 16 && ((i = iArr[i2 + 1]) != 0 || iArr[i2 + 2] != 0 || iArr[i2 + 3] != 0 || iArr[i2 + 4] != 0)) {
            int i3 = i >> 5;
            int i4 = i & 31;
            int i5 = iArr[i2 + 2];
            i2 += 4;
            int i6 = iArr[i2];
            int i7 = calendar.get(7);
            int i8 = i7 <= 1 ? 6 : i7 - 2;
            int i9 = i3 > i8 ? (i3 - i8) - 7 : i3 - i8;
            calendar.add(5, i9);
            calendar.set(11, i4);
            calendar.set(12, i5);
            calendar.set(13, 0);
            long timeInMillis = calendar.getTimeInMillis() / 1000;
            Log.e(TAG, "OLD STORY DELTA " + i9);
            Log.e(TAG, "OLD STORY HOUR " + i4);
            Log.e(TAG, "OLD STORY MINUTE " + i5);
            Log.e(TAG, "OLD STORY WEEK " + i3);
            Log.e(TAG, "OLD STORY WEEKDAY " + i8);
            Log.e(TAG, "OLD STORY DATE 5");
            for (int i10 = 0; i10 < 8192; i10++) {
                long j = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i10, -1L);
                if (j == -1) {
                    Log.i(TAG, "oldProtocolStoryToPreferences, unix:" + timeInMillis + ", code:" + i6);
                    StringBuilder sb = new StringBuilder(Preferences.KEY_STORY_UNIX);
                    sb.append(i10);
                    editorEdit.putLong(sb.toString(), timeInMillis);
                    editorEdit.putInt(Preferences.KEY_STORY_CODE + i10, i6);
                    isNewData = true;
                    break;
                }
                if (j == timeInMillis) {
                    if (sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i10, -1) == i6) {
                        break;
                    }
                }
            }
        }
        editorEdit.apply();
    }

    public static void newProtocolStoryToPreferences(SharedPreferences sharedPreferences, long j, int i) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (int i2 = 0; i2 < 8192; i2++) {
            long j2 = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i2, -1L);
            if (j2 == -1) {
                Log.i(TAG, "newProtocolStoryToPreferences, unix:" + j + ", code:" + i);
                StringBuilder sb = new StringBuilder(Preferences.KEY_STORY_UNIX);
                sb.append(i2);
                editorEdit.putLong(sb.toString(), j);
                editorEdit.putInt(Preferences.KEY_STORY_CODE + i2, i);
                isNewData = true;
            } else {
                if (j2 == j) {
                    if (sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i2, -1) == i) {
                        Log.i(TAG, "newProtocolStoryToPreferences is use, unix:" + j + ", code:" + i + ", time:" + new Date(1000 * j).toString());
                    }
                }
            }
            editorEdit.apply();
        }
        Log.e(TAG, "newProtocolStoryToPreferences is full, last unix date:" + new Date(sharedPreferences.getLong("STORY_UNIX8191", -1L) * 1000).toString());
        editorEdit.apply();
    }

    public void intentToStory(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            long[] longArray = extras.getLongArray(Intents.INTENT_STORY_UNIX_ARRAY);
            int[] intArray = extras.getIntArray(Intents.INTENT_STORY_CODE_ARRAY);
            for (int i = 0; i < 8192; i++) {
                storyArray[i] = new StoryArray();
            }
            int i2 = 0;
            for (int i3 = 0; i3 < longArray.length; i3++) {
                if (longArray[i3] > 0 && i3 < intArray.length) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(longArray[i3] * 1000);
                    int i4 = calendar.get(7);
                    int i5 = i4 <= 1 ? 6 : i4 - 2;
                    calendar.get(2);
                    Log.i(TAG, "intentToStory, unix:" + longArray[i3] + ", code:" + intArray[i3]);
                    storyArray[i2].unix = longArray[i3];
                    storyArray[i2].week = i5;
                    storyArray[i2].hour = calendar.get(11);
                    storyArray[i2].minute = calendar.get(12);
                    storyArray[i2].code = intArray[i3];
                    i2++;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.story.StoryActivity$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m534x8cffa3a4();
                        }
                    }, 5000L);
                    if (i2 >= storyArray.length) {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "intentToStory, exception: " + e);
        }
    }

    /* JADX INFO: renamed from: lambda$intentToStory$1$com-ddinform-advers-activities-story-StoryActivity, reason: not valid java name */
    /* synthetic */ void m534x8cffa3a4() {
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.story.StoryActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m533x5f270945();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$intentToStory$0$com-ddinform-advers-activities-story-StoryActivity, reason: not valid java name */
    /* synthetic */ void m533x5f270945() {
        RelativeLayout relativeLayout = this.relativeStoryLoadingLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = this.linearStoryCardLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public static Intent preferencesToIntent(SharedPreferences sharedPreferences) {
        sPrefClear = sharedPreferences;
        try {
            long[] jArr = new long[8192];
            int[] iArr = new int[8192];
            Intent intent = new Intent();
            int i = 0;
            for (int i2 = 0; i2 < 8192; i2++) {
                long j = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i2, -1L);
                if (j == -1) {
                    break;
                }
                int i3 = sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i2, -1);
                Log.i(TAG, "Story, preferencesToIntent, unix:" + j + ", code:" + i3 + ", x:" + i2);
                if (i3 == -1) {
                    break;
                }
                jArr[i] = j;
                iArr[i] = i3;
                i++;
                if (i >= 8192) {
                    break;
                }
            }
            intent.putExtra(Intents.INTENT_STORY_UNIX_ARRAY, jArr);
            intent.putExtra(Intents.INTENT_STORY_CODE_ARRAY, iArr);
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void viewStory() {
        long j;
        long j2;
        char c;
        String[] strArr = {getString(R.string.story_0), getString(R.string.story_1), getString(R.string.story_2), getString(R.string.story_3), getString(R.string.story_4), getString(R.string.story_5), getString(R.string.story_6), getString(R.string.story_7), getString(R.string.story_8), getString(R.string.story_9), getString(R.string.story_10), getString(R.string.story_11), getString(R.string.story_12)};
        int[] iArr = {R.drawable.story_image_power_green, R.drawable.story_start, R.drawable.story_stop, R.drawable.story_blow, R.drawable.story_start, R.drawable.heating_active_icon, R.drawable.heating_active_icon, R.drawable.heating_inactive_icon, R.drawable.story_blow, R.drawable.heating_inactive_icon, R.drawable.story_blow, R.drawable.active_pump_icon, R.drawable.story_setup};
        new String[]{getString(R.string.story_mo), getString(R.string.story_tu), getString(R.string.story_we), getString(R.string.story_th), getString(R.string.story_fr), getString(R.string.story_sa), getString(R.string.story_su)};
        String[] strArr2 = {getString(R.string.story_month0), getString(R.string.story_month1), getString(R.string.story_month2), getString(R.string.story_month3), getString(R.string.story_month4), getString(R.string.story_month5), getString(R.string.story_month6), getString(R.string.story_month7), getString(R.string.story_month8), getString(R.string.story_month9), getString(R.string.story_month10), getString(R.string.story_month11)};
        for (int i = 0; i < 8192; i++) {
            storyDayArray[i] = new StoryArray();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = 1000;
            if (i2 >= 8192) {
                break;
            }
            if (storyArray[i2].unix > 0) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(storyArray[i2].unix * 1000);
                if (calendar.get(2) == this.calendarMonth.get(2)) {
                    storyDayArray[i3].unix = storyArray[i2].unix;
                    storyDayArray[i3].week = storyArray[i2].week;
                    storyDayArray[i3].hour = storyArray[i2].hour;
                    storyDayArray[i3].minute = storyArray[i2].minute;
                    storyDayArray[i3].code = storyArray[i2].code;
                    i3++;
                    if (i3 >= storyDayArray.length) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i2++;
        }
        bubbleSorterStory(i3);
        ArrayList<HashMap<String, Object>> arrayList = mCatList;
        if (arrayList != null) {
            arrayList.clear();
        }
        int i4 = -1;
        int i5 = 0;
        while (i5 < i3) {
            if (storyDayArray[i5].week != i4) {
                i4 = storyDayArray[i5].week;
                Calendar calendar2 = Calendar.getInstance();
                c = 0;
                j2 = j;
                calendar2.setTimeInMillis(storyDayArray[i5].unix * j2);
                String string = Integer.toString(calendar2.get(5));
                int i6 = calendar2.get(2);
                if (i6 < 12) {
                    string = string + " " + strArr2[i6];
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put(DESCRIPTION, string);
                ArrayList<HashMap<String, Object>> arrayList2 = mCatList;
                if (arrayList2 != null) {
                    arrayList2.add(map);
                }
            } else {
                j2 = j;
                c = 0;
            }
            String strTimeToString = timeToString(storyDayArray[i5].hour, storyDayArray[i5].minute);
            if (storyDayArray[i5].code < 128) {
                HashMap<String, Object> map2 = new HashMap<>();
                if (storyDayArray[i5].code < 13) {
                    map2.put(TITLE, strArr[storyDayArray[i5].code]);
                } else {
                    map2.put(TITLE, "");
                }
                map2.put(TIME, strTimeToString);
                if (storyDayArray[i5].code < 13) {
                    map2.put(ICON, Integer.valueOf(iArr[storyDayArray[i5].code]));
                } else {
                    map2.put(ICON, Integer.valueOf(iArr[c]));
                }
                ArrayList<HashMap<String, Object>> arrayList3 = mCatList;
                if (arrayList3 != null) {
                    arrayList3.add(map2);
                }
            } else {
                HashMap<String, Object> map3 = new HashMap<>();
                map3.put(TITLE, getString(R.string.story_fault) + (storyDayArray[i5].code - 128));
                map3.put(TIME, strTimeToString);
                map3.put(ICON, Integer.valueOf(R.drawable.dark_alert_icon));
                ArrayList<HashMap<String, Object>> arrayList4 = mCatList;
                if (arrayList4 != null) {
                    arrayList4.add(map3);
                }
            }
            i5++;
            j = j2;
        }
        if (this.listStory != null) {
            adapterList = new SimpleAdapter(this, mCatList, R.layout.list_data, new String[]{TIME, TITLE, DESCRIPTION, ICON}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img});
            Parcelable parcelableOnSaveInstanceState = this.listStory.onSaveInstanceState();
            this.listStory.setAdapter((ListAdapter) adapterList);
            this.listStory.onRestoreInstanceState(parcelableOnSaveInstanceState);
            AnonymousClass1 anonymousClass1 = null;
            this.listStory.setOnItemClickListener(new DrawerItemClickListener(anonymousClass1));
            this.listStory.setOnItemLongClickListener(new DrawerItemLongClickListener(anonymousClass1));
        }
    }

    private void toSwapStory(int i, int i2) {
        StoryArray[] storyArrayArr = storyDayArray;
        StoryArray storyArray2 = storyArrayArr[i];
        storyArrayArr[i] = storyArrayArr[i2];
        storyArrayArr[i2] = storyArray2;
    }

    public void bubbleSorterStory(int i) {
        for (int i2 = i - 1; i2 >= 1; i2--) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                if (storyDayArray[i3].unix < storyDayArray[i4].unix) {
                    toSwapStory(i3, i4);
                }
                i3 = i4;
            }
        }
    }

    private static class DrawerItemClickListener implements AdapterView.OnItemClickListener {
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        }

        private DrawerItemClickListener() {
        }

        /* synthetic */ DrawerItemClickListener(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private static class DrawerItemLongClickListener implements AdapterView.OnItemLongClickListener {
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            return true;
        }

        private DrawerItemLongClickListener() {
        }

        /* synthetic */ DrawerItemLongClickListener(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private String timeToString(int i, int i2) {
        if (!Control.is12H) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (i > 12) {
            return String.format(getString(R.string.timerTime), Integer.valueOf(i - 12), Integer.valueOf(i2)) + "pm";
        }
        return String.format(getString(R.string.timerTime), Integer.valueOf(i), Integer.valueOf(i2)) + "am";
    }

    public void setInfiniteScreenMode(boolean z) {
        if (z) {
            getWindow().addFlags(128);
        }
    }
}
