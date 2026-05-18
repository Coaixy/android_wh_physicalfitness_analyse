package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PermissionsItemBinding implements ViewBinding {

    @NonNull
    public final ImageView permissionsIcon;

    @NonNull
    public final TextView permissionsIconTxt;

    @NonNull
    public final TextView permissionsText;

    @NonNull
    public final TextView permissionsTip;

    @NonNull
    public final FrameLayout permissionsTypeLayout;

    @NonNull
    private final ConstraintLayout rootView;

    private PermissionsItemBinding(@NonNull ConstraintLayout rootView, @NonNull ImageView permissionsIcon, @NonNull TextView permissionsIconTxt, @NonNull TextView permissionsText, @NonNull TextView permissionsTip, @NonNull FrameLayout permissionsTypeLayout) {
        this.rootView = rootView;
        this.permissionsIcon = permissionsIcon;
        this.permissionsIconTxt = permissionsIconTxt;
        this.permissionsText = permissionsText;
        this.permissionsTip = permissionsTip;
        this.permissionsTypeLayout = permissionsTypeLayout;
    }

    @NonNull
    public static PermissionsItemBinding bind(@NonNull View rootView) {
        int i = R.id.permissions_icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.permissions_icon_txt;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.permissions_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.permissions_tip;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.permissions_type_layout;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            return new PermissionsItemBinding((ConstraintLayout) rootView, imageView, textView, textView2, textView3, frameLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static PermissionsItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static PermissionsItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.permissions_item, parent, false);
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
