package com.cdo.oaps.ad.wrapper;

import com.cdo.oaps.ad.ag;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SupportWrapper extends BaseWrapper {
    public SupportWrapper(Map<String, Object> map) {
        super(map);
    }

    public static SupportWrapper wrapper(Map<String, Object> map) {
        return new SupportWrapper(map);
    }

    public String getType() {
        try {
            return (String) get("tp");
        } catch (ag unused) {
            return "";
        }
    }

    public BaseWrapper setType(String str) {
        return (BaseWrapper) set("tp", str);
    }
}
