package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentStoryBinding implements ViewBinding {
    public final ConstraintLayout bottomSheetStory;
    public final ToggleButton btnDay10FragmentStory;
    public final ToggleButton btnDay11FragmentStory;
    public final ToggleButton btnDay12FragmentStory;
    public final ToggleButton btnDay13FragmentStory;
    public final ToggleButton btnDay14FragmentStory;
    public final ToggleButton btnDay15FragmentStory;
    public final ToggleButton btnDay16FragmentStory;
    public final ToggleButton btnDay17FragmentStory;
    public final ToggleButton btnDay18FragmentStory;
    public final ToggleButton btnDay19FragmentStory;
    public final ToggleButton btnDay1FragmentStory;
    public final ToggleButton btnDay20FragmentStory;
    public final ToggleButton btnDay21FragmentStory;
    public final ToggleButton btnDay22FragmentStory;
    public final ToggleButton btnDay23FragmentStory;
    public final ToggleButton btnDay24FragmentStory;
    public final ToggleButton btnDay25FragmentStory;
    public final ToggleButton btnDay26FragmentStory;
    public final ToggleButton btnDay27FragmentStory;
    public final ToggleButton btnDay28FragmentStory;
    public final ToggleButton btnDay29FragmentStory;
    public final ToggleButton btnDay2FragmentStory;
    public final ToggleButton btnDay30FragmentStory;
    public final ToggleButton btnDay31FragmentStory;
    public final ToggleButton btnDay3FragmentStory;
    public final ToggleButton btnDay4FragmentStory;
    public final ToggleButton btnDay5FragmentStory;
    public final ToggleButton btnDay6FragmentStory;
    public final ToggleButton btnDay7FragmentStory;
    public final ToggleButton btnDay8FragmentStory;
    public final ToggleButton btnDay9FragmentStory;
    public final ImageButton iconBackFragmentStory;
    public final ListView listStoryFragmentStory;
    private final ConstraintLayout rootView;
    public final HorizontalScrollView scrollDaysFragmentStory;
    public final TextView storyMonthFragmentStory;
    public final ImageButton storyMonthLeftFragmentStory;
    public final ImageButton storyMonthRightFragmentStory;
    public final TextView storyMonthTextFragmentStory;

    private FragmentStoryBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, ToggleButton toggleButton8, ToggleButton toggleButton9, ToggleButton toggleButton10, ToggleButton toggleButton11, ToggleButton toggleButton12, ToggleButton toggleButton13, ToggleButton toggleButton14, ToggleButton toggleButton15, ToggleButton toggleButton16, ToggleButton toggleButton17, ToggleButton toggleButton18, ToggleButton toggleButton19, ToggleButton toggleButton20, ToggleButton toggleButton21, ToggleButton toggleButton22, ToggleButton toggleButton23, ToggleButton toggleButton24, ToggleButton toggleButton25, ToggleButton toggleButton26, ToggleButton toggleButton27, ToggleButton toggleButton28, ToggleButton toggleButton29, ToggleButton toggleButton30, ToggleButton toggleButton31, ImageButton imageButton, ListView listView, HorizontalScrollView horizontalScrollView, TextView textView, ImageButton imageButton2, ImageButton imageButton3, TextView textView2) {
        this.rootView = constraintLayout;
        this.bottomSheetStory = constraintLayout2;
        this.btnDay10FragmentStory = toggleButton;
        this.btnDay11FragmentStory = toggleButton2;
        this.btnDay12FragmentStory = toggleButton3;
        this.btnDay13FragmentStory = toggleButton4;
        this.btnDay14FragmentStory = toggleButton5;
        this.btnDay15FragmentStory = toggleButton6;
        this.btnDay16FragmentStory = toggleButton7;
        this.btnDay17FragmentStory = toggleButton8;
        this.btnDay18FragmentStory = toggleButton9;
        this.btnDay19FragmentStory = toggleButton10;
        this.btnDay1FragmentStory = toggleButton11;
        this.btnDay20FragmentStory = toggleButton12;
        this.btnDay21FragmentStory = toggleButton13;
        this.btnDay22FragmentStory = toggleButton14;
        this.btnDay23FragmentStory = toggleButton15;
        this.btnDay24FragmentStory = toggleButton16;
        this.btnDay25FragmentStory = toggleButton17;
        this.btnDay26FragmentStory = toggleButton18;
        this.btnDay27FragmentStory = toggleButton19;
        this.btnDay28FragmentStory = toggleButton20;
        this.btnDay29FragmentStory = toggleButton21;
        this.btnDay2FragmentStory = toggleButton22;
        this.btnDay30FragmentStory = toggleButton23;
        this.btnDay31FragmentStory = toggleButton24;
        this.btnDay3FragmentStory = toggleButton25;
        this.btnDay4FragmentStory = toggleButton26;
        this.btnDay5FragmentStory = toggleButton27;
        this.btnDay6FragmentStory = toggleButton28;
        this.btnDay7FragmentStory = toggleButton29;
        this.btnDay8FragmentStory = toggleButton30;
        this.btnDay9FragmentStory = toggleButton31;
        this.iconBackFragmentStory = imageButton;
        this.listStoryFragmentStory = listView;
        this.scrollDaysFragmentStory = horizontalScrollView;
        this.storyMonthFragmentStory = textView;
        this.storyMonthLeftFragmentStory = imageButton2;
        this.storyMonthRightFragmentStory = imageButton3;
        this.storyMonthTextFragmentStory = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentStoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentStoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_story, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentStoryBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.btn_day_10_fragment_story;
        ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
        if (toggleButton != null) {
            i = R.id.btn_day_11_fragment_story;
            ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
            if (toggleButton2 != null) {
                i = R.id.btn_day_12_fragment_story;
                ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                if (toggleButton3 != null) {
                    i = R.id.btn_day_13_fragment_story;
                    ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                    if (toggleButton4 != null) {
                        i = R.id.btn_day_14_fragment_story;
                        ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                        if (toggleButton5 != null) {
                            i = R.id.btn_day_15_fragment_story;
                            ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                            if (toggleButton6 != null) {
                                i = R.id.btn_day_16_fragment_story;
                                ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                if (toggleButton7 != null) {
                                    i = R.id.btn_day_17_fragment_story;
                                    ToggleButton toggleButton8 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                    if (toggleButton8 != null) {
                                        i = R.id.btn_day_18_fragment_story;
                                        ToggleButton toggleButton9 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                        if (toggleButton9 != null) {
                                            i = R.id.btn_day_19_fragment_story;
                                            ToggleButton toggleButton10 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                            if (toggleButton10 != null) {
                                                i = R.id.btn_day_1_fragment_story;
                                                ToggleButton toggleButton11 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                if (toggleButton11 != null) {
                                                    i = R.id.btn_day_20_fragment_story;
                                                    ToggleButton toggleButton12 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                    if (toggleButton12 != null) {
                                                        i = R.id.btn_day_21_fragment_story;
                                                        ToggleButton toggleButton13 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                        if (toggleButton13 != null) {
                                                            i = R.id.btn_day_22_fragment_story;
                                                            ToggleButton toggleButton14 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                            if (toggleButton14 != null) {
                                                                i = R.id.btn_day_23_fragment_story;
                                                                ToggleButton toggleButton15 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                if (toggleButton15 != null) {
                                                                    i = R.id.btn_day_24_fragment_story;
                                                                    ToggleButton toggleButton16 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                    if (toggleButton16 != null) {
                                                                        i = R.id.btn_day_25_fragment_story;
                                                                        ToggleButton toggleButton17 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                        if (toggleButton17 != null) {
                                                                            i = R.id.btn_day_26_fragment_story;
                                                                            ToggleButton toggleButton18 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                            if (toggleButton18 != null) {
                                                                                i = R.id.btn_day_27_fragment_story;
                                                                                ToggleButton toggleButton19 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                if (toggleButton19 != null) {
                                                                                    i = R.id.btn_day_28_fragment_story;
                                                                                    ToggleButton toggleButton20 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                    if (toggleButton20 != null) {
                                                                                        i = R.id.btn_day_29_fragment_story;
                                                                                        ToggleButton toggleButton21 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                        if (toggleButton21 != null) {
                                                                                            i = R.id.btn_day_2_fragment_story;
                                                                                            ToggleButton toggleButton22 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                            if (toggleButton22 != null) {
                                                                                                i = R.id.btn_day_30_fragment_story;
                                                                                                ToggleButton toggleButton23 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                if (toggleButton23 != null) {
                                                                                                    i = R.id.btn_day_31_fragment_story;
                                                                                                    ToggleButton toggleButton24 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                    if (toggleButton24 != null) {
                                                                                                        i = R.id.btn_day_3_fragment_story;
                                                                                                        ToggleButton toggleButton25 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (toggleButton25 != null) {
                                                                                                            i = R.id.btn_day_4_fragment_story;
                                                                                                            ToggleButton toggleButton26 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (toggleButton26 != null) {
                                                                                                                i = R.id.btn_day_5_fragment_story;
                                                                                                                ToggleButton toggleButton27 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                if (toggleButton27 != null) {
                                                                                                                    i = R.id.btn_day_6_fragment_story;
                                                                                                                    ToggleButton toggleButton28 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (toggleButton28 != null) {
                                                                                                                        i = R.id.btn_day_7_fragment_story;
                                                                                                                        ToggleButton toggleButton29 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (toggleButton29 != null) {
                                                                                                                            i = R.id.btn_day_8_fragment_story;
                                                                                                                            ToggleButton toggleButton30 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (toggleButton30 != null) {
                                                                                                                                i = R.id.btn_day_9_fragment_story;
                                                                                                                                ToggleButton toggleButton31 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (toggleButton31 != null) {
                                                                                                                                    i = R.id.icon_back_fragment_story;
                                                                                                                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (imageButton != null) {
                                                                                                                                        i = R.id.list_story_fragment_story;
                                                                                                                                        ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (listView != null) {
                                                                                                                                            i = R.id.scroll_days_fragment_story;
                                                                                                                                            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (horizontalScrollView != null) {
                                                                                                                                                i = R.id.story_month_fragment_story;
                                                                                                                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (textView != null) {
                                                                                                                                                    i = R.id.story_month_left_fragment_story;
                                                                                                                                                    ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (imageButton2 != null) {
                                                                                                                                                        i = R.id.story_month_right_fragment_story;
                                                                                                                                                        ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (imageButton3 != null) {
                                                                                                                                                            i = R.id.story_month_text_fragment_story;
                                                                                                                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView2 != null) {
                                                                                                                                                                return new FragmentStoryBinding(constraintLayout, constraintLayout, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, toggleButton8, toggleButton9, toggleButton10, toggleButton11, toggleButton12, toggleButton13, toggleButton14, toggleButton15, toggleButton16, toggleButton17, toggleButton18, toggleButton19, toggleButton20, toggleButton21, toggleButton22, toggleButton23, toggleButton24, toggleButton25, toggleButton26, toggleButton27, toggleButton28, toggleButton29, toggleButton30, toggleButton31, imageButton, listView, horizontalScrollView, textView, imageButton2, imageButton3, textView2);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
