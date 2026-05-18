package com.byazt.yo;

import android.os.AsyncTask;
import com.byazt.id.m;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 440, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static Executor st = new k(0, 20, 3, TimeUnit.MILLISECONDS, new SynchronousQueue(), new m("PAsyncTask"));

    public AsyncTask<Params, Progress, Result> st(Params... paramsArr) {
        return executeOnExecutor(st, paramsArr);
    }
}
