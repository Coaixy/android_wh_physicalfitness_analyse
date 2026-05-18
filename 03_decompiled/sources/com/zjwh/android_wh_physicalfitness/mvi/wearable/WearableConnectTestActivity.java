package com.zjwh.android_wh_physicalfitness.mvi.wearable;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import com.gtups.sdk.core.ErrorCode;
import com.zjwh.android_wh_physicalfitness.mvi.wearable.WearableConnectTestActivity;
import com.zjwh.android_wh_physicalfitness.wearable.api.WearableModelFacade;
import com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiWearableProvider;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\"\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0014J\u0012\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\u001eH\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/wearable/WearableConnectTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "authLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "huaweiProvider", "Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;", "getHuaweiProvider", "()Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;", "setHuaweiProvider", "(Lcom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiWearableProvider;)V", "latestRealtimeHr", "", "Ljava/lang/Integer;", "latestRealtimeSteps", "", "Ljava/lang/Long;", "tvAuthPartition", "Landroid/widget/TextView;", "tvConnectionPartition", "tvReadResult", "tvRealtime", "wearableFacade", "Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;", "getWearableFacade", "()Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;", "setWearableFacade", "(Lcom/zjwh/android_wh_physicalfitness/wearable/api/WearableModelFacade;)V", "bindActions", "", "bindRealtimeObservers", "bindViews", "onActivityResult", "requestCode", ErrorCode.RESULT_CODE, "data", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "renderStatus", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@AndroidEntryPoint
@SourceDebugExtension({"SMAP\nWearableConnectTestActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearableConnectTestActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/wearable/WearableConnectTestActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,188:1\n1855#2,2:189\n*S KotlinDebug\n*F\n+ 1 WearableConnectTestActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/wearable/WearableConnectTestActivity\n*L\n174#1:189,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class WearableConnectTestActivity extends Hilt_WearableConnectTestActivity {
    private static final int REQUEST_HMS_RESOLVE = 9101;

    @NotNull
    private final ActivityResultLauncher<Intent> authLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: k41
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            WearableConnectTestActivity.authLauncher$lambda$0(WearableConnectTestActivity.this, (ActivityResult) obj);
        }
    });

    @Inject
    public HuaweiWearableProvider huaweiProvider;

    @Nullable
    private Integer latestRealtimeHr;

    @Nullable
    private Long latestRealtimeSteps;
    private TextView tvAuthPartition;
    private TextView tvConnectionPartition;
    private TextView tvReadResult;
    private TextView tvRealtime;

    @Inject
    public WearableModelFacade wearableFacade;

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void authLauncher$lambda$0(WearableConnectTestActivity wearableConnectTestActivity, ActivityResult activityResult);

    private final native void bindActions();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bindActions$lambda$1(WearableConnectTestActivity wearableConnectTestActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bindActions$lambda$2(WearableConnectTestActivity wearableConnectTestActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bindActions$lambda$3(WearableConnectTestActivity wearableConnectTestActivity, View view);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bindActions$lambda$4(WearableConnectTestActivity wearableConnectTestActivity, View view);

    private final native void bindRealtimeObservers();

    private final native void bindViews();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void renderStatus();

    @NotNull
    public final native HuaweiWearableProvider getHuaweiProvider();

    @NotNull
    public final native WearableModelFacade getWearableFacade();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public native void onActivityResult(int requestCode, int resultCode, @Nullable Intent data);

    @Override // com.zjwh.android_wh_physicalfitness.mvi.wearable.Hilt_WearableConnectTestActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public native void onCreate(@Nullable Bundle savedInstanceState);

    public final native void setHuaweiProvider(@NotNull HuaweiWearableProvider huaweiWearableProvider);

    public final native void setWearableFacade(@NotNull WearableModelFacade wearableModelFacade);
}
