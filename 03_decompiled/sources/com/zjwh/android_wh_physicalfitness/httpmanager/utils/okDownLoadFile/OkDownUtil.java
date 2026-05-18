package com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.work.Data;
import com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class OkDownUtil implements LifecycleObserver {
    private Activity activity;
    private Call call;
    private OkDownUtilListener listener;

    public OkDownUtil(Activity activity, OkDownUtilListener okDownUtilListener) {
        this.activity = activity;
        this.listener = okDownUtilListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeFile$0(float f) {
        this.listener.fileSizeListener((int) (f / 1048576.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeFile$1(int i, float f) {
        this.listener.progress((int) ((i / f) * 100.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeFile$2() {
        this.listener.downComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeFile$3() {
        this.listener.fail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$writeFile$4() {
        this.listener.fail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeFile(File file, Response response) {
        FileOutputStream fileOutputStream;
        InputStream byteStream;
        InputStream inputStream = null;
        try {
            try {
                try {
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    byteStream = response.body().byteStream();
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (FileNotFoundException e) {
                        e = e;
                        fileOutputStream = null;
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                    final float contentLength = response.body().getContentLength();
                    this.activity.runOnUiThread(new Runnable() { // from class: kf0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OkDownUtil.this.lambda$writeFile$0(contentLength);
                        }
                    });
                    final int i = 0;
                    while (true) {
                        int read = byteStream.read(bArr);
                        if (read == -1) {
                            this.activity.runOnUiThread(new Runnable() { // from class: mf0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    OkDownUtil.this.lambda$writeFile$2();
                                }
                            });
                            byteStream.close();
                            fileOutputStream.close();
                            return;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                            i += read;
                            this.activity.runOnUiThread(new Runnable() { // from class: lf0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    OkDownUtil.this.lambda$writeFile$1(i, contentLength);
                                }
                            });
                        }
                    }
                } catch (FileNotFoundException e3) {
                    e = e3;
                    inputStream = byteStream;
                    e.printStackTrace();
                    this.activity.runOnUiThread(new Runnable() { // from class: nf0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OkDownUtil.this.lambda$writeFile$3();
                        }
                    });
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = byteStream;
                    e.printStackTrace();
                    this.activity.runOnUiThread(new Runnable() { // from class: of0
                        @Override // java.lang.Runnable
                        public final void run() {
                            OkDownUtil.this.lambda$writeFile$4();
                        }
                    });
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = byteStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (FileNotFoundException e6) {
                e = e6;
                fileOutputStream = null;
            } catch (IOException e7) {
                e = e7;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
    }

    public void cancel() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    public OkDownUtil downLoadFile(String str, final File file) {
        Call newCall = new OkHttpClient().newCall(new Request.Builder().url(str).build());
        this.call = newCall;
        newCall.enqueue(new Callback() { // from class: com.zjwh.android_wh_physicalfitness.httpmanager.utils.okDownLoadFile.OkDownUtil.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                iOException.printStackTrace();
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                OkDownUtil.this.writeFile(file, response);
            }
        });
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onPause() {
        cancel();
    }
}
