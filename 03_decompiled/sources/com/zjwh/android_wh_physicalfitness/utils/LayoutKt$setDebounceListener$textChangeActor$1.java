package com.zjwh.android_wh_physicalfitness.utils;

import android.text.Editable;
import android.widget.EditText;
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
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ActorScope;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setDebounceListener$textChangeActor$1", f = "Layout.kt", i = {}, l = {1600}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class LayoutKt$setDebounceListener$textChangeActor$1 extends SuspendLambda implements Function2<ActorScope<CharSequence>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<CharSequence, Unit> $action;
    final /* synthetic */ EditText $this_setDebounceListener;
    final /* synthetic */ long $timeoutMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LayoutKt$setDebounceListener$textChangeActor$1(long j, Function1<? super CharSequence, Unit> function1, EditText editText, Continuation<? super LayoutKt$setDebounceListener$textChangeActor$1> continuation) {
        super(2, continuation);
        this.$timeoutMillis = j;
        this.$action = function1;
        this.$this_setDebounceListener = editText;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        LayoutKt$setDebounceListener$textChangeActor$1 layoutKt$setDebounceListener$textChangeActor$1 = new LayoutKt$setDebounceListener$textChangeActor$1(this.$timeoutMillis, this.$action, this.$this_setDebounceListener, continuation);
        layoutKt$setDebounceListener$textChangeActor$1.L$0 = obj;
        return layoutKt$setDebounceListener$textChangeActor$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow debounce = FlowKt.debounce(FlowKt.consumeAsFlow((ActorScope) this.L$0), this.$timeoutMillis);
            final Function1<CharSequence, Unit> function1 = this.$action;
            final EditText editText = this.$this_setDebounceListener;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.zjwh.android_wh_physicalfitness.utils.LayoutKt$setDebounceListener$textChangeActor$1.1
                @Nullable
                public final Object emit(@NotNull CharSequence charSequence, @NotNull Continuation<? super Unit> continuation) {
                    Function1<CharSequence, Unit> function12 = function1;
                    Editable text = editText.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    function12.invoke(text);
                    return Unit.INSTANCE;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CharSequence) obj2, (Continuation<? super Unit>) continuation);
                }
            };
            this.label = 1;
            if (debounce.collect(flowCollector, this) == coroutine_suspended) {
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
    public final Object invoke(@NotNull ActorScope<CharSequence> actorScope, @Nullable Continuation<? super Unit> continuation) {
        return ((LayoutKt$setDebounceListener$textChangeActor$1) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
