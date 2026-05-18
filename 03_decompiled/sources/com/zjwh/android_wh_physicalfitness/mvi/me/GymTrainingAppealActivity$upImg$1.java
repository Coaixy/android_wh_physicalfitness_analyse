package com.zjwh.android_wh_physicalfitness.mvi.me;

import androidx.lifecycle.LifecycleOwnerKt;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingAppealBinding;
import com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/me/GymTrainingAppealActivity$upImg$1", "Lcom/zjwh/android_wh_physicalfitness/utils/ImageCompressUtils$OnCompressListener;", "onError", "", "onSuccess", "file", "Ljava/io/File;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingAppealActivity$upImg$1 implements ImageCompressUtils.OnCompressListener {
    final /* synthetic */ List<String> $adapterRealData;
    final /* synthetic */ Function1<List<String>, Unit> $complete;
    final /* synthetic */ int $upIndex;
    final /* synthetic */ List<String> $uploadedImages;
    final /* synthetic */ GymTrainingAppealActivity this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public GymTrainingAppealActivity$upImg$1(GymTrainingAppealActivity gymTrainingAppealActivity, List<String> list, List<String> list2, int i, Function1<? super List<String>, Unit> function1) {
        this.this$0 = gymTrainingAppealActivity;
        this.$uploadedImages = list;
        this.$adapterRealData = list2;
        this.$upIndex = i;
        this.$complete = function1;
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils.OnCompressListener
    public void onError() {
        ActivityGymTrainingAppealBinding binding;
        binding = this.this$0.getBinding();
        binding.btnSubmit.setEnabled(true);
        ToastUtil.showSuccessToast(this.this$0.getString(R.string.msg_set_pic_error), false);
    }

    @Override // com.zjwh.android_wh_physicalfitness.utils.ImageCompressUtils.OnCompressListener
    public void onSuccess(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new GymTrainingAppealActivity$upImg$1$onSuccess$1(file, this.$uploadedImages, this.this$0, this.$adapterRealData, this.$upIndex, this.$complete, null), 3, null);
    }
}
