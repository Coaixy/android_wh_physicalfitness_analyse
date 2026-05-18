package com.life.humanaction.staisport.utils.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.openalliance.ad.constant.ba;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0006\u0010\u0011\u001a\u00020\rJ\u001e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\rR*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/life/humanaction/staisport/utils/audio/SoundPlayerManger;", "Landroid/media/SoundPool$OnLoadCompleteListener;", "maxStreams", "", "(I)V", "priorityCacheMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "soundIdCacheMap", "soundPlayer", "Landroid/media/SoundPool;", "crateSoundPlayer", "onLoadComplete", "", "soundPool", "sampleId", "status", "pause", "playRes", "context", "Landroid/content/Context;", "resId", RemoteMessageConst.Notification.PRIORITY, "release", ba.ag, "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class SoundPlayerManger implements SoundPool.OnLoadCompleteListener {

    @NotNull
    private final SoundPool soundPlayer;

    @NotNull
    private final HashMap<Integer, Integer> soundIdCacheMap = new HashMap<>();

    @NotNull
    private final HashMap<Integer, Integer> priorityCacheMap = new HashMap<>();

    public SoundPlayerManger(int i) {
        this.soundPlayer = crateSoundPlayer(i);
    }

    private final SoundPool crateSoundPlayer(int maxStreams) {
        SoundPool build = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(1).build()).setMaxStreams(maxStreams).build();
        build.setOnLoadCompleteListener(this);
        Intrinsics.checkNotNullExpressionValue(build, "Builder()\n            //…ayerManger)\n            }");
        return build;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(@NotNull SoundPool soundPool, int sampleId, int status) {
        Intrinsics.checkNotNullParameter(soundPool, "soundPool");
        Integer num = this.priorityCacheMap.get(Integer.valueOf(sampleId));
        if (num == null) {
            num = 0;
        }
        soundPool.play(sampleId, 1.0f, 1.0f, num.intValue(), 0, 1.0f);
    }

    public final void pause() {
        this.soundPlayer.autoPause();
    }

    public final void playRes(@NotNull Context context, int resId, int priority) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = this.soundIdCacheMap.get(Integer.valueOf(resId));
        if (num != null) {
            onLoadComplete(this.soundPlayer, num.intValue(), 0);
            return;
        }
        int load = this.soundPlayer.load(context.getApplicationContext(), resId, 1);
        this.priorityCacheMap.put(Integer.valueOf(load), Integer.valueOf(priority));
        this.soundIdCacheMap.put(Integer.valueOf(resId), Integer.valueOf(load));
    }

    public final void release() {
        this.priorityCacheMap.clear();
        this.soundIdCacheMap.clear();
        this.soundPlayer.release();
    }

    public final void resume() {
        this.soundPlayer.autoResume();
    }
}
