package com.zjwh.android_wh_physicalfitness.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SettingBar;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ActivityPersonalInfoBinding implements ViewBinding {

    @NonNull
    public final ImageView dianaFace;

    @NonNull
    public final SettingBar dianaSettingBar;

    @NonNull
    public final SettingBar faceAuthentication;

    @NonNull
    public final SettingBar faceLayout;

    @NonNull
    public final RelativeLayout headLayout;

    @NonNull
    public final ImageView ivFaceUrl;

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final LinearLayout personaFacultyInfo;

    @NonNull
    public final TextView personaFacultyInfoTv;

    @NonNull
    public final SettingBar qrcodeTxt;

    @NonNull
    public final ImageView rightArrow16;

    @NonNull
    public final ImageView rightArrow17;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final SettingBar tvCampus;

    @NonNull
    public final SettingBar tvCampusId;

    @NonNull
    public final SettingBar tvClass;

    @NonNull
    public final SettingBar tvDepart;

    @NonNull
    public final SettingBar tvEntrance;

    @NonNull
    public final SettingBar tvHeight;

    @NonNull
    public final SettingBar tvName;

    @NonNull
    public final SettingBar tvNickName;

    @NonNull
    public final SettingBar tvPSign;

    @NonNull
    public final SettingBar tvPhone;

    @NonNull
    public final SettingBar tvSex;

    @NonNull
    public final SettingBar tvWeight;

    private ActivityPersonalInfoBinding(@NonNull LinearLayout rootView, @NonNull ImageView dianaFace, @NonNull SettingBar dianaSettingBar, @NonNull SettingBar faceAuthentication, @NonNull SettingBar faceLayout, @NonNull RelativeLayout headLayout, @NonNull ImageView ivFaceUrl, @NonNull ImageView ivIcon, @NonNull LinearLayout personaFacultyInfo, @NonNull TextView personaFacultyInfoTv, @NonNull SettingBar qrcodeTxt, @NonNull ImageView rightArrow16, @NonNull ImageView rightArrow17, @NonNull SettingBar tvCampus, @NonNull SettingBar tvCampusId, @NonNull SettingBar tvClass, @NonNull SettingBar tvDepart, @NonNull SettingBar tvEntrance, @NonNull SettingBar tvHeight, @NonNull SettingBar tvName, @NonNull SettingBar tvNickName, @NonNull SettingBar tvPSign, @NonNull SettingBar tvPhone, @NonNull SettingBar tvSex, @NonNull SettingBar tvWeight) {
        this.rootView = rootView;
        this.dianaFace = dianaFace;
        this.dianaSettingBar = dianaSettingBar;
        this.faceAuthentication = faceAuthentication;
        this.faceLayout = faceLayout;
        this.headLayout = headLayout;
        this.ivFaceUrl = ivFaceUrl;
        this.ivIcon = ivIcon;
        this.personaFacultyInfo = personaFacultyInfo;
        this.personaFacultyInfoTv = personaFacultyInfoTv;
        this.qrcodeTxt = qrcodeTxt;
        this.rightArrow16 = rightArrow16;
        this.rightArrow17 = rightArrow17;
        this.tvCampus = tvCampus;
        this.tvCampusId = tvCampusId;
        this.tvClass = tvClass;
        this.tvDepart = tvDepart;
        this.tvEntrance = tvEntrance;
        this.tvHeight = tvHeight;
        this.tvName = tvName;
        this.tvNickName = tvNickName;
        this.tvPSign = tvPSign;
        this.tvPhone = tvPhone;
        this.tvSex = tvSex;
        this.tvWeight = tvWeight;
    }

    @NonNull
    public static ActivityPersonalInfoBinding bind(@NonNull View rootView) {
        int i = R.id.diana_face;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.diana_setting_bar;
            SettingBar settingBar = (SettingBar) ViewBindings.findChildViewById(rootView, i);
            if (settingBar != null) {
                i = R.id.face_authentication;
                SettingBar settingBar2 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                if (settingBar2 != null) {
                    i = R.id.face_layout;
                    SettingBar settingBar3 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                    if (settingBar3 != null) {
                        i = R.id.head_layout;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                        if (relativeLayout != null) {
                            i = R.id.ivFaceUrl;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView2 != null) {
                                i = R.id.iv_icon;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView3 != null) {
                                    i = R.id.persona_faculty_info;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.persona_faculty_info_tv;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                        if (textView != null) {
                                            i = R.id.qrcode_txt;
                                            SettingBar settingBar4 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                            if (settingBar4 != null) {
                                                i = R.id.right_arrow16;
                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                if (imageView4 != null) {
                                                    i = R.id.right_arrow17;
                                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                                    if (imageView5 != null) {
                                                        i = R.id.tv_campus;
                                                        SettingBar settingBar5 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                        if (settingBar5 != null) {
                                                            i = R.id.tv_campus_id;
                                                            SettingBar settingBar6 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                            if (settingBar6 != null) {
                                                                i = R.id.tv_class;
                                                                SettingBar settingBar7 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                if (settingBar7 != null) {
                                                                    i = R.id.tv_depart;
                                                                    SettingBar settingBar8 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                    if (settingBar8 != null) {
                                                                        i = R.id.tv_entrance;
                                                                        SettingBar settingBar9 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                        if (settingBar9 != null) {
                                                                            i = R.id.tv_height;
                                                                            SettingBar settingBar10 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                            if (settingBar10 != null) {
                                                                                i = R.id.tv_name;
                                                                                SettingBar settingBar11 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                if (settingBar11 != null) {
                                                                                    i = R.id.tv_nick_name;
                                                                                    SettingBar settingBar12 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (settingBar12 != null) {
                                                                                        i = R.id.tv_p_sign;
                                                                                        SettingBar settingBar13 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (settingBar13 != null) {
                                                                                            i = R.id.tv_phone;
                                                                                            SettingBar settingBar14 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (settingBar14 != null) {
                                                                                                i = R.id.tv_sex;
                                                                                                SettingBar settingBar15 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (settingBar15 != null) {
                                                                                                    i = R.id.tv_weight;
                                                                                                    SettingBar settingBar16 = (SettingBar) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (settingBar16 != null) {
                                                                                                        return new ActivityPersonalInfoBinding((LinearLayout) rootView, imageView, settingBar, settingBar2, settingBar3, relativeLayout, imageView2, imageView3, linearLayout, textView, settingBar4, imageView4, imageView5, settingBar5, settingBar6, settingBar7, settingBar8, settingBar9, settingBar10, settingBar11, settingBar12, settingBar13, settingBar14, settingBar15, settingBar16);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityPersonalInfoBinding inflate(@NonNull LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @NonNull
    public static ActivityPersonalInfoBinding inflate(@NonNull LayoutInflater inflater, @Nullable ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_personal_info, parent, false);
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
