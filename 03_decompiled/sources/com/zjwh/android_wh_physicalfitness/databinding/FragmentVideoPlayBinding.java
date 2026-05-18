package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class FragmentVideoPlayBinding implements ViewBinding {

    @NonNull
    public final VideoDownloadViewBinding downloadView;

    @NonNull
    public final View lockView;

    @NonNull
    public final VideoPlayViewBinding playView;

    @NonNull
    private final FrameLayout rootView;

    private FragmentVideoPlayBinding(@NonNull FrameLayout rootView, @NonNull VideoDownloadViewBinding downloadView, @NonNull View lockView, @NonNull VideoPlayViewBinding playView) {
        this.rootView = rootView;
        this.downloadView = downloadView;
        this.lockView = lockView;
        this.playView = playView;
    }

    @NonNull
    public static FragmentVideoPlayBinding bind(@NonNull View rootView) {
        View findChildViewById;
        int i = R.id.downloadView;
        View findChildViewById2 = ViewBindings.findChildViewById(rootView, i);
        if (findChildViewById2 != null) {
            VideoDownloadViewBinding bind = VideoDownloadViewBinding.bind(findChildViewById2);
            int i2 = R.id.lockView;
            View findChildViewById3 = ViewBindings.findChildViewById(rootView, i2);
            if (findChildViewById3 != null && (findChildViewById = ViewBindings.findChildViewById(rootView, (i2 = R.id.playView))) != null) {
                return new FragmentVideoPlayBinding((FrameLayout) rootView, bind, findChildViewById3, VideoPlayViewBinding.bind(findChildViewById));
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentVideoPlayBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static FragmentVideoPlayBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_video_play, parent, false);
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
