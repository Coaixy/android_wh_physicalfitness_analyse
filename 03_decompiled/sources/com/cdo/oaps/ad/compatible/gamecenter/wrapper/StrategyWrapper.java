package com.cdo.oaps.ad.compatible.gamecenter.wrapper;

import com.cdo.oaps.ad.ag;
import com.cdo.oaps.ad.wrapper.IDWrapper;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class StrategyWrapper extends IDWrapper {

    /* renamed from: a, reason: collision with root package name */
    final String f3965a;

    public StrategyWrapper(Map<String, Object> map) {
        super(map);
        this.f3965a = "tab";
    }

    public static StrategyWrapper wrapper(Map<String, Object> map) {
        return new StrategyWrapper(map);
    }

    public int getTab() {
        try {
            return getInt("tab");
        } catch (ag | NumberFormatException unused) {
            return -1;
        }
    }

    public StrategyWrapper setTab(int i) {
        return (StrategyWrapper) set("tab", Integer.valueOf(i));
    }
}
