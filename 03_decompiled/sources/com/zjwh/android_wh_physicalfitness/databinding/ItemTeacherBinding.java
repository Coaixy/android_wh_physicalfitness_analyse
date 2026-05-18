package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemTeacherBinding implements ViewBinding {

    @NonNull
    public final ImageView ivChoose;

    @NonNull
    public final View line;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final TextView tvTeachername;

    @NonNull
    public final TextView tvTeachernumber;

    private ItemTeacherBinding(@NonNull RelativeLayout rootView, @NonNull ImageView ivChoose, @NonNull View line, @NonNull TextView tvTeachername, @NonNull TextView tvTeachernumber) {
        this.rootView = rootView;
        this.ivChoose = ivChoose;
        this.line = line;
        this.tvTeachername = tvTeachername;
        this.tvTeachernumber = tvTeachernumber;
    }

    @NonNull
    public static ItemTeacherBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.iv_choose;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.line))) != null) {
            i = R.id.tv_teachername;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_teachernumber;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new ItemTeacherBinding((RelativeLayout) rootView, imageView, findChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTeacherBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemTeacherBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_teacher, parent, false);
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
