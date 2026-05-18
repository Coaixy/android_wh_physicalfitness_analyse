package com.byazt.hh;

import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public interface st {
    Set<String> getAdnKeySet();

    Map<String, Map<String, Object>> getAdnStatusMap();

    boolean getAndUpdateInitStatus(String str);

    l getDexPluginStrategy(String str);
}
