package com.baidu.passbqt.http;

import com.baidu.passbqt.NoProguard;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class HttpErrorException extends Exception implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    public int f3722a;

    public HttpErrorException() {
    }

    public HttpErrorException(int i, String str) {
        super(str);
        this.f3722a = i;
    }
}
