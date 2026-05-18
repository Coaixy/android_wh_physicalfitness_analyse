package com.byazt.jr;

import android.text.TextUtils;
import com.byazt.us.ek;
import com.bykv.vk.component.ttvideo.DataLoaderHelper;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 1054, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.us.st {
    public long st;
    public String ix = "tt_video_reward_full";
    public String l = "tt_video_brand";
    public String k = "tt_video_splash";
    public String eb = "tt_video_default";
    public String re = null;
    public String mi = null;
    public String dm = null;
    public String lg = null;
    public String m = null;
    public String v = null;

    @Override // com.byazt.us.st
    public void clearCache() {
    }

    @Override // com.byazt.us.st
    public String getBrandCacheDir() {
        if (this.dm == null) {
            this.dm = this.v + File.separator + this.l;
            File file = new File(this.dm);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.dm;
    }

    @Override // com.byazt.us.st
    public long getCachedSize(ek ekVar) {
        return this.st;
    }

    @Override // com.byazt.us.st
    public String getOtherCacheDir() {
        if (this.m == null) {
            this.m = this.v + File.separator + this.eb;
            File file = new File(this.m);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.m;
    }

    @Override // com.byazt.us.st
    public String getRewardFullCacheDir() {
        if (this.mi == null) {
            this.mi = this.v + File.separator + this.ix;
            File file = new File(this.mi);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.mi;
    }

    @Override // com.byazt.us.st
    public String getSplashCacheDir() {
        if (this.lg == null) {
            this.lg = this.v + File.separator + this.k;
            File file = new File(this.lg);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.lg;
    }

    @Override // com.byazt.us.st
    public boolean isVideoCached(ek ekVar) {
        DataLoaderHelper.DataLoaderCacheInfo cacheInfoByFilePath = TTVideoEngine.getCacheInfoByFilePath(ekVar.getFileNameKey(), ekVar.getCacheParentDir());
        if (cacheInfoByFilePath != null) {
            boolean isPreloadAll = ekVar.isPreloadAll();
            this.st = cacheInfoByFilePath.mCacheSizeFromZero;
            int pitayaCacheSize = ekVar.getPitayaCacheSize() > 0 ? ekVar.getPitayaCacheSize() : ekVar.getPreloadSize();
            if (isPreloadAll) {
                pitayaCacheSize = (int) ekVar.getVideoSize();
            }
            if (cacheInfoByFilePath.mCacheSizeFromZero >= pitayaCacheSize) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.us.st
    public void setRootDir(String str) {
        if (!TextUtils.isEmpty(this.v) && !this.v.equals(str)) {
            this.re = null;
            this.mi = null;
            this.dm = null;
            this.lg = null;
            this.m = null;
        }
        this.v = str;
    }
}
