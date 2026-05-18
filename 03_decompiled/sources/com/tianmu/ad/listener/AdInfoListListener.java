package com.tianmu.ad.listener;

import com.tianmu.ad.base.BaseAdListener;
import com.tianmu.c.b.b.b;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface AdInfoListListener<T extends b> extends BaseAdListener<T> {
    void onAdReceive(List<T> list);
}
