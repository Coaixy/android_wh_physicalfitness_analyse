package com.kwad.framework.filedownloader.a;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface b {
    Map<String, List<String>> BN();

    Map<String, List<String>> BO();

    void BP();

    void addHeader(String str, String str2);

    String bU(String str);

    void execute();

    InputStream getInputStream();

    int getResponseCode();
}
