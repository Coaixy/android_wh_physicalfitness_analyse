package com.zjwh.android_wh_physicalfitness.utils.poster;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.DensityUtil;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.poster.PosterGenerator$getPosterView$2", f = "PosterGenerator.kt", i = {0}, l = {169}, m = "invokeSuspend", n = {"view"}, s = {"L$0"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PosterGenerator$getPosterView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super View>, Object> {
    final /* synthetic */ PosterGenerator.PosterData $data;
    final /* synthetic */ boolean $isShowCity;
    final /* synthetic */ boolean $isShowCode;
    final /* synthetic */ int $templateType;
    Object L$0;
    int label;
    final /* synthetic */ PosterGenerator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PosterGenerator$getPosterView$2(int i, PosterGenerator posterGenerator, PosterGenerator.PosterData posterData, boolean z, boolean z2, Continuation<? super PosterGenerator$getPosterView$2> continuation) {
        super(2, continuation);
        this.$templateType = i;
        this.this$0 = posterGenerator;
        this.$data = posterData;
        this.$isShowCity = z;
        this.$isShowCode = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PosterGenerator$getPosterView$2(this.$templateType, this.this$0, this.$data, this.$isShowCity, this.$isShowCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        View createTemplate1;
        View view;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            switch (this.$templateType) {
                case 1:
                    createTemplate1 = this.this$0.createTemplate1(this.$data, this.$isShowCity, this.$isShowCode);
                    break;
                case 2:
                    createTemplate1 = this.this$0.createTemplate2(this.$data, this.$isShowCity, this.$isShowCode);
                    break;
                case 3:
                    createTemplate1 = this.this$0.createTemplate3(this.$data, this.$isShowCode);
                    break;
                case 4:
                    createTemplate1 = this.this$0.createTemplate4(this.$data, this.$isShowCode);
                    break;
                case 5:
                    createTemplate1 = this.this$0.createTemplate5(this.$data, this.$isShowCode);
                    break;
                case 6:
                    createTemplate1 = this.this$0.createTemplate6(this.$data, this.$isShowCode);
                    break;
                case 7:
                    createTemplate1 = this.this$0.createTemplate7(this.$data, this.$isShowCode);
                    break;
                case 8:
                    createTemplate1 = this.this$0.createTemplate8(this.$data, this.$isShowCode);
                    break;
                case 9:
                    createTemplate1 = this.this$0.createTemplate9(this.$data, this.$isShowCode);
                    break;
                default:
                    createTemplate1 = this.this$0.createTemplate1(this.$data, this.$isShowCity, this.$isShowCode);
                    break;
            }
            if (!this.$isShowCode || createTemplate1 == null) {
                return createTemplate1;
            }
            int dip2px = DensityUtil.dip2px(100.0f);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            PosterGenerator$getPosterView$2$qrBitmap$1 posterGenerator$getPosterView$2$qrBitmap$1 = new PosterGenerator$getPosterView$2$qrBitmap$1("https://h5.gxapp.iydsj.com/gxapp/school/index.html", dip2px, null);
            this.L$0 = createTemplate1;
            this.label = 1;
            Object withContext = BuildersKt.withContext(io2, posterGenerator$getPosterView$2$qrBitmap$1, this);
            if (withContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            view = createTemplate1;
            obj = withContext;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            view = (View) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        ImageView imageView = (ImageView) view.findViewById(R.id.iv_qr_code);
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        return view;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super View> continuation) {
        return ((PosterGenerator$getPosterView$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
