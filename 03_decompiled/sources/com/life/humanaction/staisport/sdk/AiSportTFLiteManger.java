package com.life.humanaction.staisport.sdk;

import android.content.Context;
import com.life.humanaction.staisport.entity.CameraParams;
import com.life.humanaction.staisport.interfaces.ISportCallback;
import com.life.humanaction.staisport.interfaces.ISportSDK;
import com.life.humanaction.staisport.sdk.AiSportTFLiteManger;
import com.life.humanaction.staisport.wigth.DrawView;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger;", "Lcom/life/humanaction/staisport/interfaces/ISportSDK;", "builder", "Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;", "(Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;)V", "analyzeRoteData", "Lcom/life/humanaction/staisport/sdk/UserTFLiteAnalyzeRoteData;", "sportStatus", "Lcom/life/humanaction/staisport/sdk/SportLifecycle;", "isShowDrawView", "", "", "onAnalyzeRoteData", "params", "Lcom/life/humanaction/staisport/entity/CameraParams;", "context", "Landroid/content/Context;", "onStart", "release", "timerPause", "Builder", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportTFLiteManger implements ISportSDK {

    @Nullable
    private UserTFLiteAnalyzeRoteData analyzeRoteData;

    @Nullable
    private SportLifecycle sportStatus;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010(\u001a\u00020)J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0018J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger$Builder;", "", "context", "Landroid/content/Context;", WebViewActivity.SPORT_TYPE, "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "(Landroid/content/Context;Lcom/life/humanaction/staisport/sdk/AiSportEnum;)V", "algorithmType", "", "getAlgorithmType", "()I", "setAlgorithmType", "(I)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "drawView", "Lcom/life/humanaction/staisport/wigth/DrawView;", "getDrawView", "()Lcom/life/humanaction/staisport/wigth/DrawView;", "setDrawView", "(Lcom/life/humanaction/staisport/wigth/DrawView;)V", "isFeedback", "", "()Z", "setFeedback", "(Z)V", "isLandscape", "setLandscape", "sportCallBack", "Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "getSportCallBack", "()Lcom/life/humanaction/staisport/interfaces/ISportCallback;", "setSportCallBack", "(Lcom/life/humanaction/staisport/interfaces/ISportCallback;)V", "getSportType", "()Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "setSportType", "(Lcom/life/humanaction/staisport/sdk/AiSportEnum;)V", "builder", "Lcom/life/humanaction/staisport/sdk/AiSportTFLiteManger;", "feedback", "landscape", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private int algorithmType;

        @NotNull
        private Context context;

        @Nullable
        private DrawView drawView;
        private boolean isFeedback;
        private boolean isLandscape;

        @Nullable
        private ISportCallback sportCallBack;

        @NotNull
        private AiSportEnum sportType;

        public Builder(@NotNull Context context, @NotNull AiSportEnum sportType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sportType, "sportType");
            this.context = context;
            this.sportType = sportType;
        }

        @NotNull
        public final AiSportTFLiteManger builder() {
            return new AiSportTFLiteManger(this);
        }

        public final int getAlgorithmType() {
            return this.algorithmType;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @Nullable
        public final DrawView getDrawView() {
            return this.drawView;
        }

        @Nullable
        public final ISportCallback getSportCallBack() {
            return this.sportCallBack;
        }

        @NotNull
        public final AiSportEnum getSportType() {
            return this.sportType;
        }

        /* renamed from: isFeedback, reason: from getter */
        public final boolean getIsFeedback() {
            return this.isFeedback;
        }

        /* renamed from: isLandscape, reason: from getter */
        public final boolean getIsLandscape() {
            return this.isLandscape;
        }

        /* renamed from: setAlgorithmType, reason: collision with other method in class */
        public final void m109setAlgorithmType(int i) {
            this.algorithmType = i;
        }

        public final void setContext(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        /* renamed from: setDrawView, reason: collision with other method in class */
        public final void m110setDrawView(@Nullable DrawView drawView) {
            this.drawView = drawView;
        }

        /* renamed from: setFeedback, reason: collision with other method in class */
        public final void m111setFeedback(boolean z) {
            this.isFeedback = z;
        }

        /* renamed from: setLandscape, reason: collision with other method in class */
        public final void m112setLandscape(boolean z) {
            this.isLandscape = z;
        }

        /* renamed from: setSportCallBack, reason: collision with other method in class */
        public final void m113setSportCallBack(@Nullable ISportCallback iSportCallback) {
            this.sportCallBack = iSportCallback;
        }

        public final void setSportType(@NotNull AiSportEnum aiSportEnum) {
            Intrinsics.checkNotNullParameter(aiSportEnum, "<set-?>");
            this.sportType = aiSportEnum;
        }

        @NotNull
        public final Builder setAlgorithmType(int algorithmType) {
            this.algorithmType = algorithmType;
            return this;
        }

        @NotNull
        public final Builder setDrawView(@Nullable DrawView drawView) {
            this.drawView = drawView;
            return this;
        }

        @NotNull
        public final Builder setFeedback(boolean feedback) {
            this.isFeedback = feedback;
            return this;
        }

        @NotNull
        public final Builder setLandscape(boolean landscape) {
            this.isLandscape = landscape;
            return this;
        }

        @NotNull
        public final Builder setSportCallBack(@Nullable ISportCallback sportCallBack) {
            this.sportCallBack = sportCallBack;
            return this;
        }
    }

    public AiSportTFLiteManger(@NotNull final Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.sportStatus = SportLifecycle.INIT;
        new Thread(new Runnable() { // from class: oO0Oo0oo
            @Override // java.lang.Runnable
            public final void run() {
                AiSportTFLiteManger._init_$lambda$0(AiSportTFLiteManger.this, builder);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(AiSportTFLiteManger this$0, Builder builder) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(builder, "$builder");
        this$0.analyzeRoteData = new UserTFLiteAnalyzeRoteData(builder);
        this$0.sportStatus = SportLifecycle.PREPARE;
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportSDK
    public void isShowDrawView(boolean isShowDrawView) {
        UserTFLiteAnalyzeRoteData userTFLiteAnalyzeRoteData = this.analyzeRoteData;
        if (userTFLiteAnalyzeRoteData != null) {
            Intrinsics.checkNotNull(userTFLiteAnalyzeRoteData);
            userTFLiteAnalyzeRoteData.isShowDrawView(isShowDrawView);
        }
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportSDK
    public void onAnalyzeRoteData(@Nullable CameraParams params, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UserTFLiteAnalyzeRoteData userTFLiteAnalyzeRoteData = this.analyzeRoteData;
        if (userTFLiteAnalyzeRoteData == null || userTFLiteAnalyzeRoteData == null) {
            return;
        }
        Intrinsics.checkNotNull(params);
        SportLifecycle sportLifecycle = this.sportStatus;
        Intrinsics.checkNotNull(sportLifecycle);
        userTFLiteAnalyzeRoteData.setRoteData(params, sportLifecycle, context);
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportSDK
    public void onStart() {
        this.sportStatus = SportLifecycle.START;
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportSDK
    public void release() {
        UserTFLiteAnalyzeRoteData userTFLiteAnalyzeRoteData = this.analyzeRoteData;
        if (userTFLiteAnalyzeRoteData != null) {
            Intrinsics.checkNotNull(userTFLiteAnalyzeRoteData);
            userTFLiteAnalyzeRoteData.release();
            this.analyzeRoteData = null;
        }
    }

    @Override // com.life.humanaction.staisport.interfaces.ISportSDK
    public void timerPause() {
        UserTFLiteAnalyzeRoteData userTFLiteAnalyzeRoteData = this.analyzeRoteData;
        if (userTFLiteAnalyzeRoteData != null) {
            Intrinsics.checkNotNull(userTFLiteAnalyzeRoteData);
            userTFLiteAnalyzeRoteData.onTimerPause();
        }
    }
}
