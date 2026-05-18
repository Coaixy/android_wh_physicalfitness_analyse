package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ClearEditText;
import se.emilsjolander.stickylistheaders.StickyListHeadersListView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivitySearchSchoolBinding implements ViewBinding {

    @NonNull
    public final ClearEditText etSearch;

    @NonNull
    public final LinearLayout llSearchResult;

    @NonNull
    public final ListView lvSearchResult;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final StickyListHeadersListView schoolList;

    @NonNull
    public final View shandle;

    @NonNull
    public final LinearLayout titleLayout;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvTotalSearchCounts;

    private ActivitySearchSchoolBinding(@NonNull LinearLayout rootView, @NonNull ClearEditText etSearch, @NonNull LinearLayout llSearchResult, @NonNull ListView lvSearchResult, @NonNull StickyListHeadersListView schoolList, @NonNull View shandle, @NonNull LinearLayout titleLayout, @NonNull TextView tvCancel, @NonNull TextView tvTotalSearchCounts) {
        this.rootView = rootView;
        this.etSearch = etSearch;
        this.llSearchResult = llSearchResult;
        this.lvSearchResult = lvSearchResult;
        this.schoolList = schoolList;
        this.shandle = shandle;
        this.titleLayout = titleLayout;
        this.tvCancel = tvCancel;
        this.tvTotalSearchCounts = tvTotalSearchCounts;
    }

    @NonNull
    public static ActivitySearchSchoolBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.et_search;
        ClearEditText clearEditText = (ClearEditText) ViewBindings.findChildViewById(rootView, i);
        if (clearEditText != null) {
            i = R.id.ll_search_result;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.lv_search_result;
                ListView listView = (ListView) ViewBindings.findChildViewById(rootView, i);
                if (listView != null) {
                    i = R.id.school_list;
                    StickyListHeadersListView stickyListHeadersListView = (StickyListHeadersListView) ViewBindings.findChildViewById(rootView, i);
                    if (stickyListHeadersListView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.shandle))) != null) {
                        i = R.id.title_layout;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                        if (linearLayout2 != null) {
                            i = R.id.tv_cancel;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_total_search_counts;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    return new ActivitySearchSchoolBinding((LinearLayout) rootView, clearEditText, linearLayout, listView, stickyListHeadersListView, findChildViewById, linearLayout2, textView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivitySearchSchoolBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivitySearchSchoolBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_search_school, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
