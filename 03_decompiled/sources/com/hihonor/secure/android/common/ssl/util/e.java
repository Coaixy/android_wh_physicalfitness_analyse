package com.hihonor.secure.android.common.ssl.util;

import android.content.Context;
import android.os.AsyncTask;
import com.hihonor.secure.android.common.ssl.SSFSecureX509SingleInstance;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e extends AsyncTask<Context, Integer, InputStream> {
    private static final String TAG = "e";

    public InputStream a(Context... contextArr) {
        InputStream inputStream;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            inputStream = BksUtil.getBksFromTss(contextArr[0]);
        } catch (Exception e) {
            g.e(TAG, "doInBackground: exception : " + e.getMessage());
            inputStream = null;
        }
        g.b(TAG, "doInBackground: get bks from core tss cost : " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        return inputStream;
    }

    public void b(InputStream inputStream) {
        String str = TAG;
        g.b(str, "onPostExecute: current thread name is : " + Thread.currentThread().getName());
        if (inputStream == null) {
            g.e(str, "get bks from tss error");
        } else {
            SSFSecureX509SingleInstance.updateBks(inputStream);
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        g.b(TAG, "onPreExecute: current thread name is : " + Thread.currentThread().getName());
    }

    @Override // android.os.AsyncTask
    public InputStream doInBackground(Context... contextArr) {
        return a(contextArr);
    }

    public void a(Integer... numArr) {
        g.c(TAG, "onProgressUpdate: current thread name is : " + Thread.currentThread().getName());
    }
}
