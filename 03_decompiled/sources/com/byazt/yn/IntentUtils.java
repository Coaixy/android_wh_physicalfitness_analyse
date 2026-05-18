package com.byazt.yn;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.Zeus;
import java.lang.ref.WeakReference;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME, 1196})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class IntentUtils {
    public static HashMap<Long, WeakReference<Bundle>> st = new HashMap<>();

    @Keep
    public static void setUseMemory(Intent intent) {
        intent.putExtra("pangle_use_memory", System.currentTimeMillis());
    }

    public static void st(Intent intent, String str) {
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (Zeus.getPlugin(str).mUseMemoryForActivityIntent && longExtra == 0) {
            longExtra = System.currentTimeMillis();
        }
        if (longExtra != 0) {
            Bundle extras = intent.getExtras();
            intent.replaceExtras((Bundle) null);
            st(longExtra, extras);
            intent.putExtra("pangle_use_memory", longExtra);
        }
    }

    private static void st(long j, Bundle bundle) {
        st.put(Long.valueOf(j), new WeakReference<>(bundle));
    }

    public static void st(Intent intent) {
        Bundle st2;
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (longExtra == 0 || (st2 = st(longExtra)) == null) {
            return;
        }
        intent.putExtras(st2);
    }

    private static Bundle st(long j) {
        WeakReference<Bundle> remove = st.remove(Long.valueOf(j));
        if (remove != null) {
            return remove.get();
        }
        return null;
    }
}
