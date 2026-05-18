package com.zjwh.android_wh_physicalfitness.utils;

import android.view.View;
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
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$1$1", f = "Layout.kt", i = {}, l = {1587}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LayoutKt$setShakelessClickListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SendChannel<LayoutKt$setShakelessClickListener$Click> $clickActor;
    final /* synthetic */ Function1<View, Unit> $onClick;
    final /* synthetic */ long $threshold;
    final /* synthetic */ View $view;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LayoutKt$setShakelessClickListener$1$1(SendChannel<? super LayoutKt$setShakelessClickListener$Click> sendChannel, View view, Function1<? super View, Unit> function1, long j, Continuation<? super LayoutKt$setShakelessClickListener$1$1> continuation) {
        super(2, continuation);
        this.$clickActor = sendChannel;
        this.$view = view;
        this.$onClick = function1;
        this.$threshold = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LayoutKt$setShakelessClickListener$1$1(this.$clickActor, this.$view, this.$onClick, this.$threshold, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SendChannel<LayoutKt$setShakelessClickListener$Click> sendChannel = this.$clickActor;
            long j = this.$threshold;
            View view = this.$view;
            long currentTimeMillis = System.currentTimeMillis();
            final Function1<View, Unit> function1 = this.$onClick;
            final View view2 = this.$view;
            LayoutKt$setShakelessClickListener$Click layoutKt$setShakelessClickListener$Click = new LayoutKt$setShakelessClickListener$Click(j, view, currentTimeMillis, new Function1<View, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setShakelessClickListener$1$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view3) {
                    invoke2(view3);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable View view3) {
                    Function1<View, Unit> function12 = function1;
                    View view4 = view2;
                    Intrinsics.checkNotNullExpressionValue(view4, "$view");
                    function12.invoke(view4);
                }
            });
            this.label = 1;
            if (sendChannel.send(layoutKt$setShakelessClickListener$Click, this) == coroutine_suspended) {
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
        return ((LayoutKt$setShakelessClickListener$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
