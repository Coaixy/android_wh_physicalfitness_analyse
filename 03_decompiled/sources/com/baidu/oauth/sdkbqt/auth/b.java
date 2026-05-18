package com.baidu.oauth.sdkbqt.auth;

import android.os.AsyncTask;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class b extends AsyncTask<String, Void, Long> {

    /* renamed from: a, reason: collision with root package name */
    private a f3667a;

    public interface a {
        void a(long j);
    }

    public b(a aVar) {
        this.f3667a = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long doInBackground(String... strArr) {
        try {
            URLConnection openConnection = new URL(strArr[0]).openConnection();
            openConnection.setConnectTimeout(3000);
            openConnection.connect();
            return Long.valueOf(openConnection.getDate() / 1000);
        } catch (Exception e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
            return 0L;
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Long l) {
        a aVar = this.f3667a;
        if (aVar != null) {
            aVar.a(l.longValue());
        }
    }
}
