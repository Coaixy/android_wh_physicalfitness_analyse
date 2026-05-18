package com.byazt.oeb;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.un.l {
    public static volatile st st;
    public final CopyOnWriteArraySet<com.byazt.un.l> ix = new CopyOnWriteArraySet<>();

    private st() {
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // com.byazt.un.l
    public void ix(boolean z, JSONObject jSONObject) {
        Iterator<com.byazt.un.l> it = this.ix.iterator();
        while (it.hasNext()) {
            it.next().ix(z, jSONObject);
        }
    }

    @Override // com.byazt.un.l
    public void st(String str, String str2, String str3) {
        Iterator<com.byazt.un.l> it = this.ix.iterator();
        while (it.hasNext()) {
            it.next().st(str, str2, str3);
        }
    }

    @Override // com.byazt.un.l
    public void st(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<com.byazt.un.l> it = this.ix.iterator();
        while (it.hasNext()) {
            it.next().st(z, str, str2, str3, str4, str5, str6);
        }
    }

    @Override // com.byazt.un.l
    public void st(boolean z, JSONObject jSONObject) {
        Iterator<com.byazt.un.l> it = this.ix.iterator();
        while (it.hasNext()) {
            it.next().st(z, jSONObject);
        }
    }
}
