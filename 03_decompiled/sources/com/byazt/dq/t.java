package com.byazt.dq;

import com.alibaba.idst.nui.FileUtil;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t implements lg {
    @Override // com.byazt.dq.lg
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public Number st(JSONObject jSONObject, Object[] objArr) {
        Object obj;
        if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null) {
            return null;
        }
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            String trim = ((String) obj).trim();
            if (!trim.equalsIgnoreCase("true") && !trim.equalsIgnoreCase("false")) {
                return trim.contains(FileUtil.FILE_EXTENSION_SEPARATOR) ? Double.valueOf(Double.parseDouble(trim)) : Long.valueOf(Long.parseLong(trim));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
