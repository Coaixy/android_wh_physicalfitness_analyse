package com.zjwh.android_wh_physicalfitness.utils;

import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.LongIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.AppExtendKt$countdown2$1", f = "AppExtend.kt", i = {0}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAppExtend.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt$countdown2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,694:1\n1855#2,2:695\n*S KotlinDebug\n*F\n+ 1 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt$countdown2$1\n*L\n651#1:695,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppExtendKt$countdown2$1 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $duration;
    final /* synthetic */ long $interval;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppExtendKt$countdown2$1(long j, long j2, Continuation<? super AppExtendKt$countdown2$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$interval = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AppExtendKt$countdown2$1 appExtendKt$countdown2$1 = new AppExtendKt$countdown2$1(this.$duration, this.$interval, continuation);
        appExtendKt$countdown2$1.L$0 = obj;
        return appExtendKt$countdown2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Iterator<Long> it;
        FlowCollector flowCollector;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector2 = (FlowCollector) this.L$0;
            it = RangesKt.step(RangesKt.downTo(this.$duration - this.$interval, 0), this.$interval).iterator();
            flowCollector = flowCollector2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$1;
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Long boxLong = Boxing.boxLong(((LongIterator) it).nextLong());
            this.L$0 = flowCollector;
            this.L$1 = it;
            this.label = 1;
            if (flowCollector.emit(boxLong, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull FlowCollector<? super Long> flowCollector, @Nullable Continuation<? super Unit> continuation) {
        return ((AppExtendKt$countdown2$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
