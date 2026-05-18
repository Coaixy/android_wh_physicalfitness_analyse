package com.zjwh.android_wh_physicalfitness.httpmanager;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001f\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000bR#\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001f\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00110\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u001f\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00110\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u001f\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00110\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u001f\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u001f\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/CommonLiveBus;", "", "()V", "classChoose", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "getClassChoose", "()Landroidx/lifecycle/MutableLiveData;", "isLuPermissionApp", "Lkotlinx/coroutines/flow/MutableStateFlow;", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "isPermissionApp", "Lkotlin/Pair;", "pidUpdated", "getPidUpdated", "selectHomeTab", "", "getSelectHomeTab", "selectIndoorRun", "getSelectIndoorRun", "selectRunType", "getSelectRunType", "showPhoneTip", "getShowPhoneTip", "unAuthorized", "getUnAuthorized", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CommonLiveBus {

    @NotNull
    public static final CommonLiveBus INSTANCE = new CommonLiveBus();

    @NotNull
    private static final MutableLiveData<Boolean> classChoose;

    @NotNull
    private static final MutableStateFlow<Boolean> isLuPermissionApp;

    @NotNull
    private static final MutableStateFlow<Pair<Boolean, Boolean>> isPermissionApp;

    @NotNull
    private static final MutableLiveData<Boolean> pidUpdated;

    @NotNull
    private static final MutableLiveData<Integer> selectHomeTab;

    @NotNull
    private static final MutableLiveData<Integer> selectIndoorRun;

    @NotNull
    private static final MutableLiveData<Integer> selectRunType;

    @NotNull
    private static final MutableLiveData<Boolean> showPhoneTip;

    @NotNull
    private static final MutableLiveData<Boolean> unAuthorized;

    static {
        Boolean bool = Boolean.FALSE;
        unAuthorized = new MutableLiveData<>(bool);
        showPhoneTip = new MutableLiveData<>(bool);
        classChoose = new MutableLiveData<>(bool);
        isPermissionApp = StateFlowKt.MutableStateFlow(new Pair(bool, bool));
        isLuPermissionApp = StateFlowKt.MutableStateFlow(bool);
        selectHomeTab = new MutableLiveData<>(-1);
        selectRunType = new MutableLiveData<>(-1);
        selectIndoorRun = new MutableLiveData<>(-1);
        pidUpdated = new MutableLiveData<>(bool);
    }

    private CommonLiveBus() {
    }

    @NotNull
    public final MutableLiveData<Boolean> getClassChoose() {
        return classChoose;
    }

    @NotNull
    public final MutableLiveData<Boolean> getPidUpdated() {
        return pidUpdated;
    }

    @NotNull
    public final MutableLiveData<Integer> getSelectHomeTab() {
        return selectHomeTab;
    }

    @NotNull
    public final MutableLiveData<Integer> getSelectIndoorRun() {
        return selectIndoorRun;
    }

    @NotNull
    public final MutableLiveData<Integer> getSelectRunType() {
        return selectRunType;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowPhoneTip() {
        return showPhoneTip;
    }

    @NotNull
    public final MutableLiveData<Boolean> getUnAuthorized() {
        return unAuthorized;
    }

    @NotNull
    public final MutableStateFlow<Boolean> isLuPermissionApp() {
        return isLuPermissionApp;
    }

    @NotNull
    public final MutableStateFlow<Pair<Boolean, Boolean>> isPermissionApp() {
        return isPermissionApp;
    }
}
