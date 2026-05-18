package com.byazt.dq;

import defpackage.ss1;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi implements lg {
    @Override // com.byazt.dq.lg
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public Number st(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 3) {
            return null;
        }
        Number st = st(objArr[0]);
        int st2 = st(objArr[1], 0);
        boolean st3 = st(objArr[2], false);
        if (st == null) {
            return null;
        }
        return st(st, st2, st3);
    }

    public Number st(Number number, int i, boolean z) {
        if (number == null) {
            return null;
        }
        int max = Math.max(i, 0);
        BigDecimal valueOf = BigDecimal.valueOf(number.doubleValue());
        BigDecimal scale = z ? valueOf.setScale(max, RoundingMode.HALF_UP) : valueOf.setScale(max, RoundingMode.DOWN);
        return (max == 0 || ss1.OooO00o(scale).scale() <= 0) ? Long.valueOf(scale.longValue()) : Double.valueOf(scale.doubleValue());
    }

    private Number st(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    private int st(Object obj, int i) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    private boolean st(Object obj, boolean z) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return obj instanceof String ? Boolean.parseBoolean((String) obj) : z;
    }
}
