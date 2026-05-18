package com.zjwh.android_wh_physicalfitness.mvi.extra;

import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointBinding;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "images", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointActivity$initListener$2$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ ExtraPointActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraPointActivity$initListener$2$1(ExtraPointActivity extraPointActivity) {
        super(1);
        this.this$0 = extraPointActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String images) {
        int i;
        ActivityExtraPointBinding binding;
        int i2;
        Intrinsics.checkNotNullParameter(images, "images");
        DiscoveryApiManager discoveryApiManager = DiscoveryApiManager.INSTANCE;
        i = this.this$0.categoryId;
        binding = this.this$0.getBinding();
        String obj = binding.etInput.getText().toString();
        i2 = this.this$0.sid;
        final ExtraPointActivity extraPointActivity = this.this$0;
        FlowKt.launchIn(discoveryApiManager.getAddPoint(i, obj, images, i2, new HttpCallback<String>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointActivity$initListener$2$1.1
            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onError(int code, @Nullable String message, @Nullable String data) {
                ActivityExtraPointBinding binding2;
                binding2 = ExtraPointActivity.this.getBinding();
                binding2.tvCommit.setEnabled(true);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onFinished() {
                HttpCallback.DefaultImpls.onFinished(this);
            }

            @Override // com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback
            public void onSuccess(@Nullable String result) {
                ExtraPointActivity.this.refreshData();
                ExtraPointActivity.this.finish();
            }
        }), LifecycleOwnerKt.getLifecycleScope(this.this$0));
    }
}
