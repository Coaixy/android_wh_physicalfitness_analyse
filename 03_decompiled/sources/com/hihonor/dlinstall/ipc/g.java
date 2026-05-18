package com.hihonor.dlinstall.ipc;

import android.os.RemoteException;
import com.hihonor.dlinstall.DownloadInstallTask;
import com.hihonor.dlinstall.ipc.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g implements m.a<DownloadInstallTask> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f5039a;

    public g(m mVar) {
        this.f5039a = mVar;
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    public void onErrorAction(DownloadInstallTask downloadInstallTask, int i, String str) {
        DownloadInstallTask downloadInstallTask2 = downloadInstallTask;
        com.hihonor.dlinstall.page.a.b("DownloadInstallService", "startDownloadInstall: task is " + downloadInstallTask2 + ",code is " + i + ",message is " + str);
        b.a().onDownloadFail(downloadInstallTask2.getChannel(), downloadInstallTask2.getPkgName(), i, str, 0);
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    public void onSuccessAction(o oVar, DownloadInstallTask downloadInstallTask) {
        try {
            oVar.a(2, m.a(this.f5039a, downloadInstallTask, "startDownloadInstall"));
        } catch (RemoteException e) {
            com.hihonor.dlinstall.page.a.b("DownloadInstallService", "startDownloadInstall: e is " + e.getMessage());
        }
    }

    @Override // com.hihonor.dlinstall.ipc.m.a
    public void onTimeoutAction(DownloadInstallTask downloadInstallTask) {
        DownloadInstallTask downloadInstallTask2 = downloadInstallTask;
        com.hihonor.dlinstall.page.a.b("DownloadInstallService", "startDownloadInstall: timeout, task is " + downloadInstallTask2);
        b.a().onDownloadFail(downloadInstallTask2.getChannel(), downloadInstallTask2.getPkgName(), 10001, "timeout", 0);
    }
}
