package com.zjwh.android_wh_physicalfitness.mvi.tice;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityTiceyuyueBinding;
import com.zjwh.android_wh_physicalfitness.entity.tice.PhysicalDTO;
import com.zjwh.android_wh_physicalfitness.entity.tice.TiCeList;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "isRefresh", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TiCeYuYueActivity$requestData$request$1 extends Lambda implements Function1<Boolean, Job> {
    final /* synthetic */ Ref.IntRef $page;
    final /* synthetic */ TiCeYuYueActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TiCeYuYueActivity$requestData$request$1(Ref.IntRef intRef, TiCeYuYueActivity tiCeYuYueActivity) {
        super(1);
        this.$page = intRef;
        this.this$0 = tiCeYuYueActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Job invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }

    @NotNull
    public final Job invoke(final boolean z) {
        CommonApiManager commonApiManager = CommonApiManager.INSTANCE;
        final Ref.IntRef intRef = this.$page;
        int i = intRef.element;
        final TiCeYuYueActivity tiCeYuYueActivity = this.this$0;
        return FlowKt.launchIn(commonApiManager.getPhysicalList(i, new HttpCallback<TiCeList>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.tice.TiCeYuYueActivity$requestData$request$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ActivityTiceyuyueBinding binding;
                ActivityTiceyuyueBinding binding2;
                binding = tiCeYuYueActivity.getBinding();
                binding.smartRefresh.finishRefresh();
                binding2 = tiCeYuYueActivity.getBinding();
                binding2.smartRefresh.finishLoadMore();
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable TiCeList result) {
                ActivityTiceyuyueBinding binding;
                ActivityTiceyuyueBinding binding2;
                List<PhysicalDTO> physicalDTOList;
                Ref.IntRef.this.element++;
                binding = tiCeYuYueActivity.getBinding();
                binding.smartRefresh.finishRefresh();
                binding2 = tiCeYuYueActivity.getBinding();
                binding2.smartRefresh.finishLoadMore();
                if (result == null || (physicalDTOList = result.getPhysicalDTOList()) == null) {
                    return;
                }
                tiCeYuYueActivity.setAdapterData(z, physicalDTOList);
            }
        }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
    }
}
