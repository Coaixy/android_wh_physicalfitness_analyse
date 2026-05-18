package com.life.humanaction.staisport.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.wigth.DrawView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class TtFragmentAiSportBinding implements ViewBinding {

    @NonNull
    public final TextView averageTv;

    @NonNull
    public final StAiLayoutAngleCalibrateBinding clAngle;

    @NonNull
    public final StAiLayoutCameraPreBinding clPre;

    @NonNull
    public final StAiLayoutCameraWorkingBinding clWork;

    @NonNull
    public final FrameLayout colorsurface;

    @NonNull
    public final DrawView drawView;

    @NonNull
    public final TextView feedMessageTv;

    @NonNull
    public final FrameLayout fragmentPreview;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final FrameLayout shotView;

    @NonNull
    public final PreviewView viewFinder;

    private TtFragmentAiSportBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull StAiLayoutAngleCalibrateBinding stAiLayoutAngleCalibrateBinding, @NonNull StAiLayoutCameraPreBinding stAiLayoutCameraPreBinding, @NonNull StAiLayoutCameraWorkingBinding stAiLayoutCameraWorkingBinding, @NonNull FrameLayout frameLayout, @NonNull DrawView drawView, @NonNull TextView textView2, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull PreviewView previewView) {
        this.rootView = constraintLayout;
        this.averageTv = textView;
        this.clAngle = stAiLayoutAngleCalibrateBinding;
        this.clPre = stAiLayoutCameraPreBinding;
        this.clWork = stAiLayoutCameraWorkingBinding;
        this.colorsurface = frameLayout;
        this.drawView = drawView;
        this.feedMessageTv = textView2;
        this.fragmentPreview = frameLayout2;
        this.shotView = frameLayout3;
        this.viewFinder = previewView;
    }

    @NonNull
    public static TtFragmentAiSportBinding bind(@NonNull View view) {
        View findChildViewById;
        int i = R.id.averageTv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.cl_angle))) != null) {
            StAiLayoutAngleCalibrateBinding bind = StAiLayoutAngleCalibrateBinding.bind(findChildViewById);
            i = R.id.cl_pre;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                StAiLayoutCameraPreBinding bind2 = StAiLayoutCameraPreBinding.bind(findChildViewById2);
                i = R.id.cl_work;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    StAiLayoutCameraWorkingBinding bind3 = StAiLayoutCameraWorkingBinding.bind(findChildViewById3);
                    i = R.id.colorsurface;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null) {
                        i = R.id.draw_view;
                        DrawView drawView = (DrawView) ViewBindings.findChildViewById(view, i);
                        if (drawView != null) {
                            i = R.id.feedMessageTv;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.fragment_preview;
                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                if (frameLayout2 != null) {
                                    i = R.id.shot_view;
                                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                    if (frameLayout3 != null) {
                                        i = R.id.viewFinder;
                                        PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(view, i);
                                        if (previewView != null) {
                                            return new TtFragmentAiSportBinding((ConstraintLayout) view, textView, bind, bind2, bind3, frameLayout, drawView, textView2, frameLayout2, frameLayout3, previewView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static TtFragmentAiSportBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TtFragmentAiSportBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.tt_fragment_ai_sport, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
