package com.kwad.sdk.service.a;

import android.content.Context;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface f {
    com.kwad.sdk.core.response.b.g Ah();

    String FA();

    JSONObject FB();

    JSONObject FC();

    Map<String, String> FD();

    boolean Ft();

    boolean Fu();

    boolean Fv();

    boolean Fw();

    String Fx();

    com.kwad.sdk.core.b Fy();

    List<AdTemplate> Fz();

    void a(String str, Map<String, String> map, String str2);

    String av(String str);

    boolean bj(AdTemplate adTemplate);

    String getApiVersion();

    int getApiVersionCode();

    String getAppId();

    String getAppName();

    Context getContext();

    String getSDKVersion();

    boolean tq();

    boolean ts();

    boolean tt();
}
