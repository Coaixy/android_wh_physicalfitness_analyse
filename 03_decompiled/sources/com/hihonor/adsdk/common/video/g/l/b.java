package com.hihonor.adsdk.common.video.g.l;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static final String hnadsa = "StorageUtils";
    private static final String hnadsb = "video-cache";

    private static File hnadsa(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getCacheDirectory, NullPointerException: " + e.getMessage(), new Object[0]);
            str = "";
        }
        File hnadsa2 = (z && "mounted".equals(str)) ? hnadsa(context) : null;
        if (hnadsa2 == null) {
            hnadsa2 = context.getCacheDir();
        }
        if (hnadsa2 != null) {
            return hnadsa2;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "Can't define system cache directory! '" + str2 + "%s' will be used.", new Object[0]);
        return new File(str2);
    }

    public static File hnadsb(Context context) {
        return new File(hnadsa(context, true), hnadsb);
    }

    private static File hnadsa(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "Unable to create external cache directory", new Object[0]);
        return null;
    }
}
