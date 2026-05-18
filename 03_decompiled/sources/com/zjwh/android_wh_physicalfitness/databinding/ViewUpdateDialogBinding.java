package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ViewUpdateDialogBinding implements ViewBinding {

    @NonNull
    public final ImageView iv;

    @NonNull
    public final LinearLayout lLayoutBg;

    @NonNull
    public final LinearLayout linBtn;

    @NonNull
    public final ProgressBar pbPercent;

    @NonNull
    public final RelativeLayout relLoad;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final TextView tvMsg;

    @NonNull
    public final TextView tvNeg;

    @NonNull
    public final TextView tvPercent;

    @NonNull
    public final TextView tvPos;

    @NonNull
    public final TextView tvSize;

    @NonNull
    public final TextView tvTitle;

    private ViewUpdateDialogBinding(@NonNull FrameLayout rootView, @NonNull ImageView iv, @NonNull LinearLayout lLayoutBg, @NonNull LinearLayout linBtn, @NonNull ProgressBar pbPercent, @NonNull RelativeLayout relLoad, @NonNull TextView tvMsg, @NonNull TextView tvNeg, @NonNull TextView tvPercent, @NonNull TextView tvPos, @NonNull TextView tvSize, @NonNull TextView tvTitle) {
        this.rootView = rootView;
        this.iv = iv;
        this.lLayoutBg = lLayoutBg;
        this.linBtn = linBtn;
        this.pbPercent = pbPercent;
        this.relLoad = relLoad;
        this.tvMsg = tvMsg;
        this.tvNeg = tvNeg;
        this.tvPercent = tvPercent;
        this.tvPos = tvPos;
        this.tvSize = tvSize;
        this.tvTitle = tvTitle;
    }

    @NonNull
    public static ViewUpdateDialogBinding bind(@NonNull View rootView) {
        int i = R.id.iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.lLayout_bg;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.lin_btn;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.pb_percent;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                    if (progressBar != null) {
                        i = R.id.rel_load;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                        if (relativeLayout != null) {
                            i = R.id.tv_msg;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_neg;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_percent;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_pos;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView4 != null) {
                                            i = R.id.tv_size;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView5 != null) {
                                                i = R.id.tv_title;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView6 != null) {
                                                    return new ViewUpdateDialogBinding((FrameLayout) rootView, imageView, linearLayout, linearLayout2, progressBar, relativeLayout, textView, textView2, textView3, textView4, textView5, textView6);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewUpdateDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ViewUpdateDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_update_dialog, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
