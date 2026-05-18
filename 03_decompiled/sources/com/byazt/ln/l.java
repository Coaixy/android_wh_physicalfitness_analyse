package com.byazt.ln;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 402, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public JSONObject st;

    public l(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    public long eb() {
        JSONObject jSONObject = this.st;
        if (jSONObject == null) {
            return 1800L;
        }
        return jSONObject.optLong("notification_internal", 1800L);
    }

    public boolean ix() {
        JSONObject jSONObject = this.st;
        return jSONObject == null || jSONObject.optInt("enable_active_notification", 1) == 1;
    }

    public long k() {
        JSONObject jSONObject = this.st;
        if (jSONObject == null) {
            return 300L;
        }
        return jSONObject.optLong("uninstall_delay", 300L);
    }

    public boolean l() {
        JSONObject jSONObject = this.st;
        return jSONObject != null && jSONObject.optInt("enable_install_interface", 0) == 1;
    }

    public int mi() {
        JSONObject jSONObject = this.st;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_interface", 1);
    }

    public int re() {
        JSONObject jSONObject = this.st;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_notification", 1);
    }

    public boolean st() {
        JSONObject jSONObject = this.st;
        return jSONObject == null || jSONObject.optInt("enable_install_notification", 1) == 1;
    }
}
