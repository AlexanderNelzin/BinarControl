package com.ddinform.advers.tablet.story;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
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
public class StoryFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.story.StoryFragment";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    static final int STORY_MAX = 1024;
    private static final String TAG = "StoryFragment";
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
    Activity activity;
    private ToggleButton[] btnDays;
    Bundle bundle;
    Intent intentAll;
    private ListView listStory;
    Timer mTimer;
    private int modeStory;
    View rootView;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_story, viewGroup, false);
        this.activity.getWindow().addFlags(Integer.MIN_VALUE);
        this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
        if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
            this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
        }
        viewCreated();
        Bundle arguments = getArguments();
        if (arguments != null) {
            bundleToStory(arguments);
        }
        viewStory();
        viewMonth();
        viewDays();
        setDays();
        this.intentAll = this.activity.getIntent();
        setHandler();
        return this.rootView;
    }

    public StoryFragment(Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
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

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.story.StoryFragment$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (StoryFragment.isAction && StoryFragment.isNewData) {
                StoryFragment.isNewData = false;
                if (StoryFragment.sPrefClear != null) {
                    StoryFragment.this.bundle = StoryFragment.preferencesToBundle(StoryFragment.sPrefClear);
                    Log.i(StoryFragment.TAG, "handlerStory, intentToStory...");
                    StoryFragment storyFragment = StoryFragment.this;
                    storyFragment.bundleToStory(storyFragment.bundle);
                    Log.i(StoryFragment.TAG, "handlerStory, intentToStory ok");
                    StoryFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.story.StoryFragment$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m981lambda$run$0$comddinformadverstabletstoryStoryFragment$1();
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-tablet-story-StoryFragment$1, reason: not valid java name */
        /* synthetic */ void m981lambda$run$0$comddinformadverstabletstoryStoryFragment$1() {
            Log.i(StoryFragment.TAG, "handlerStory, viewStory...");
            StoryFragment.this.viewStory();
            Log.i(StoryFragment.TAG, "handlerStory, viewStory ok");
            StoryFragment.this.viewMonth();
            StoryFragment.this.viewDays();
            StoryFragment.this.setDays();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.icon_back_fragment_story);
        ImageButton imageButton2 = (ImageButton) view.findViewById(R.id.story_month_left_fragment_story);
        ImageButton imageButton3 = (ImageButton) view.findViewById(R.id.story_month_right_fragment_story);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.StoryFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m978xeeaac999(view2);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.StoryFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m979x28756b78(view2);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.StoryFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m980x62400d57(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-story-StoryFragment, reason: not valid java name */
    /* synthetic */ void m978xeeaac999(View view) {
        onClickCancel();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-story-StoryFragment, reason: not valid java name */
    /* synthetic */ void m979x28756b78(View view) {
        onClickMonthBack();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-story-StoryFragment, reason: not valid java name */
    /* synthetic */ void m980x62400d57(View view) {
        onClickMonthNext();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getActivity().getSupportFragmentManager().beginTransaction().remove(this).commit();
    }

    public void viewDays() {
        ToggleButton[] toggleButtonArr = new ToggleButton[32];
        this.btnDays = toggleButtonArr;
        toggleButtonArr[1] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_1_fragment_story);
        this.btnDays[2] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_2_fragment_story);
        this.btnDays[3] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_3_fragment_story);
        this.btnDays[4] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_4_fragment_story);
        this.btnDays[5] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_5_fragment_story);
        this.btnDays[6] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_6_fragment_story);
        this.btnDays[7] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_7_fragment_story);
        this.btnDays[8] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_8_fragment_story);
        this.btnDays[9] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_9_fragment_story);
        this.btnDays[10] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_10_fragment_story);
        this.btnDays[11] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_11_fragment_story);
        this.btnDays[12] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_12_fragment_story);
        this.btnDays[13] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_13_fragment_story);
        this.btnDays[14] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_14_fragment_story);
        this.btnDays[15] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_15_fragment_story);
        this.btnDays[16] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_16_fragment_story);
        this.btnDays[17] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_17_fragment_story);
        this.btnDays[18] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_18_fragment_story);
        this.btnDays[19] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_19_fragment_story);
        this.btnDays[20] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_20_fragment_story);
        this.btnDays[21] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_21_fragment_story);
        this.btnDays[22] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_22_fragment_story);
        this.btnDays[23] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_23_fragment_story);
        this.btnDays[24] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_24_fragment_story);
        this.btnDays[25] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_25_fragment_story);
        this.btnDays[26] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_26_fragment_story);
        this.btnDays[27] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_27_fragment_story);
        this.btnDays[28] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_28_fragment_story);
        this.btnDays[29] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_29_fragment_story);
        this.btnDays[30] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_30_fragment_story);
        this.btnDays[31] = (ToggleButton) this.rootView.findViewById(R.id.btn_day_31_fragment_story);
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

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.story.StoryFragment$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        final /* synthetic */ Timer val$mTimer;

        AnonymousClass2(Timer timer) {
            this.val$mTimer = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Activity activity = StoryFragment.this.activity;
            final Timer timer = this.val$mTimer;
            activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.story.StoryFragment$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m982lambda$run$0$comddinformadverstabletstoryStoryFragment$2(timer);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-tablet-story-StoryFragment$2, reason: not valid java name */
        /* synthetic */ void m982lambda$run$0$comddinformadverstabletstoryStoryFragment$2(Timer timer) {
            StoryFragment.this.scrollDays.smoothScrollTo(10000, 0);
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
        ((TextView) this.rootView.findViewById(R.id.story_month_fragment_story)).setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
    }

    public void onClickMonthBack() {
        if ((this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) - (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12)) < 5) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month_fragment_story);
            this.calendarMonth.add(2, -1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewStory();
        }
    }

    public void onClickMonthNext() {
        if (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12) < this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month_fragment_story);
            this.calendarMonth.add(2, 1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            setDays();
            viewStory();
        }
    }

    public void viewCreated() {
        this.modeStory = -1;
        storyArray = new StoryArray[1024];
        startPointStory = 0;
        storyDayArray = new StoryArray[1024];
        mCatList = new ArrayList<>();
        this.listStory = (ListView) this.rootView.findViewById(R.id.list_story_fragment_story);
        this.scrollDays = (HorizontalScrollView) this.rootView.findViewById(R.id.scroll_days_fragment_story);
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
            calendar.add(5, i3 > i8 ? (i3 - i8) - 7 : i3 - i8);
            calendar.set(11, i4);
            calendar.set(12, i5);
            calendar.set(13, 0);
            long timeInMillis = calendar.getTimeInMillis() / 1000;
            for (int i9 = 0; i9 < 1024; i9++) {
                long j = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i9, -1L);
                if (j == -1) {
                    Log.i(TAG, "oldProtocolStoryToPreferences, unix:" + timeInMillis + ", code:" + i6);
                    StringBuilder sb = new StringBuilder(Preferences.KEY_STORY_UNIX);
                    sb.append(i9);
                    editorEdit.putLong(sb.toString(), timeInMillis);
                    editorEdit.putInt(Preferences.KEY_STORY_CODE + i9, i6);
                    break;
                }
                if (j == timeInMillis) {
                    if (sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i9, -1) == i6) {
                        break;
                    }
                }
            }
        }
        editorEdit.apply();
    }

    public static void newProtocolStoryToPreferences(SharedPreferences sharedPreferences, long j, int i) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (int i2 = 0; i2 < 1024; i2++) {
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
        Log.e(TAG, "newProtocolStoryToPreferences is full, last unix date:" + new Date(sharedPreferences.getLong("STORY_UNIX1023", -1L) * 1000).toString());
        editorEdit.apply();
    }

    public void bundleToStory(Bundle bundle) {
        try {
            long[] longArray = bundle.getLongArray(Intents.INTENT_STORY_UNIX_ARRAY);
            int[] intArray = bundle.getIntArray(Intents.INTENT_STORY_CODE_ARRAY);
            for (int i = 0; i < 1024; i++) {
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
                    Log.i(TAG, "bundleToStory, unix:" + longArray[i3] + ", code:" + intArray[i3]);
                    storyArray[i2].unix = longArray[i3];
                    storyArray[i2].week = i5;
                    storyArray[i2].hour = calendar.get(11);
                    storyArray[i2].minute = calendar.get(12);
                    storyArray[i2].code = intArray[i3];
                    i2++;
                    if (i2 >= storyArray.length) {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "bundleToStory, exception: " + e);
        }
    }

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences) {
        try {
            long[] jArr = new long[1024];
            int[] iArr = new int[1024];
            Bundle bundle = new Bundle();
            int i = 0;
            for (int i2 = 0; i2 < 1024; i2++) {
                long j = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i2, -1L);
                if (j == -1) {
                    break;
                }
                int i3 = sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i2, -1);
                Log.i(TAG, "Story, preferencesToBundle, unix:" + j + ", code:" + i3 + ", x:" + i2);
                if (i3 == -1) {
                    break;
                }
                jArr[i] = j;
                iArr[i] = i3;
                i++;
                if (i >= 1024) {
                    break;
                }
            }
            bundle.putLongArray(Intents.INTENT_STORY_UNIX_ARRAY, jArr);
            bundle.putIntArray(Intents.INTENT_STORY_CODE_ARRAY, iArr);
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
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
        for (int i = 0; i < 1024; i++) {
            storyDayArray[i] = new StoryArray();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = 1000;
            if (i2 >= 1024) {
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
            adapterList = new SimpleAdapter(this.activity, mCatList, R.layout.fragment_list_data, new String[]{TIME, TITLE, DESCRIPTION, ICON}, new int[]{R.id.text_time_fragment, R.id.text1_fragment, R.id.text2_fragment, R.id.img_fragment});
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

    public void onClickCancel() {
        View viewFindViewById = this.activity.findViewById(R.id.linear_devices);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }

    public void onClickClear() {
        SharedPreferences sharedPreferences = sPrefClear;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (int i = 0; i < 1024; i++) {
                editorEdit.putLong(Preferences.KEY_STORY_UNIX + i, -1L);
            }
            editorEdit.apply();
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_RELOAD_STORY, true);
            this.activity.sendBroadcast(intent);
        }
    }
}
