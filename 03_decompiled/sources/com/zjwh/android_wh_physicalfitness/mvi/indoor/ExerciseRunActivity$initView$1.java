package com.zjwh.android_wh_physicalfitness.mvi.indoor;

import com.cdo.oaps.ad.Launcher;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExerciseRunBinding;
import com.zjwh.android_wh_physicalfitness.mvi.indoor.ExerciseRunContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.EventBus;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExerciseRunActivity$initView$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExerciseRunActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseRunActivity$initView$1(ExerciseRunActivity exerciseRunActivity) {
        super(0);
        this.this$0 = exerciseRunActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(ExerciseRunActivity this$0, List list, boolean z) {
        ActivityExerciseRunBinding binding;
        ExerciseRunContract.IPresenter iPresenter;
        ExerciseRunContract.IPresenter iPresenter2;
        ExerciseRunContract.IPresenter iPresenter3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(list, "<anonymous parameter 0>");
        if (!z) {
            this$0.finish();
            return;
        }
        binding = this$0.getBinding();
        binding.bodyLayout.setVisibility(0);
        iPresenter = this$0.mPresenter;
        if (iPresenter != null && !iPresenter.initSportData()) {
            this$0.showWarning();
            return;
        }
        this$0.initDevice();
        iPresenter2 = this$0.mPresenter;
        if (iPresenter2 != null) {
            iPresenter2.setLocIsOpen();
        }
        iPresenter3 = this$0.mPresenter;
        if (iPresenter3 != null) {
            iPresenter3.bindLocService();
        }
        this$0.showVideoList();
        EventBus.getDefault().register(this$0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        XXPermissions permission = XXPermissions.with(this.this$0).permission("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", Permission.MANAGE_EXTERNAL_STORAGE);
        final ExerciseRunActivity exerciseRunActivity = this.this$0;
        permission.request(new OnPermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.indoor.OooO00o
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z) {
                ExerciseRunActivity$initView$1.invoke$lambda$0(ExerciseRunActivity.this, list, z);
            }
        });
    }
}
