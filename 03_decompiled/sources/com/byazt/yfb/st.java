package com.byazt.yfb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.gx.m;
import com.byazt.hd.e;
import com.byazt.hd.ix;
import com.byazt.hv.z;
import com.byazt.iv.uh;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.uj.lg;
import com.byazt.vl.ax;
import com.byazt.wy.st;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoScrollWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTVideoWebPageActivity;
import com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2289, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.vma.st {
    public int dm;
    public Map<String, Object> eb;
    public Context ix;
    public Object k;
    public zw l;
    public String m;
    public String mi;
    public boolean re;
    public com.byazt.jx.ix v;
    public boolean st = false;
    public boolean lg = false;

    public st(zw zwVar, Context context, String str, int i) {
        this.l = zwVar;
        this.ix = context;
        this.mi = str;
        this.dm = i;
    }

    public void ix(boolean z) {
        this.re = z;
    }

    public void l(boolean z) {
        this.lg = z;
    }

    public void st(com.byazt.jx.ix ixVar) {
        this.v = ixVar;
    }

    private com.byazt.wy.st l() {
        Object obj;
        if (!zw.ix(this.l) || (obj = this.k) == null) {
            return null;
        }
        com.byazt.wy.st mp = obj instanceof st.InterfaceC0307st ? ((st.InterfaceC0307st) obj).mp() : null;
        if (mp != null) {
            this.eb.put("multi_process_data", mp.st().toString());
        }
        Object obj2 = this.k;
        if (!(obj2 instanceof com.byazt.aji.ix)) {
            return mp;
        }
        com.byazt.wy.st sl = ((com.byazt.aji.ix) obj2).sl();
        if (sl != null) {
            this.eb.put("multi_process_data", sl.st().toString());
        }
        return sl;
    }

    public void ix(Map<String, Object> map) {
        this.eb = map;
    }

    public void st(boolean z) {
        this.st = z;
    }

    private boolean ix(String str) {
        if (!e.st(str)) {
            return false;
        }
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        try {
            intent.setData(Uri.parse(str));
            if (!(this.ix instanceof Activity)) {
                intent.addFlags(268435456);
            }
            com.byazt.hd.ix.st(this.ix, intent, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public Class<?> st() {
        zw zwVar;
        boolean z = this.st;
        this.st = false;
        if (q.eb(this.l)) {
            return TTSevenScreenWebPageActivity.class;
        }
        if (q.re(this.l) && (zwVar = this.l) != null && !zwVar.m()) {
            return TTVideoWebPageActivity.class;
        }
        if (this.k instanceof lg) {
            return m.re(this.l) ? TTNativePageActivity.class : TTWebPageActivity.class;
        }
        if (!zw.ix(this.l) || z || st(this.k) || !uh.mi(this.l)) {
            return m.re(this.l) ? TTNativePageActivity.class : TTWebPageActivity.class;
        }
        if (m.re(this.l)) {
            return TTNativePageActivity.class;
        }
        zw zwVar2 = this.l;
        return (zwVar2 == null || !zwVar2.m()) ? ix(TTVideoWebPageActivity.class) : TTWebPageActivity.class;
    }

    private void ix() {
        if (this.lg && this.l != null) {
            if (this.eb == null) {
                this.eb = new HashMap();
            }
            if (TextUtils.isEmpty(this.m)) {
                this.m = this.l.oc();
            }
            this.eb.put("url", this.m);
            this.eb.put("gecko_id", this.l.jr());
            this.eb.put("web_title", this.l.af());
            this.eb.put("sdk_version", Integer.valueOf(z.k));
            this.eb.put(OapsKey.KEY_ADID, this.l.yj());
            this.eb.put("log_extra", this.l.oe());
            this.eb.put("icon_url", this.l.nx() == null ? null : this.l.nx().st());
            this.eb.put("event_tag", this.mi);
            this.eb.put("source", Integer.valueOf(this.dm));
            this.eb.put("is_outer_click", Boolean.TRUE);
            uh.st(this.eb, this.l);
        }
    }

    private static boolean st(Object obj) {
        if (obj == null || !(obj instanceof st.InterfaceC0307st)) {
            return false;
        }
        try {
            return ((st.InterfaceC0307st) obj).ab();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean st(Class cls) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, this.l.oe());
            jSONObject.putOpt("live_interaction_type", Integer.valueOf(this.l.tj()));
            jSONObject.putOpt("req_id", this.l.kr());
            Boolean bool = Boolean.TRUE;
            jSONObject.putOpt("uchain", bool);
            jSONObject.putOpt("uchain_old", bool);
            jSONObject.putOpt("interaction_type", Integer.valueOf(this.l.hb()));
        } catch (JSONException unused) {
        }
        ax.st().st("landing_page", "native", 0, jSONObject);
        if (this.l.hb() == 2) {
            return ix(this.l.oc());
        }
        com.byazt.jx.ix ixVar = this.v;
        if (ixVar != null && new ix(ixVar).st(new HashMap())) {
            return true;
        }
        Intent intent = new Intent(this.ix, (Class<?>) cls);
        if (!(this.ix instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("is_outer_click", true);
        zw zwVar = this.l;
        if (zwVar != null) {
            intent.putExtra("get_phone_num_status", zwVar.re());
        }
        ix();
        if (this.eb == null) {
            this.eb = new HashMap();
        }
        Object remove = this.eb.remove("source");
        int i = -1;
        if (!(remove == null || TextUtils.isEmpty(remove.toString()))) {
            try {
                i = Integer.parseInt(remove.toString());
            } catch (Exception unused2) {
            }
        }
        intent.putExtra("source", i);
        for (Map.Entry<String, Object> entry : this.eb.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                intent.putExtra(entry.getKey(), value.toString());
            }
        }
        com.byazt.hd.ix.st(this.ix, intent, new ix.st() { // from class: com.byazt.yfb.st.1
            @Override // com.byazt.hd.ix.st
            public void st() {
            }

            @Override // com.byazt.hd.ix.st
            public void st(Throwable th) {
            }
        });
        return true;
    }

    private Class ix(Class cls) {
        int i;
        com.byazt.wy.st l = l();
        if (l != null) {
            this.eb.put("video_is_auto_play", Boolean.valueOf(l.k));
        }
        if (!TTVideoWebPageActivity.class.equals(cls)) {
            return cls;
        }
        if (l == null && !this.re) {
            return cls;
        }
        try {
            if (l != null) {
                i = (int) ((l.mi / l.eb) * 100.0f);
            } else {
                com.byazt.wy.st stVar = new com.byazt.wy.st();
                stVar.mi = 100L;
                stVar.st = true;
                stVar.k = uh.x(this.l);
                this.eb.put("multi_process_data", stVar.st().toString());
                i = 100;
            }
        } catch (Throwable unused) {
        }
        if (this.l.sj() == 0) {
            return TTVideoScrollWebPageActivity.class;
        }
        if (this.l.sj() > 0 && i > this.l.sj()) {
            if (uh.x(this.l)) {
                return TTVideoScrollWebPageActivity.class;
            }
        }
        return cls;
    }

    public void st(String str) {
        this.m = str;
    }

    @Override // com.byazt.vma.st
    public boolean st(Map<String, Object> map) {
        if (this.l == null) {
            return false;
        }
        return st((Class) st());
    }
}
