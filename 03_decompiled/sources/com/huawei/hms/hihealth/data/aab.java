package com.huawei.hms.hihealth.data;

import android.os.Parcelable;
import com.huawei.hms.health.aabq;
import com.huawei.hms.health.aabv;
import com.huawei.hms.health.aabw;
import com.huawei.hms.health.aaby;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aab extends aabq {
    public static final Parcelable.Creator<aab> CREATOR = new aabq.aab(aab.class);

    @aaby(id = 1)
    private List<String> aab;

    @aaby(id = 2)
    private int aaba;

    @aaby(id = 3)
    private int aabb;
    private String aabc;

    @aabw
    public aab(@aabv(id = 1) List<String> list, @aabv(id = 2) int i, @aabv(id = 3) int i2) {
        this.aab = list;
        this.aaba = i;
        this.aabb = i2;
    }

    public int aab() {
        return this.aabb;
    }

    public List<String> aaba() {
        return this.aab;
    }

    public int aabb() {
        return this.aaba;
    }

    public String toString() {
        StringBuilder aab = com.huawei.hms.health.aab.aab("BgLimitPolicy{interfaceNames=");
        aab.append(this.aab);
        aab.append(", limitTime=");
        aab.append(this.aaba);
        aab.append(", autoUnbindTime=");
        aab.append(this.aabb);
        aab.append(", whiteAppIds='");
        aab.append(this.aabc);
        aab.append('\'');
        aab.append('}');
        return aab.toString();
    }
}
