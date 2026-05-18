package com.hihonor.adsdk.common.video.g.h.e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheWriter;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Predicate;
import com.hihonor.adsdk.common.f.a0;
import com.hihonor.adsdk.common.video.g.h.e.b;
import com.obs.services.internal.utils.Mimetypes;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b implements d {
    private static final String hnadse = "GoogleDataSource";
    private static final String hnadsf = "User-Agent";
    private static final String hnadsg = "android.resource";
    private static int hnadsh = 8000;
    private static int hnadsi = 8000;
    private final Context hnadsa;
    private final Map<String, String> hnadsb;
    private CacheWriter hnadsc;
    private final com.hihonor.adsdk.common.video.g.h.c hnadsd;

    private b(Context context, Map<String, String> map, com.hihonor.adsdk.common.video.g.h.c cVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, hnadse, new Object[0]);
        this.hnadsa = context.getApplicationContext();
        this.hnadsb = map;
        this.hnadsd = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DataSource hnadsa(RawResourceDataSource rawResourceDataSource) {
        return rawResourceDataSource;
    }

    public static void hnadsa(int i, int i2) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "setHttpConfig", new Object[0]);
        hnadsi = i;
        hnadsh = i2;
    }

    public static d hnadsa(Context context, @Nullable Map<String, String> map) {
        return new b(context, map, null);
    }

    public static d hnadsa(Context context, @Nullable Map<String, String> map, com.hihonor.adsdk.common.video.g.h.c cVar) {
        return new b(context, map, cVar);
    }

    @Override // com.hihonor.adsdk.common.video.g.h.e.d
    public MediaSource hnadsa(Cache cache, String str, Map<String, String> map, boolean z, @Nullable String str2) {
        String str3;
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getDataSource", new Object[0]);
        try {
            Uri parse = Uri.parse(str);
            MediaItem fromUri = MediaItem.fromUri(parse);
            Map<String, String> map2 = this.hnadsb;
            if (map2 == null || !map2.containsKey("User-Agent")) {
                str3 = null;
            } else {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getDataSource,userAgent", new Object[0]);
                str3 = this.hnadsb.get("User-Agent");
            }
            if (hnadsg.equals(parse.getScheme())) {
                DataSpec dataSpec = new DataSpec(parse);
                final RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.hnadsa);
                try {
                    rawResourceDataSource.open(dataSpec);
                } catch (RawResourceDataSource.RawResourceDataSourceException e) {
                    com.hihonor.adsdk.common.b.b.hnadsb(hnadse, "getDataSource,RawResourceDataSourceException: " + e.getMessage(), new Object[0]);
                }
                return new ProgressiveMediaSource.Factory(new DataSource.Factory() { // from class: xh1
                    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
                    public final DataSource createDataSource() {
                        DataSource hnadsa;
                        hnadsa = b.hnadsa(RawResourceDataSource.this);
                        return hnadsa;
                    }
                }).createMediaSource(fromUri);
            }
            return new ProgressiveMediaSource.Factory(hnadsa(cache, z, map, str3)).createMediaSource(fromUri);
        } catch (Exception e2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadse, "getDataSource,exception: " + e2.getMessage(), new Object[0]);
            return null;
        }
    }

    @Override // com.hihonor.adsdk.common.video.g.h.e.d
    public void hnadsa(final Cache cache, final String str, final Map<String, String> map) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "doPreCacheVideo", new Object[0]);
        a0.hnadsb(new Runnable() { // from class: gh1
            @Override // java.lang.Runnable
            public final void run() {
                b.this.hnadsa(cache, map, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(Cache cache, Map map, final String str) {
        String str2;
        try {
            if (cache == null) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadse, "doPreCacheVideo,cache is null,return", new Object[0]);
                return;
            }
            Map<String, String> map2 = this.hnadsb;
            if (map2 == null || !map2.containsKey("User-Agent")) {
                str2 = null;
            } else {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "doPreCacheVideo,userAgent", new Object[0]);
                str2 = this.hnadsb.get("User-Agent");
            }
            CacheDataSource.Factory factory = new CacheDataSource.Factory();
            factory.setCache(cache).setFlags(2).setUpstreamDataSourceFactory(hnadsa(this.hnadsa, (Map<String, String>) map, str2));
            this.hnadsc = new CacheWriter(factory.createDataSource(), new DataSpec(Uri.parse(str), 0L, -1L), null, new CacheWriter.ProgressListener() { // from class: pf1
                @Override // com.google.android.exoplayer2.upstream.cache.CacheWriter.ProgressListener
                public final void onProgress(long j, long j2, long j3) {
                    b.this.hnadsa(str, j, j2, j3);
                }
            });
            com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "doPreCacheVideo,cache", new Object[0]);
            this.hnadsc.cache();
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadse, "doPreCacheVideo,exception: " + e.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(String str, long j, long j2, long j3) {
        if (j == j2) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "onCacheFinish", new Object[0]);
            com.hihonor.adsdk.common.video.g.h.c cVar = this.hnadsd;
            if (cVar != null) {
                cVar.hnadsa(str);
            }
        }
    }

    @Override // com.hihonor.adsdk.common.video.g.h.e.d
    public void hnadsa() {
        if (this.hnadsc != null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "cancelPreCacheVideo", new Object[0]);
            try {
                this.hnadsc.cancel();
            } catch (Exception e) {
                com.hihonor.adsdk.common.b.b.hnadsb(hnadse, "cancelPreCacheVideo,exception: " + e.getMessage(), new Object[0]);
            }
        }
    }

    private DataSource.Factory hnadsa(Cache cache, boolean z, Map<String, String> map, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getCacheDataSourceFactory", new Object[0]);
        DataSource.Factory hnadsa = hnadsa(this.hnadsa, map, str);
        if (!z || cache == null) {
            return hnadsa;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getCacheDataSourceFactory,setCache", new Object[0]);
        return new CacheDataSource.Factory().setCache(cache).setFlags(2).setUpstreamDataSourceFactory(hnadsa);
    }

    private DataSource.Factory hnadsa(Context context, Map<String, String> map, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getDefaultHttpDataSourceFactory", new Object[0]);
        if (TextUtils.isEmpty(str)) {
            str = Util.getUserAgent(context, hnadse);
        }
        DefaultHttpDataSource.Factory transferListener = new DefaultHttpDataSource.Factory().setUserAgent(str).setConnectTimeoutMs(hnadsi).setReadTimeoutMs(hnadsh).setContentTypePredicate(new Predicate() { // from class: ph1
            @Override // com.google.common.base.Predicate
            public final boolean apply(Object obj) {
                boolean hnadsa;
                hnadsa = b.hnadsa((String) obj);
                return hnadsa;
            }
        }).setTransferListener(new DefaultBandwidthMeter.Builder(this.hnadsa).build());
        Map<String, String> map2 = this.hnadsb;
        if (map2 != null && map2.size() > 0) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getDefaultHttpDataSourceFactory,property", new Object[0]);
            if (map == null) {
                map = new HashMap<>();
            }
            map.putAll(this.hnadsb);
            transferListener.setDefaultRequestProperties(map);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "getDefaultHttpDataSourceFactory,new DefaultDataSource.Factory", new Object[0]);
        return new DefaultDataSource.Factory(context, transferListener).setTransferListener(new DefaultBandwidthMeter.Builder(context).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean hnadsa(String str) {
        if (TextUtils.isEmpty(str)) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadse, "handle content type input is empty", new Object[0]);
            return true;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "handle content type input = " + str, new Object[0]);
        return !str.startsWith(Mimetypes.MIMETYPE_HTML);
    }
}
