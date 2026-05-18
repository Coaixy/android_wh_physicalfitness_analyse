package com.zjwh.android_wh_physicalfitness.mvi.sport;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.zjwh.android_wh_physicalfitness.common.BasePImpl;
import com.zjwh.android_wh_physicalfitness.entity.RunFaceCheckConfigDTO;
import com.zjwh.android_wh_physicalfitness.entity.room.RunFaceCheckDao;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunFaceCheckEntity;
import com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunContract;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.rundata.RunFaceCheckDatabase;
import com.zjwh.android_wh_physicalfitness.utils.sport.SportRecordManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunContract$IView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.sport.BaseRunPImpl$drawOldLocus$1", f = "BaseRunPImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseRunPImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl$drawOldLocus$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1698:1\n1747#2,3:1699\n*S KotlinDebug\n*F\n+ 1 BaseRunPImpl.kt\ncom/zjwh/android_wh_physicalfitness/mvi/sport/BaseRunPImpl$drawOldLocus$1\n*L\n540#1:1699,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class BaseRunPImpl$drawOldLocus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunFaceCheckConfigDTO $runFaceCheckConfigDTO;
    final /* synthetic */ boolean $runFaceEnable;
    int label;
    final /* synthetic */ BaseRunPImpl<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRunPImpl$drawOldLocus$1(BaseRunPImpl<T> baseRunPImpl, RunFaceCheckConfigDTO runFaceCheckConfigDTO, boolean z, Continuation<? super BaseRunPImpl$drawOldLocus$1> continuation) {
        super(2, continuation);
        this.this$0 = baseRunPImpl;
        this.$runFaceCheckConfigDTO = runFaceCheckConfigDTO;
        this.$runFaceEnable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BaseRunPImpl$drawOldLocus$1(this.this$0, this.$runFaceCheckConfigDTO, this.$runFaceEnable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List<Integer> emptyList;
        List list;
        boolean z;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RunFaceCheckDatabase.Companion companion = RunFaceCheckDatabase.INSTANCE;
        Context context = this.this$0.getMContext().get();
        Intrinsics.checkNotNull(context);
        List queryRecord$default = RunFaceCheckDao.DefaultImpls.queryRecord$default(companion.getDatabase(context).runFaceCheckDao(), 0, SportRecordManager.getInstance().getTimestamp(), 1, null);
        RunFaceCheckConfigDTO runFaceCheckConfigDTO = this.$runFaceCheckConfigDTO;
        if (runFaceCheckConfigDTO == null || (emptyList = runFaceCheckConfigDTO.getType()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        BaseRunPImpl<T> baseRunPImpl = this.this$0;
        if (!emptyList.isEmpty() && (list = queryRecord$default) != null && !list.isEmpty()) {
            List list2 = queryRecord$default;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!((RunFaceCheckEntity) it.next()).getCheckStatus()) {
                        z = false;
                        break;
                    }
                }
            }
        }
        z = true;
        baseRunPImpl.faceCheckState = z;
        BaseRunPImpl<T> baseRunPImpl2 = this.this$0;
        baseRunPImpl2.checkStatus = baseRunPImpl2.faceCheckState ? 1 : 2;
        obj2 = ((BasePImpl) baseRunPImpl2).mView;
        BaseRunContract.IView iView = (BaseRunContract.IView) obj2;
        if (iView != null) {
            iView.setFaceVisible(this.this$0.faceCheckState);
        }
        boolean z2 = this.$runFaceEnable;
        BaseRunPImpl<T> baseRunPImpl3 = this.this$0;
        AppExtendKt.log("恢复跑步 是否开启人脸验证" + z2 + " 人脸验证状态" + baseRunPImpl3.faceCheckState + "  是否存在人脸验证" + baseRunPImpl3.checkStatus);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((BaseRunPImpl$drawOldLocus$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
