package com.opos.mobad.provider;

import android.content.Context;
import android.net.Uri;
import com.opos.process.bridge.server.ProcessBridgeProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MobAdGlobalProvider extends ProcessBridgeProvider {
    private static final String AUTHORITY_SUFFIX = "MobAdGlobalProvider";

    public static final native String getAuthority(Context context);

    public static native Uri getUri(Context context);

    @Override // com.opos.process.bridge.server.ProcessBridgeProvider, android.content.ContentProvider
    public native boolean onCreate();
}
