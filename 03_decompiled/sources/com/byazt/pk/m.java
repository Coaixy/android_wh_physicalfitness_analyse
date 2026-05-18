package com.byazt.pk;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 166, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    public static final String st = "TTMediationSDK_" + m.class.getSimpleName();
    public Map<String, lg> ix;
    public com.byazt.pe.l<lg> l;

    @com.byazt.od.st(st = {0, 1, 166, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE})
    public static class st {
        public static m st = new m();
    }

    public static m st() {
        return st.st;
    }

    public lg ix(String str) {
        if (this.l == null) {
            return null;
        }
        Map<String, lg> map = this.ix;
        lg lgVar = map != null ? map.get(str) : null;
        if (lgVar != null) {
            return lgVar;
        }
        lg query = this.l.query(str);
        if (query != null) {
            this.ix.put(query.ix(), query);
        }
        return query;
    }

    private m() {
        this.l = new com.byazt.pe.k(com.byazt.cm.ix.getContext());
        this.ix = new ConcurrentHashMap();
    }

    public void st(String str, long j) {
        if (this.l != null) {
            Map<String, lg> map = this.ix;
            lg lgVar = map != null ? map.get(str) : null;
            if (lgVar != null) {
                lgVar.st(j);
            }
            this.l.st(str, j);
        }
    }

    public lg ix(String str, String str2) {
        lg lgVar = null;
        if (this.l == null) {
            return null;
        }
        Map<String, lg> map = this.ix;
        if (map != null) {
            lgVar = map.get(str + BundleUtil.UNDERLINE_TAG + str2);
        }
        if (lgVar != null) {
            return lgVar;
        }
        lg query = this.l.query(str, str2);
        if (query != null) {
            this.ix.put(query.k(), query);
        }
        return query;
    }

    public void st(String str, String str2, long j) {
        lg lgVar;
        if (this.l != null) {
            Map<String, lg> map = this.ix;
            if (map != null) {
                lgVar = map.get(str + BundleUtil.UNDERLINE_TAG + str2);
            } else {
                lgVar = null;
            }
            if (lgVar != null) {
                lgVar.st(j);
            }
            this.l.st(str, str2, j);
        }
    }

    public void st(String str) {
        if (this.l != null) {
            Map<String, lg> map = this.ix;
            if (map != null) {
                map.remove(str);
            }
            this.l.delete(str);
        }
    }

    public void st(String str, String str2) {
        if (this.l != null) {
            Map<String, lg> map = this.ix;
            if (map != null) {
                map.remove(str + BundleUtil.UNDERLINE_TAG + str2);
            }
            this.l.delete(str, str2);
        }
    }

    public void st(lg lgVar) {
        if (this.l == null || TextUtils.isEmpty(lgVar.m())) {
            return;
        }
        Map<String, lg> map = this.ix;
        if (map != null) {
            map.put(lgVar.k(), lgVar);
        }
        this.l.ix(lgVar);
    }
}
