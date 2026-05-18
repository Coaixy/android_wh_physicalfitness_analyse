package com.baidu.mobads.sdk.internal;

import java.util.Comparator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ar implements Comparator<Map.Entry<String, Long>> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f3525a;

    public ar(aq aqVar) {
        this.f3525a = aqVar;
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
        return entry2.getValue().compareTo(entry.getValue());
    }
}
