package com.zjwh.android_wh_physicalfitness.wearable.provider.huawei;

import androidx.exifinterface.media.ExifInterface;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"await", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/huawei/hmf/tasks/Task;", "(Lcom/huawei/hmf/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wearable_core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHuaweiHmfTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HuaweiHmfTask.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHmfTaskKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,19:1\n310#2,11:20\n*S KotlinDebug\n*F\n+ 1 HuaweiHmfTask.kt\ncom/zjwh/android_wh_physicalfitness/wearable/provider/huawei/HuaweiHmfTaskKt\n*L\n12#1:20,11\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class HuaweiHmfTaskKt {
    @Nullable
    public static final <T> Object await(@NotNull Task<T> task, @NotNull Continuation<? super T> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        task.addOnSuccessListener(new OnSuccessListener() { // from class: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHmfTaskKt$await$2$1
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(T t) {
                Continuation continuation2 = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m863constructorimpl(t));
            }
        });
        task.addOnFailureListener(new OnFailureListener() { // from class: com.zjwh.android_wh_physicalfitness.wearable.provider.huawei.HuaweiHmfTaskKt$await$2$2
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                if (exc instanceof CancellationException) {
                    throw exc;
                }
                Continuation continuation2 = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                Intrinsics.checkNotNull(exc);
                continuation2.resumeWith(Result.m863constructorimpl(ResultKt.createFailure(exc)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
