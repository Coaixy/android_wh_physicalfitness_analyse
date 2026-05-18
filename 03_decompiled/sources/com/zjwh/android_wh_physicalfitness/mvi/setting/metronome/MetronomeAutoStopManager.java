package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011*\u0001\u000b\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0015\u001a\u00020\u000eJ\u0006\u0010\u0016\u001a\u00020\u000eJ\b\u0010\u0017\u001a\u00020\u000eH\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0002J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\u000e\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0006J\u0006\u0010 \u001a\u00020\u0006J\b\u0010!\u001a\u00020\u000eH\u0002J\b\u0010\"\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "()V", "context", "Landroid/content/Context;", "isFaceRecognitionActive", "", "isRegistered", "isRunningPaused", "isVoiceRecording", "phoneStateReceiver", "com/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager$phoneStateReceiver$1", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager$phoneStateReceiver$1;", "checkAndStopIfNeeded", "", "destroy", "initialize", "onStart", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onStop", "onWeChatCallEnd", "onWeChatCallStart", "pauseMetronomeForAudioInterrupt", "registerReceivers", "resumeMetronomeAfterPhoneCall", "setFaceRecognitionActive", "isActive", "setRunningPaused", "isPaused", "setVoiceRecording", "isRecording", "shouldStopMetronome", "stopMetronomeForPhoneCall", "unregisterReceivers", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeAutoStopManager implements DefaultLifecycleObserver {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile MetronomeAutoStopManager INSTANCE;

    @Nullable
    private Context context;
    private boolean isFaceRecognitionActive;
    private boolean isRegistered;
    private boolean isRunningPaused;
    private boolean isVoiceRecording;

    @NotNull
    private final MetronomeAutoStopManager$phoneStateReceiver$1 phoneStateReceiver;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager$Companion;", "", "()V", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager;", "getInstance", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMetronomeAutoStopManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetronomeAutoStopManager.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeAutoStopManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MetronomeAutoStopManager getInstance() {
            MetronomeAutoStopManager metronomeAutoStopManager = MetronomeAutoStopManager.INSTANCE;
            if (metronomeAutoStopManager == null) {
                synchronized (this) {
                    metronomeAutoStopManager = MetronomeAutoStopManager.INSTANCE;
                    if (metronomeAutoStopManager == null) {
                        metronomeAutoStopManager = new MetronomeAutoStopManager(null);
                        Companion companion = MetronomeAutoStopManager.INSTANCE;
                        MetronomeAutoStopManager.INSTANCE = metronomeAutoStopManager;
                    }
                }
            }
            return metronomeAutoStopManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MetronomeAutoStopManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseMetronomeForAudioInterrupt() {
        MetronomeManager.INSTANCE.getInstance().pause();
    }

    private final void registerReceivers() {
        if (this.isRegistered || this.context == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        intentFilter.addAction("android.media.AUDIO_BECOMING_NOISY");
        Context context = this.context;
        if (context != null) {
            context.registerReceiver(this.phoneStateReceiver, intentFilter);
        }
        this.isRegistered = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeMetronomeAfterPhoneCall() {
        if (shouldStopMetronome()) {
            return;
        }
        MetronomeManager.Companion companion = MetronomeManager.INSTANCE;
        if (companion.getInstance().getConfig().isEnabled()) {
            companion.getInstance().release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopMetronomeForPhoneCall() {
        MetronomeManager.INSTANCE.getInstance().pause();
    }

    private final void unregisterReceivers() {
        Context context;
        if (!this.isRegistered || (context = this.context) == null) {
            return;
        }
        if (context != null) {
            try {
                context.unregisterReceiver(this.phoneStateReceiver);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.isRegistered = false;
    }

    public final void checkAndStopIfNeeded() {
        if (shouldStopMetronome()) {
            MetronomeManager.INSTANCE.getInstance().pause();
        }
    }

    public final void destroy() {
        unregisterReceivers();
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver(this);
        this.context = null;
    }

    public final void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context.getApplicationContext();
        registerReceivers();
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStart(owner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
    }

    public final void onWeChatCallEnd() {
        if (shouldStopMetronome()) {
            return;
        }
        MetronomeManager.Companion companion = MetronomeManager.INSTANCE;
        if (companion.getInstance().getConfig().isEnabled()) {
            companion.getInstance().release();
        }
    }

    public final void onWeChatCallStart() {
        MetronomeManager.INSTANCE.getInstance().pause();
    }

    public final void setFaceRecognitionActive(boolean isActive) {
        this.isFaceRecognitionActive = isActive;
        if (isActive) {
            MetronomeManager.INSTANCE.getInstance().pause();
        }
    }

    public final void setRunningPaused(boolean isPaused) {
        this.isRunningPaused = isPaused;
        if (isPaused) {
            MetronomeManager.INSTANCE.getInstance().pause();
        }
    }

    public final void setVoiceRecording(boolean isRecording) {
        this.isVoiceRecording = isRecording;
        if (isRecording) {
            MetronomeManager.INSTANCE.getInstance().pause();
        }
    }

    public final boolean shouldStopMetronome() {
        return this.isRunningPaused || this.isFaceRecognitionActive || this.isVoiceRecording;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeAutoStopManager$phoneStateReceiver$1] */
    private MetronomeAutoStopManager() {
        this.phoneStateReceiver = new BroadcastReceiver() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeAutoStopManager$phoneStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                String action = intent != null ? intent.getAction() : null;
                if (action != null) {
                    int hashCode = action.hashCode();
                    if (hashCode != -1326089125) {
                        if (hashCode == -549244379 && action.equals("android.media.AUDIO_BECOMING_NOISY")) {
                            MetronomeAutoStopManager.this.pauseMetronomeForAudioInterrupt();
                            return;
                        }
                        return;
                    }
                    if (action.equals("android.intent.action.PHONE_STATE")) {
                        String stringExtra = intent.getStringExtra(CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                        if (Intrinsics.areEqual(stringExtra, TelephonyManager.EXTRA_STATE_RINGING) ? true : Intrinsics.areEqual(stringExtra, TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                            MetronomeAutoStopManager.this.stopMetronomeForPhoneCall();
                        } else if (Intrinsics.areEqual(stringExtra, TelephonyManager.EXTRA_STATE_IDLE)) {
                            MetronomeAutoStopManager.this.resumeMetronomeAfterPhoneCall();
                        }
                    }
                }
            }
        };
    }
}
