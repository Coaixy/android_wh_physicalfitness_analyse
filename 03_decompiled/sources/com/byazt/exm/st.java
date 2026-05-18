package com.byazt.exm;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public com.byazt.lr.l ix;
    public String l;
    public JSONObject st;

    @com.byazt.od.st(st = {0, 1, AdEventType.AD_INIT_FAIL, 230})
    /* renamed from: com.byazt.exm.st$st, reason: collision with other inner class name */
    public static class C0149st {
        public static st st(com.byazt.lr.l lVar, JSONObject jSONObject) {
            if (lVar == null || jSONObject == null) {
                return null;
            }
            String optString = jSONObject.optString("type");
            optString.hashCode();
            switch (optString) {
                case "stretch":
                    return new eb(lVar, jSONObject);
                case "ripple":
                    return new ix(lVar, jSONObject);
                case "rub_in":
                    return new l(lVar, jSONObject);
                case "shine":
                    return new k(lVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public st(com.byazt.lr.l lVar, JSONObject jSONObject) {
        this.st = jSONObject;
        this.ix = lVar;
        st();
    }

    public abstract void ix();

    public abstract void ix(Canvas canvas);

    public String k() {
        return this.l;
    }

    public abstract List<PropertyValuesHolder> l();

    public void st() {
        this.l = this.st.optString("type");
        ix();
    }

    public abstract void st(int i, int i2);

    public abstract void st(Canvas canvas);
}
