package com.kwad.sdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.bytedance.pangle.LocalBroadcastManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class af {
    private static af bol;
    private static final Object mLock = new Object();
    private final Context boh;
    private final HashMap<BroadcastReceiver, ArrayList<b>> boi = new HashMap<>();
    private final HashMap<String, ArrayList<b>> boj = new HashMap<>();
    private final ArrayList<a> bok = new ArrayList<>();
    private final Handler iS;

    public static final class a {
        final ArrayList<b> bon;
        final Intent intent;

        public a(Intent intent, ArrayList<b> arrayList) {
            this.intent = intent;
            this.bon = arrayList;
        }
    }

    public static final class b {
        final BroadcastReceiver boo;
        boolean bop;
        boolean boq;
        final IntentFilter filter;

        public b(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.filter = intentFilter;
            this.boo = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.boo);
            sb.append(" filter=");
            sb.append(this.filter);
            if (this.boq) {
                sb.append(" DEAD");
            }
            sb.append(com.alipay.sdk.util.f.d);
            return sb.toString();
        }
    }

    private af(Context context) {
        this.boh = context;
        this.iS = new Handler(context.getMainLooper()) { // from class: com.kwad.sdk.utils.af.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    af.this.UI();
                }
            }
        };
    }

    public static af di(Context context) {
        af afVar;
        synchronized (mLock) {
            try {
                if (bol == null) {
                    bol = new af(context.getApplicationContext());
                }
                afVar = bol;
            } catch (Throwable th) {
                throw th;
            }
        }
        return afVar;
    }

    public final void UI() {
        int size;
        a[] aVarArr;
        while (true) {
            synchronized (this.boi) {
                try {
                    size = this.bok.size();
                    if (size <= 0) {
                        return;
                    }
                    aVarArr = new a[size];
                    this.bok.toArray(aVarArr);
                    this.bok.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                a aVar = aVarArr[i];
                int size2 = aVar.bon.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    b bVar = aVar.bon.get(i2);
                    if (!bVar.boq) {
                        bVar.boo.onReceive(this.boh, aVar.intent);
                    }
                }
            }
        }
    }

    public final void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.boi) {
            try {
                b bVar = new b(intentFilter, broadcastReceiver);
                ArrayList<b> arrayList = this.boi.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.boi.put(broadcastReceiver, arrayList);
                }
                arrayList.add(bVar);
                for (int i = 0; i < intentFilter.countActions(); i++) {
                    String action = intentFilter.getAction(i);
                    ArrayList<b> arrayList2 = this.boj.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.boj.put(action, arrayList2);
                    }
                    arrayList2.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean i(Intent intent) {
        int i;
        String str;
        ArrayList arrayList;
        ArrayList<b> arrayList2;
        String str2;
        boolean z;
        synchronized (this.boi) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.boh.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z2 = true;
                boolean z3 = (intent.getFlags() & 8) != 0;
                if (z3) {
                    StringBuilder sb = new StringBuilder("Resolving type ");
                    sb.append(resolveTypeIfNeeded);
                    sb.append(" scheme ");
                    sb.append(scheme);
                    sb.append(" of intent ");
                    sb.append(intent);
                }
                ArrayList<b> arrayList3 = this.boj.get(intent.getAction());
                if (arrayList3 != null) {
                    if (z3) {
                        new StringBuilder("Action list: ").append(arrayList3);
                    }
                    ArrayList arrayList4 = null;
                    int i2 = 0;
                    while (i2 < arrayList3.size()) {
                        b bVar = arrayList3.get(i2);
                        if (z3) {
                            new StringBuilder("Matching against filter ").append(bVar.filter);
                        }
                        if (bVar.bop) {
                            i = i2;
                            arrayList2 = arrayList3;
                            str = action;
                            str2 = resolveTypeIfNeeded;
                            arrayList = arrayList4;
                            z = z2;
                        } else {
                            IntentFilter intentFilter = bVar.filter;
                            String str3 = action;
                            String str4 = resolveTypeIfNeeded;
                            i = i2;
                            str = action;
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            str2 = resolveTypeIfNeeded;
                            z = z2;
                            int match = intentFilter.match(str3, str4, scheme, data, categories, LocalBroadcastManager.TAG);
                            if (match >= 0) {
                                if (z3) {
                                    new StringBuilder("  Filter matched!  match=0x").append(Integer.toHexString(match));
                                }
                                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                                arrayList4.add(bVar);
                                bVar.bop = z;
                                i2 = i + 1;
                                z2 = z;
                                action = str;
                                arrayList3 = arrayList2;
                                resolveTypeIfNeeded = str2;
                            } else if (z3) {
                                new StringBuilder("  Filter did not match: ").append(match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : com.huawei.openalliance.ad.constant.x.cy);
                            }
                        }
                        arrayList4 = arrayList;
                        i2 = i + 1;
                        z2 = z;
                        action = str;
                        arrayList3 = arrayList2;
                        resolveTypeIfNeeded = str2;
                    }
                    ArrayList arrayList5 = arrayList4;
                    boolean z4 = z2;
                    if (arrayList5 != null) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            ((b) arrayList5.get(i3)).bop = false;
                        }
                        this.bok.add(new a(intent, arrayList5));
                        if (!this.iS.hasMessages(z4 ? 1 : 0)) {
                            this.iS.sendEmptyMessage(z4 ? 1 : 0);
                        }
                        return z4;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        synchronized (this.boi) {
            try {
                ArrayList<b> remove = this.boi.remove(broadcastReceiver);
                if (remove == null) {
                    return;
                }
                for (int size = remove.size() - 1; size >= 0; size--) {
                    b bVar = remove.get(size);
                    bVar.boq = true;
                    for (int i = 0; i < bVar.filter.countActions(); i++) {
                        String action = bVar.filter.getAction(i);
                        ArrayList<b> arrayList = this.boj.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                b bVar2 = arrayList.get(size2);
                                if (bVar2.boo == broadcastReceiver) {
                                    bVar2.boq = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.boj.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
