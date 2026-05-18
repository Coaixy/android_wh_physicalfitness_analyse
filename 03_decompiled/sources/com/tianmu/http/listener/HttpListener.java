package com.tianmu.http.listener;

import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface HttpListener {
    void onRequestFailed(int i, String str);

    void onRequestFailed(int i, String str, String str2);

    void onRequestStart();

    void onRequestSuccess(String str);

    void onRequestSuccess(String str, Map<String, List<String>> map);

    void onRequestSuccess(String str, Map<String, List<String>> map, String str2);
}
