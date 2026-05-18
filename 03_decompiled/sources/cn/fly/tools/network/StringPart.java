package cn.fly.tools.network;

import com.igexin.push.g.s;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class StringPart extends HTTPPart {
    private StringBuilder sb = new StringBuilder();

    public StringPart append(String str) {
        this.sb.append(str);
        return this;
    }

    @Override // cn.fly.tools.network.HTTPPart
    public InputStream getInputStream() throws Throwable {
        return new ByteArrayInputStream(this.sb.toString().getBytes(s.b));
    }

    @Override // cn.fly.tools.network.HTTPPart
    public long length() throws Throwable {
        return this.sb.toString().getBytes(s.b).length;
    }

    public String toString() {
        return this.sb.toString();
    }
}
