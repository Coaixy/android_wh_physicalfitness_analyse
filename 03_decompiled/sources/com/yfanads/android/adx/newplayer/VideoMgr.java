package com.yfanads.android.adx.newplayer;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.yfanads.android.adx.newplayer.videocache.HttpProxyCacheServer;
import com.yfanads.android.adx.newplayer.videocache.ProxyCacheUtils;
import com.yfanads.android.adx.newplayer.videocache.file.FileNameGenerator;
import com.yfanads.android.utils.YFPlayerLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class VideoMgr {
    private static HttpProxyCacheServer mProxy;

    public static class MyFileNameGenerator implements FileNameGenerator {
        private static final int MAX_EXTENSION_LENGTH = 4;

        private MyFileNameGenerator() {
        }

        private String getExtension(String str) {
            int lastIndexOf = str.lastIndexOf(46);
            return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || lastIndexOf + 6 <= str.length()) ? "" : str.substring(lastIndexOf + 1);
        }

        @Override // com.yfanads.android.adx.newplayer.videocache.file.FileNameGenerator
        public String generate(String str) {
            try {
                String extension = getExtension(str);
                int lastIndexOf = str.lastIndexOf(46);
                if (str.length() > 18 && lastIndexOf > 18) {
                    return str.substring(lastIndexOf - 18);
                }
                String computeMD5 = ProxyCacheUtils.computeMD5(str);
                if (TextUtils.isEmpty(extension)) {
                    return computeMD5;
                }
                return computeMD5 + FileUtil.FILE_EXTENSION_SEPARATOR + extension;
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }
    }

    private VideoMgr() {
    }

    public static HttpProxyCacheServer getProxy() {
        return mProxy;
    }

    public static void init(Context context) {
        try {
            if (mProxy != null) {
                return;
            }
            mProxy = new HttpProxyCacheServer.Builder(context).maxCacheSize(536870912L).maxCacheFilesCount(50).fileNameGenerator(new MyFileNameGenerator()).build();
        } catch (Exception e) {
            e.printStackTrace();
            YFPlayerLog.error("VideoMgr init error: " + e.getMessage());
        }
    }
}
