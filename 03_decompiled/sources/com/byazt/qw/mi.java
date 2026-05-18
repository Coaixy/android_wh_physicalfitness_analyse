package com.byazt.qw;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.aji.v;
import com.byazt.dm.st;
import com.byazt.dn.re;
import com.byazt.iv.by;
import com.byazt.pvb.ax;
import com.byazt.pvb.f;
import com.byazt.pvb.g;
import com.byazt.tmb.a;
import com.byazt.tmb.vz;
import com.byazt.tmb.x;
import com.byazt.tmb.zw;
import com.byazt.ty.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.hihonor.adsdk.base.c;
import com.huawei.openalliance.ad.constant.dd;
import com.huawei.openalliance.ad.constant.x;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 650, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends eb implements st {
    public com.byazt.md.ix i;
    public v jf;

    public mi(Context context, zw zwVar, ix ixVar, ViewGroup viewGroup) {
        super(context, zwVar, ixVar, viewGroup);
        if (ixVar != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            k.st(this.re, this.st, ixVar.by(), atomicBoolean);
            k.ix(this.re, this.st, ixVar.by(), atomicBoolean);
        }
    }

    private void ax() {
        ax axVar = new ax();
        HashMap hashMap = new HashMap();
        hashMap.put("shake_value", Integer.valueOf(this.mi.f()));
        hashMap.put("calculation_method", Integer.valueOf(this.mi.x()));
        hashMap.put("rotation_angle", Integer.valueOf(this.mi.g()));
        hashMap.put("calculation_method_twist", Integer.valueOf(this.mi.c()));
        hashMap.put("twist_config", this.mi.jf());
        hashMap.put("image_info", this.mi.ax());
        hashMap.put("cache_dir", this.mi.iy());
        hashMap.put("shake_interact_conf", this.mi.i());
        hashMap.put("twist_interact_conf", this.mi.p());
        axVar.st(hashMap);
        axVar.st(this.ix);
        axVar.st(this.k);
        axVar.ix(this.eb);
        this.st.st("ad", axVar);
    }

    @Override // com.byazt.qw.eb
    public com.byazt.lr.l eb() {
        com.byazt.lr.l<View> lVar = this.l;
        if (lVar == null) {
            return null;
        }
        return lVar.eb("VideoV3");
    }

    @Override // com.byazt.qw.eb
    public void ix(com.byazt.ty.mi miVar) {
        ax();
        this.st.st((f) this);
        this.st.st((g) this);
        vz mi = a.mi(this.re);
        try {
            if (mi != null) {
                this.l = this.st.st(this.k, this.eb, mi.eb());
            } else {
                this.l = this.st.st(this.k, this.eb, (JSONObject) null);
            }
            if (this.st.st()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("component_not_exist", new JSONArray((Collection) this.st.ix()));
                this.mi.vr().st(jSONObject);
                miVar.st(138, "ugen unknown component");
                return;
            }
            if (this.st.l()) {
                miVar.st(142, "ugen root disable");
                return;
            }
            if (this.l != null) {
                if (this.g == null) {
                    this.g = new com.byazt.ut.st(this.mi.eb());
                }
                this.g.st(this.st, this.l);
            }
            this.mi.vr().ix();
            this.mi.vr().l();
        } catch (NoClassDefFoundError unused) {
            if (miVar != null) {
                miVar.st(140, "ugen no class def found error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (miVar != null) {
                miVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, "ugen yoga so load fail");
            }
        } catch (Throwable unused3) {
            if (miVar != null) {
                miVar.st(141, "ugen other fail");
            }
        }
    }

    @Override // com.byazt.qw.eb
    public JSONObject m() {
        return this.mi.eb();
    }

    @Override // com.byazt.qw.eb, com.byazt.ez.k
    public void st(CharSequence charSequence, int i, int i2, boolean z) {
    }

    @Override // com.byazt.qw.eb
    public JSONObject st() {
        return this.mi.eb().optJSONObject("xTemplate");
    }

    @Override // com.byazt.qw.eb, com.byazt.pvb.f
    public void st(final com.byazt.lr.l lVar, final String str, final re.st stVar) {
        if (stVar == null) {
            return;
        }
        if (!TextUtils.equals(str, "shake") && !TextUtils.equals(str, x.cB)) {
            ix(lVar, str, stVar);
            return;
        }
        WeakReference<ViewGroup> weakReference = this.ax;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        by.st(this.ax, new com.byazt.rv.l() { // from class: com.byazt.qw.mi.1
            @Override // com.byazt.rv.l
            public void st() {
                WeakReference<ViewGroup> weakReference2 = mi.this.ax;
                if (weakReference2 == null || weakReference2.get() == null || !by.st(mi.this.ax.get())) {
                    return;
                }
                mi.this.ix(lVar, str, stVar);
            }
        });
    }

    private byte st(String str) {
        if (TextUtils.isEmpty(str)) {
            return (byte) 0;
        }
        str.hashCode();
        switch (str) {
            case "tap":
                return (byte) 1;
            case "shake":
                return (byte) 3;
            case "slide":
                return (byte) 2;
            case "twist":
                return (byte) 4;
            case "longTap":
                return (byte) 5;
            default:
                return (byte) 0;
        }
    }

    public void st(String str, Map<String, String> map) {
        if (this.l == null) {
            return;
        }
        re.st stVar = new re.st();
        stVar.st("custom");
        stVar.ix("emit");
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        hashMap.put("name", str);
        stVar.st(hashMap);
        st.C0145st.st(this.l, "jsb", stVar).st();
    }

    @Override // com.byazt.qw.st
    public void st(v vVar) {
        this.jf = vVar;
    }

    public void st(com.byazt.md.ix ixVar) {
        this.i = ixVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void ix(com.byazt.lr.l lVar, String str, re.st stVar) {
        char c;
        int i;
        CharSequence text;
        String ix = stVar.ix();
        if (com.byazt.md.st.st.contains(ix)) {
            com.byazt.md.st.st(this.jf, this.i, this.re, this.ix, ix, stVar, this.iy, lVar);
            return;
        }
        if ("uchain".equals(ix)) {
            HashMap hashMap = new HashMap();
            hashMap.put("material_meta", this.re);
            hashMap.put("context", this.ix);
            com.byazt.cg.st.st(this.re, (HashMap<String, Object>) hashMap, stVar);
            return;
        }
        ix.hashCode();
        switch (ix.hashCode()) {
            case -1822902106:
                if (ix.equals("openAppPermission")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1657551782:
                if (ix.equals("openCommonUrl")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -511324706:
                if (ix.equals("openPrivacy")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -87658418:
                if (ix.equals("resumeVideo")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -55818203:
                if (ix.equals("pauseVideo")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3532159:
                if (ix.equals(dd.F)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 94756344:
                if (ix.equals("close")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 293548143:
                if (ix.equals("openAppFunction")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 804386914:
                if (ix.equals("videoControl")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 951590323:
                if (ix.equals("convert")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1151744482:
                if (ix.equals("muteVideo")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1237425033:
                if (ix.equals("openAppPolicy")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1671642405:
                if (ix.equals("dislike")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                i = 10;
                break;
            case 1:
                i = 13;
                break;
            case 2:
                i = 7;
                break;
            case 3:
                v vVar = this.jf;
                if (vVar != null) {
                    vVar.st(3);
                    return;
                }
                return;
            case 4:
                v vVar2 = this.jf;
                if (vVar2 != null) {
                    vVar2.st(2);
                    return;
                }
                return;
            case 5:
                i = 6;
                break;
            case 6:
                i = 8;
                break;
            case 7:
                i = 12;
                break;
            case '\b':
                i = 4;
                break;
            case '\t':
                i = 2;
                break;
            case '\n':
                i = 5;
                break;
            case 11:
                i = 9;
                break;
            case '\f':
                i = 3;
                break;
            default:
                i = 0;
                break;
        }
        x.st st = new x.st().k(this.t.iy()).l(this.t.f()).ix(this.t.q()).st(this.t.g()).st(lVar.wy()).ix(this.t.ek()).st(this.t.e()).st(st(str));
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.equals(str, "shake") || TextUtils.equals(str, com.huawei.openalliance.ad.constant.x.cB)) {
            try {
                jSONObject.put("convertActionType", 1);
            } catch (Throwable unused) {
            }
        }
        try {
            String st2 = com.byazt.zt.ix.st(stVar.l().getOrDefault("webUrl", ""), m());
            String st3 = com.byazt.zt.ix.st(stVar.l().getOrDefault("webTitle", ""), m());
            jSONObject.put("openCommonWebUrl", st2);
            jSONObject.put("openCommonWebTitle", st3);
        } catch (JSONException unused2) {
        }
        View lg = lVar.lg();
        try {
            if ((lg instanceof TextView) && (text = ((TextView) lg).getText()) != null && text.toString().contains(c.g1.hnadsa)) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused3) {
        }
        st.st(jSONObject);
        com.byazt.tmb.x st4 = st.st();
        dm dmVar = this.lg;
        if (dmVar != null) {
            dmVar.st(lg, i, st4, -1);
        }
    }
}
