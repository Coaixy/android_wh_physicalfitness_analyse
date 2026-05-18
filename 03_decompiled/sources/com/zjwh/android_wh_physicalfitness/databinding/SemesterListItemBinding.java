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

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class SemesterListItemBinding implements ViewBinding {

    @NonNull
    public final View currentLine;

    @NonNull
    public final LinearLayout itemView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvSemesterName;

    @NonNull
    public final TextView tvSemesterTime;

    private SemesterListItemBinding(@NonNull LinearLayout rootView, @NonNull View currentLine, @NonNull LinearLayout itemView, @NonNull TextView tvSemesterName, @NonNull TextView tvSemesterTime) {
        this.rootView = rootView;
        this.currentLine = currentLine;
        this.itemView = itemView;
        this.tvSemesterName = tvSemesterName;
        this.tvSemesterTime = tvSemesterTime;
    }

    @NonNull
    public static SemesterListItemBinding bind(@NonNull View rootView) {
        int i = R.id.current_line;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            LinearLayout linearLayout = (LinearLayout) rootView;
            i = R.id.tv_semester_name;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_semester_time;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new SemesterListItemBinding(linearLayout, findChildViewById, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static SemesterListItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static SemesterListItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.semester_list_item, parent, false);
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
