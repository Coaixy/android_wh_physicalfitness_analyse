package com.zjwh.android_wh_physicalfitness.utils.qrcode;

import android.graphics.Bitmap;
import androidx.camera.view.PreviewView;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityScanKtBinding;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.zjwh.android_wh_physicalfitness.utils.qrcode.ScanActivity$parseBitmap$1", f = "ScanActivity.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScanActivity$parseBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function0<Unit> $notFind;
    int label;
    final /* synthetic */ ScanActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanActivity$parseBitmap$1(Bitmap bitmap, ScanActivity scanActivity, Function0<Unit> function0, Continuation<? super ScanActivity$parseBitmap$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = scanActivity;
        this.$notFind = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ScanActivity$parseBitmap$1(this.$bitmap, this.this$0, this.$notFind, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        int i;
        boolean z;
        ActivityScanKtBinding binding;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            QRutils qRutils = QRutils.INSTANCE;
            Bitmap bitmap = this.$bitmap;
            this.label = 1;
            obj = qRutils.parseQRcode(bitmap, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (str.length() > 0) {
            String scanUrl = JPushCmdUtils.getScanUrl(str);
            AppExtendKt.log(scanUrl.toString());
            i = this.this$0.scanType;
            if (i == 2) {
                scanUrl = scanUrl + "&type=2";
            }
            z = this.this$0.handleScan;
            boolean jumpAppActivity = z ? JPushCmdUtils.jumpAppActivity(this.this$0, scanUrl) : false;
            this.this$0.handleScan = false;
            binding = this.this$0.getBinding();
            PreviewView preview = binding.preview;
            Intrinsics.checkNotNullExpressionValue(preview, "preview");
            AppExtendKt.hapticFeedback(preview);
            if (jumpAppActivity) {
                this.this$0.finish();
            } else {
                AppExtendKt.toast("请扫描正确二维码");
            }
        } else {
            Function0<Unit> function0 = this.$notFind;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ScanActivity$parseBitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
