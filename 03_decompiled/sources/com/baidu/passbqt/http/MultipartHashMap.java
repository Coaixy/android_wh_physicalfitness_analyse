package com.baidu.passbqt.http;

import com.baidu.passbqt.NoProguard;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class MultipartHashMap extends HttpHashMap implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    public FileWrapper f3728a;

    public static class FileWrapper {

        /* renamed from: a, reason: collision with root package name */
        public String f3729a;
        public String b;
        public String c;
        public InputStream d;

        public FileWrapper(String str, InputStream inputStream, String str2, String str3) {
            this.f3729a = str;
            this.d = inputStream;
            this.b = str2;
            this.c = str3;
        }

        public String a() {
            String str = this.b;
            return str != null ? str : "nofilename";
        }
    }

    public void a(String str, InputStream inputStream, String str2, String str3) {
        this.f3728a = new FileWrapper(str, inputStream, str2, str3);
    }
}
