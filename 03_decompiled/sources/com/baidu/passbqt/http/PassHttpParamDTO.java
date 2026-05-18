package com.baidu.passbqt.http;

import com.baidu.passbqt.NoProguard;
import com.obs.services.internal.ObsConstraint;
import java.net.HttpCookie;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PassHttpParamDTO implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    public String f3734a;
    public List<HttpCookie> b;
    public String c;
    public int e;
    public String i;
    public HttpHashMap d = new HttpHashMap();
    public boolean f = false;
    public ReqPriority g = ReqPriority.NORMAL;
    public HashMap<String, String> h = new HashMap<>(1);
    public int j = ObsConstraint.HTTPS_PORT_VALUE;
}
