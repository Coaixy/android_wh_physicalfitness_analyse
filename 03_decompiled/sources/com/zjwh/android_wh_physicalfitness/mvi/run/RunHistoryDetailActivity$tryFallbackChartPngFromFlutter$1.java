package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "bytes", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRunHistoryDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunHistoryDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/run/RunHistoryDetailActivity$tryFallbackChartPngFromFlutter$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1998:1\n1#2:1999\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$tryFallbackChartPngFromFlutter$1 extends Lambda implements Function1<byte[], Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $callback;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryDetailActivity$tryFallbackChartPngFromFlutter$1(RunHistoryDetailActivity runHistoryDetailActivity, Function1<? super Bitmap, Unit> function1) {
        super(1);
        this.this$0 = runHistoryDetailActivity;
        this.$callback = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(Function1 callback, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke(bitmap);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
        invoke2(bArr);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable byte[] bArr) {
        Bitmap decodeByteArray;
        final Bitmap bitmap = null;
        if (bArr != null && (decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length)) != null && decodeByteArray.getWidth() > 0 && decodeByteArray.getHeight() > 0) {
            bitmap = decodeByteArray;
        }
        RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        final Function1<Bitmap, Unit> function1 = this.$callback;
        runHistoryDetailActivity.runOnUiThread(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OooO0OO
            @Override // java.lang.Runnable
            public final void run() {
                RunHistoryDetailActivity$tryFallbackChartPngFromFlutter$1.invoke$lambda$2(Function1.this, bitmap);
            }
        });
    }
}
