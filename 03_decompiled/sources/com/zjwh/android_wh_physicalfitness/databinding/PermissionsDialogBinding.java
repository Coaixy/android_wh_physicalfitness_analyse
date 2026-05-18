package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class PermissionsDialogBinding implements ViewBinding {

    @NonNull
    public final View dialogGrabber;

    @NonNull
    public final TextView permissionsContent;

    @NonNull
    public final AppCompatImageView permissionsNo;

    @NonNull
    public final TextView permissionsOk;

    @NonNull
    public final TextView permissionsTitle;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final RecyclerView rvPermissionsList;

    private PermissionsDialogBinding(@NonNull ConstraintLayout rootView, @NonNull View dialogGrabber, @NonNull TextView permissionsContent, @NonNull AppCompatImageView permissionsNo, @NonNull TextView permissionsOk, @NonNull TextView permissionsTitle, @NonNull RecyclerView rvPermissionsList) {
        this.rootView = rootView;
        this.dialogGrabber = dialogGrabber;
        this.permissionsContent = permissionsContent;
        this.permissionsNo = permissionsNo;
        this.permissionsOk = permissionsOk;
        this.permissionsTitle = permissionsTitle;
        this.rvPermissionsList = rvPermissionsList;
    }

    @NonNull
    public static PermissionsDialogBinding bind(@NonNull View rootView) {
        int i = R.id.dialog_grabber;
        View findChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById != null) {
            i = R.id.permissions_content;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.permissions_no;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                if (appCompatImageView != null) {
                    i = R.id.permissions_ok;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.permissions_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.rv_permissions_list;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                return new PermissionsDialogBinding((ConstraintLayout) rootView, findChildViewById, textView, appCompatImageView, textView2, textView3, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static PermissionsDialogBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static PermissionsDialogBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.permissions_dialog, parent, false);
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
