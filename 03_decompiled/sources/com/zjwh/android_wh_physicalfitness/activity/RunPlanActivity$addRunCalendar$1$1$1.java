package com.zjwh.android_wh_physicalfitness.activity;

import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.ViewTarget;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityRunPlanBinding;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001*\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "Lcom/bumptech/glide/request/target/ViewTarget;", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "Lcom/bumptech/glide/load/resource/gif/GifDrawable;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.activity.RunPlanActivity$addRunCalendar$1$1$1", f = "RunPlanActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RunPlanActivity$addRunCalendar$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ViewTarget<ImageView, GifDrawable>>, Object> {
    int label;
    final /* synthetic */ RunPlanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunPlanActivity$addRunCalendar$1$1$1(RunPlanActivity runPlanActivity, Continuation<? super RunPlanActivity$addRunCalendar$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = runPlanActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RunPlanActivity$addRunCalendar$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ActivityRunPlanBinding binding;
        ActivityRunPlanBinding binding2;
        ActivityRunPlanBinding binding3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        binding = this.this$0.getBinding();
        NestedScrollView runPlanScrollView = binding.runPlanScrollView;
        Intrinsics.checkNotNullExpressionValue(runPlanScrollView, "runPlanScrollView");
        ViewExtKt.gone(runPlanScrollView);
        binding2 = this.this$0.getBinding();
        ImageView loadingIv = binding2.loadingIv;
        Intrinsics.checkNotNullExpressionValue(loadingIv, "loadingIv");
        ViewExtKt.visible(loadingIv);
        RequestBuilder<GifDrawable> load = Glide.with((FragmentActivity) this.this$0).asGif().load(Boxing.boxInt(R.drawable.ai_run_plan_loading));
        binding3 = this.this$0.getBinding();
        return load.into(binding3.loadingIv);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super ViewTarget<ImageView, GifDrawable>> continuation) {
        return ((RunPlanActivity$addRunCalendar$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
