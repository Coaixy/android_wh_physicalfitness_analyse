package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogAuthorizeBinding implements ViewBinding {

    @NonNull
    public final ImageView cBoxProtocol;

    @NonNull
    public final LinearLayout llProtocol;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ImageView selectSportClose;

    @NonNull
    public final TextView tvGoAuthorize;

    @NonNull
    public final TextView tvPhone;

    @NonNull
    public final TextView tvProtocol;

    @NonNull
    public final TextView tvTip;

    private DialogAuthorizeBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView cBoxProtocol, @NonNull LinearLayout llProtocol, @NonNull ImageView selectSportClose, @NonNull TextView tvGoAuthorize, @NonNull TextView tvPhone, @NonNull TextView tvProtocol, @NonNull TextView tvTip) {
        this.rootView = rootView;
        this.cBoxProtocol = cBoxProtocol;
        this.llProtocol = llProtocol;
        this.selectSportClose = selectSportClose;
        this.tvGoAuthorize = tvGoAuthorize;
        this.tvPhone = tvPhone;
        this.tvProtocol = tvProtocol;
        this.tvTip = tvTip;
    }

    @NonNull
    public static DialogAuthorizeBinding bind(@NonNull View rootView) {
        int i = R.id.cBoxProtocol;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.ll_protocol;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.select_sport_close;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.tvGoAuthorize;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvPhone;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.tv_protocol;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.tvTip;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView4 != null) {
                                    return new DialogAuthorizeBinding((ConstraintLayout) rootView, imageView, linearLayout, imageView2, textView, textView2, textView3, textView4);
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
    public static DialogAuthorizeBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static DialogAuthorizeBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_authorize, parent, false);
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
