package com.zjwh.android_wh_physicalfitness.mvi.me;

import com.tencent.smtt.sdk.TbsListener;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGymTrainingAppealBinding;
import com.zjwh.android_wh_physicalfitness.manager.ObsClient;
import com.zjwh.android_wh_physicalfitness.utils.ToastUtil;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingAppealActivity$upImg$1$onSuccess$1", f = "GymTrainingAppealActivity.kt", i = {}, l = {TbsListener.ErrorCode.INSTALL_FROM_UNZIP}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GymTrainingAppealActivity$upImg$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $adapterRealData;
    final /* synthetic */ Function1<List<String>, Unit> $complete;
    final /* synthetic */ File $file;
    final /* synthetic */ int $upIndex;
    final /* synthetic */ List<String> $uploadedImages;
    int label;
    final /* synthetic */ GymTrainingAppealActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GymTrainingAppealActivity$upImg$1$onSuccess$1(File file, List<String> list, GymTrainingAppealActivity gymTrainingAppealActivity, List<String> list2, int i, Function1<? super List<String>, Unit> function1, Continuation<? super GymTrainingAppealActivity$upImg$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$uploadedImages = list;
        this.this$0 = gymTrainingAppealActivity;
        this.$adapterRealData = list2;
        this.$upIndex = i;
        this.$complete = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GymTrainingAppealActivity$upImg$1$onSuccess$1(this.$file, this.$uploadedImages, this.this$0, this.$adapterRealData, this.$upIndex, this.$complete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ObsClient obsClient = ObsClient.INSTANCE;
            File file = this.$file;
            final List<String> list = this.$uploadedImages;
            final GymTrainingAppealActivity gymTrainingAppealActivity = this.this$0;
            final List<String> list2 = this.$adapterRealData;
            final int i2 = this.$upIndex;
            final Function1<List<String>, Unit> function1 = this.$complete;
            Function1<String, Unit> function12 = new Function1<String, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingAppealActivity$upImg$1$onSuccess$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    invoke2(str);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull String servicePath) {
                    Intrinsics.checkNotNullParameter(servicePath, "servicePath");
                    list.add(servicePath);
                    gymTrainingAppealActivity.upImg(list2, list, i2 + 1, function1);
                }
            };
            final GymTrainingAppealActivity gymTrainingAppealActivity2 = this.this$0;
            Function1<Exception, Unit> function13 = new Function1<Exception, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.me.GymTrainingAppealActivity$upImg$1$onSuccess$1.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    invoke2(exc);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Exception it) {
                    ActivityGymTrainingAppealBinding binding;
                    Intrinsics.checkNotNullParameter(it, "it");
                    binding = GymTrainingAppealActivity.this.getBinding();
                    binding.btnSubmit.setEnabled(true);
                    ToastUtil.INSTANCE.showToast("图片上传失败");
                }
            };
            this.label = 1;
            if (obsClient.uploadImageFile(file, function12, function13, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((GymTrainingAppealActivity$upImg$1$onSuccess$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
