package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.cdo.oaps.ad.Launcher;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$preparePosterView$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<View, Unit> $callback;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1", f = "RunHistoryDetailActivity.kt", i = {}, l = {901, DetailedCreativeType.SMALL_IMG}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<View, Unit> $callback;
        int label;
        final /* synthetic */ RunHistoryDetailActivity this$0;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1$1", f = "RunHistoryDetailActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C12081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<View, Unit> $callback;
            final /* synthetic */ View $view;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C12081(Function1<? super View, Unit> function1, View view, Continuation<? super C12081> continuation) {
                super(2, continuation);
                this.$callback = function1;
                this.$view = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C12081(this.$callback, this.$view, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.invoke(this.$view);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((C12081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(RunHistoryDetailActivity runHistoryDetailActivity, Function1<? super View, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = runHistoryDetailActivity;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r12)
                goto L5e
            L13:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1b:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L46
            L1f:
                kotlin.ResultKt.throwOnFailure(r12)
                com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity r12 = r11.this$0
                com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator$PosterData r7 = com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity.access$buildPosterDataWithMapAndChart(r12)
                if (r7 == 0) goto L49
                com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity r12 = r11.this$0
                com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator r5 = com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity.access$getMPosterGenerator(r12)
                int r6 = com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity.access$getMCurrentTemplateType$p(r12)
                boolean r8 = com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity.access$isShowCity$p(r12)
                boolean r9 = com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity.access$isShowCode$p(r12)
                r11.label = r4
                r10 = r11
                java.lang.Object r12 = r5.getPosterView(r6, r7, r8, r9, r10)
                if (r12 != r0) goto L46
                return r0
            L46:
                android.view.View r12 = (android.view.View) r12
                goto L4a
            L49:
                r12 = r2
            L4a:
                kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
                com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1$1 r4 = new com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2$1$1
                kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r5 = r11.$callback
                r4.<init>(r5, r12, r2)
                r11.label = r3
                java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r11)
                if (r12 != r0) goto L5e
                return r0
            L5e:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$preparePosterView$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryDetailActivity$preparePosterView$2(RunHistoryDetailActivity runHistoryDetailActivity, Function1<? super View, Unit> function1) {
        super(0);
        this.this$0 = runHistoryDetailActivity;
        this.$callback = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), null, null, new AnonymousClass1(this.this$0, this.$callback, null), 3, null);
    }
}
