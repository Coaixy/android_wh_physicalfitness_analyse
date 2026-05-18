package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.mo;
import com.amap.api.col.p0003nsl.pa;
import com.amap.api.maps.MapsInitializer;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class dc extends pa {
    protected boolean isPostFlag = true;

    @Override // com.amap.api.col.p0003nsl.pa
    public Map<String, String> getParams() {
        return null;
    }

    public byte[] makeHttpRequest() throws me {
        pb makeHttpRequestNeedHeader = makeHttpRequestNeedHeader();
        if (makeHttpRequestNeedHeader != null) {
            return makeHttpRequestNeedHeader.f3083a;
        }
        return null;
    }

    public pb makeHttpRequestNeedHeader() throws me {
        if (ac.f2456a != null && mo.a(ac.f2456a, dy.a()).f2985a != mo.c.SuccessCode) {
            return null;
        }
        setHttpProtocol(MapsInitializer.getProtocol() == 1 ? pa.c.HTTP : pa.c.HTTPS);
        oz.c();
        return this.isPostFlag ? ot.a(this) : oz.e(this);
    }

    public byte[] makeHttpRequestWithInterrupted() throws me {
        setDegradeAbility(pa.a.INTERRUPT_IO);
        return makeHttpRequest();
    }
}
