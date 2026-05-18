package com.byazt.juy;

import android.app.Notification;
import com.byazt.bgw.IDownloadFileUriProvider;
import com.byazt.bgw.IDownloadListener;
import com.byazt.bgw.by;
import com.byazt.bgw.dw;
import com.byazt.bgw.wy;
import com.byazt.yon.DownloadInfo;
import com.byazt.yon.DownloadTask;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface t {
    boolean ax(int i);

    DownloadInfo dm(int i);

    boolean e(int i);

    long eb(int i);

    List<DownloadInfo> eb(String str);

    boolean eb();

    void ek(int i);

    wy f(int i);

    DownloadInfo ix(String str, String str2);

    List<DownloadInfo> ix(String str);

    void ix(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z);

    void ix(int i, List<com.byazt.yon.ix> list);

    void ix(int i, boolean z);

    void ix(DownloadInfo downloadInfo);

    void ix(DownloadTask downloadTask);

    void ix(List<String> list);

    boolean ix();

    boolean ix(int i);

    dw iy(int i);

    List<DownloadInfo> k();

    List<DownloadInfo> k(String str);

    void k(int i);

    List<DownloadInfo> l(String str);

    void l(int i);

    void l(int i, boolean z);

    boolean l();

    boolean l(DownloadInfo downloadInfo);

    List<com.byazt.yon.ix> lg(int i);

    void m(int i);

    boolean mi();

    boolean mi(int i);

    IDownloadFileUriProvider q(int i);

    int re(int i);

    void re();

    boolean sl(int i);

    int st(String str, String str2);

    List<DownloadInfo> st(String str);

    void st();

    void st(int i);

    void st(int i, int i2);

    void st(int i, int i2, int i3, int i4);

    void st(int i, int i2, int i3, long j);

    void st(int i, int i2, long j);

    void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z);

    void st(int i, int i2, IDownloadListener iDownloadListener, com.byazt.oqj.re reVar, boolean z, boolean z2);

    void st(int i, long j);

    void st(int i, Notification notification);

    void st(int i, dw dwVar);

    void st(int i, List<com.byazt.yon.ix> list);

    void st(int i, boolean z);

    void st(by byVar);

    void st(DownloadTask downloadTask);

    void st(com.byazt.yon.ix ixVar);

    void st(List<String> list);

    void st(boolean z, boolean z2);

    boolean st(DownloadInfo downloadInfo);

    void startService();

    int t(int i);

    void v(int i);
}
