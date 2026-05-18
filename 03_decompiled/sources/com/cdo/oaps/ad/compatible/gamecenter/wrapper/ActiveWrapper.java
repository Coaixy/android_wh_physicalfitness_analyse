package com.cdo.oaps.ad.compatible.gamecenter.wrapper;

import com.cdo.oaps.ad.OapsKey;
import com.cdo.oaps.ad.ag;
import com.cdo.oaps.ad.wrapper.IDWrapper;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ActiveWrapper extends IDWrapper {

    /* renamed from: a, reason: collision with root package name */
    final String f3964a;

    public ActiveWrapper(Map<String, Object> map) {
        super(map);
        this.f3964a = OapsKey.KEY_ACTIVE_CODE;
    }

    public static ActiveWrapper wrapper(Map<String, Object> map) {
        return new ActiveWrapper(map);
    }

    public int getActiveCode() {
        try {
            return getInt(OapsKey.KEY_ACTIVE_CODE);
        } catch (ag | NumberFormatException unused) {
            return -1;
        }
    }

    public ActiveWrapper setActiveCode(int i) {
        return (ActiveWrapper) set(OapsKey.KEY_ACTIVE_CODE, Integer.valueOf(i));
    }
}
