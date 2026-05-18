package com.zjwh.android_wh_physicalfitness.utils;

import android.util.Log;
import com.google.android.exoplayer2.database.StandaloneDatabaseProvider;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class VideoCache {
    private static final String TAG = "VideoCache";
    private static File media;
    private static StandaloneDatabaseProvider provider;
    private static SimpleCache simpleCache;

    public static void clear() {
        File file;
        StandaloneDatabaseProvider standaloneDatabaseProvider;
        try {
            if (simpleCache == null || (file = media) == null || (standaloneDatabaseProvider = provider) == null) {
                return;
            }
            SimpleCache.delete(file, standaloneDatabaseProvider);
            simpleCache = null;
        } catch (Exception e) {
            Log.e(TAG, "视频缓存清理失败", e);
        }
    }

    public static SimpleCache getInstance() {
        if (simpleCache == null) {
            try {
                LeastRecentlyUsedCacheEvictor leastRecentlyUsedCacheEvictor = new LeastRecentlyUsedCacheEvictor(104857600L);
                File file = new File(MyApplication.getMInstance().getExternalCacheDir(), "media");
                media = file;
                if (!file.exists() && !media.mkdirs()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("无法创建缓存目录: ");
                    sb.append(media.getAbsolutePath());
                }
                provider = new StandaloneDatabaseProvider(MyApplication.getMInstance());
                simpleCache = new SimpleCache(media, leastRecentlyUsedCacheEvictor, provider);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("视频缓存初始化成功: ");
                sb2.append(media.getAbsolutePath());
            } catch (Exception e) {
                Log.e(TAG, "视频缓存初始化失败", e);
                return null;
            }
        }
        return simpleCache;
    }
}
