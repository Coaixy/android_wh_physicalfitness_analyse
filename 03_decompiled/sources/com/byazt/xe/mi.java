package com.byazt.xe;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, 292, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static final st st = new ix();

    @com.byazt.od.st(st = {0, 1, 292, 875})
    @TargetApi(16)
    public static class ix extends st {
        private ix() {
            super();
        }

        @Override // com.byazt.xe.mi.st
        public long st(ActivityManager.MemoryInfo memoryInfo) {
            return memoryInfo.totalMem;
        }
    }

    @com.byazt.od.st(st = {0, 1, 292, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st {
        private st() {
        }

        public long st(ActivityManager.MemoryInfo memoryInfo) {
            return 0L;
        }
    }

    public static long st(ActivityManager.MemoryInfo memoryInfo) {
        return st.st(memoryInfo);
    }
}
