package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityAppealBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout activityAppeal;

    @NonNull
    public final TextView btnAppeal;

    @NonNull
    public final EditText etAppeal;

    @NonNull
    public final TitleBar layoutTitle;

    @NonNull
    public final RelativeLayout rlAppeal;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final TextView tvGview3;

    private ActivityAppealBinding(@NonNull RelativeLayout rootView, @NonNull RelativeLayout activityAppeal, @NonNull TextView btnAppeal, @NonNull EditText etAppeal, @NonNull TitleBar layoutTitle, @NonNull RelativeLayout rlAppeal, @NonNull RecyclerView rvCredential, @NonNull TextView tvGview3) {
        this.rootView = rootView;
        this.activityAppeal = activityAppeal;
        this.btnAppeal = btnAppeal;
        this.etAppeal = etAppeal;
        this.layoutTitle = layoutTitle;
        this.rlAppeal = rlAppeal;
        this.rvCredential = rvCredential;
        this.tvGview3 = tvGview3;
    }

    @NonNull
    public static ActivityAppealBinding bind(@NonNull View rootView) {
        RelativeLayout relativeLayout = (RelativeLayout) rootView;
        int i = R.id.btn_appeal;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.et_appeal;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.layout_title;
                TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                if (titleBar != null) {
                    i = R.id.rl_appeal;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                    if (relativeLayout2 != null) {
                        i = R.id.rvCredential;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.tvGview3;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                return new ActivityAppealBinding(relativeLayout, relativeLayout, textView, editText, titleBar, relativeLayout2, recyclerView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityAppealBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityAppealBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_appeal, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
