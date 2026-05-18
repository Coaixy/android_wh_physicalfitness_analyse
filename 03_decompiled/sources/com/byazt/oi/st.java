package com.byazt.oi;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.byazt.brl.dm;
import com.byazt.gnl.eb;
import com.byazt.gnl.st;
import com.byazt.gx.m;
import com.byazt.hd.ax;
import com.byazt.lr.l;
import com.byazt.pvb.e;
import com.byazt.pvb.ek;
import com.byazt.pvb.f;
import com.byazt.ya.LottieAnimationView;
import com.byazt.ya.g;
import com.byazt.ya.jf;
import com.byazt.ya.k;
import com.byazt.ya.lg;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.cdo.oaps.ad.OapsKey;
import com.kuaishou.weapon.p0.t;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 19, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public boolean od;
    public View qk;

    @com.byazt.od.st(st = {0, 1, 19, 528})
    /* renamed from: com.byazt.oi.st$5, reason: invalid class name */
    public class AnonymousClass5 implements k {
        public AnonymousClass5() {
        }

        @Override // com.byazt.ya.k
        public Bitmap st(final lg lgVar) {
            final String str;
            if (lgVar == null) {
                return null;
            }
            String ax = lgVar.ax();
            String t = lgVar.t();
            String k = lgVar.k();
            if (!TextUtils.isEmpty(k) && k.startsWith("${") && "image:".equals(ax)) {
                str = com.byazt.zt.ix.st(k, st.this.k);
            } else if (!TextUtils.isEmpty(ax) && TextUtils.isEmpty(t)) {
                str = com.byazt.zt.ix.st(ax, st.this.k);
            } else if (!TextUtils.isEmpty(t) && TextUtils.isEmpty(ax)) {
                str = com.byazt.zt.ix.st(t, st.this.k);
            } else if (TextUtils.isEmpty(t) || TextUtils.isEmpty(ax)) {
                str = null;
            } else {
                str = com.byazt.zt.ix.st(ax, st.this.k) + com.byazt.zt.ix.st(t, st.this.k);
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Bitmap bitmap = ((ix) st.this).wd.get(str);
            if (bitmap != null) {
                return bitmap;
            }
            Integer num = ((ix) st.this).hu.get(str);
            if (num == null || num.intValue() == 2) {
                ((ix) st.this).hu.put(str, 1);
            } else if (num.intValue() == 1) {
                return null;
            }
            eb.st().ix().st(st.this.lg, str, new st.InterfaceC0162st() { // from class: com.byazt.oi.st.5.1
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(Bitmap bitmap2) {
                    if (bitmap2 == null) {
                        ((ix) st.this).hu.put(str, 2);
                        return;
                    }
                    final Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, lgVar.st(), lgVar.ix(), false);
                    ((ix) st.this).wd.put(str, createScaledBitmap);
                    ((ix) st.this).hu.remove(str);
                    dm.st(new Runnable() { // from class: com.byazt.oi.st.5.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ((UgenLottieView) st.this.eb).st(lgVar.sl(), createScaledBitmap);
                        }
                    });
                }
            });
            return ((ix) st.this).wd.get(str);
        }
    }

    @com.byazt.od.st(st = {0, 1, 19, 230})
    /* renamed from: com.byazt.oi.st$st, reason: collision with other inner class name */
    public static class C0242st implements com.byazt.xk.ix {
        public int eb;
        public final LottieAnimationView.ix ix;
        public int k;
        public final Map<String, com.byazt.dn.lg> l = new ConcurrentHashMap();
        public final WeakReference<l> st;

        public C0242st(l lVar, LottieAnimationView.ix ixVar) {
            this.st = new WeakReference<>(lVar);
            this.ix = ixVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
        @Override // com.byazt.xk.ix
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void st(android.view.MotionEvent r4, java.lang.String r5, com.byazt.ya.lg r6, java.lang.String r7, org.json.JSONArray r8, int r9, java.lang.String r10, final com.byazt.xk.st r11, boolean r12) {
            /*
                Method dump skipped, instructions count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.oi.st.C0242st.st(android.view.MotionEvent, java.lang.String, com.byazt.ya.lg, java.lang.String, org.json.JSONArray, int, java.lang.String, com.byazt.xk.st, boolean):void");
        }
    }

    public st(Context context) {
        super(context);
        this.od = false;
    }

    private void s() {
        e eVar = new e();
        eVar.st(21);
        eVar.st(this);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            jSONObject.put("uttieUrl", ((ix) this).st);
            eVar.st(jSONObject);
            this.el.st(eVar, this, this);
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.oi.ix
    public void dm() {
        T t = this.eb;
        if (t == 0 || ((UgenLottieView) t).getVisibility() != 0) {
            return;
        }
        ((UgenLottieView) this.eb).setImageAssetDelegate(new AnonymousClass5());
        ((UgenLottieView) this.eb).st();
        s();
    }

    @Override // com.byazt.oi.ix, com.byazt.lr.l
    /* renamed from: mi */
    public UgenLottieView st() {
        LottieAnimationView.ix ixVar = new LottieAnimationView.ix() { // from class: com.byazt.oi.st.1
            @Override // com.byazt.ya.LottieAnimationView.ix
            public void st(String str, JSONArray jSONArray) {
                e eVar = new e();
                eVar.st(1);
                eVar.st(st.this);
                if (jSONArray != null && jSONArray.length() > 0) {
                    st.this.st(eVar, jSONArray);
                }
                if (st.this.el == null || TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("lottieEvent", true);
                    jSONObject.put("uttieUrl", ((ix) st.this).st);
                    if (TextUtils.equals("CSJCLOSE", str)) {
                        jSONObject.put("type", "close");
                    } else if (TextUtils.equals("clickEvent", str)) {
                        jSONObject.put("type", "clickEvent");
                    }
                    eVar.st(jSONObject);
                    f fVar = st.this.el;
                    st stVar = st.this;
                    fVar.st(eVar, stVar, stVar);
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        };
        UgenLottieView st = super.st();
        st.setTextDelegate(new g(st) { // from class: com.byazt.oi.st.2
            @Override // com.byazt.ya.g
            public String st(String str) {
                return com.byazt.zt.ix.st(str, st.this.k);
            }
        });
        st.setViewDelegate(new jf() { // from class: com.byazt.oi.st.3
            @Override // com.byazt.ya.jf
            public View st(String str, Map<String, Object> map) {
                if (!"view:".equals(str) || map == null || map.isEmpty()) {
                    return null;
                }
                if (!st.this.od) {
                    st.this.od = true;
                    st.this.st(map);
                }
                return st.this.qk;
            }
        });
        st.setLottieClicklistener(ixVar);
        st.setLottieAnimListener(new LottieAnimationView.st() { // from class: com.byazt.oi.st.4
            @Override // com.byazt.ya.LottieAnimationView.st
            public void ix(Map<String, Object> map) {
                st.this.st(map, 20);
            }

            @Override // com.byazt.ya.LottieAnimationView.st
            public void st(Map<String, Object> map) {
                st.this.st(map, 19);
            }
        });
        st.setEventMonitorProxy(new C0242st(this, ixVar));
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Map<String, Object> map, int i) {
        e eVar = new e();
        eVar.st(i);
        eVar.st(this);
        if (map != null) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                st(eVar, (JSONArray) obj);
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lottieEvent", true);
            if (map != null) {
                Object obj2 = map.get("duration");
                if (obj2 instanceof Long) {
                    jSONObject.put("duration", obj2);
                    jSONObject.put("uttieUrl", ((ix) this).st);
                }
                Object obj3 = map.get(t.n);
                if (obj3 instanceof String) {
                    jSONObject.put("type", obj3);
                }
            }
            eVar.st(jSONObject);
            this.el.st(eVar, this, this);
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(e eVar, JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString(OapsKey.KEY_VERID);
                    if (!TextUtils.isEmpty(optString)) {
                        int optInt = optJSONObject.optInt(LiveConfigKey.HIGH, 0);
                        l st = st(eVar.st(), optString);
                        if (st != null) {
                            st.ix(optInt == 0 ? 0 : 8);
                            View lg = st.lg();
                            if (lg instanceof UgenLottieView) {
                                UgenLottieView ugenLottieView = (UgenLottieView) lg;
                                if (optInt == 0) {
                                    ugenLottieView.st();
                                    s();
                                } else {
                                    ugenLottieView.re();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private l st(l lVar, String str) {
        if (lVar == null) {
            return null;
        }
        while (lVar.ab() != null) {
            lVar = lVar.ab();
        }
        return lVar.k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Map<String, Object> map) {
        Object obj = map.get("ugen_url");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("ugen_md5");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("ugen_v");
        final String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("ugen_w");
        final int intValue = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
        Object obj5 = map.get("ugen_h");
        final int intValue2 = obj5 instanceof Integer ? ((Integer) obj5).intValue() : 0;
        if (intValue <= 0 || intValue2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        m.st(str, str2, new com.byazt.gx.l() { // from class: com.byazt.oi.st.6
            @Override // com.byazt.gx.l
            public void st() {
            }

            @Override // com.byazt.gx.l
            public void st(String str4) {
                try {
                    st.this.st(new JSONObject(str4), intValue, intValue2, str3);
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONObject jSONObject, int i, int i2, String str) {
        l<View> st;
        ek ekVar = new ek(this.ix);
        if (str.startsWith("2")) {
            st = ekVar.st(jSONObject);
            ekVar.ix(this.k);
        } else {
            st = str.startsWith("3") ? ekVar.st(jSONObject, this.k, (JSONObject) null) : null;
        }
        if (st != null) {
            this.qk = st.lg();
        }
    }
}
