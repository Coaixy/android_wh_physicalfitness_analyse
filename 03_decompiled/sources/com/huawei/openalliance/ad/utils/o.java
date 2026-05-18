package com.huawei.openalliance.ad.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.huawei.hms.ads.fh;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class o {
    private static final String B = "ProviderUtil";
    private static final String C = "result";
    public static final String Code = "com.huawei.hms.contentprovider";
    public static final String I = "dc_shared";
    private static final int S = -1;
    public static final String V = "com.huawei.hms.ads.dc.shared";
    public static final String Z = "content://com.huawei.hms.contentprovider/com.huawei.hms.ads.dc.shared/dc_shared";

    public static int Code(Context context) {
        if (context == null) {
            return -1;
        }
        Cursor cursor = null;
        try {
            cursor = z.V(context, Uri.parse(Z));
            if (cursor != null && cursor.moveToFirst()) {
                fh.V(B, "cursor is valid");
                return cursor.getInt(cursor.getColumnIndexOrThrow("result"));
            }
        } finally {
            try {
                return -1;
            } finally {
            }
        }
        return -1;
    }
}
