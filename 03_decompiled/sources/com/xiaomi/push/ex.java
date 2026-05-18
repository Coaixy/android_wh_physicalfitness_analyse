package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ex {

    /* renamed from: a, reason: collision with root package name */
    private XmlPullParser f12192a;

    public ex() {
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            this.f12192a = newPullParser;
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    public fp a(byte[] bArr, fb fbVar) {
        String name;
        String str;
        this.f12192a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f12192a.next();
        int eventType = this.f12192a.getEventType();
        String name2 = this.f12192a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name2.equals("message")) {
            return fx.a(this.f12192a);
        }
        if (name2.equals("iq")) {
            return fx.a(this.f12192a, fbVar);
        }
        if (name2.equals("presence")) {
            return fx.m523a(this.f12192a);
        }
        if (this.f12192a.getName().equals("stream")) {
            return null;
        }
        if (this.f12192a.getName().equals("error")) {
            throw new fj(fx.m524a(this.f12192a));
        }
        if (this.f12192a.getName().equals("warning")) {
            this.f12192a.next();
            name = this.f12192a.getName();
            str = "multi-login";
        } else {
            name = this.f12192a.getName();
            str = "bind";
        }
        name.equals(str);
        return null;
    }
}
