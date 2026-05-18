package com.kwad.components.core.request;

import com.ksad.json.annotation.KsJson;
import java.io.Serializable;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class InnerEcLocalLoginInfo extends com.kwad.sdk.core.response.a.a implements Serializable {
    private static final long serialVersionUID = -695874749919913665L;
    public long expire;
    public String serviceToken;
    public String sid;
    public long userId;
}
