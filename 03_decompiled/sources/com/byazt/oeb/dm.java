package com.byazt.oeb;

import android.os.SystemProperties;
import com.acse.ottn.p3;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile Object st;

    private Object st() {
        if (st == null) {
            synchronized (dm.class) {
                try {
                    if (st == null) {
                        st = Class.forName("android.os.SystemProperties").newInstance();
                    }
                } catch (Throwable th) {
                    ax.st(th);
                } finally {
                }
            }
        }
        return st;
    }

    public String st(String str) throws IllegalArgumentException {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            m.st(th);
            try {
                Object st2 = st();
                return (String) st2.getClass().getMethod(p3.f, String.class).invoke(st2, str);
            } catch (Throwable th2) {
                m.st(th2);
                return "";
            }
        }
    }
}
