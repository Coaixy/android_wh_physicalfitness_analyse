package com.yfanads.android.adx.newplayer.videocache.sourcestorage;

import com.yfanads.android.adx.newplayer.videocache.SourceInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface SourceInfoStorage {
    SourceInfo get(String str);

    void put(String str, SourceInfo sourceInfo);

    void release();
}
