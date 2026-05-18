package com.hihonor.id.router;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f5163a = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final /* synthetic */ int c = 0;

    public static Bundle a(Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        Bundle bundle = new Bundle();
        bundle.putInt("routeFlags", i);
        bundle.putParcelable("routeServiceIntent", intent);
        ConcurrentHashMap concurrentHashMap = b;
        IBinder iBinder = (IBinder) concurrentHashMap.get(serviceConnection);
        if (iBinder == null) {
            iBinder = executor == null ? new a(serviceConnection) : new b(executor, serviceConnection);
        }
        bundle.putBinder("routeServiceConnection", iBinder);
        concurrentHashMap.put(serviceConnection, iBinder);
        return bundle;
    }

    public static Bundle a(ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = b;
        IBinder iBinder = (IBinder) concurrentHashMap.get(serviceConnection);
        if (iBinder == null) {
            Log.e("Decorator", "Trying to unbind non-existent ServiceConnection. ");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putBinder("routeServiceConnection", iBinder);
        concurrentHashMap.remove(serviceConnection);
        return bundle;
    }

    public static Intent a(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            Log.e("Decorator", "Invalid componentName in intent. ");
            return null;
        }
        Intent intent2 = new Intent(intent);
        intent2.putExtra("routePlugin", component.getPackageName());
        intent2.putExtra("routeActivity", component.getClassName());
        intent2.setComponent(new ComponentName("com.hihonor.id", "com.hihonor.id.router.RouterActivity"));
        return intent2;
    }

    public static Uri a(Uri uri) {
        String authority = uri.getAuthority();
        if (authority == null) {
            return null;
        }
        return uri.buildUpon().authority("com.hihonor.id.router.routercontentprovider").appendQueryParameter("routeAuthority", authority).build();
    }
}
