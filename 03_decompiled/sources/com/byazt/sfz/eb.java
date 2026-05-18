package com.byazt.sfz;

import com.byazt.xn.ix;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 767, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {

    public interface st {
        void st(JSONObject jSONObject);
    }

    public static void st(com.byazt.rk.st stVar, st stVar2) {
        if (stVar == null) {
            if (stVar2 != null) {
                stVar2.st(null);
            }
        } else {
            st(stVar.l(), stVar.st(), stVar.ix(), stVar2);
        }
    }

    public static void st(String str, String str2, String str3, final st stVar) {
        JSONObject st2 = com.byazt.gx.mi.st().st(str2, str3);
        if (st2 == null) {
            com.byazt.xn.ix.st(str, str2, str3, new ix.InterfaceC0311ix() { // from class: com.byazt.sfz.eb.1
                @Override // com.byazt.xn.ix.InterfaceC0311ix
                public void st(JSONObject jSONObject) {
                    st stVar2 = st.this;
                    if (stVar2 != null) {
                        stVar2.st(jSONObject);
                    }
                }

                @Override // com.byazt.xn.ix.InterfaceC0311ix
                public void st() {
                    st stVar2 = st.this;
                    if (stVar2 != null) {
                        stVar2.st(null);
                    }
                }
            });
        } else if (stVar != null) {
            stVar.st(st2);
        }
    }
}
