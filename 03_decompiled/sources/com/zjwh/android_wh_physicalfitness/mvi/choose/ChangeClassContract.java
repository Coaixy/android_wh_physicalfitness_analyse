package com.zjwh.android_wh_physicalfitness.mvi.choose;

import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.zjwh.android_wh_physicalfitness.entity.mine.ClassBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H&¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/choose/ChangeClassContract;", "", "changeSuccess", "", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "showCheckedView", "checked", "", "showError", "error", "showExtraError", "showFinish", "showPerData", "showView", "items", "", "Lcom/zjwh/android_wh_physicalfitness/entity/mine/ClassBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ChangeClassContract {
    void changeSuccess(@Nullable Intent intent);

    void showCheckedView(@Nullable String checked);

    void showError(@Nullable String error);

    void showExtraError();

    void showFinish();

    void showPerData();

    void showView(@Nullable List<? extends ClassBean> items);
}
