package com.hihonor.dlinstall.ipc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.hihonor.dlinstall.ipc.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface n extends IInterface {

    public static abstract class a extends Binder implements n {
        public a() {
            attachInterface(this, "com.hihonor.dlinstall.ipc.IDownloadInstallListener");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str;
            StringBuilder sb;
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.hihonor.dlinstall.ipc.IDownloadInstallListener");
                return true;
            }
            parcel.enforceInterface("com.hihonor.dlinstall.ipc.IDownloadInstallListener");
            int readInt = parcel.readInt();
            Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
            com.hihonor.dlinstall.ipc.a aVar = (com.hihonor.dlinstall.ipc.a) this;
            m mVar = aVar.b;
            if (mVar != null) {
                mVar.b("onEvent " + readInt);
            }
            if (bundle != null) {
                switch (readInt) {
                    case 1:
                    case 7:
                        if (aVar.f5032a != null) {
                            a.C0499a a2 = aVar.a("onDownloadFail", bundle);
                            if (a2 != null) {
                                int i3 = bundle.getInt(com.tencent.connect.common.Constants.KEY_ERROR_CODE, -1);
                                String string = bundle.getString("key_error_message");
                                str = TextUtils.isEmpty(string) ? "unknown" : string;
                                int i4 = bundle.getInt("key_task_type", 0);
                                com.hihonor.dlinstall.page.a.c("BnDlInstallListener", "onDownloadFail: errorCode is " + i3 + ",errorMessage is " + str);
                                aVar.f5032a.onDownloadFail(a2.f5033a, a2.b, i3, str, i4);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadFail: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 2:
                        if (aVar.f5032a != null) {
                            a.C0499a a3 = aVar.a("onDownloadWaiting", bundle);
                            if (a3 != null) {
                                aVar.f5032a.onDownloadWaiting(a3.f5033a, a3.b, bundle.getLong("key_current_size", -1L), bundle.getLong("key_total_size", -1L), bundle.getInt("key_download_waiting_state", 0), bundle.getInt("key_task_type", 0));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadWaiting: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 3:
                        if (aVar.f5032a != null) {
                            a.C0499a a4 = aVar.a("onDownloadStart", bundle);
                            if (a4 != null) {
                                aVar.f5032a.onDownloadStart(a4.f5033a, a4.b, bundle.getLong("key_current_size", -1L), bundle.getLong("key_total_size", -1L), bundle.getInt("key_task_type", 0));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadStart: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 4:
                        if (aVar.f5032a != null) {
                            a.C0499a a5 = aVar.a("onDownloadPause", bundle);
                            if (a5 != null) {
                                aVar.f5032a.onDownloadPause(a5.f5033a, a5.b, bundle.getLong("key_current_size", -1L), bundle.getLong("key_total_size", -1L), bundle.getInt("key_task_type", 0));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadPause: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 5:
                        if (aVar.f5032a != null) {
                            a.C0499a a6 = aVar.a("onDownloadProgress", bundle);
                            if (a6 != null) {
                                aVar.f5032a.onDownloadProgress(a6.f5033a, a6.b, bundle.getLong("key_current_size", -1L), bundle.getLong("key_total_size", -1L), bundle.getFloat("key_speed", -1.0f), bundle.getInt("key_task_type", 0));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadProgress: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 6:
                        if (aVar.f5032a != null) {
                            a.C0499a a7 = aVar.a("onDownloadSuccess", bundle);
                            if (a7 != null) {
                                aVar.f5032a.onDownloadSuccess(a7.f5033a, a7.b, bundle.getInt("key_task_type", 0));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onDownloadSuccess: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 8:
                        if (aVar.f5032a != null) {
                            a.C0499a a8 = aVar.a("onInstallStart", bundle);
                            if (a8 != null) {
                                aVar.f5032a.onInstallStart(a8.f5033a, a8.b);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onInstallStart: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 9:
                        if (aVar.f5032a != null) {
                            a.C0499a a9 = aVar.a("onInstallSuccess", bundle);
                            if (a9 != null) {
                                aVar.f5032a.onInstallSuccess(a9.f5033a, a9.b);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onInstallSuccess: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 10:
                        if (aVar.f5032a != null) {
                            a.C0499a a10 = aVar.a("onInstallFail", bundle);
                            if (a10 != null) {
                                int i5 = bundle.getInt(com.tencent.connect.common.Constants.KEY_ERROR_CODE, -1);
                                String string2 = bundle.getString("key_error_message");
                                str = TextUtils.isEmpty(string2) ? "unknown" : string2;
                                com.hihonor.dlinstall.page.a.c("BnDlInstallListener", "onInstallFail: errorCode is " + i5 + ",errorMessage is " + str);
                                aVar.f5032a.onInstallFail(a10.f5033a, a10.b, i5, str);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onInstallFail: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 11:
                        if (aVar.f5032a != null) {
                            a.C0499a a11 = aVar.a("onTrafficDownload", bundle);
                            if (a11 != null) {
                                aVar.f5032a.onTrafficDownload(a11.f5033a, a11.b);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onTrafficDownload: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 12:
                        if (aVar.f5032a != null) {
                            a.C0499a a12 = aVar.a("onOpenApp", bundle);
                            if (a12 != null) {
                                aVar.f5032a.onOpenApp(a12.b, a12.f5033a, bundle.getBoolean("key_open_page_success", false));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onOpenApp: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 13:
                        if (aVar.f5032a != null) {
                            a.C0499a a13 = aVar.a("onClickDownloadInstallBtn", bundle);
                            if (a13 != null) {
                                aVar.f5032a.onClickDownloadInstallBtn(a13.b, a13.f5033a, bundle.getInt("key_click_download_install_btn"));
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onClickDownloadInstallBtn: mCallbackManager is null");
                            break;
                        }
                        break;
                    case 14:
                        if (aVar.f5032a != null) {
                            a.C0499a a14 = aVar.a("onFailResult", bundle);
                            if (a14 != null) {
                                int i6 = bundle.getInt(com.tencent.connect.common.Constants.KEY_ERROR_CODE, -1);
                                String string3 = bundle.getString("key_error_message");
                                str = TextUtils.isEmpty(string3) ? "unknown" : string3;
                                com.hihonor.dlinstall.page.a.c("BnDlInstallListener", "onFailResult: errorCode is " + i6 + ",errorMessage is " + str);
                                aVar.f5032a.onFailResult(a14.f5033a, a14.b, i6, str);
                                break;
                            }
                        } else {
                            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", "onFailResult: mCallbackManager is null");
                            break;
                        }
                        break;
                    default:
                        sb = new StringBuilder();
                        sb.append("onEvent: unsupported event is ");
                        break;
                }
                parcel2.writeNoException();
                return true;
            }
            sb = new StringBuilder();
            sb.append("onEvent: data is null, event is ");
            sb.append(readInt);
            com.hihonor.dlinstall.page.a.b("BnDlInstallListener", sb.toString());
            parcel2.writeNoException();
            return true;
        }
    }
}
