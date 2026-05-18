package com.mob.tools.network;

import com.igexin.push.g.s;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class StringPart extends HTTPPart {

    /* renamed from: a, reason: collision with root package name */
    private StringBuilder f7059a = new StringBuilder();

    public StringPart append(String str) {
        this.f7059a.append(str);
        return this;
    }

    @Override // com.mob.tools.network.HTTPPart
    public InputStream getInputStream() throws Throwable {
        return new ByteArrayInputStream(this.f7059a.toString().getBytes(s.b));
    }

    @Override // com.mob.tools.network.HTTPPart
    public long length() throws Throwable {
        return this.f7059a.toString().getBytes(s.b).length;
    }

    public String toString() {
        return this.f7059a.toString();
    }
}
