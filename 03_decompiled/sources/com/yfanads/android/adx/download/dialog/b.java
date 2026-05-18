package com.yfanads.android.adx.download.dialog;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.yfanads.android.adx.R;
import com.yfanads.android.adx.core.load.SPManager;
import com.yfanads.android.adx.core.model.NativeSourceNew;
import com.yfanads.android.adx.download.DownloaderMgr;
import com.yfanads.android.adx.download.dialog.b;
import com.yfanads.android.adx.service.d;
import com.yfanads.android.adx.thirdpart.filedownload.FileDownloader;
import com.yfanads.android.adx.webview.AdxWebViewActivity;
import com.yfanads.android.custom.view.CustomDialog;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class b {
    public CustomDialog b;
    public com.yfanads.android.adx.download.dialog.c c;
    public boolean d;
    public volatile boolean e;
    public String f;
    public String g;
    public final com.yfanads.android.adx.download.infs.b i;
    public int h = -1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f12485a = d.a();

    public class a implements CustomDialog.NewDialogBindData {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.yfanads.android.adx.model.a f12486a;

        public a(com.yfanads.android.adx.model.a aVar) {
            this.f12486a = aVar;
        }

        @Override // com.yfanads.android.custom.view.BaseDialogFragment.DialogBindData
        public final void bindViewData(View view) {
            b.this.a(new com.yfanads.android.adx.download.dialog.c(view), this.f12486a);
        }

        @Override // com.yfanads.android.custom.view.CustomDialog.NewDialogBindData
        public final void onConfigurationChanged(Context context, int i) {
            this.f12486a.a(context, i);
            CustomDialog customDialog = b.this.b;
            if (customDialog != null) {
                com.yfanads.android.adx.model.a aVar = this.f12486a;
                customDialog.adjustWindow(aVar.d, aVar.e);
            }
            com.yfanads.android.adx.download.dialog.c cVar = b.this.c;
            if (cVar != null) {
                cVar.a(this.f12486a);
            }
        }
    }

    /* renamed from: com.yfanads.android.adx.download.dialog.b$b, reason: collision with other inner class name */
    public interface InterfaceC1179b {
        void onDismiss();
    }

    public b(com.yfanads.android.adx.download.infs.b bVar) {
        this.i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, View view) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(this.f12485a, (Class<?>) AdxWebViewActivity.class);
        intent.putExtra("url", str);
        intent.setFlags(268435456);
        this.f12485a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, View view) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(this.f12485a, (Class<?>) AdxWebViewActivity.class);
        intent.putExtra("url", str);
        intent.setFlags(268435456);
        this.f12485a.startActivity(intent);
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    public final void a(com.yfanads.android.adx.download.dialog.c r14, com.yfanads.android.adx.model.a r15) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.download.dialog.b.a(com.yfanads.android.adx.download.dialog.c, com.yfanads.android.adx.model.a):void");
    }

    public static class c implements com.yfanads.android.adx.download.dialog.a {

        /* renamed from: a, reason: collision with root package name */
        public final SoftReference<b> f12487a;

        public c(b bVar) {
            this.f12487a = new SoftReference<>(bVar);
        }

        @Override // com.yfanads.android.adx.download.dialog.a
        public final void a() {
            if (this.f12487a.get() != null) {
                b bVar = this.f12487a.get();
                if (bVar.c == null || bVar.e) {
                    com.yfanads.android.adx.utils.a.a("completed not viewHolder is null or dismiss");
                    com.yfanads.android.adx.utils.b.c(TextUtils.isEmpty(bVar.g) ? com.yfanads.android.adx.utils.b.b(bVar.f) : bVar.g);
                    return;
                }
                com.yfanads.android.adx.download.infs.b bVar2 = bVar.i;
                if (bVar2 != null) {
                    bVar2.a(4, 5);
                }
                TextView textView = bVar.c.o;
                textView.setBackgroundResource(R.drawable.download_download_radius_bg);
                textView.setText(R.string.adx_install);
                com.yfanads.android.adx.utils.b.c(TextUtils.isEmpty(bVar.g) ? com.yfanads.android.adx.utils.b.b(bVar.f) : bVar.g);
                bVar.d = false;
            }
        }

        @Override // com.yfanads.android.adx.download.dialog.a
        public final void a(int i, int i2) {
            if (this.f12487a.get() != null) {
                b bVar = this.f12487a.get();
                if (bVar.c == null || bVar.e) {
                    return;
                }
                com.yfanads.android.adx.utils.a.a("soFarBytes " + i + " , " + i2 + " , ");
                bVar.c.q.setMax(i2);
                bVar.c.q.setProgress(i);
                bVar.d = true;
            }
        }

        @Override // com.yfanads.android.adx.download.dialog.a
        public final void a(boolean z) {
            if (this.f12487a.get() != null) {
                b bVar = this.f12487a.get();
                if (bVar.c == null || bVar.e) {
                    return;
                }
                if (z) {
                    bVar.c.o.setText(R.string.adx_downloading);
                } else {
                    bVar.c.o.setText(R.string.adx_continue);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, View view) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(this.f12485a, (Class<?>) AdxWebViewActivity.class);
        intent.putExtra("url", str);
        intent.setFlags(268435456);
        this.f12485a.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextView textView, View view) {
        boolean z;
        if (this.c == null) {
            return;
        }
        String b = TextUtils.isEmpty(this.g) ? com.yfanads.android.adx.utils.b.b(this.f) : this.g;
        int i = this.h;
        if (i == -1) {
            File file = new File(b);
            if (file.exists()) {
                file.delete();
            }
        } else {
            ConcurrentHashMap concurrentHashMap = DownloaderMgr.b;
            DownloaderMgr downloaderMgr = DownloaderMgr.b.f12483a;
            boolean z2 = this.d;
            String str = this.f;
            downloaderMgr.getClass();
            com.yfanads.android.adx.utils.a.a("clear download");
            if (TextUtils.isEmpty(b) || i == -1) {
                z = true;
            } else {
                if (z2) {
                    b = b + ".temp";
                }
                NotificationManager notificationManager = downloaderMgr.f12481a;
                if (notificationManager != null) {
                    notificationManager.cancel(i);
                }
                com.yfanads.android.adx.download.a aVar = (com.yfanads.android.adx.download.a) concurrentHashMap.get(str);
                if (aVar != null) {
                    long j = aVar.l;
                    long j2 = SPManager.getLong(d.b, "downloadSize");
                    if (j > 0 && j2 > 0) {
                        SPManager.saveLong(d.b, "downloadSize", j2 - j);
                        concurrentHashMap.remove(str);
                    }
                }
                z = FileDownloader.getImpl().clear(i, b);
            }
            if (z) {
                textView.setText(R.string.adx_download_now);
                this.d = false;
                textView.setBackgroundResource(R.drawable.download_download_radius_bg);
            }
        }
        textView.setText(R.string.adx_download_now);
        this.d = false;
        textView.setBackgroundResource(R.drawable.download_download_radius_bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(TextView textView, String str, String str2, long j, View view) {
        com.yfanads.android.adx.download.a aVar = null;
        if (textView.getText().equals(this.f12485a.getString(R.string.adx_download_now))) {
            textView.setBackgroundResource(0);
            textView.setText(R.string.adx_downloading);
            if (!TextUtils.isEmpty(this.f)) {
                com.yfanads.android.adx.download.infs.b bVar = this.i;
                if (bVar != null) {
                    bVar.a(3);
                }
                ConcurrentHashMap concurrentHashMap = DownloaderMgr.b;
                aVar = DownloaderMgr.b.f12483a.a(this.f, str, str2, j, new c(this));
            }
            this.g = aVar != null ? aVar.b : "";
            this.h = aVar != null ? aVar.f12484a : -1;
            return;
        }
        if (textView.getText().equals(this.f12485a.getString(R.string.adx_install))) {
            com.yfanads.android.adx.utils.b.c(TextUtils.isEmpty(this.g) ? com.yfanads.android.adx.utils.b.b(this.f) : this.g);
            this.b.dismissAllowingStateLoss();
            this.b = null;
            this.c = null;
            return;
        }
        if (textView.getText().equals(this.f12485a.getString(R.string.adx_downloading))) {
            ConcurrentHashMap concurrentHashMap2 = DownloaderMgr.b;
            DownloaderMgr.b.f12483a.a(this.h, this.f);
            textView.setText(R.string.adx_continue);
            return;
        }
        textView.setBackgroundResource(0);
        textView.setText(R.string.adx_downloading);
        if (!TextUtils.isEmpty(this.f)) {
            com.yfanads.android.adx.download.infs.b bVar2 = this.i;
            if (bVar2 != null) {
                bVar2.a(3);
            }
            ConcurrentHashMap concurrentHashMap3 = DownloaderMgr.b;
            aVar = DownloaderMgr.b.f12483a.a(this.f, str, str2, j, new c(this));
        }
        this.g = aVar != null ? aVar.b : "";
        this.h = aVar != null ? aVar.f12484a : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.b.dismissAllowingStateLoss();
        this.b = null;
        this.c = null;
    }

    public final void a(Activity activity, Bundle bundle, final InterfaceC1179b interfaceC1179b) {
        int i = activity.getResources().getConfiguration().orientation;
        NativeSourceNew nativeSourceNew = (NativeSourceNew) bundle.getParcelable("nativeSource");
        Context applicationContext = activity.getApplicationContext();
        int i2 = R.layout.dialog_software_download_layout;
        com.yfanads.android.adx.model.a aVar = new com.yfanads.android.adx.model.a(applicationContext, i2, nativeSourceNew, i);
        CustomDialog bindData = new CustomDialog.CustomDialogBuilder().setLayoutId(i2).setCloseId(R.id.im_close).setIsTablet(aVar.q).setSize(aVar.d, aVar.e).setGravity(80).build().bindData(new a(aVar));
        this.b = bindData;
        bindData.setCancelable(true);
        if (interfaceC1179b != null) {
            this.e = false;
            this.b.setDismiss(new CustomDialog.DialogDismiss() { // from class: ji1
                @Override // com.yfanads.android.custom.view.CustomDialog.DialogDismiss
                public final void onDismiss() {
                    b.this.a(interfaceC1179b);
                }
            });
        }
        this.b.show(activity.getFragmentManager(), "download");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InterfaceC1179b interfaceC1179b) {
        this.e = true;
        interfaceC1179b.onDismiss();
    }
}
