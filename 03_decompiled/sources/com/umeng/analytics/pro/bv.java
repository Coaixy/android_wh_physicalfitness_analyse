package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.cc;
import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface bv<T extends bv<?, ?>, F extends cc> extends Serializable {
    void clear();

    bv<T, F> deepCopy();

    F fieldForId(int i);

    void read(cu cuVar) throws cb;

    void write(cu cuVar) throws cb;
}
