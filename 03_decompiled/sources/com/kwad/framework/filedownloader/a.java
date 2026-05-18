package com.kwad.framework.filedownloader;

import com.kwad.framework.filedownloader.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface a {

    /* renamed from: com.kwad.framework.filedownloader.a$a, reason: collision with other inner class name */
    public interface InterfaceC0758a {
        a AO();

        x.a AP();

        int AQ();

        void AR();

        boolean AS();

        void AT();

        void AU();

        boolean AV();

        boolean cg(int i);

        void free();

        boolean isOver();
    }

    public interface b {
        int AW();
    }

    public interface c {
        void AX();

        void onBegin();
    }

    boolean AA();

    i AB();

    int AC();

    long AD();

    int AE();

    long AF();

    byte AG();

    boolean AH();

    Throwable AI();

    int AJ();

    int AK();

    boolean AL();

    boolean AM();

    boolean AN();

    b Av();

    boolean Aw();

    boolean Ax();

    int Ay();

    int Az();

    a a(i iVar);

    a bR(String str);

    a bS(String str);

    a bs(boolean z);

    a bt(boolean z);

    a bu(boolean z);

    a c(String str, boolean z);

    boolean cancel();

    a cf(int i);

    String getFilename();

    int getId();

    String getPath();

    int getSmallFileSoFarBytes();

    int getSmallFileTotalBytes();

    int getSpeed();

    long getStatusUpdateTime();

    Object getTag();

    String getTargetFilePath();

    String getUrl();

    a i(Object obj);

    boolean isRunning();

    boolean pause();

    int start();

    a x(String str, String str2);
}
