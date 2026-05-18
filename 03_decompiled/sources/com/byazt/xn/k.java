package com.byazt.xn;

import android.content.Context;
import android.location.Address;
import com.byazt.hv.f;
import com.byazt.hv.z;
import com.byazt.iv.vr;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 937, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements com.byazt.jt.ix {
    public Context l;
    public String st = "sp_multi_ttadnet_config";
    public com.byazt.yk.l ix = vr.st("sp_multi_ttadnet_config");

    public k(Context context) {
        this.l = context;
    }

    @Override // com.byazt.jt.ix
    public String eb() {
        return f.l();
    }

    @Override // com.byazt.jt.ix
    public Context getContext() {
        return this.l;
    }

    @Override // com.byazt.jt.ix
    public String ix() {
        return "openadsdk";
    }

    @Override // com.byazt.jt.ix
    public int k() {
        return z.k;
    }

    @Override // com.byazt.jt.ix
    public String l() {
        return "android";
    }

    @Override // com.byazt.jt.ix
    public String[] re() {
        return new String[]{"tnc3-bjlgy.zijieapi.com", "tnc3-alisc1.zijieapi.com", "tnc3-aliec2.zijieapi.com"};
    }

    @Override // com.byazt.jt.ix
    public Address st(Context context) {
        return null;
    }

    @Override // com.byazt.jt.ix
    public int st() {
        return Integer.parseInt("1371");
    }

    @Override // com.byazt.jt.ix
    public String st(Context context, String str, String str2) {
        return this.ix.get(str, str2);
    }

    @Override // com.byazt.jt.ix
    public void st(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        this.ix.put(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        this.ix.put(entry.getKey(), ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        this.ix.put(entry.getKey(), ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        this.ix.put(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        this.ix.put(entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
