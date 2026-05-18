package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.entity.ImageInfo;
import com.zjwh.android_wh_physicalfitness.view.dialog.GymTrainingImageDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "images", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ImageInfo;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingActivity$initData$1$6 extends Lambda implements Function1<List<? extends ImageInfo>, Unit> {
    final /* synthetic */ GymTrainingActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GymTrainingActivity$initData$1$6(GymTrainingActivity gymTrainingActivity) {
        super(1);
        this.this$0 = gymTrainingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends ImageInfo> list) {
        invoke2((List<ImageInfo>) list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull List<ImageInfo> images) {
        Intrinsics.checkNotNullParameter(images, "images");
        if (!images.isEmpty()) {
            new GymTrainingImageDialog.Builder(this.this$0).setImageData(images).show();
        }
    }
}
