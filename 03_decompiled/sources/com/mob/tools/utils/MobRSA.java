package com.mob.tools.utils;

import cn.fly.tools.utils.FlyRSA;
import com.mob.tools.proguard.PublicMemberKeeper;
import java.math.BigInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MobRSA implements PublicMemberKeeper {

    /* renamed from: a, reason: collision with root package name */
    private final FlyRSA f7078a;

    public MobRSA(int i) {
        this.f7078a = new FlyRSA(i);
    }

    public byte[] encode(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        return this.f7078a.encode(bArr, bigInteger, bigInteger2);
    }
}
