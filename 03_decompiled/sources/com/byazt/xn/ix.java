package com.byazt.xn;

import android.text.TextUtils;
import com.byazt.gx.mi;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.x;
import com.byazt.iv.uh;
import com.byazt.tmb.a;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 937, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {

    /* renamed from: com.byazt.xn.ix$ix, reason: collision with other inner class name */
    public interface InterfaceC0311ix {
        void st();

        void st(JSONObject jSONObject);
    }

    public interface st {
        void st(int i, String str);

        void st(JSONObject jSONObject);
    }

    public static void st(com.byazt.rk.st stVar, InterfaceC0311ix interfaceC0311ix) {
        if (stVar != null) {
            st(stVar.l(), stVar.st(), stVar.ix(), interfaceC0311ix);
        } else if (interfaceC0311ix != null) {
            interfaceC0311ix.st();
        }
    }

    public static void st(String str, final String str2, final String str3, final InterfaceC0311ix interfaceC0311ix) {
        if (TextUtils.isEmpty(str)) {
            if (interfaceC0311ix != null) {
                interfaceC0311ix.st();
            }
        } else {
            com.byazt.rf.l l = eb.st().ix().l();
            l.st(str);
            l.st(new com.byazt.ng.st() { // from class: com.byazt.xn.ix.1
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (ixVar == null) {
                        return;
                    }
                    if (!ixVar.lg()) {
                        InterfaceC0311ix interfaceC0311ix2 = interfaceC0311ix;
                        if (interfaceC0311ix2 != null) {
                            interfaceC0311ix2.st();
                            return;
                        }
                        return;
                    }
                    String eb = ixVar.eb();
                    mi.st().st(str2, str3, eb);
                    if (interfaceC0311ix != null) {
                        try {
                            interfaceC0311ix.st(new JSONObject(eb));
                        } catch (JSONException e) {
                            ax.st(e);
                            interfaceC0311ix.st();
                        }
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    InterfaceC0311ix interfaceC0311ix2 = interfaceC0311ix;
                    if (interfaceC0311ix2 != null) {
                        interfaceC0311ix2.st();
                    }
                }
            });
        }
    }

    public static void st(zw zwVar, JSONObject jSONObject, final com.byazt.ww.k kVar, com.byazt.cy.ix ixVar) {
        if (kVar == null) {
            return;
        }
        if (zwVar != null) {
            try {
                if (!TextUtils.isEmpty(zwVar.oe())) {
                    int v = uh.v(zwVar);
                    com.byazt.cy.ix tf = zwVar.tf();
                    if (tf != null) {
                        ixVar = tf;
                    }
                    rt rtVar = new rt();
                    rtVar.k = 2;
                    if (a.re(zwVar) != null) {
                        rtVar.re = 2;
                    }
                    JSONObject we = zwVar.we();
                    JSONObject jSONObject2 = new JSONObject();
                    if (we != null) {
                        try {
                            Iterator<String> keys = we.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                jSONObject2.put(next, we.opt(next));
                            }
                        } catch (JSONException e) {
                            ax.st(e);
                        }
                    }
                    if (jSONObject != null) {
                        Iterator<String> keys2 = jSONObject.keys();
                        while (keys2.hasNext()) {
                            String next2 = keys2.next();
                            jSONObject2.put(next2, jSONObject.opt(next2));
                        }
                    }
                    rtVar.sl = jSONObject2;
                    jf.st().st(ixVar, rtVar, v, new x.ix() { // from class: com.byazt.xn.ix.2
                        @Override // com.byazt.hv.x.ix
                        public void st(int i, String str, com.byazt.tmb.ix ixVar2) {
                            com.byazt.ww.k.this.st(false, null, false);
                            ixVar2.st(i);
                            com.byazt.tmb.ix.st(ixVar2);
                        }

                        @Override // com.byazt.hv.x.ix
                        public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar2) {
                            if (stVar.ix() != null && !stVar.ix().isEmpty()) {
                                com.byazt.ww.k.this.st(true, stVar.ix(), false);
                                return;
                            }
                            com.byazt.ww.k.this.st(false, null, false);
                            ixVar2.st(-3);
                            com.byazt.tmb.ix.st(ixVar2);
                        }
                    });
                    return;
                }
            } catch (Exception e2) {
                ax.l("PageNetUtils", "get ads error", e2);
                return;
            }
        }
        kVar.st(false, null, false);
    }

    public static void st(String str, final st stVar) {
        com.byazt.rf.l l = eb.st().ix().l();
        l.st(str);
        l.st(new com.byazt.ng.st() { // from class: com.byazt.xn.ix.3
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar == null || !ixVar.lg()) {
                    st stVar2 = st.this;
                    if (stVar2 == null || ixVar == null) {
                        return;
                    }
                    stVar2.st(ixVar.ix(), ixVar.l());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(ixVar.eb());
                    st stVar3 = st.this;
                    if (stVar3 != null) {
                        stVar3.st(jSONObject);
                    }
                } catch (JSONException e) {
                    ax.st(e);
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                st stVar2 = st.this;
                if (stVar2 != null) {
                    stVar2.st(601, iOException.getMessage());
                }
            }
        });
    }
}
