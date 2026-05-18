package com.bykv.vk.component.ttvideo.utils;

import com.bykv.vk.component.ttvideo.player.Keep;
import java.net.URL;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class URLBuilder {
    private static final String TAG = "URLBuilder";

    public static final URL build(String str) {
        try {
            return new URL(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
