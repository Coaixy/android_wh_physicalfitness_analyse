package com.zjwh.android_wh_physicalfitness.utils;

import android.app.Activity;
import com.huawei.hms.push.AttributionReporter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.entity.AppVersion;
import com.zjwh.android_wh_physicalfitness.entity.sport.HomeDialogBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import com.zjwh.android_wh_physicalfitness.manager.DialogManager;
import com.zjwh.android_wh_physicalfitness.view.dialog.UpdateDialog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JI\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\bH\u0007J.\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\r2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012H\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/CheckVersionInfoUtil;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "isApiResponseReceived", "", "getAPPVersionInfo", "", "weakReference", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "isShowUpdateDialog", "unid", "", "onSuccessListener", "Lkotlin/Function1;", "", "(Ljava/lang/ref/WeakReference;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "getApiResponseReceived", "setApiResponseReceived", "apiResponseReceived", "showUpdateDialog", AttributionReporter.APP_VERSION, "Lcom/zjwh/android_wh_physicalfitness/entity/AppVersion;", "activity", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CheckVersionInfoUtil implements CoroutineScope {

    @NotNull
    public static final CheckVersionInfoUtil INSTANCE = new CheckVersionInfoUtil();
    private static boolean isApiResponseReceived;
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.MainScope();

    private CheckVersionInfoUtil() {
    }

    @JvmStatic
    public static final void getAPPVersionInfo(@NotNull WeakReference<Activity> weakReference, boolean isShowUpdateDialog, @Nullable Integer unid, @Nullable Function1<? super String, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        Activity activity = weakReference.get();
        if (activity == null) {
            return;
        }
        FlowKt.launchIn(FlowKt.onEach(RequestManager.INSTANCE.sendRequest(new CheckVersionInfoUtil$getAPPVersionInfo$1(unid, null)), new CheckVersionInfoUtil$getAPPVersionInfo$2(onSuccessListener, isShowUpdateDialog, activity, null)), INSTANCE);
    }

    public static /* synthetic */ void getAPPVersionInfo$default(WeakReference weakReference, boolean z, Integer num, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        getAPPVersionInfo(weakReference, z, num, function1);
    }

    @JvmStatic
    public static final void setApiResponseReceived(boolean apiResponseReceived) {
        isApiResponseReceived = apiResponseReceived;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showUpdateDialog(AppVersion appVersion, Activity activity, Function1<? super String, Unit> onSuccessListener) {
        BaseDialog create = new UpdateDialog.Builder(activity, null, 2, 0 == true ? 1 : 0).showUpdateDialog(appVersion, onSuccessListener).create();
        if (appVersion.isForse() == 1 || appVersion.isForse() == 2) {
            DialogManager.Companion companion = DialogManager.INSTANCE;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.zjwh.android_wh_physicalfitness.common.BaseActivity<*>");
            companion.getInstance((BaseActivity) activity).addShow(new HomeDialogBean(create, 300));
        }
    }

    public final boolean getApiResponseReceived() {
        return isApiResponseReceived;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
