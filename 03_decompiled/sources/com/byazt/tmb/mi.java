package com.byazt.tmb;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 167, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public List<String> ix;
    public String st;

    public mi(Map<String, Object> map) {
        this.st = "";
        this.ix = new ArrayList();
        try {
            this.st = (String) map.get("auto_test_param");
            String str = (String) map.get("auto_test_hosts");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            this.ix = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.ix.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public List<String> ix() {
        return this.ix;
    }

    public String st() {
        return this.st;
    }
}
