package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.ScrollerNumberPicker;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewActionPickerBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ScrollerNumberPicker snpYear;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvSure;

    @NonNull
    public final TextView txtTitle;

    private ViewActionPickerBinding(@NonNull LinearLayout rootView, @NonNull ScrollerNumberPicker snpYear, @NonNull TextView tvCancel, @NonNull TextView tvSure, @NonNull TextView txtTitle) {
        this.rootView = rootView;
        this.snpYear = snpYear;
        this.tvCancel = tvCancel;
        this.tvSure = tvSure;
        this.txtTitle = txtTitle;
    }

    @NonNull
    public static ViewActionPickerBinding bind(@NonNull View rootView) {
        int i = R.id.snp_year;
        ScrollerNumberPicker scrollerNumberPicker = (ScrollerNumberPicker) ViewBindings.findChildViewById(rootView, i);
        if (scrollerNumberPicker != null) {
            i = R.id.tv_cancel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_sure;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.txt_title;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        return new ViewActionPickerBinding((LinearLayout) rootView, scrollerNumberPicker, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewActionPickerBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewActionPickerBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_action_picker, parent, false);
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
