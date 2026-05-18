package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogRunningAreaBinding implements ViewBinding {

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextViewDrawable dialogTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView runningAreaRecycler;

    @NonNull
    public final ImageView selectSportClose;

    private DialogRunningAreaBinding(@NonNull LinearLayout rootView, @NonNull View dialogGrabber, @NonNull TextViewDrawable dialogTitle, @NonNull RecyclerView runningAreaRecycler, @NonNull ImageView selectSportClose) {
        this.rootView = rootView;
        this.dialogGrabber = dialogGrabber;
        this.dialogTitle = dialogTitle;
        this.runningAreaRecycler = runningAreaRecycler;
        this.selectSportClose = selectSportClose;
    }

    @NonNull
    public static DialogRunningAreaBinding bind(@NonNull View rootView) {
        int i = R.id.dialog_grabber;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.dialog_title;
            TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
            if (textViewDrawable != null) {
                i = R.id.running_area_recycler;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                if (recyclerView != null) {
                    i = R.id.select_sport_close;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        return new DialogRunningAreaBinding((LinearLayout) rootView, findChildViewById, textViewDrawable, recyclerView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogRunningAreaBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogRunningAreaBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_running_area, parent, false);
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
