package com.byazt.un;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface eb {

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DUMMY_VOICE_SLEEP, 163})
    public static final class st {
        public final boolean ix;
        public final long l;

        @Nullable
        public final String st;

        public st(@Nullable String str, boolean z, long j) {
            this.st = str;
            this.ix = z;
            this.l = j;
        }
    }

    @AnyThread
    void st(@NonNull st stVar);
}
