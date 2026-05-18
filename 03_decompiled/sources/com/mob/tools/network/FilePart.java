package com.mob.tools.network;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class FilePart extends HTTPPart {

    /* renamed from: a, reason: collision with root package name */
    private File f7049a;

    public File getFile() {
        return this.f7049a;
    }

    @Override // com.mob.tools.network.HTTPPart
    public InputStream getInputStream() throws Throwable {
        return new FileInputStream(this.f7049a);
    }

    @Override // com.mob.tools.network.HTTPPart
    public long length() throws Throwable {
        return this.f7049a.length();
    }

    public void setFile(File file) {
        this.f7049a = file;
    }

    public String toString() {
        return this.f7049a.toString();
    }

    public void setFile(String str) {
        this.f7049a = new File(str);
    }
}
