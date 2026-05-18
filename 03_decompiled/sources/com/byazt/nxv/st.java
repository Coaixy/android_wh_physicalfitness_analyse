package com.byazt.nxv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.ad.ix;
import com.byazt.ad.m;
import com.byazt.ad.v;
import com.byazt.eb.k;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.id.mi;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2199, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends m implements ix {
    public static volatile st ix;
    public AtomicBoolean st = new AtomicBoolean(false);

    private st() {
    }

    public static void eb() {
        l().k();
    }

    public static st l() {
        if (ix == null) {
            synchronized (st.class) {
                try {
                    if (ix == null) {
                        ix = new st();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        try {
            AtomicBoolean atomicBoolean = this.st;
            if (atomicBoolean == null || atomicBoolean.getAndSet(true)) {
                return;
            }
            st(jf.getContext());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.byazt.ad.m
    public JSONObject ix(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("business_name", "common");
            jSONObject.put("business_type", 2);
            jSONObject.put("general_params", new JSONObject());
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public void k() {
        mi.ix(new lg("pity_splopt") { // from class: com.byazt.nxv.st.1
            @Override // java.lang.Runnable
            public void run() {
                st.this.re();
            }
        });
    }

    @Override // com.byazt.ad.m
    public void st(int i, com.byazt.ad.lg lgVar) {
        if (dm.iy().oj()) {
            try {
                Field[] declaredFields = lgVar.l().getClass().getDeclaredFields();
                for (int i2 = 0; i2 < declaredFields.length; i2++) {
                    declaredFields[i2].setAccessible(true);
                    declaredFields[i2].get(lgVar.l());
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.byazt.ad.ix
    public String ix() {
        return "splash";
    }

    @Override // com.byazt.ad.m
    public boolean st() {
        return v.l();
    }

    @Override // com.byazt.ad.ix
    public String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if ("spl_load_strategy".equalsIgnoreCase(str)) {
            return k.st().i();
        }
        return com.byazt.zx.k.st(ix()).get(str, "");
    }

    @Override // com.byazt.ad.ix
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("spl_load_strategy".equalsIgnoreCase(str)) {
            k.st().e(str2);
        } else {
            com.byazt.zx.k.st(ix()).put(str, str2);
        }
    }
}
