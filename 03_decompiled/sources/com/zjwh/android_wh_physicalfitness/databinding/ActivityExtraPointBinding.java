package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.StatusLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityExtraPointBinding implements ViewBinding {

    @NonNull
    public final LinearLayout bottomView;

    @NonNull
    public final StatusLayout emptyView;

    @NonNull
    public final EditText etInput;

    @NonNull
    public final ImageView rightArrow9;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvCredential;

    @NonNull
    public final TitleBar toolBar;

    @NonNull
    public final TextView tvCommit;

    @NonNull
    public final TextView tvGview2;

    @NonNull
    public final TextView tvGview3;

    @NonNull
    public final TextView tvGview4;

    @NonNull
    public final TextView tvLength;

    @NonNull
    public final TextView tvSemester;

    @NonNull
    public final TextView tvType;

    @NonNull
    public final LinearLayout typeLayout;

    private ActivityExtraPointBinding(@NonNull ConstraintLayout rootView, @NonNull LinearLayout bottomView, @NonNull StatusLayout emptyView, @NonNull EditText etInput, @NonNull ImageView rightArrow9, @NonNull RecyclerView rvCredential, @NonNull TitleBar toolBar, @NonNull TextView tvCommit, @NonNull TextView tvGview2, @NonNull TextView tvGview3, @NonNull TextView tvGview4, @NonNull TextView tvLength, @NonNull TextView tvSemester, @NonNull TextView tvType, @NonNull LinearLayout typeLayout) {
        this.rootView = rootView;
        this.bottomView = bottomView;
        this.emptyView = emptyView;
        this.etInput = etInput;
        this.rightArrow9 = rightArrow9;
        this.rvCredential = rvCredential;
        this.toolBar = toolBar;
        this.tvCommit = tvCommit;
        this.tvGview2 = tvGview2;
        this.tvGview3 = tvGview3;
        this.tvGview4 = tvGview4;
        this.tvLength = tvLength;
        this.tvSemester = tvSemester;
        this.tvType = tvType;
        this.typeLayout = typeLayout;
    }

    @NonNull
    public static ActivityExtraPointBinding bind(@NonNull View rootView) {
        int i = R.id.bottomView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.emptyView;
            StatusLayout statusLayout = (StatusLayout) ViewBindings.findChildViewById(rootView, i);
            if (statusLayout != null) {
                i = R.id.etInput;
                EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
                if (editText != null) {
                    i = R.id.right_arrow9;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.rvCredential;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                        if (recyclerView != null) {
                            i = R.id.tool_bar;
                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                            if (titleBar != null) {
                                i = R.id.tvCommit;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tvGview2;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tvGview3;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tvGview4;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tvLength;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tvSemester;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_type;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R.id.type_layout;
                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                            if (linearLayout2 != null) {
                                                                return new ActivityExtraPointBinding((ConstraintLayout) rootView, linearLayout, statusLayout, editText, imageView, recyclerView, titleBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, linearLayout2);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityExtraPointBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityExtraPointBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_extra_point, parent, false);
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
