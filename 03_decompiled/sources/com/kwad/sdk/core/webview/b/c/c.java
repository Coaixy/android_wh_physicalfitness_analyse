package com.kwad.sdk.core.webview.b.c;

import com.obs.services.internal.utils.Mimetypes;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static final List<String> bbY;

    static {
        ArrayList arrayList = new ArrayList();
        bbY = arrayList;
        arrayList.add("application/x-javascript");
        arrayList.add("image/jpeg");
        arrayList.add("image/tiff");
        arrayList.add("text/css");
        arrayList.add(Mimetypes.MIMETYPE_HTML);
        arrayList.add("image/gif");
        arrayList.add("image/png");
        arrayList.add("application/javascript");
        arrayList.add("video/mp4");
        arrayList.add("audio/mpeg");
        arrayList.add("application/json");
        arrayList.add(PictureMimeType.MIME_TYPE_WEBP);
        arrayList.add("image/apng");
        arrayList.add("image/svg+xml");
        arrayList.add(Mimetypes.MIMETYPE_OCTET_STREAM);
    }

    public static boolean fS(String str) {
        return bbY.contains(str);
    }
}
