package com.life.humanaction.staisport.viewmodel;

import androidx.lifecycle.LiveDataScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/lifecycle/LiveDataScope;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.life.humanaction.staisport.viewmodel.AiSportViewModel$readyDownCount$1", f = "AiSportViewModel.kt", i = {0, 0, 1, 1}, l = {61, 62}, m = "invokeSuspend", n = {"$this$liveData", "$this$forEach$iv", "$this$liveData", "$this$forEach$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nAiSportViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiSportViewModel.kt\ncom/life/humanaction/staisport/viewmodel/AiSportViewModel$readyDownCount$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,183:1\n13579#2,2:184\n*S KotlinDebug\n*F\n+ 1 AiSportViewModel.kt\ncom/life/humanaction/staisport/viewmodel/AiSportViewModel$readyDownCount$1\n*L\n60#1:184,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportViewModel$readyDownCount$1 extends SuspendLambda implements Function2<LiveDataScope<String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String[] $downStr;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AiSportViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSportViewModel$readyDownCount$1(String[] strArr, AiSportViewModel aiSportViewModel, Continuation<? super AiSportViewModel$readyDownCount$1> continuation) {
        super(2, continuation);
        this.$downStr = strArr;
        this.this$0 = aiSportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AiSportViewModel$readyDownCount$1 aiSportViewModel$readyDownCount$1 = new AiSportViewModel$readyDownCount$1(this.$downStr, this.this$0, continuation);
        aiSportViewModel$readyDownCount$1.L$0 = obj;
        return aiSportViewModel$readyDownCount$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull LiveDataScope<String> liveDataScope, @Nullable Continuation<? super Unit> continuation) {
        return ((AiSportViewModel$readyDownCount$1) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006f -> B:6:0x001d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$1
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.Object r6 = r10.L$0
            androidx.lifecycle.LiveDataScope r6 = (androidx.lifecycle.LiveDataScope) r6
            kotlin.ResultKt.throwOnFailure(r11)
        L1d:
            r11 = r6
            r9 = r5
            r5 = r1
            r1 = r9
            goto L72
        L22:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2a:
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$1
            java.lang.String[] r5 = (java.lang.String[]) r5
            java.lang.Object r6 = r10.L$0
            androidx.lifecycle.LiveDataScope r6 = (androidx.lifecycle.LiveDataScope) r6
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5f
        L3a:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            androidx.lifecycle.LiveDataScope r11 = (androidx.lifecycle.LiveDataScope) r11
            java.lang.String[] r1 = r10.$downStr
            int r4 = r1.length
            r5 = 0
        L45:
            if (r5 >= r4) goto L77
            r6 = r1[r5]
            r10.L$0 = r11
            r10.L$1 = r1
            r10.I$0 = r5
            r10.I$1 = r4
            r10.label = r3
            java.lang.Object r6 = r11.emit(r6, r10)
            if (r6 != r0) goto L5a
            return r0
        L5a:
            r6 = r11
            r9 = r5
            r5 = r1
            r1 = r4
            r4 = r9
        L5f:
            r10.L$0 = r6
            r10.L$1 = r5
            r10.I$0 = r4
            r10.I$1 = r1
            r10.label = r2
            r7 = 700(0x2bc, double:3.46E-321)
            java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r7, r10)
            if (r11 != r0) goto L1d
            return r0
        L72:
            int r4 = r4 + r3
            r9 = r5
            r5 = r4
            r4 = r9
            goto L45
        L77:
            com.life.humanaction.staisport.viewmodel.AiSportViewModel r11 = r10.this$0
            androidx.lifecycle.MutableLiveData r11 = com.life.humanaction.staisport.viewmodel.AiSportViewModel.access$get_startLive$p(r11)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r11.postValue(r0)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.life.humanaction.staisport.viewmodel.AiSportViewModel$readyDownCount$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
