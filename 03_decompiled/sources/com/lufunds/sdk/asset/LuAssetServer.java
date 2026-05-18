package com.lufunds.sdk.asset;

import android.content.Context;
import android.view.ViewGroup;
import com.lufunds.sdk.asset.impl.AuthorizeCallBack;
import com.lufunds.sdk.asset.impl.AuthorizeEncryptDataCallBack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LuAssetServer {
    public static final String ASSET_SERVER_ENV_PRD = "prd";
    public static final String ASSET_SERVER_ENV_STG = "stg";
    private static LuAssetServer instance;

    static {
        System.loadLibrary("nllvm1748336872893");
        instance = new LuAssetServer();
    }

    public static LuAssetServer getInstance() {
        return instance;
    }

    public native void exitLogin();

    public native void goH5Controller(Object obj, String str);

    public native void initAsset(Context context, LuConfigInfo luConfigInfo, AuthorizeEncryptDataCallBack authorizeEncryptDataCallBack);

    public native void loadAssetView(Object obj, ViewGroup viewGroup, String str, AuthorizeCallBack authorizeCallBack);
}
