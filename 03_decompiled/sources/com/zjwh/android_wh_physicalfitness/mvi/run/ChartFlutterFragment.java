package com.zjwh.android_wh_physicalfitness.mvi.run;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.mvi.run.ChartFlutterFragment;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\b2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\b0\u0010J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/ChartFlutterFragment;", "Lio/flutter/embedding/android/FlutterFragment;", "()V", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "pendingData", "", "applyFlutterContentHeight", "", "heightLogical", "", "configureFlutterEngine", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "requestChartPng", br.f.L, "Lkotlin/Function1;", "", "sendChartData", "combinedJson", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ChartFlutterFragment extends FlutterFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private MethodChannel methodChannel;

    @Nullable
    private String pendingData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/run/ChartFlutterFragment$Companion;", "", "()V", "newInstance", "Lcom/zjwh/android_wh_physicalfitness/mvi/run/ChartFlutterFragment;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChartFlutterFragment newInstance() {
            FlutterFragment build = new FlutterFragment.NewEngineFragmentBuilder(ChartFlutterFragment.class).renderMode(RenderMode.texture).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return (ChartFlutterFragment) build;
        }

        private Companion() {
        }
    }

    private final void applyFlutterContentHeight(double heightLogical) {
        View view = getView();
        if (view != null && heightLogical > 0.0d) {
            int coerceAtLeast = RangesKt.coerceAtLeast((int) TypedValue.applyDimension(1, (float) heightLogical, getResources().getDisplayMetrics()), 1);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height == coerceAtLeast) {
                return;
            }
            layoutParams.height = coerceAtLeast;
            view.setLayoutParams(layoutParams);
            view.requestLayout();
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureFlutterEngine$lambda$1(final ChartFlutterFragment this$0, MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!Intrinsics.areEqual(call.method, "onContentHeight")) {
            result.notImplemented();
            return;
        }
        Object obj = call.arguments;
        final double d = 0.0d;
        if (obj instanceof Map) {
            Intrinsics.checkNotNull(obj);
            Object obj2 = ((Map) obj).get("height");
            Number number = obj2 instanceof Number ? (Number) obj2 : null;
            if (number != null) {
                d = number.doubleValue();
            }
        }
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: x5
                @Override // java.lang.Runnable
                public final void run() {
                    ChartFlutterFragment.configureFlutterEngine$lambda$1$lambda$0(ChartFlutterFragment.this, d);
                }
            });
        }
        result.success(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureFlutterEngine$lambda$1$lambda$0(ChartFlutterFragment this$0, double d) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.applyFlutterContentHeight(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureFlutterEngine$lambda$3$lambda$2(ChartFlutterFragment this$0, String data) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(data, "$data");
        MethodChannel methodChannel = this$0.methodChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("setData", data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestChartPng$lambda$6(MethodChannel methodChannel, final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        methodChannel.invokeMethod("exportChartPng", null, new MethodChannel.Result() { // from class: com.zjwh.android_wh_physicalfitness.mvi.run.ChartFlutterFragment$requestChartPng$1$1
            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void error(@NotNull String errorCode, @Nullable String errorMessage, @Nullable Object errorDetails) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                callback.invoke(null);
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void notImplemented() {
                callback.invoke(null);
            }

            @Override // io.flutter.plugin.common.MethodChannel.Result
            public void success(@Nullable Object result) {
                if (result instanceof byte[]) {
                    callback.invoke(result);
                } else {
                    callback.invoke(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendChartData$lambda$4(ChartFlutterFragment this$0, String combinedJson) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(combinedJson, "$combinedJson");
        MethodChannel methodChannel = this$0.methodChannel;
        if (methodChannel != null) {
            methodChannel.invokeMethod("setData", combinedJson);
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragment, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineConfigurator
    public void configureFlutterEngine(@NotNull FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        super.configureFlutterEngine(flutterEngine);
        MethodChannel methodChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), "chart_channel");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: u5
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                ChartFlutterFragment.configureFlutterEngine$lambda$1(ChartFlutterFragment.this, methodCall, result);
            }
        });
        final String str = this.pendingData;
        if (str != null) {
            this.pendingData = null;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: v5
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChartFlutterFragment.configureFlutterEngine$lambda$3$lambda$2(ChartFlutterFragment.this, str);
                    }
                });
            }
        }
    }

    public final void requestChartPng(@NotNull final Function1<? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final MethodChannel methodChannel = this.methodChannel;
        if (methodChannel == null) {
            callback.invoke(null);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            callback.invoke(null);
        } else {
            activity.runOnUiThread(new Runnable() { // from class: w5
                @Override // java.lang.Runnable
                public final void run() {
                    ChartFlutterFragment.requestChartPng$lambda$6(MethodChannel.this, callback);
                }
            });
        }
    }

    public final void sendChartData(@NotNull final String combinedJson) {
        Intrinsics.checkNotNullParameter(combinedJson, "combinedJson");
        if (this.methodChannel == null) {
            this.pendingData = combinedJson;
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: y5
                @Override // java.lang.Runnable
                public final void run() {
                    ChartFlutterFragment.sendChartData$lambda$4(ChartFlutterFragment.this, combinedJson);
                }
            });
        }
    }
}
