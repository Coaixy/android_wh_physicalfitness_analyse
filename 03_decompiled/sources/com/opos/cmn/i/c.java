package com.opos.cmn.i;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    public static final boolean a(Context context, Uri uri) {
        try {
            ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(uri);
            r0 = acquireContentProviderClient != null;
            if (acquireContentProviderClient != null) {
                acquireContentProviderClient.release();
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("", "check provider", e);
        }
        return r0;
    }
}
