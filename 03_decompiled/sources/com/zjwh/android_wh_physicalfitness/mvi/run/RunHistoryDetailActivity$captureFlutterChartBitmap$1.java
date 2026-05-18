package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.graphics.Bitmap;
import android.view.View;
import com.cdo.oaps.ad.Launcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "bmp", "Landroid/graphics/Bitmap;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$captureFlutterChartBitmap$1 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ Function1<Bitmap, Unit> $callback;
    final /* synthetic */ View $view;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RunHistoryDetailActivity$captureFlutterChartBitmap$1(Function1<? super Bitmap, Unit> function1, RunHistoryDetailActivity runHistoryDetailActivity, View view) {
        super(1);
        this.$callback = function1;
        this.this$0 = runHistoryDetailActivity;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Bitmap bitmap) {
        if (bitmap != null) {
            this.$callback.invoke(bitmap);
            return;
        }
        final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
        View view = this.$view;
        final Function1<Bitmap, Unit> function1 = this.$callback;
        runHistoryDetailActivity.captureFlutterChartBitmapPixelCopy(view, new Function1<Bitmap, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$captureFlutterChartBitmap$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2) {
                invoke2(bitmap2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Bitmap bitmap2) {
                Bitmap cropFlutterPosterChartBitmap;
                Function1<Bitmap, Unit> function12 = function1;
                cropFlutterPosterChartBitmap = runHistoryDetailActivity.cropFlutterPosterChartBitmap(bitmap2);
                function12.invoke(cropFlutterPosterChartBitmap);
            }
        });
    }
}
