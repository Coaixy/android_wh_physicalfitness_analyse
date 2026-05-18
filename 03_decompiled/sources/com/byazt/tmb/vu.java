package com.byazt.tmb;

import android.os.Build;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 208})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class vu {
    public static int ix = 0;
    public static int l = 1;
    public static int st;

    public static void st(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("ugen_image_load_config")) == null) {
            return;
        }
        st = optJSONObject.optInt("api", 0);
        ix = optJSONObject.optInt("size_limit", 0);
        l = optJSONObject.optInt("zip_level", 1);
    }

    public static int st(int i, int i2) {
        if (st <= 0 || Build.VERSION.SDK_INT > st || i == 0 || i2 == 0) {
            return 1;
        }
        int i3 = ix;
        if (i >= i3 || i2 >= i3) {
            return Math.max(1, l);
        }
        return 1;
    }
}
