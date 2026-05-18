package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class MenuItemBinding implements ViewBinding {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final AppCompatTextView tvMenuText;

    @NonNull
    public final View vMenuLine;

    private MenuItemBinding(@NonNull FrameLayout rootView, @NonNull AppCompatTextView tvMenuText, @NonNull View vMenuLine) {
        this.rootView = rootView;
        this.tvMenuText = tvMenuText;
        this.vMenuLine = vMenuLine;
    }

    @NonNull
    public static MenuItemBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.tv_menu_text;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
        if (appCompatTextView == null || (findChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.v_menu_line))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
        }
        return new MenuItemBinding((FrameLayout) rootView, appCompatTextView, findChildViewById);
    }

    @NonNull
    public static MenuItemBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static MenuItemBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.menu_item, parent, false);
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
