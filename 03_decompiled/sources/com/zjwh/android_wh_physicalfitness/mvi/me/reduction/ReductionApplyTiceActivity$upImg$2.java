package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.zjwh.android_wh_physicalfitness.adapter.ReductionAdapter;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityReductionApplyTiceBinding;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity;
import com.zjwh.android_wh_physicalfitness.mvi.me.reduction.ReductionApplyTiceActivity$upImg$2;
import com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/reduction/ReductionApplyTiceActivity$upImg$2", "Lcom/zjwh/android_wh_physicalfitness/utils/ImageCompressUtils$OnCompressListener;", "onError", "", "onSuccess", "file", "Ljava/io/File;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ReductionApplyTiceActivity$upImg$2 implements ImageCompressUtils.OnCompressListener {
    final /* synthetic */ Function1<File, Job> $action;
    final /* synthetic */ ImageUploadItem $currentItem;
    final /* synthetic */ int $upIndex;
    final /* synthetic */ ReductionApplyTiceActivity this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public ReductionApplyTiceActivity$upImg$2(Function1<? super File, ? extends Job> function1, ReductionApplyTiceActivity reductionApplyTiceActivity, int i, ImageUploadItem imageUploadItem) {
        this.$action = function1;
        this.this$0 = reductionApplyTiceActivity;
        this.$upIndex = i;
        this.$currentItem = imageUploadItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onError$lambda$0(ReductionApplyTiceActivity this$0, ImageUploadItem currentItem) {
        ReductionAdapter reductionAdapter;
        ActivityReductionApplyTiceBinding binding;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(currentItem, "$currentItem");
        reductionAdapter = this$0.adapter;
        if (reductionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            reductionAdapter = null;
        }
        reductionAdapter.updateUploadStatusByPath(currentItem.getImagePath(), UploadStatus.FAILED);
        binding = this$0.getBinding();
        binding.tvCommit.setEnabled(true);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils.OnCompressListener
    public void onError() {
        final ReductionApplyTiceActivity reductionApplyTiceActivity = this.this$0;
        final ImageUploadItem imageUploadItem = this.$currentItem;
        reductionApplyTiceActivity.runOnUiThread(new Runnable() { // from class: vn0
            @Override // java.lang.Runnable
            public final void run() {
                ReductionApplyTiceActivity$upImg$2.onError$lambda$0(ReductionApplyTiceActivity.this, imageUploadItem);
            }
        });
        ToastUtil.INSTANCE.showToast("图片 " + (this.$upIndex + 1) + " 压缩失败");
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils.OnCompressListener
    public void onSuccess(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.$action.invoke(file);
    }
}
