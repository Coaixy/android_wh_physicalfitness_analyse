package com.byazt.dm;

import android.text.TextUtils;
import com.byazt.dn.re;
import com.huawei.openalliance.ad.constant.dd;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public static final HashSet<String> st = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", dd.F, "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    public String dm;
    public String eb;
    public re.st ix;
    public String k;
    public com.byazt.lr.l l;
    public String mi;
    public Map<String, String> re;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 230})
    /* renamed from: com.byazt.dm.st$st, reason: collision with other inner class name */
    public static class C0145st {
        public static st st(com.byazt.lr.l lVar, String str, re.st stVar) {
            st st;
            if (stVar == null) {
                return null;
            }
            com.byazt.dn.ix st2 = com.byazt.dn.k.st(stVar.ix());
            return (st2 == null || (st = st2.st(lVar, str, stVar)) == null) ? new l(lVar, str, stVar) : st;
        }
    }

    public st(com.byazt.lr.l lVar, String str, re.st stVar) {
        this.l = lVar;
        this.ix = stVar;
        this.mi = str;
        eb();
    }

    private void eb() {
        re.st stVar = this.ix;
        if (stVar == null) {
            return;
        }
        this.k = stVar.st();
        this.eb = this.ix.ix();
        Map<String, String> l = this.ix.l();
        this.re = l;
        if (l == null || l.isEmpty() || !this.re.containsKey("emitCustomEvent")) {
            return;
        }
        this.dm = this.re.get("emitCustomEvent");
    }

    public void ix() {
        l();
    }

    public boolean k() {
        return !TextUtils.isEmpty(this.dm);
    }

    public void l() {
        if (k()) {
            re.st stVar = new re.st();
            stVar.st("custom");
            stVar.ix("emit");
            HashMap hashMap = new HashMap();
            hashMap.put("name", this.dm);
            stVar.st(hashMap);
            new ix(this.l, this.eb, stVar).st();
        }
    }

    public abstract void st();
}
