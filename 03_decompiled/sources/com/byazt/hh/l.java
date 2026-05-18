package com.byazt.hh;

import android.util.SparseArray;
import java.util.function.Function;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface l {
    String getAdnName();

    String getAdnVersion();

    String getAdnVersionListKey();

    String getClassName();

    Function<SparseArray<Object>, Object> getInitBridge();

    Function<SparseArray<Object>, Object> getManager();

    String getUnSupportVersion();

    void saveManager(Function<SparseArray<Object>, Object> function);

    void saveUnSupportVersion(String str);
}
