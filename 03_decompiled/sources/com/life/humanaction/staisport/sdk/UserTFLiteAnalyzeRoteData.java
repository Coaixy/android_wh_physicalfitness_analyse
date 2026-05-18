package com.life.humanaction.staisport.sdk;

import android.os.Handler;
import android.os.Looper;
import com.life.humanaction.staisport.interfaces.ISportCallback;
import com.life.humanaction.staisport.sdk.AiSportTFLiteManger;
import com.life.humanaction.staisport.sdk.UserTFLiteAnalyzeRoteData;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016JF\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\b2\"\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0019j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\u0018\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/life/humanaction/staisport/sdk/UserTFLiteAnalyzeRoteData;", "Lcom/life/humanaction/staisport/sdk/TFLiteAnalyzeRoteData;", "builder", "Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;", "(Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;)V", "handler", "Landroid/os/Handler;", "lastFeedCode", "", "lastMonitorTimestamp", "", "lastValue", "sportCallBack", "Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "historyScore", "()Ljava/lang/Long;", "onAverage", "", "average", "", "onFeedBack", "code", "debugMsg", "typCode", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "onMonitorIn", "isMonitorIn", "", "onReady", "onRespond", "value", "timestamp", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class UserTFLiteAnalyzeRoteData extends TFLiteAnalyzeRoteData {

    @Nullable
    private Handler handler;
    private final int lastFeedCode;
    private long lastMonitorTimestamp;
    private long lastValue;

    @Nullable
    private ISportCallback sportCallBack;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTFLiteAnalyzeRoteData(@NotNull AiSportTFLiteManger.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.sportCallBack = builder.getSportCallBack();
        this.handler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAverage$lambda$4(UserTFLiteAnalyzeRoteData this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportCallback iSportCallback = this$0.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        iSportCallback.onAverage(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFeedBack$lambda$1(UserTFLiteAnalyzeRoteData this$0, int i, String str, int i2, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(hashMap, "$hashMap");
        ISportCallback iSportCallback = this$0.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        iSportCallback.onFeedBack(i, str, i2, hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMonitorIn$lambda$2(UserTFLiteAnalyzeRoteData this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportCallback iSportCallback = this$0.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        iSportCallback.onMonitorIn(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReady$lambda$0(UserTFLiteAnalyzeRoteData this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportCallback iSportCallback = this$0.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        iSportCallback.onReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRespond$lambda$3(UserTFLiteAnalyzeRoteData this$0, int i, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ISportCallback iSportCallback = this$0.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        iSportCallback.onRespond(i, j);
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    @Nullable
    public Long historyScore() {
        ISportCallback iSportCallback = this.sportCallBack;
        Intrinsics.checkNotNull(iSportCallback);
        return iSportCallback.historyScore();
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    public void onAverage(@Nullable final String average) {
        Handler handler = this.handler;
        Intrinsics.checkNotNull(handler);
        handler.post(new Runnable() { // from class: f01
            @Override // java.lang.Runnable
            public final void run() {
                UserTFLiteAnalyzeRoteData.onAverage$lambda$4(UserTFLiteAnalyzeRoteData.this, average);
            }
        });
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    public void onFeedBack(final int code, @Nullable final String debugMsg, final int typCode, @NotNull final HashMap<Integer, Integer> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        if (this.lastFeedCode != code) {
            Handler handler = this.handler;
            Intrinsics.checkNotNull(handler);
            handler.post(new Runnable() { // from class: j01
                @Override // java.lang.Runnable
                public final void run() {
                    UserTFLiteAnalyzeRoteData.onFeedBack$lambda$1(UserTFLiteAnalyzeRoteData.this, code, debugMsg, typCode, hashMap);
                }
            });
        }
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    public void onMonitorIn(final boolean isMonitorIn) {
        if (System.currentTimeMillis() - this.lastMonitorTimestamp >= 3000) {
            Handler handler = this.handler;
            Intrinsics.checkNotNull(handler);
            handler.post(new Runnable() { // from class: i01
                @Override // java.lang.Runnable
                public final void run() {
                    UserTFLiteAnalyzeRoteData.onMonitorIn$lambda$2(UserTFLiteAnalyzeRoteData.this, isMonitorIn);
                }
            });
            this.lastMonitorTimestamp = System.currentTimeMillis();
        }
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    public void onReady() {
        Handler handler = this.handler;
        Intrinsics.checkNotNull(handler);
        handler.post(new Runnable() { // from class: h01
            @Override // java.lang.Runnable
            public final void run() {
                UserTFLiteAnalyzeRoteData.onReady$lambda$0(UserTFLiteAnalyzeRoteData.this);
            }
        });
    }

    @Override // com.life.humanaction.staisport.sdk.TFLiteAnalyzeRoteData
    public void onRespond(final int value, final long timestamp) {
        long j = value + timestamp;
        if (j == this.lastValue) {
            return;
        }
        this.lastValue = j;
        Handler handler = this.handler;
        Intrinsics.checkNotNull(handler);
        handler.post(new Runnable() { // from class: g01
            @Override // java.lang.Runnable
            public final void run() {
                UserTFLiteAnalyzeRoteData.onRespond$lambda$3(UserTFLiteAnalyzeRoteData.this, value, timestamp);
            }
        });
    }
}
