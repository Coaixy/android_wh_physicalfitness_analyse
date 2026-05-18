package com.zjwh.android_wh_physicalfitness.mvi.extra;

import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityExtraPointBinding;
import com.zjwh.android_wh_physicalfitness.entity.extraPoint.CategoryDTOSEntity;
import com.zjwh.android_wh_physicalfitness.view.dialog.ExtraPointTypeDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExtraPointActivity$initListener$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ExtraPointActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraPointActivity$initListener$3(ExtraPointActivity extraPointActivity) {
        super(0);
        this.this$0 = extraPointActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List list;
        ExtraPointTypeDialog.Builder builder = new ExtraPointTypeDialog.Builder(this.this$0);
        list = this.this$0.mList;
        ExtraPointTypeDialog.Builder data = builder.setData(list);
        final ExtraPointActivity extraPointActivity = this.this$0;
        data.setListener(new ExtraPointTypeDialog.OnListener() { // from class: com.zjwh.android_wh_physicalfitness.mvi.extra.ExtraPointActivity$initListener$3.1
            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ExtraPointTypeDialog.OnListener
            public void onCancel(@Nullable BaseDialog baseDialog) {
                ExtraPointTypeDialog.OnListener.DefaultImpls.onCancel(this, baseDialog);
            }

            @Override // com.zjwh.android_wh_physicalfitness.view.dialog.ExtraPointTypeDialog.OnListener
            public void onSelectRunningArea(@Nullable BaseDialog dialog, @NotNull CategoryDTOSEntity data2) {
                ActivityExtraPointBinding binding;
                Intrinsics.checkNotNullParameter(data2, "data");
                ExtraPointActivity.this.categoryId = data2.getId();
                binding = ExtraPointActivity.this.getBinding();
                binding.tvType.setText(data2.getName());
            }
        }).show();
    }
}
