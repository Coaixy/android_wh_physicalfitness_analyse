package com.zjwh.android_wh_physicalfitness.application;

import android.content.Context;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import dagger.hilt.android.HiltAndroidApp;
import io.flutter.embedding.engine.loader.FlutterLoader;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.DbManager;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0006\u0010\u001a\u001a\u00020\u0004J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 H\u0016J\u000e\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0004J\u0006\u0010#\u001a\u00020\u0011J\b\u0010$\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/application/MyApplication;", "Landroid/app/Application;", "()V", "allowVideo", "", "daoConfig", "Lorg/xutils/DbManager$DaoConfig;", "daoConfigOld", "mIsDebugMode", "sdkIsInit", "getSdkIsInit", "()Z", "setSdkIsInit", "(Z)V", "getDaoConfig", "getDaoConfigOld", "initAfterAllow", "", "initApplication", "initCrashHandler", "initMainAfterAllow", "isFirst", "initPublicAfterAllow", "initPublicApplication", "initSmartRefreshLayout", "initX5", "isAllowVideo", "onCreate", "onLowMemory", "onTerminate", "onTrimMemory", "level", "", "setAllowVideo", "allow", "showPhoneTipDialog", "warmupFlutterLoader", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@HiltAndroidApp
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class MyApplication extends Hilt_MyApplication {
    private static MyApplication mInstance;
    private boolean allowVideo;

    @Nullable
    private DbManager.DaoConfig daoConfig;

    @Nullable
    private DbManager.DaoConfig daoConfigOld;
    private final boolean mIsDebugMode;
    private boolean sdkIsInit;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int recruitment = -1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048\u0006@BX\u0087.¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/application/MyApplication$Companion;", "", "()V", "<set-?>", "Lcom/zjwh/android_wh_physicalfitness/application/MyApplication;", "mInstance", "getMInstance$annotations", "getMInstance", "()Lcom/zjwh/android_wh_physicalfitness/application/MyApplication;", "recruitment", "", "getRecruitment$annotations", "getRecruitment", "()I", "setRecruitment", "(I)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getMInstance$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getRecruitment$annotations() {
        }

        @NotNull
        public final native MyApplication getMInstance();

        public final native int getRecruitment();

        public final native void setRecruitment(int i);

        private Companion() {
        }
    }

    @NotNull
    public static final native MyApplication getMInstance();

    public static final native int getRecruitment();

    private final native void initApplication();

    private final native void initCrashHandler();

    private final native void initMainAfterAllow(boolean isFirst);

    private final native void initPublicAfterAllow();

    private final native void initPublicApplication();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initPublicApplication$lambda$0(String str, SSLSession sSLSession) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPublicApplication$lambda$1(DbManager dbManager, int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initPublicApplication$lambda$2(DbManager dbManager, int i, int i2);

    private final native void initSmartRefreshLayout();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native RefreshHeader initSmartRefreshLayout$lambda$6(Context context, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native RefreshFooter initSmartRefreshLayout$lambda$7(Context context, RefreshLayout refreshLayout);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native RefreshFooter initSmartRefreshLayout$lambda$8(Context context, RefreshLayout refreshLayout);

    private final native void initX5();

    public static final native void setRecruitment(int i);

    private final native void warmupFlutterLoader();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void warmupFlutterLoader$lambda$5(FlutterLoader flutterLoader, MyApplication myApplication);

    @Nullable
    public final DbManager.DaoConfig getDaoConfig() {
        return this.daoConfig;
    }

    @Nullable
    public final DbManager.DaoConfig getDaoConfigOld() {
        return this.daoConfigOld;
    }

    public final boolean getSdkIsInit() {
        return this.sdkIsInit;
    }

    public final native void initAfterAllow();

    /* renamed from: isAllowVideo, reason: from getter */
    public final boolean getAllowVideo() {
        return this.allowVideo;
    }

    @Override // com.zjwh.android_wh_physicalfitness.application.Hilt_MyApplication, android.app.Application
    public native void onCreate();

    @Override // android.app.Application, android.content.ComponentCallbacks
    public native void onLowMemory();

    @Override // android.app.Application
    public native void onTerminate();

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public native void onTrimMemory(int level);

    public final void setAllowVideo(boolean allow) {
        this.allowVideo = allow;
    }

    public final void setSdkIsInit(boolean z) {
        this.sdkIsInit = z;
    }

    public final void showPhoneTipDialog() {
    }
}
