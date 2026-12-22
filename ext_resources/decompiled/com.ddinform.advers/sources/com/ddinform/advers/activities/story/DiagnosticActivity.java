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
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.story.DiagnosticActivity";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    private static final String TAG = "DiagnosticActivity";
    private static final String TEXT = "text";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    static SimpleAdapter adapterList;
    public static boolean isAction;
    private static ArrayList<HashMap<String, Object>> mCatList;
    private static int startPointStory;
    public static StoryArray[] storyArray;
    private static StoryArray[] storyDayArray;
    private int graphHourEnd;
    private int graphHourStart;
    private float graphHourStep;
    private LineChart graphView;
    private int graphWeek;
    boolean isInfiniteScreenPressed;
    LinearLayout linearDiagnosticCardLayout;
    private ListView listDiagnostic;
    private int modeStory;
    private ViewPager pagerWeek;
    PagerAdapter pagerWeekAdapter;
    RelativeLayout relativeDiagnosticLoadingLayout;
    ArrayList<Entry> arrayData = new ArrayList<>();
    private int weekdayOld = -1;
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
        setContentView(R.layout.activity_diagnostic);
        boolean z = getSharedPreferences("user", 0).getBoolean("STATE_INFINITE_SCREEN_PRESSED", false);
        this.isInfiniteScreenPressed = z;
        setInfiniteScreenMode(z);
        this.relativeDiagnosticLoadingLayout = (RelativeLayout) findViewById(R.id.relative_layout_loading_diagnostic);
        this.linearDiagnosticCardLayout = (LinearLayout) findViewById(R.id.linear_diagnostic_card);
        viewCreated();
        intentToStory(getIntent());
        viewStory();
        viewMonth();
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
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void onClickCancel(View view) {
        finish();
    }

    public void viewMonth() {
        ((TextView) findViewById(R.id.story_month)).setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
    }

    public void onClickMonthBack(View view) {
        if ((this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) - (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12)) < 5) {
            TextView textView = (TextView) findViewById(R.id.story_month);
            this.calendarMonth.add(2, -1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            viewStory();
        }
    }

    public void onClickMonthNext(View view) {
        if (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12) < this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) {
            TextView textView = (TextView) findViewById(R.id.story_month);
            this.calendarMonth.add(2, 1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            viewStory();
        }
    }

    public void viewCreated() {
        this.modeStory = -1;
        storyArray = new StoryArray[1024];
        startPointStory = 0;
        storyDayArray = new StoryArray[1024];
        mCatList = new ArrayList<>();
        this.listDiagnostic = (ListView) findViewById(R.id.list_diagnostic);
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
                break;
            }
            if (j2 == j) {
                if (sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i2, -1) == i) {
                    break;
                }
            }
        }
        editorEdit.apply();
    }

    public void intentToStory(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            long[] longArray = extras.getLongArray(Intents.INTENT_STORY_UNIX_ARRAY);
            int[] intArray = extras.getIntArray(Intents.INTENT_STORY_CODE_ARRAY);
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
                    Log.i(TAG, "intentToStory, unix:" + longArray[i3] + ", code:" + intArray[i3]);
                    storyArray[i2].unix = longArray[i3];
                    storyArray[i2].week = i5;
                    storyArray[i2].hour = calendar.get(11);
                    storyArray[i2].minute = calendar.get(12);
                    storyArray[i2].code = intArray[i3];
                    i2++;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ddinform.advers.activities.story.DiagnosticActivity$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m532xa9efd356();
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

    /* JADX INFO: renamed from: lambda$intentToStory$1$com-ddinform-advers-activities-story-DiagnosticActivity, reason: not valid java name */
    /* synthetic */ void m532xa9efd356() {
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.story.DiagnosticActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m531x845bca55();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$intentToStory$0$com-ddinform-advers-activities-story-DiagnosticActivity, reason: not valid java name */
    /* synthetic */ void m531x845bca55() {
        RelativeLayout relativeLayout = this.relativeDiagnosticLoadingLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = this.linearDiagnosticCardLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public static Intent preferencesToIntent(SharedPreferences sharedPreferences, boolean z) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Intent intent = new Intent();
            long[] jArr = null;
            int[] iArr = null;
            int i = 0;
            for (int i2 = 0; i2 <= 1; i2++) {
                if (i2 == 1) {
                    jArr = new long[i];
                    iArr = new int[i];
                    i = 0;
                }
                for (int i3 = 0; i3 < 1024; i3++) {
                    long j = sharedPreferences.getLong(Preferences.KEY_STORY_UNIX + i3, -1L);
                    if (j == -1) {
                        break;
                    }
                    int i4 = sharedPreferences.getInt(Preferences.KEY_STORY_CODE + i3, -1);
                    boolean z2 = sharedPreferences.getBoolean(Preferences.KEY_STORY_CLEAR + i3, false);
                    if (i4 == -1) {
                        break;
                    }
                    if (i4 > 128 && j > 1693967183) {
                        if (z) {
                            editorEdit.putBoolean(Preferences.KEY_STORY_CLEAR + i3, true);
                        }
                        if (!z2 || z) {
                            if (i2 == 1) {
                                jArr[i] = j;
                                iArr[i] = i4;
                            }
                            i++;
                            if (i >= 1024) {
                                break;
                            }
                        }
                    }
                }
                if (i == 0) {
                    break;
                }
            }
            if (i > 0) {
                intent.putExtra(Intents.INTENT_STORY_UNIX_ARRAY, jArr);
                intent.putExtra(Intents.INTENT_STORY_CODE_ARRAY, iArr);
            }
            editorEdit.apply();
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToIntent, exception: " + e);
            return null;
        }
    }

    private void viewStory() {
        long j;
        int i;
        long j2;
        new String[]{getString(R.string.story_0), getString(R.string.story_1), getString(R.string.story_2), getString(R.string.story_3), getString(R.string.story_4), getString(R.string.story_5), getString(R.string.story_6), getString(R.string.story_7), getString(R.string.story_8), getString(R.string.story_9), getString(R.string.story_10), getString(R.string.story_11), getString(R.string.story_12)};
        int i2 = R.drawable.story_image_power_green;
        int i3 = R.drawable.story_start;
        int i4 = R.drawable.story_stop;
        int i5 = R.drawable.story_blow;
        int i6 = R.drawable.story_start;
        int i7 = R.drawable.heating_active_icon;
        int i8 = R.drawable.heating_active_icon;
        int i9 = R.drawable.heating_inactive_icon;
        int i10 = R.drawable.story_blow;
        int i11 = R.drawable.heating_inactive_icon;
        int i12 = R.drawable.story_blow;
        int i13 = R.drawable.active_pump_icon;
        int i14 = R.drawable.story_setup;
        new String[]{getString(R.string.story_mo), getString(R.string.story_tu), getString(R.string.story_we), getString(R.string.story_th), getString(R.string.story_fr), getString(R.string.story_sa), getString(R.string.story_su)};
        String[] strArr = {getString(R.string.story_month0), getString(R.string.story_month1), getString(R.string.story_month2), getString(R.string.story_month3), getString(R.string.story_month4), getString(R.string.story_month5), getString(R.string.story_month6), getString(R.string.story_month7), getString(R.string.story_month8), getString(R.string.story_month9), getString(R.string.story_month10), getString(R.string.story_month11)};
        String[] strArr2 = {getString(R.string.faultText_0), getString(R.string.faultText_1), getString(R.string.faultText_2), getString(R.string.faultText_3), getString(R.string.faultText_4), getString(R.string.faultText_5), getString(R.string.faultText_6), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_9), getString(R.string.faultText_10), getString(R.string.faultText_0), getString(R.string.faultText_12), getString(R.string.faultText_13), getString(R.string.faultText_14), getString(R.string.faultText_15), getString(R.string.faultText_16), getString(R.string.faultText_17), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_20), getString(R.string.faultText_21), getString(R.string.faultText_22), getString(R.string.faultText_0), getString(R.string.faultText_24), getString(R.string.faultText_25), getString(R.string.faultText_26), getString(R.string.faultText_27), getString(R.string.faultText_28), getString(R.string.faultText_29), getString(R.string.faultText_30), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_37), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_50), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_0), getString(R.string.faultText_78), getString(R.string.faultText_0)};
        int i15 = 0;
        int i16 = 0;
        while (true) {
            StoryArray[] storyArrayArr = storyDayArray;
            if (i16 >= storyArrayArr.length) {
                break;
            }
            storyArrayArr[i16] = new StoryArray();
            i16++;
        }
        int i17 = 0;
        int i18 = 0;
        while (true) {
            StoryArray[] storyArrayArr2 = storyArray;
            j = 1000;
            i = 2;
            if (i17 >= storyArrayArr2.length) {
                break;
            }
            StoryArray storyArray2 = storyArrayArr2[i17];
            if (storyArray2 != null && storyArray2.unix > 0) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(storyArray[i17].unix * 1000);
                if (calendar.get(2) == this.calendarMonth.get(2)) {
                    storyDayArray[i18].unix = storyArray[i17].unix;
                    storyDayArray[i18].week = storyArray[i17].week;
                    storyDayArray[i18].hour = storyArray[i17].hour;
                    storyDayArray[i18].minute = storyArray[i17].minute;
                    storyDayArray[i18].code = storyArray[i17].code;
                    i18++;
                    if (i18 >= storyDayArray.length) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i17++;
        }
        bubbleSorterStory(i18);
        ArrayList<HashMap<String, Object>> arrayList = mCatList;
        if (arrayList != null) {
            arrayList.clear();
        }
        int i19 = -1;
        while (i15 < i18) {
            if (storyDayArray[i15].week != i19) {
                i19 = storyDayArray[i15].week;
                Calendar calendar2 = Calendar.getInstance();
                j2 = j;
                calendar2.setTimeInMillis(storyDayArray[i15].unix * j2);
                String string = Integer.toString(calendar2.get(5));
                int i20 = calendar2.get(i);
                if (i20 >= 0 && i20 < 12) {
                    string = string + " " + strArr[i20];
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put(DESCRIPTION, string);
                ArrayList<HashMap<String, Object>> arrayList2 = mCatList;
                if (arrayList2 != null) {
                    arrayList2.add(map);
                }
            } else {
                j2 = j;
            }
            String strTimeToString = timeToString(storyDayArray[i15].hour, storyDayArray[i15].minute);
            if (storyDayArray[i15].code > 128) {
                int i21 = storyDayArray[i15].code - 128;
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put(TITLE, getString(R.string.story_fault) + (storyDayArray[i15].code - 128));
                map2.put(TIME, strTimeToString);
                map2.put(ICON, Integer.valueOf(R.drawable.dark_alert_icon));
                if (i21 >= 0 && i21 < 80) {
                    map2.put(TEXT, strArr2[i21]);
                }
                ArrayList<HashMap<String, Object>> arrayList3 = mCatList;
                if (arrayList3 != null) {
                    arrayList3.add(map2);
                }
            }
            i15++;
            j = j2;
            i = 2;
        }
        if (this.listDiagnostic != null) {
            adapterList = new SimpleAdapter(this, mCatList, R.layout.list_diagnostic, new String[]{TIME, TITLE, DESCRIPTION, ICON, TEXT}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img, R.id.text3});
            Parcelable parcelableOnSaveInstanceState = this.listDiagnostic.onSaveInstanceState();
            this.listDiagnostic.setAdapter((ListAdapter) adapterList);
            this.listDiagnostic.onRestoreInstanceState(parcelableOnSaveInstanceState);
            this.listDiagnostic.setOnItemClickListener(new DrawerItemClickListener());
            this.listDiagnostic.setOnItemLongClickListener(new DrawerItemLongClickListener());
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
    }

    private static class DrawerItemLongClickListener implements AdapterView.OnItemLongClickListener {
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
            return true;
        }

        private DrawerItemLongClickListener() {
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
