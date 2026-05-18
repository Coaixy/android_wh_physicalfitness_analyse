package com.opos.mobad.model.b;

import com.opos.mobad.provider.ad.AdEntity;
import java.io.IOException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface a<K> {
    com.opos.mobad.model.c.d a(AdEntity adEntity) throws IOException;

    AdEntity a(List<K> list, com.opos.mobad.model.c.d dVar, int i) throws IOException;
}
