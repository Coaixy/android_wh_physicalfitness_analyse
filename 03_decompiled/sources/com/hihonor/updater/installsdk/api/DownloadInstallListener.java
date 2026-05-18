package com.hihonor.updater.installsdk.api;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface DownloadInstallListener {
    void onAppUninstalled(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadFail(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadInstallCancel(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadPause(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadProgress(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadStart(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadSuccess(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onDownloadWaiting(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onInstallFail(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onInstallStart(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onInstallSuccess(DIInfo dIInfo, AppStatusInfo appStatusInfo);

    void onServiceConnected();

    void onServiceShutdown();
}
