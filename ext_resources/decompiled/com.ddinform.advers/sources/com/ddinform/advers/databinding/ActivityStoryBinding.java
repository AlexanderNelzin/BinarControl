package com.ddinform.advers.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ddinform.advers.R;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityStoryBinding implements ViewBinding {
    public final ConstraintLayout bottomSheetStory;
    public final ToggleButton btnDay1;
    public final ToggleButton btnDay10;
    public final ToggleButton btnDay11;
    public final ToggleButton btnDay12;
    public final ToggleButton btnDay13;
    public final ToggleButton btnDay14;
    public final ToggleButton btnDay15;
    public final ToggleButton btnDay16;
    public final ToggleButton btnDay17;
    public final ToggleButton btnDay18;
    public final ToggleButton btnDay19;
    public final ToggleButton btnDay2;
    public final ToggleButton btnDay20;
    public final ToggleButton btnDay21;
    public final ToggleButton btnDay22;
    public final ToggleButton btnDay23;
    public final ToggleButton btnDay24;
    public final ToggleButton btnDay25;
    public final ToggleButton btnDay26;
    public final ToggleButton btnDay27;
    public final ToggleButton btnDay28;
    public final ToggleButton btnDay29;
    public final ToggleButton btnDay3;
    public final ToggleButton btnDay30;
    public final ToggleButton btnDay31;
    public final ToggleButton btnDay4;
    public final ToggleButton btnDay5;
    public final ToggleButton btnDay6;
    public final ToggleButton btnDay7;
    public final ToggleButton btnDay8;
    public final ToggleButton btnDay9;
    public final ImageButton iconBack;
    public final LinearLayout linearStoryCard;
    public final ListView listStory;
    public final ProgressBar progressBar;
    public final RelativeLayout relativeLayoutLoadingStory;
    private final ConstraintLayout rootView;
    public final HorizontalScrollView scrollDays;
    public final TextView storyMonth;
    public final ImageButton storyMonthLeft;
    public final ImageButton storyMonthRight;
    public final TextView storyMonthText;

    private ActivityStoryBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ToggleButton toggleButton, ToggleButton toggleButton2, ToggleButton toggleButton3, ToggleButton toggleButton4, ToggleButton toggleButton5, ToggleButton toggleButton6, ToggleButton toggleButton7, ToggleButton toggleButton8, ToggleButton toggleButton9, ToggleButton toggleButton10, ToggleButton toggleButton11, ToggleButton toggleButton12, ToggleButton toggleButton13, ToggleButton toggleButton14, ToggleButton toggleButton15, ToggleButton toggleButton16, ToggleButton toggleButton17, ToggleButton toggleButton18, ToggleButton toggleButton19, ToggleButton toggleButton20, ToggleButton toggleButton21, ToggleButton toggleButton22, ToggleButton toggleButton23, ToggleButton toggleButton24, ToggleButton toggleButton25, ToggleButton toggleButton26, ToggleButton toggleButton27, ToggleButton toggleButton28, ToggleButton toggleButton29, ToggleButton toggleButton30, ToggleButton toggleButton31, ImageButton imageButton, LinearLayout linearLayout, ListView listView, ProgressBar progressBar, RelativeLayout relativeLayout, HorizontalScrollView horizontalScrollView, TextView textView, ImageButton imageButton2, ImageButton imageButton3, TextView textView2) {
        this.rootView = constraintLayout;
        this.bottomSheetStory = constraintLayout2;
        this.btnDay1 = toggleButton;
        this.btnDay10 = toggleButton2;
        this.btnDay11 = toggleButton3;
        this.btnDay12 = toggleButton4;
        this.btnDay13 = toggleButton5;
        this.btnDay14 = toggleButton6;
        this.btnDay15 = toggleButton7;
        this.btnDay16 = toggleButton8;
        this.btnDay17 = toggleButton9;
        this.btnDay18 = toggleButton10;
        this.btnDay19 = toggleButton11;
        this.btnDay2 = toggleButton12;
        this.btnDay20 = toggleButton13;
        this.btnDay21 = toggleButton14;
        this.btnDay22 = toggleButton15;
        this.btnDay23 = toggleButton16;
        this.btnDay24 = toggleButton17;
        this.btnDay25 = toggleButton18;
        this.btnDay26 = toggleButton19;
        this.btnDay27 = toggleButton20;
        this.btnDay28 = toggleButton21;
        this.btnDay29 = toggleButton22;
        this.btnDay3 = toggleButton23;
        this.btnDay30 = toggleButton24;
        this.btnDay31 = toggleButton25;
        this.btnDay4 = toggleButton26;
        this.btnDay5 = toggleButton27;
        this.btnDay6 = toggleButton28;
        this.btnDay7 = toggleButton29;
        this.btnDay8 = toggleButton30;
        this.btnDay9 = toggleButton31;
        this.iconBack = imageButton;
        this.linearStoryCard = linearLayout;
        this.listStory = listView;
        this.progressBar = progressBar;
        this.relativeLayoutLoadingStory = relativeLayout;
        this.scrollDays = horizontalScrollView;
        this.storyMonth = textView;
        this.storyMonthLeft = imageButton2;
        this.storyMonthRight = imageButton3;
        this.storyMonthText = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityStoryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityStoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_story, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityStoryBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.btn_day_1;
        ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(view, i);
        if (toggleButton != null) {
            i = R.id.btn_day_10;
            ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(view, i);
            if (toggleButton2 != null) {
                i = R.id.btn_day_11;
                ToggleButton toggleButton3 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                if (toggleButton3 != null) {
                    i = R.id.btn_day_12;
                    ToggleButton toggleButton4 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                    if (toggleButton4 != null) {
                        i = R.id.btn_day_13;
                        ToggleButton toggleButton5 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                        if (toggleButton5 != null) {
                            i = R.id.btn_day_14;
                            ToggleButton toggleButton6 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                            if (toggleButton6 != null) {
                                i = R.id.btn_day_15;
                                ToggleButton toggleButton7 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                if (toggleButton7 != null) {
                                    i = R.id.btn_day_16;
                                    ToggleButton toggleButton8 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                    if (toggleButton8 != null) {
                                        i = R.id.btn_day_17;
                                        ToggleButton toggleButton9 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                        if (toggleButton9 != null) {
                                            i = R.id.btn_day_18;
                                            ToggleButton toggleButton10 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                            if (toggleButton10 != null) {
                                                i = R.id.btn_day_19;
                                                ToggleButton toggleButton11 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                if (toggleButton11 != null) {
                                                    i = R.id.btn_day_2;
                                                    ToggleButton toggleButton12 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                    if (toggleButton12 != null) {
                                                        i = R.id.btn_day_20;
                                                        ToggleButton toggleButton13 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                        if (toggleButton13 != null) {
                                                            i = R.id.btn_day_21;
                                                            ToggleButton toggleButton14 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                            if (toggleButton14 != null) {
                                                                i = R.id.btn_day_22;
                                                                ToggleButton toggleButton15 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                if (toggleButton15 != null) {
                                                                    i = R.id.btn_day_23;
                                                                    ToggleButton toggleButton16 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                    if (toggleButton16 != null) {
                                                                        i = R.id.btn_day_24;
                                                                        ToggleButton toggleButton17 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                        if (toggleButton17 != null) {
                                                                            i = R.id.btn_day_25;
                                                                            ToggleButton toggleButton18 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                            if (toggleButton18 != null) {
                                                                                i = R.id.btn_day_26;
                                                                                ToggleButton toggleButton19 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                if (toggleButton19 != null) {
                                                                                    i = R.id.btn_day_27;
                                                                                    ToggleButton toggleButton20 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                    if (toggleButton20 != null) {
                                                                                        i = R.id.btn_day_28;
                                                                                        ToggleButton toggleButton21 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                        if (toggleButton21 != null) {
                                                                                            i = R.id.btn_day_29;
                                                                                            ToggleButton toggleButton22 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                            if (toggleButton22 != null) {
                                                                                                i = R.id.btn_day_3;
                                                                                                ToggleButton toggleButton23 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                if (toggleButton23 != null) {
                                                                                                    i = R.id.btn_day_30;
                                                                                                    ToggleButton toggleButton24 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                    if (toggleButton24 != null) {
                                                                                                        i = R.id.btn_day_31;
                                                                                                        ToggleButton toggleButton25 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                        if (toggleButton25 != null) {
                                                                                                            i = R.id.btn_day_4;
                                                                                                            ToggleButton toggleButton26 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                            if (toggleButton26 != null) {
                                                                                                                i = R.id.btn_day_5;
                                                                                                                ToggleButton toggleButton27 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                if (toggleButton27 != null) {
                                                                                                                    i = R.id.btn_day_6;
                                                                                                                    ToggleButton toggleButton28 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                    if (toggleButton28 != null) {
                                                                                                                        i = R.id.btn_day_7;
                                                                                                                        ToggleButton toggleButton29 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                        if (toggleButton29 != null) {
                                                                                                                            i = R.id.btn_day_8;
                                                                                                                            ToggleButton toggleButton30 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                            if (toggleButton30 != null) {
                                                                                                                                i = R.id.btn_day_9;
                                                                                                                                ToggleButton toggleButton31 = (ToggleButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                if (toggleButton31 != null) {
                                                                                                                                    i = R.id.icon_back;
                                                                                                                                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                    if (imageButton != null) {
                                                                                                                                        i = R.id.linear_story_card;
                                                                                                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                        if (linearLayout != null) {
                                                                                                                                            i = R.id.list_story;
                                                                                                                                            ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
                                                                                                                                            if (listView != null) {
                                                                                                                                                i = R.id.progressBar;
                                                                                                                                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                                                                                                                                if (progressBar != null) {
                                                                                                                                                    i = R.id.relative_layout_loading_story;
                                                                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                                                                                                                    if (relativeLayout != null) {
                                                                                                                                                        i = R.id.scroll_days;
                                                                                                                                                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                        if (horizontalScrollView != null) {
                                                                                                                                                            i = R.id.story_month;
                                                                                                                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                            if (textView != null) {
                                                                                                                                                                i = R.id.story_month_left;
                                                                                                                                                                ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                if (imageButton2 != null) {
                                                                                                                                                                    i = R.id.story_month_right;
                                                                                                                                                                    ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                    if (imageButton3 != null) {
                                                                                                                                                                        i = R.id.story_month_text;
                                                                                                                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                                                                                                        if (textView2 != null) {
                                                                                                                                                                            return new ActivityStoryBinding(constraintLayout, constraintLayout, toggleButton, toggleButton2, toggleButton3, toggleButton4, toggleButton5, toggleButton6, toggleButton7, toggleButton8, toggleButton9, toggleButton10, toggleButton11, toggleButton12, toggleButton13, toggleButton14, toggleButton15, toggleButton16, toggleButton17, toggleButton18, toggleButton19, toggleButton20, toggleButton21, toggleButton22, toggleButton23, toggleButton24, toggleButton25, toggleButton26, toggleButton27, toggleButton28, toggleButton29, toggleButton30, toggleButton31, imageButton, linearLayout, listView, progressBar, relativeLayout, horizontalScrollView, textView, imageButton2, imageButton3, textView2);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
