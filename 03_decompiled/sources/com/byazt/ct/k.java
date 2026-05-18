package com.byazt.ct;

import com.byazt.gq.dw;
import com.byazt.hv.dm;
import com.byazt.lx.ax;
import com.byazt.lx.e;
import com.byazt.lx.lg;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static Map<String, Object> st;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st implements lg {
        private ax ix(lg.st stVar) {
            try {
                Field field = stVar.getClass().getDeclaredFields()[0];
                field.setAccessible(true);
                Object obj = field.get(stVar);
                Field declaredField = obj.getClass().getDeclaredField("request");
                declaredField.setAccessible(true);
                dw dwVar = (dw) declaredField.get(obj);
                declaredField.set(obj, dwVar.re().st(String.valueOf(stVar.st().ix().mi().ix("b4oil169.fn.bytedance.net").st("http").ix())).ix("case-id", (String) k.st.get("case_id")).st());
                return stVar.st();
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
                return stVar.st();
            }
        }

        @Override // com.byazt.lx.lg
        public e st(lg.st stVar) throws IOException {
            ax st = stVar.st();
            String miVar = st.ix().toString();
            if (miVar.contains("/api/ad/union/mediation/config") || miVar.contains("/api/ad/union/mediation/exchange")) {
                st = ix(stVar);
            }
            return stVar.st(st);
        }
    }

    public static void st(Map map) {
        st = map;
    }

    public static boolean st() {
        return dm.iy().jz();
    }
}
