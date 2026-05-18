package com.byazt.bos;

import com.amap.api.services.core.AMapException;
import com.byazt.hrl.l;
import com.byazt.hrl.re;
import java.io.IOException;
import java.nio.ByteBuffer;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_OVER_PASSBY_MAX_COUNT_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st implements ix {
    @Override // com.byazt.bos.ix
    public re ix() throws IOException {
        return new l(st());
    }

    public abstract ByteBuffer st();
}
