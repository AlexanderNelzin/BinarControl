package com.ddinform.advers.tablet.story;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ddinform.advers.Control;
import com.ddinform.advers.R;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.domain.Preferences;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.story.DiagnosticFragment";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    private static final String TAG = "DiagnosticFragment";
    private static final String TEXT = "text";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    static SimpleAdapter adapterList;
    public static boolean isAction;
    private static ArrayList<HashMap<String, Object>> mCatList;
    private static int startPointStory;
    public static StoryArray[] storyArray;
    private static StoryArray[] storyDayArray;
    Activity activity;
    private int graphHourEnd;
    private int graphHourStart;
    private float graphHourStep;
    private LineChart graphView;
    private int graphWeek;
    private ListView listDiagnostic;
    private int modeStory;
    private ViewPager pagerWeek;
    PagerAdapter pagerWeekAdapter;
    View rootView;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.fragment_diagnostic, viewGroup, false);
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
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.icon_back_fragment_diagnostic);
        ImageButton imageButton2 = (ImageButton) view.findViewById(R.id.story_month_left_fragment_diagnostic);
        ImageButton imageButton3 = (ImageButton) view.findViewById(R.id.story_month_right_fragment_diagnostic);
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.DiagnosticFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m975x564c9c63(view2);
            }
        });
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.DiagnosticFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m976xe3874de4(view2);
            }
        });
        imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.story.DiagnosticFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m977x70c1ff65(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$0$com-ddinform-advers-tablet-story-DiagnosticFragment, reason: not valid java name */
    /* synthetic */ void m975x564c9c63(View view) {
        onClickCancel();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-story-DiagnosticFragment, reason: not valid java name */
    /* synthetic */ void m976xe3874de4(View view) {
        onClickMonthBack();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-story-DiagnosticFragment, reason: not valid java name */
    /* synthetic */ void m977x70c1ff65(View view) {
        onClickMonthNext();
    }

    public DiagnosticFragment(Activity activity) {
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.setTransition(8194);
        fragmentTransactionBeginTransaction.commit();
    }

    public void viewMonth() {
        ((TextView) this.rootView.findViewById(R.id.story_month_fragment_diagnostic)).setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
    }

    public void onClickMonthBack() {
        if ((this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) - (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12)) < 5) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month_fragment_diagnostic);
            this.calendarMonth.add(2, -1);
            textView.setText(new SimpleDateFormat("LLLL yyyy").format(this.calendarMonth.getTime()));
            viewStory();
        }
    }

    public void onClickMonthNext() {
        if (this.calendarMonth.get(2) + (this.calendarMonth.get(1) * 12) < this.calendarNow.get(2) + (this.calendarNow.get(1) * 12)) {
            TextView textView = (TextView) this.rootView.findViewById(R.id.story_month_fragment_diagnostic);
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
        this.listDiagnostic = (ListView) this.rootView.findViewById(R.id.list_diagnostic_fragment_diagnostic);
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

    public static Bundle preferencesToBundle(SharedPreferences sharedPreferences, boolean z) {
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Bundle bundle = new Bundle();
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
                bundle.putLongArray(Intents.INTENT_STORY_UNIX_ARRAY, jArr);
                bundle.putIntArray(Intents.INTENT_STORY_CODE_ARRAY, iArr);
            }
            editorEdit.apply();
            return bundle;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "preferencesToBundle, exception: " + e);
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
            adapterList = new SimpleAdapter(this.activity, mCatList, R.layout.list_diagnostic, new String[]{TIME, TITLE, DESCRIPTION, ICON, TEXT}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img, R.id.text3});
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
}
