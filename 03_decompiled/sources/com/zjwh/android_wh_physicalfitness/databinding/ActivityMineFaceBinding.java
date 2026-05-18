package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.bar.TitleBar;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.TextViewDrawable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityMineFaceBinding implements ViewBinding {

    @NonNull
    public final TextView faceCapture;

    @NonNull
    public final NestedScrollView faceContent;

    @NonNull
    public final FrameLayout faceLayout;

    @NonNull
    public final TextView faceName;

    @NonNull
    public final TextView faceNameTime;

    @NonNull
    public final TextView faceNameTip;

    @NonNull
    public final ImageView faceOval;

    @NonNull
    public final TextView faceRetry;

    @NonNull
    public final TextView faceStart;

    @NonNull
    public final ImageView faceStartTip;

    @NonNull
    public final ConstraintLayout faceTipIv;

    @NonNull
    public final ImageView ivAgree;

    @NonNull
    public final PreviewView previewView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TitleBar titleBar;

    @NonNull
    public final TextView tvAgreement;

    @NonNull
    public final TextViewDrawable tvFaceNo;

    @NonNull
    public final TextViewDrawable tvFacePhone;

    @NonNull
    public final TextViewDrawable tvLight;

    private ActivityMineFaceBinding(@NonNull LinearLayout rootView, @NonNull TextView faceCapture, @NonNull NestedScrollView faceContent, @NonNull FrameLayout faceLayout, @NonNull TextView faceName, @NonNull TextView faceNameTime, @NonNull TextView faceNameTip, @NonNull ImageView faceOval, @NonNull TextView faceRetry, @NonNull TextView faceStart, @NonNull ImageView faceStartTip, @NonNull ConstraintLayout faceTipIv, @NonNull ImageView ivAgree, @NonNull PreviewView previewView, @NonNull TitleBar titleBar, @NonNull TextView tvAgreement, @NonNull TextViewDrawable tvFaceNo, @NonNull TextViewDrawable tvFacePhone, @NonNull TextViewDrawable tvLight) {
        this.rootView = rootView;
        this.faceCapture = faceCapture;
        this.faceContent = faceContent;
        this.faceLayout = faceLayout;
        this.faceName = faceName;
        this.faceNameTime = faceNameTime;
        this.faceNameTip = faceNameTip;
        this.faceOval = faceOval;
        this.faceRetry = faceRetry;
        this.faceStart = faceStart;
        this.faceStartTip = faceStartTip;
        this.faceTipIv = faceTipIv;
        this.ivAgree = ivAgree;
        this.previewView = previewView;
        this.titleBar = titleBar;
        this.tvAgreement = tvAgreement;
        this.tvFaceNo = tvFaceNo;
        this.tvFacePhone = tvFacePhone;
        this.tvLight = tvLight;
    }

    @NonNull
    public static ActivityMineFaceBinding bind(@NonNull View rootView) {
        int i = R.id.face_capture;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.face_content;
            NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(rootView, i);
            if (nestedScrollView != null) {
                i = R.id.face_layout;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, i);
                if (frameLayout != null) {
                    i = R.id.face_name;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.face_name_time;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.face_name_tip;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.face_oval;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    i = R.id.face_retry;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView5 != null) {
                                        i = R.id.face_start;
                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView6 != null) {
                                            i = R.id.face_start_tip;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                            if (imageView2 != null) {
                                                i = R.id.face_tip_iv;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (constraintLayout != null) {
                                                    i = R.id.iv_agree;
                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (imageView3 != null) {
                                                        i = R.id.previewView;
                                                        PreviewView previewView = (PreviewView) ViewBindings.findChildViewById(rootView, i);
                                                        if (previewView != null) {
                                                            i = R.id.title_bar;
                                                            TitleBar titleBar = (TitleBar) ViewBindings.findChildViewById(rootView, i);
                                                            if (titleBar != null) {
                                                                i = R.id.tv_agreement;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.tv_face_no;
                                                                    TextViewDrawable textViewDrawable = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                    if (textViewDrawable != null) {
                                                                        i = R.id.tv_face_phone;
                                                                        TextViewDrawable textViewDrawable2 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textViewDrawable2 != null) {
                                                                            i = R.id.tv_light;
                                                                            TextViewDrawable textViewDrawable3 = (TextViewDrawable) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textViewDrawable3 != null) {
                                                                                return new ActivityMineFaceBinding((LinearLayout) rootView, textView, nestedScrollView, frameLayout, textView2, textView3, textView4, imageView, textView5, textView6, imageView2, constraintLayout, imageView3, previewView, titleBar, textView7, textViewDrawable, textViewDrawable2, textViewDrawable3);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityMineFaceBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityMineFaceBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_mine_face, parent, false);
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
