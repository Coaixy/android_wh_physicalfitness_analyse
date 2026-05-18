package com.byazt.fvo;

import android.content.Context;
import android.location.Address;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1976, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements com.byazt.jt.ix {
    public Context ix;
    public String st = "sp_multi_ttmadnet_config";
    public final qj l = qj.st("sp_multi_ttmadnet_config", getContext());

    public st(Context context) {
        this.ix = context;
    }

    @Override // com.byazt.jt.ix
    public String eb() {
        return x.st();
    }

    @Override // com.byazt.jt.ix
    public Context getContext() {
        return this.ix;
    }

    @Override // com.byazt.jt.ix
    public String ix() {
        return "msdk";
    }

    @Override // com.byazt.jt.ix
    public int k() {
        return com.byazt.esl.ix.st();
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
    public int st() {
        return 4741;
    }

    @Override // com.byazt.jt.ix
    public Address st(Context context) {
        return null;
    }

    @Override // com.byazt.jt.ix
    public String st(Context context, String str, String str2) {
        return this.l.ix(str, str2);
    }

    @Override // com.byazt.jt.ix
    public void st(Context context, Map<String, ?> map) {
        if (map != null) {
            try {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        this.l.st(entry.getKey(), ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        this.l.st(entry.getKey(), ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        this.l.st(entry.getKey(), ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        this.l.st(entry.getKey(), ((Boolean) value).booleanValue());
                    } else if (value instanceof String) {
                        this.l.st(entry.getKey(), (String) value);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
