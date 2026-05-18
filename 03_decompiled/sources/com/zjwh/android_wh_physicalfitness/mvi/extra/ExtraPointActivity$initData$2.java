package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ImageUploadItem;
import com.zjwh.android_wh_physicalfitness.utils.ShowChangeImgDialogUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/ReductionAdapter;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointActivity$initData$2 extends Lambda implements Function1<ReductionAdapter, Unit> {
    final /* synthetic */ ExtraPointActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraPointActivity$initData$2(ExtraPointActivity extraPointActivity) {
        super(1);
        this.this$0 = extraPointActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ReductionAdapter reductionAdapter) {
        invoke2(reductionAdapter);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ReductionAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        List<ImageUploadItem> realData = adapter.realData();
        if (realData.size() < 6) {
            ShowChangeImgDialogUtils.showChangeOpenAlbumDialog(this.this$0, 6 - realData.size(), 6 - realData.size() <= 1 ? 0 : 1, null);
        }
    }
}
