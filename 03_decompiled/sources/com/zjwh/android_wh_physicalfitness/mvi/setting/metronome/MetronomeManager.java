package com.zjwh.android_wh_physicalfitness.mvi.setting.metronome;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.core.b;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.utils.DataStoreUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u0012J\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u0017\u001a\u00020\u000bJ\b\u0010\u0018\u001a\u00020\tH\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u0013J\u0006\u0010\u001e\u001a\u00020\u0013J \u0010\u001f\u001a\u00020\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010 \u001a\u00020\u0013H\u0002J\u0006\u0010!\u001a\u00020\u0013J\b\u0010\"\u001a\u00020\u0013H\u0002J\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020\u0013H\u0002J\u0006\u0010%\u001a\u00020\u0013J\u000e\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\tR\u0016\u0010\u0005\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "beatRunnable", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", b.X, "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeConfig;", "currentState", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeState;", "handler", "Landroid/os/Handler;", "soundGenerator", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeSoundGenerator;", "stateListeners", "", "Lkotlin/Function2;", "", "addStateListener", br.f.s, "getConfig", "getCurrentState", "loadConfig", "notifyStateChanged", "parseConfigFromJson", "json", "", "pause", "release", "removeStateListener", "saveConfig", "start", "startBeating", "stop", "stopBeating", "toggle", "updateConfig", "newConfig", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetronomeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetronomeManager.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1855#2,2:280\n1#3:282\n*S KotlinDebug\n*F\n+ 1 MetronomeManager.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager\n*L\n56#1:280,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class MetronomeManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile MetronomeManager INSTANCE = null;

    @NotNull
    private static final String METRONOME_CONFIG_KEY = "metronome_config";

    @Nullable
    private Runnable beatRunnable;

    @NotNull
    private MetronomeConfig config;

    @NotNull
    private final Context context;

    @NotNull
    private MetronomeState currentState;

    @NotNull
    private final Handler handler;

    @NotNull
    private final MetronomeSoundGenerator soundGenerator;

    @NotNull
    private final List<Function2<MetronomeState, MetronomeConfig, Unit>> stateListeners;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager$Companion;", "", "()V", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager;", "METRONOME_CONFIG_KEY", "", "getInstance", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMetronomeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetronomeManager.kt\ncom/zjwh/android_wh_physicalfitness/mvi/setting/metronome/MetronomeManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1#2:280\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MetronomeManager getInstance() {
            MetronomeManager metronomeManager = MetronomeManager.INSTANCE;
            if (metronomeManager == null) {
                synchronized (this) {
                    metronomeManager = MetronomeManager.INSTANCE;
                    if (metronomeManager == null) {
                        metronomeManager = new MetronomeManager(MyApplication.INSTANCE.getMInstance(), null);
                        Companion companion = MetronomeManager.INSTANCE;
                        MetronomeManager.INSTANCE = metronomeManager;
                    }
                }
            }
            return metronomeManager;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MetronomeState.values().length];
            try {
                iArr[MetronomeState.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MetronomeState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MetronomeState.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ MetronomeManager(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final MetronomeConfig loadConfig() {
        try {
            String str = (String) DataStoreUtils.INSTANCE.getSyncData(METRONOME_CONFIG_KEY, "");
            return str.length() > 0 ? parseConfigFromJson(str) : new MetronomeConfig(false, null, null, 0, 0, null, null, 127, null);
        } catch (Exception e) {
            e.printStackTrace();
            return new MetronomeConfig(false, null, null, 0, 0, null, null, 127, null);
        }
    }

    private final void notifyStateChanged() {
        Iterator<T> it = this.stateListeners.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(this.currentState, this.config);
        }
    }

    private final MetronomeConfig parseConfigFromJson(String json) {
        List<String> groupValues;
        String str;
        Integer intOrNull;
        List<String> groupValues2;
        String str2;
        Integer intOrNull2;
        try {
            MetronomeConfig metronomeConfig = new MetronomeConfig(false, null, null, 0, 0, null, null, 127, null);
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"isEnabled\": true", false, 2, (Object) null)) {
                metronomeConfig.setEnabled(true);
            }
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"type\": \"CUSTOM\"", false, 2, (Object) null)) {
                metronomeConfig.setType(MetronomeType.CUSTOM);
            } else {
                metronomeConfig.setType(MetronomeType.PRESET);
            }
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetType\": \"BEGINNER\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetType(PresetBeatType.BEGINNER);
            } else if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetType\": \"SPEED\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetType(PresetBeatType.SPEED);
            } else {
                metronomeConfig.setPresetType(PresetBeatType.HEALTHY);
            }
            MatchResult find$default = Regex.find$default(new Regex("\"volume\": (\\d+)"), json, 0, 2, null);
            if (find$default != null && (groupValues2 = find$default.getGroupValues()) != null && (str2 = groupValues2.get(1)) != null && (intOrNull2 = StringsKt.toIntOrNull(str2)) != null) {
                metronomeConfig.setVolume(intOrNull2.intValue());
            }
            MatchResult find$default2 = Regex.find$default(new Regex("\"customBpm\": (\\d+)"), json, 0, 2, null);
            if (find$default2 != null && (groupValues = find$default2.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                metronomeConfig.setCustomBpm(intOrNull.intValue());
            }
            metronomeConfig.setBeatStyle(BeatStyle.PRESET_AUDIO);
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetAudioStyle\": \"ZHANGSHENG\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetAudioStyle(PresetAudioStyle.ZHANGSHENG);
                return metronomeConfig;
            }
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetAudioStyle\": \"MUYU\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetAudioStyle(PresetAudioStyle.MUYU);
                return metronomeConfig;
            }
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetAudioStyle\": \"DI\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetAudioStyle(PresetAudioStyle.DI);
                return metronomeConfig;
            }
            if (StringsKt.contains$default((CharSequence) json, (CharSequence) "\"presetAudioStyle\": \"GUSHENG\"", false, 2, (Object) null)) {
                metronomeConfig.setPresetAudioStyle(PresetAudioStyle.GUSHENG);
                return metronomeConfig;
            }
            metronomeConfig.setPresetAudioStyle(PresetAudioStyle.DA);
            return metronomeConfig;
        } catch (Exception e) {
            e.printStackTrace();
            return new MetronomeConfig(false, null, null, 0, 0, null, null, 127, null);
        }
    }

    private final void saveConfig() {
        try {
            DataStoreUtils.INSTANCE.putSyncData(METRONOME_CONFIG_KEY, StringsKt.trimIndent("\n                {\n                    \"isEnabled\": " + this.config.isEnabled() + ",\n                    \"type\": \"" + this.config.getType().name() + "\",\n                    \"presetType\": \"" + this.config.getPresetType().name() + "\",\n                    \"customBpm\": " + this.config.getCustomBpm() + ",\n                    \"volume\": " + this.config.getVolume() + ",\n                    \"beatStyle\": \"" + this.config.getBeatStyle().name() + "\"\n                }\n            "));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void startBeating() {
        stopBeating();
        final long currentBpm = 60000 / this.config.getCurrentBpm();
        Runnable runnable = new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.mvi.setting.metronome.MetronomeManager$startBeating$1
            @Override // java.lang.Runnable
            public void run() {
                MetronomeState metronomeState;
                MetronomeSoundGenerator metronomeSoundGenerator;
                MetronomeConfig metronomeConfig;
                Handler handler;
                metronomeState = MetronomeManager.this.currentState;
                if (metronomeState == MetronomeState.RUNNING) {
                    metronomeSoundGenerator = MetronomeManager.this.soundGenerator;
                    metronomeConfig = MetronomeManager.this.config;
                    metronomeSoundGenerator.playBeatSound(metronomeConfig);
                    handler = MetronomeManager.this.handler;
                    handler.postDelayed(this, currentBpm);
                }
            }
        };
        this.beatRunnable = runnable;
        this.handler.post(runnable);
    }

    private final void stopBeating() {
        Runnable runnable = this.beatRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.beatRunnable = null;
    }

    public final void addStateListener(@NotNull Function2<? super MetronomeState, ? super MetronomeConfig, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.stateListeners.add(listener);
    }

    @NotNull
    public final MetronomeConfig getConfig() {
        return MetronomeConfig.copy$default(this.config, false, null, null, 0, 0, null, null, 127, null);
    }

    @NotNull
    public final MetronomeState getCurrentState() {
        return this.currentState;
    }

    public final void pause() {
        if (this.currentState != MetronomeState.RUNNING) {
            return;
        }
        this.currentState = MetronomeState.PAUSED;
        stopBeating();
        notifyStateChanged();
    }

    public final void release() {
        stop();
        this.soundGenerator.release();
        this.stateListeners.clear();
    }

    public final void removeStateListener(@NotNull Function2<? super MetronomeState, ? super MetronomeConfig, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.stateListeners.remove(listener);
    }

    public final void start() {
        if (this.config.isEnabled()) {
            MetronomeState metronomeState = this.currentState;
            MetronomeState metronomeState2 = MetronomeState.RUNNING;
            if (metronomeState == metronomeState2) {
                return;
            }
            this.soundGenerator.setCustomVolume(this.config.getVolume() / 100.0f);
            this.currentState = metronomeState2;
            startBeating();
            notifyStateChanged();
        }
    }

    public final void stop() {
        MetronomeState metronomeState = this.currentState;
        MetronomeState metronomeState2 = MetronomeState.STOPPED;
        if (metronomeState == metronomeState2) {
            return;
        }
        this.currentState = metronomeState2;
        stopBeating();
        notifyStateChanged();
    }

    public final void toggle() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentState.ordinal()];
        if (i == 1 || i == 2) {
            start();
        } else {
            if (i != 3) {
                return;
            }
            pause();
        }
    }

    public final void updateConfig(@NotNull MetronomeConfig newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.config = MetronomeConfig.copy$default(newConfig, false, null, null, 0, 0, null, null, 127, null);
        saveConfig();
        this.soundGenerator.setCustomVolume(this.config.getVolume() / 100.0f);
        if (this.currentState == MetronomeState.RUNNING) {
            stop();
            start();
        }
        notifyStateChanged();
    }

    private MetronomeManager(Context context) {
        this.context = context;
        this.soundGenerator = new MetronomeSoundGenerator();
        this.handler = new Handler(Looper.getMainLooper());
        this.currentState = MetronomeState.STOPPED;
        this.config = loadConfig();
        this.stateListeners = new ArrayList();
    }
}
