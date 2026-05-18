package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.util.Log;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.Util;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CacheDataSourceFactory implements DataSource.Factory {
    private static final String TAG = "CacheDataSourceFactory";
    private final Context context;
    private final DataSource.Factory defaultDatasourceFactory;
    private final long maxFileSize;

    public CacheDataSourceFactory(Context context, long maxFileSize) {
        this.context = context;
        this.maxFileSize = maxFileSize;
        String userAgent = Util.getUserAgent(context, context.getString(R.string.app_name));
        new DefaultBandwidthMeter.Builder(context).build();
        this.defaultDatasourceFactory = new DefaultDataSourceFactory(context, userAgent);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public DataSource createDataSource() {
        try {
            SimpleCache videoCache = VideoCache.getInstance();
            return videoCache == null ? this.defaultDatasourceFactory.createDataSource() : new CacheDataSource(videoCache, this.defaultDatasourceFactory.createDataSource(), new FileDataSource(), new CacheDataSink(videoCache, this.maxFileSize), 3, null);
        } catch (Exception e) {
            Log.e(TAG, "创建 CacheDataSource 失败，使用默认数据源", e);
            return this.defaultDatasourceFactory.createDataSource();
        }
    }
}
