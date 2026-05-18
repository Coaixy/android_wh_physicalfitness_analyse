package com.byazt.ha;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.byazt.tmb.zw;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 736, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class re implements com.byazt.vma.st {
    public Map<String, Object> dm;
    public String eb;
    public zw ix;
    public String k;
    public Context l;
    public View mi;
    public int re;
    public com.byazt.vma.st st;

    public re(zw zwVar, Context context, String str, String str2) {
        this.ix = zwVar;
        this.l = context;
        this.k = str;
        this.eb = str2;
        ix();
    }

    public static boolean st(int i) {
        switch (i) {
            case 101:
            case 102:
            case 103:
            case 104:
                return true;
            default:
                return false;
        }
    }

    public void ix(Map<String, Object> map) {
        this.dm = map;
    }

    private void ix() {
        zw zwVar = this.ix;
        if (zwVar != null) {
            this.re = zwVar.tj();
        } else {
            this.re = -1;
        }
    }

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        boolean st = st();
        ix();
        if (st) {
            return true;
        }
        HashMap hashMap = new HashMap(2);
        hashMap.put("event_tag", this.k);
        if (!TextUtils.isEmpty(this.eb)) {
            hashMap.put("dpa_tag", this.eb);
        }
        if ((com.byazt.qd.ix.st().st(this.l, this.ix, hashMap) & 255) == 0) {
            return true;
        }
        com.byazt.vma.st stVar = this.st;
        return stVar != null && stVar.st(map);
    }

    public void ix(int i) {
        this.re = i;
    }

    private boolean st() {
        if (this.re < 2) {
            return false;
        }
        HashMap hashMap = new HashMap(2);
        if (st(this.re)) {
            hashMap.put("live_saas_param_interaction_type", Integer.valueOf(this.re));
        }
        hashMap.put("event_tag", this.k);
        String str = this.eb;
        if (str != null) {
            hashMap.put("dpa_tag", str);
        }
        if (this.dm == null) {
            this.dm = new HashMap();
        }
        com.byazt.qd.ix.st().st(this.mi, this.ix.vn(), hashMap, this.dm);
        int st = com.byazt.qd.ix.st().st(this.l, this.ix, hashMap);
        int i = st & 255;
        int i2 = (st & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
        if (i2 > 0) {
            this.dm.put("click_saas_action", Integer.valueOf(i2));
        }
        return i == 0;
    }

    public void st(View view) {
        this.mi = view;
    }
}
