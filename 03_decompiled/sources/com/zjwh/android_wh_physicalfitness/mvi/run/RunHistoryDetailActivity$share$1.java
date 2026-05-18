package com.zjwh.android_wh_physicalfitness.mvi.run;

import com.cdo.oaps.ad.Launcher;
import com.hjq.permissions.XXPermissions;
import com.zjwh.android_wh_physicalfitness.aop.PermissionCallback;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$share$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String[] $permissions;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$share$1(RunHistoryDetailActivity runHistoryDetailActivity, String[] strArr) {
        super(0);
        this.this$0 = runHistoryDetailActivity;
        this.$permissions = strArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        XXPermissions with = XXPermissions.with(this.this$0);
        String[] strArr = this.$permissions;
        XXPermissions permission = with.permission((String[]) Arrays.copyOf(strArr, strArr.length));
        final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        permission.request(new PermissionCallback() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$share$1.1
            @Override // com.hjq.permissions.OnPermissionCallback
            public void onGranted(@NotNull List<String> permissions, boolean all) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (!all || Utils.isFastDoubleClick()) {
                    return;
                }
                RunHistoryDetailActivity.this.showNewShareDialog();
            }
        });
    }
}
