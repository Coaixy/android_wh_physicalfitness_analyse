package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.annotation.SuppressLint;
import com.hjq.bar.TitleBar;
import com.umeng.analytics.pro.aw;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityEditUserInfoBinding;
import com.zjwh.android_wh_physicalfitness.entity.database.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0003J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/EditUserInfoActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityEditUserInfoBinding;", "()V", "isUpdateNickName", "", "uid", "", aw.m, "Lcom/zjwh/android_wh_physicalfitness/entity/database/UserInfo;", a.c, "", "initView", "onRightClick", "titleBar", "Lcom/hjq/bar/TitleBar;", "postMessage", "showDialog", "title", "", "msg", "updateNickName", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditUserInfoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditUserInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/EditUserInfoActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,172:1\n107#2:173\n79#2,22:174\n*S KotlinDebug\n*F\n+ 1 EditUserInfoActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/EditUserInfoActivity\n*L\n134#1:173\n134#1:174,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class EditUserInfoActivity extends BaseActivity<ActivityEditUserInfoBinding> {
    private boolean isUpdateNickName;
    private int uid = -1;

    @Nullable
    private UserInfo user;

    @SuppressLint({"SetTextI18n"})
    private final native void initView(boolean isUpdateNickName);

    private final native void postMessage();

    private final native void showDialog(String title, String msg);

    private final native void updateNickName();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity, com.zjwh.android_wh_physicalfitness.common.action.TitleBarAction, com.hjq.bar.OnTitleBarListener
    public native void onRightClick(@Nullable TitleBar titleBar);
}
