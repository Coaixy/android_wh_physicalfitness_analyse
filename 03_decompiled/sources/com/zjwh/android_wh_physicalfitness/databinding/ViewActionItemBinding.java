package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewActionItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout lLayoutContent;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ScrollView sLayoutContent;

    @NonNull
    public final TextView tvCancel;

    @NonNull
    public final TextView tvTitle;

    private ViewActionItemBinding(@NonNull LinearLayout rootView, @NonNull LinearLayout lLayoutContent, @NonNull ScrollView sLayoutContent, @NonNull TextView tvCancel, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.lLayoutContent = lLayoutContent;
        this.sLayoutContent = sLayoutContent;
        this.tvCancel = tvCancel;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static ViewActionItemBinding bind(@NonNull View rootView) {
        int i = R.id.lLayout_content;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.sLayout_content;
            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(rootView, i);
            if (scrollView != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new ViewActionItemBinding((LinearLayout) rootView, linearLayout, scrollView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewActionItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewActionItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_action_item, parent, false);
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
