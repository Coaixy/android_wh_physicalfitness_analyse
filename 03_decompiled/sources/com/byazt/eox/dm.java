package com.byazt.eox;

import com.tencent.smtt.sdk.TbsListener;
import java.util.LinkedHashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 295, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm<K, T> extends LinkedHashMap<K, T> {
    public int st;

    public dm() {
        this(4, 4);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, T> entry) {
        return size() > this.st;
    }

    public void st(int i) {
        this.st = i;
    }

    public dm(int i, int i2) {
        this(i, i2, true);
    }

    public dm(int i, int i2, boolean z) {
        super(i, 0.75f, z);
        st(i2);
    }
}
