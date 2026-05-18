package com.zjwh.android_wh_physicalfitness.othe.screenshot;

import android.app.Activity;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040 H\u0086@¢\u0006\u0002\u0010!J\u001e\u0010\"\u001a\u0004\u0018\u00010\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040 H\u0086@¢\u0006\u0002\u0010!J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002R/\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0018\u00010\rR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0018\u00010\rR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor;", "", "()V", "<set-?>", "Landroid/app/Activity;", "activity", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "activity$delegate", "Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/Weak;", "externalObserver", "Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor$MediaContentObserver;", "internalObserver", "isHasScreenShotCaptureCallback", "", "isHasScreenShotListen", "screenShotCaptureCallback", "Landroid/app/Activity$ScreenCaptureCallback;", "value", "", "startListenTime", "setStartListenTime", "(J)V", "uiHandler", "Landroid/os/Handler;", "registerCallback", "", "registerObserver", "startListen", "weakActivity", "Ljava/lang/ref/WeakReference;", "(Ljava/lang/ref/WeakReference;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopListen", "unregisterCallback", "unregisterObserver", "Companion", "MediaContentObserver", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ScreenShotMonitor {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ScreenShotMonitor.class, "activity", "getActivity()Landroid/app/Activity;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<ScreenShotMonitor> monitor$delegate = LazyKt.lazy(new Function0<ScreenShotMonitor>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$Companion$monitor$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ScreenShotMonitor invoke() {
            return new ScreenShotMonitor();
        }
    });

    /* renamed from: activity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Weak activity;

    @Nullable
    private MediaContentObserver externalObserver;

    @Nullable
    private MediaContentObserver internalObserver;
    private boolean isHasScreenShotCaptureCallback;
    private boolean isHasScreenShotListen;

    @Nullable
    private Activity.ScreenCaptureCallback screenShotCaptureCallback;
    private long startListenTime;

    @NotNull
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0004R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor$Companion;", "", "()V", "monitor", "Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor;", "getMonitor", "()Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor;", "monitor$delegate", "Lkotlin/Lazy;", "instance", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ScreenShotMonitor getMonitor() {
            return (ScreenShotMonitor) ScreenShotMonitor.monitor$delegate.getValue();
        }

        @NotNull
        public final ScreenShotMonitor instance() {
            return getMonitor();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor$MediaContentObserver;", "Landroid/database/ContentObserver;", "contentUri", "Landroid/net/Uri;", "handler", "Landroid/os/Handler;", "(Lcom/zjwh/android_wh_physicalfitness/othe/screenshot/ScreenShotMonitor;Landroid/net/Uri;Landroid/os/Handler;)V", "onChange", "", "selfChange", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MediaContentObserver extends ContentObserver {

        @NotNull
        private final Uri contentUri;
        final /* synthetic */ ScreenShotMonitor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MediaContentObserver(@NotNull ScreenShotMonitor screenShotMonitor, @Nullable Uri contentUri, Handler handler) {
            super(handler);
            Intrinsics.checkNotNullParameter(contentUri, "contentUri");
            this.this$0 = screenShotMonitor;
            this.contentUri = contentUri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            ScreenShotEventDispatcher.INSTANCE.handleMediaContentChange(this.contentUri, this.this$0.getActivity(), Long.valueOf(this.this$0.startListenTime));
        }
    }

    public ScreenShotMonitor() {
        this.screenShotCaptureCallback = Build.VERSION.SDK_INT >= 34 ? new Activity.ScreenCaptureCallback() { // from class: rr0
            @Override // android.app.Activity.ScreenCaptureCallback
            public final void onScreenCaptured() {
                ScreenShotMonitor.screenShotCaptureCallback$lambda$0();
            }
        } : null;
        this.activity = new Weak(new Function0<Activity>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$activity$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Activity invoke() {
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity getActivity() {
        return (Activity) this.activity.getValue(this, $$delegatedProperties[0]);
    }

    private final void registerCallback(Activity activity) {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        Executor mainExecutor;
        if (Build.VERSION.SDK_INT < 34 || (screenCaptureCallback = this.screenShotCaptureCallback) == null) {
            return;
        }
        mainExecutor = activity.getMainExecutor();
        activity.registerScreenCaptureCallback(mainExecutor, screenCaptureCallback);
        this.isHasScreenShotCaptureCallback = true;
        AppExtendKt.log("[" + activity + "] start listen");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerObserver(Activity activity) {
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        this.internalObserver = new MediaContentObserver(this, INTERNAL_CONTENT_URI, this.uiHandler);
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        this.externalObserver = new MediaContentObserver(this, EXTERNAL_CONTENT_URI, this.uiHandler);
        setStartListenTime(System.currentTimeMillis());
        MediaContentObserver mediaContentObserver = this.internalObserver;
        if (mediaContentObserver != null) {
            activity.getApplicationContext().getContentResolver().registerContentObserver(INTERNAL_CONTENT_URI, Build.VERSION.SDK_INT > 28, mediaContentObserver);
        }
        MediaContentObserver mediaContentObserver2 = this.externalObserver;
        if (mediaContentObserver2 != null) {
            activity.getApplicationContext().getContentResolver().registerContentObserver(EXTERNAL_CONTENT_URI, Build.VERSION.SDK_INT > 28, mediaContentObserver2);
        }
        AppExtendKt.log("[" + activity + "] start listen");
        this.isHasScreenShotListen = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void screenShotCaptureCallback$lambda$0() {
        ScreenShotEventDispatcher.INSTANCE.handleScreenShot(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setActivity(Activity activity) {
        this.activity.setValue(this, $$delegatedProperties[0], activity);
    }

    private final void setStartListenTime(long j) {
        this.startListenTime = j;
        AppExtendKt.log("startListenTime change to " + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterCallback(Activity activity) {
        Activity.ScreenCaptureCallback screenCaptureCallback;
        if (Build.VERSION.SDK_INT < 34 || (screenCaptureCallback = this.screenShotCaptureCallback) == null) {
            return;
        }
        try {
            activity.unregisterScreenCaptureCallback(screenCaptureCallback);
            this.isHasScreenShotCaptureCallback = false;
            setStartListenTime(0L);
            AppExtendKt.log("[" + activity + "] Stop listen");
        } catch (IllegalStateException e) {
            this.isHasScreenShotCaptureCallback = false;
            throw new IllegalStateException(new Function0<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$unregisterCallback$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return e.toString();
                }
            }.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterObserver(Activity activity) {
        try {
            MediaContentObserver mediaContentObserver = this.internalObserver;
            if (mediaContentObserver != null) {
                activity.getContentResolver().unregisterContentObserver(mediaContentObserver);
            }
            this.internalObserver = null;
            try {
                MediaContentObserver mediaContentObserver2 = this.externalObserver;
                if (mediaContentObserver2 != null) {
                    activity.getContentResolver().unregisterContentObserver(mediaContentObserver2);
                }
                this.externalObserver = null;
                AppExtendKt.log("[" + activity + "] Stop listen");
                this.isHasScreenShotListen = false;
                setStartListenTime(0L);
            } catch (Exception e) {
                throw new IllegalStateException(new Function0<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$unregisterObserver$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return e.toString();
                    }
                }.toString());
            }
        } catch (Exception e2) {
            throw new IllegalStateException(new Function0<String>() { // from class: com.zjwh.android_wh_physicalfitness.othe.screenshot.ScreenShotMonitor$unregisterObserver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return e2.toString();
                }
            }.toString());
        }
    }

    @Nullable
    public final Object startListen(@NotNull WeakReference<Activity> weakReference, @NotNull Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ScreenShotMonitor$startListen$2(weakReference, this, null), continuation);
    }

    @Nullable
    public final Object stopListen(@NotNull WeakReference<Activity> weakReference, @NotNull Continuation<? super Unit> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ScreenShotMonitor$stopListen$2(weakReference, this, null), continuation);
    }
}
