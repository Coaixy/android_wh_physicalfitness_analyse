package com.igexin.push.core.a.b;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class g extends a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f6073a = "ReceivedAction";

    @Override // com.igexin.push.core.a.b.a
    public final boolean a(Object obj, JSONObject jSONObject) {
        try {
            if (jSONObject.has("action") && jSONObject.getString("action").equals(com.igexin.push.core.b.F)) {
                String string = jSONObject.getString("id");
                com.igexin.c.a.c.a.a("ReceivedAction received, cmd id :".concat(String.valueOf(string)), new Object[0]);
                try {
                    com.igexin.push.core.e.e.a().a(Long.parseLong(string), false);
                    com.igexin.push.core.a.b.d();
                    com.igexin.push.core.a.b.g();
                } catch (NumberFormatException e) {
                    com.igexin.c.a.c.a.a("ReceivedAction|" + e.toString(), new Object[0]);
                }
            }
            return true;
        } catch (Exception e2) {
            com.igexin.c.a.c.a.a(e2);
            com.igexin.c.a.c.a.a("ReceivedAction|" + e2.toString(), new Object[0]);
            return true;
        }
    }
}
