package com.opos.cmn.biz.ststrategy.interfaces;

import com.opos.cmn.biz.ststrategy.UpdateParams;
import com.opos.cmn.biz.ststrategy.entity.STConfigEntity;
import com.opos.cmn.biz.ststrategy.listener.UpdateSTConfigListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface a {
    STConfigEntity a();

    void a(UpdateParams updateParams, UpdateSTConfigListener updateSTConfigListener);

    void a(String str, UpdateSTConfigListener updateSTConfigListener);
}
