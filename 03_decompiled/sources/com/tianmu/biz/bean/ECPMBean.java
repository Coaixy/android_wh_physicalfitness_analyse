package com.tianmu.biz.bean;

import com.tianmu.c.j.c;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ECPMBean {

    /* renamed from: a, reason: collision with root package name */
    private int f10367a;
    private int b;
    private int c;

    public ECPMBean(Map<String, c> map, List<String> list, int i) {
        this.f10367a = i;
        if (list.size() <= 1 || map.size() <= 1) {
            return;
        }
        try {
            int o = map.get(list.get(0)).o();
            this.b = new BigDecimal(i).multiply(BigDecimal.valueOf(o / (map.get(list.get(1)).o() + o))).intValue();
            this.c = this.f10367a - getAdSettlementPrice1();
        } catch (Exception unused) {
        }
    }

    public int getAdSettlementPrice1() {
        if (this.b <= 0) {
            this.b = 0;
        }
        return this.b;
    }

    public int getAdSettlementPrice2() {
        if (this.c <= 0) {
            this.c = 0;
        }
        return this.c;
    }

    public int getPrice() {
        return this.f10367a;
    }
}
