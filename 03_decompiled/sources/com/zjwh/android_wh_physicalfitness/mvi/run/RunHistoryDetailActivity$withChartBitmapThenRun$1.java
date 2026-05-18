package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.graphics.Bitmap;
import android.view.View;
import com.cdo.oaps.ad.Launcher;
import com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$withChartBitmapThenRun$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "bmp", "Landroid/graphics/Bitmap;", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunHistoryDetailActivity$withChartBitmapThenRun$1 extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ View $v;
    final /* synthetic */ RunHistoryDetailActivity this$0;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$withChartBitmapThenRun$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $block;
        final /* synthetic */ View $v;
        final /* synthetic */ RunHistoryDetailActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, RunHistoryDetailActivity runHistoryDetailActivity, Function0<Unit> function0) {
            super(0);
            this.$v = view;
            this.this$0 = runHistoryDetailActivity;
            this.$block = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(final View view, final RunHistoryDetailActivity this$0, final Function0 block) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(block, "$block");
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                this$0.postAfterGpuFrames(4, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$withChartBitmapThenRun$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        final RunHistoryDetailActivity runHistoryDetailActivity = RunHistoryDetailActivity.this;
                        View view2 = view;
                        final Function0<Unit> function0 = block;
                        runHistoryDetailActivity.captureFlutterChartBitmapPixelCopy(view2, new Function1<Bitmap, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.RunHistoryDetailActivity$withChartBitmapThenRun$1$1$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                invoke2(bitmap);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@Nullable Bitmap bitmap) {
                                Bitmap cropFlutterPosterChartBitmap;
                                RunHistoryDetailActivity runHistoryDetailActivity2 = RunHistoryDetailActivity.this;
                                cropFlutterPosterChartBitmap = runHistoryDetailActivity2.cropFlutterPosterChartBitmap(bitmap);
                                runHistoryDetailActivity2.mChartBitmap = cropFlutterPosterChartBitmap;
                                function0.invoke();
                            }
                        });
                    }
                });
            } else {
                this$0.mChartBitmap = null;
                block.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final View view = this.$v;
            final RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
            final Function0<Unit> function0 = this.$block;
            view.post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.OooO0o
                @Override // java.lang.Runnable
                public final void run() {
                    RunHistoryDetailActivity$withChartBitmapThenRun$1.AnonymousClass1.invoke$lambda$0(view, runHistoryDetailActivity, function0);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunHistoryDetailActivity$withChartBitmapThenRun$1(RunHistoryDetailActivity runHistoryDetailActivity, Function0<Unit> function0, View view) {
        super(1);
        this.this$0 = runHistoryDetailActivity;
        this.$block = function0;
        this.$v = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke2(bitmap);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@Nullable Bitmap bitmap) {
        if (bitmap != null) {
            this.this$0.mChartBitmap = bitmap;
            this.$block.invoke();
        } else {
            RunHistoryDetailActivity runHistoryDetailActivity = this.this$0;
            runHistoryDetailActivity.scrollFlutterContainerIntoViewThen(new AnonymousClass1(this.$v, runHistoryDetailActivity, this.$block));
        }
    }
}
