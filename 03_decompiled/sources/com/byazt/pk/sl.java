package com.byazt.pk;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static final String st = "TTMediationSDK_" + sl.class.getSimpleName();
    public Map<String, Long> ix;

    @com.byazt.od.st(st = {0, 1, 166, 1132})
    public static class st {
        public static sl st = new sl();
    }

    public void delete(String str, String str2) {
        m.st().st(str, str2);
    }

    public lg k(String str, String str2) {
        return m.st().ix(str, str2);
    }

    public boolean l(String str, String str2) {
        String str3 = st;
        com.byazt.orw.ix.st(str3, "adn checkPacing ritId = " + str + " adnSlotId = " + str2);
        lg k = k(str, str2);
        if (k != null && k.dm() && k.sl()) {
            long time = new Date().getTime();
            long v = k.v();
            long v2 = k.v() + k.lg();
            com.byazt.orw.ix.st(str3, "adn checkPacing currentTime = " + re.ix(time) + " showTime = " + re.ix(v) + " pacingBean.getPacing() = " + k.lg() + " pacingTime = " + re.ix(v2));
            if (time <= v2) {
                this.ix.put(str + BundleUtil.UNDERLINE_TAG + str2, Long.valueOf(time - v));
                return false;
            }
        }
        return true;
    }

    private sl() {
        this.ix = new ConcurrentHashMap();
    }

    public static sl st() {
        return st.st;
    }

    public void ix(final String str, final String str2) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.pk.sl.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.orw.ix.st(sl.st, "adn updateShowPacingTime ritId = " + str + " adnSlotId = " + str2);
                lg k = sl.this.k(str, str2);
                if (k == null || !k.dm()) {
                    return;
                }
                Date date = new Date();
                com.byazt.orw.ix.st(sl.st, "adn updateShowPacingTime save time = " + re.ix(date.getTime()));
                sl.this.st(str, str2, date.getTime());
            }
        });
    }

    public void ix(lg lgVar) {
        m.st().st(lgVar);
    }

    public long st(String str, String str2) {
        Long l = this.ix.get(str + BundleUtil.UNDERLINE_TAG + str2);
        if (l == null) {
            return -2L;
        }
        return l.longValue();
    }

    public boolean st(lg lgVar) {
        if (lgVar == null) {
            return false;
        }
        lg k = k(lgVar.ix(), lgVar.l());
        if (k == null) {
            com.byazt.orw.ix.st(st, "adn pacing 规则为空直接存储");
            return true;
        }
        if (TextUtils.isEmpty(lgVar.m())) {
            com.byazt.orw.ix.st(st, "adn pacing ruleId 为空 清空本地数据 ");
            delete(lgVar.ix(), lgVar.l());
            return false;
        }
        if (TextUtils.equals(k.m(), lgVar.m())) {
            com.byazt.orw.ix.st(st, "adn pacing ruleId 一致 ruleId = " + k.m() + " 无需处理");
            return false;
        }
        com.byazt.orw.ix.st(st, "adn pacing ruleId不一致，缓存新规则 old ruleId = " + k.m() + "  new ruleId = " + lgVar.m());
        delete(lgVar.ix(), lgVar.l());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(String str, String str2, long j) {
        m.st().st(str, str2, j);
    }
}
