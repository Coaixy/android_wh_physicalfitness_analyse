package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartTextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class MenuDialogBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final RecyclerView rvMenuList;

    @NonNull
    public final SmartTextView tvMenuCancel;

    private MenuDialogBinding(@NonNull LinearLayout rootView, @NonNull RecyclerView rvMenuList, @NonNull SmartTextView tvMenuCancel) {
        this.rootView = rootView;
        this.rvMenuList = rvMenuList;
        this.tvMenuCancel = tvMenuCancel;
    }

    @NonNull
    public static MenuDialogBinding bind(@NonNull View rootView) {
        int i = R.id.rv_menu_list;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
        if (recyclerView != null) {
            i = R.id.tv_menu_cancel;
            SmartTextView smartTextView = (SmartTextView) ViewBindings.findChildViewById(rootView, i);
            if (smartTextView != null) {
                return new MenuDialogBinding((LinearLayout) rootView, recyclerView, smartTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static MenuDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static MenuDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.menu_dialog, parent, false);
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
