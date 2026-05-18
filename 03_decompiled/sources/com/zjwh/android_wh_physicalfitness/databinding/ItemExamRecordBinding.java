package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ItemExamRecordBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvNum;

    @NonNull
    public final View vSelect;

    private ItemExamRecordBinding(@NonNull ConstraintLayout rootView, @NonNull TextView tvNum, @NonNull View vSelect) {
        this.rootView = rootView;
        this.tvNum = tvNum;
        this.vSelect = vSelect;
    }

    @NonNull
    public static ItemExamRecordBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.tv_num;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView == null || (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_select))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
        }
        return new ItemExamRecordBinding((ConstraintLayout) rootView, textView, findChildViewById);
    }

    @NonNull
    public static ItemExamRecordBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ItemExamRecordBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_exam_record, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
