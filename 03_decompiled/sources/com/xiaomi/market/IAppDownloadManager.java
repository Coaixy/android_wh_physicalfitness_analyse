package com.xiaomi.market;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAppDownloadManager extends IInterface {

    public static class Default implements IAppDownloadManager {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public boolean cancel(String str, String str2) {
            return false;
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void download(Bundle bundle) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void downloadByUri(Uri uri) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void downloadByUriV2(Uri uri, String str) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void launchDirectPostPage(Uri uri, String str) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void lifecycleChanged(String str, int i) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public boolean pause(String str, String str2) {
            return false;
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void pauseByUri(Uri uri) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void pauseByUriV2(Uri uri, String str) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public boolean resume(String str, String str2) {
            return false;
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void resumeByUri(Uri uri) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void resumeByUriV2(Uri uri, String str) {
        }

        @Override // com.xiaomi.market.IAppDownloadManager
        public void trackMarketSdkEvent(Bundle bundle) {
        }
    }

    public static abstract class Stub extends Binder implements IAppDownloadManager {
        private static final String DESCRIPTOR = s.d(new byte[]{84, 13, 12, Ascii.FS, 73, 88, 0, 10, 95, 89, Ascii.EM, 11, 86, 16, 10, 87, 69, Ascii.US, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, SignedBytes.MAX_POWER_OF_TWO, 12, 13, 93, 80, 85, 44, 4, 92, 81, 80, 3, 69}, "7ba211");
        public static final int TRANSACTION_cancel = 2;
        public static final int TRANSACTION_download = 1;
        public static final int TRANSACTION_downloadByUri = 5;
        public static final int TRANSACTION_downloadByUriV2 = 9;
        public static final int TRANSACTION_launchDirectPostPage = 12;
        public static final int TRANSACTION_lifecycleChanged = 8;
        public static final int TRANSACTION_pause = 3;
        public static final int TRANSACTION_pauseByUri = 6;
        public static final int TRANSACTION_pauseByUriV2 = 10;
        public static final int TRANSACTION_resume = 4;
        public static final int TRANSACTION_resumeByUri = 7;
        public static final int TRANSACTION_resumeByUriV2 = 11;
        public static final int TRANSACTION_trackMarketSdkEvent = 13;

        public static class Proxy implements IAppDownloadManager {
            public static IAppDownloadManager sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public boolean cancel(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 91, 92, 75, 73, 89, 0, 10, 95, 89, Ascii.EM, 11, 89, 70, 90, 0, 69, Ascii.RS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 79, 90, 93, 10, 80, 84, 44, 4, 92, 81, 80, 3, 74}, "841e10"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(2, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().cancel(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void download(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 12, 95, 26, 72, 89, 0, 10, 95, 89, Ascii.EM, 11, 3, 17, 89, 81, 68, Ascii.RS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, Ascii.NAK, 13, 94, 91, 81, 84, 44, 4, 92, 81, 80, 3, 16}, "bc2400"));
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().download(bundle);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void downloadByUri(Uri uri) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{5, 9, 91, Ascii.CAN, 26, 10, 0, 10, 95, 89, Ascii.EM, 11, 7, Ascii.DC4, 93, 83, Ascii.SYN, 77, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 17, 8, 90, 89, 3, 7, 44, 4, 92, 81, 80, 3, Ascii.DC4}, "ff66bc"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().downloadByUri(uri);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void downloadByUriV2(Uri uri, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{87, 91, 89, 76, Ascii.RS, 90, 0, 10, 95, 89, Ascii.EM, 11, 85, 70, 95, 7, Ascii.DC2, Ascii.GS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 67, 90, 88, 13, 7, 87, 44, 4, 92, 81, 80, 3, 70}, "444bf3"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (this.mRemote.transact(9, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().downloadByUriV2(uri, str);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{0, 90, 11, Ascii.ETB, Ascii.EM, 92, 0, 10, 95, 89, Ascii.EM, 11, 2, 71, 13, 92, Ascii.NAK, Ascii.ESC, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, Ascii.DC4, 91, 10, 86, 0, 81, 44, 4, 92, 81, 80, 3, 17}, "c5f9a5");
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void launchDirectPostPage(Uri uri, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{5, 95, 15, 79, 77, 89, 0, 10, 95, 89, Ascii.EM, 11, 7, 66, 9, 4, 65, Ascii.RS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 17, 94, 14, 14, 84, 84, 44, 4, 92, 81, 80, 3, Ascii.DC4}, "f0ba50"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (this.mRemote.transact(12, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().launchDirectPostPage(uri, str);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void lifecycleChanged(String str, int i) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{6, 93, 85, 76, Ascii.ESC, 93, 0, 10, 95, 89, Ascii.EM, 11, 4, SignedBytes.MAX_POWER_OF_TWO, 83, 7, Ascii.ETB, 26, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, Ascii.DC2, 92, 84, 13, 2, 80, 44, 4, 92, 81, 80, 3, Ascii.ETB}, "e28bc4"));
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().lifecycleChanged(str, i);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public boolean pause(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 95, 94, Ascii.CAN, 75, 11, 0, 10, 95, 89, Ascii.EM, 11, 89, 66, 88, 83, 71, 76, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 79, 94, 95, 89, 82, 6, 44, 4, 92, 81, 80, 3, 74}, "80363b"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(3, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().pause(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void pauseByUri(Uri uri) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{86, 13, 8, Ascii.US, 78, 93, 0, 10, 95, 89, Ascii.EM, 11, 84, 16, 14, 84, 66, 26, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 66, 12, 9, 94, 87, 80, 44, 4, 92, 81, 80, 3, 71}, "5be164"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(6, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pauseByUri(uri);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void pauseByUriV2(Uri uri, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 10, 9, 76, Ascii.RS, 10, 0, 10, 95, 89, Ascii.EM, 11, 3, Ascii.ETB, 15, 7, Ascii.DC2, 77, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, Ascii.NAK, 11, 8, 13, 7, 7, 44, 4, 92, 81, 80, 3, 16}, "bedbfc"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (this.mRemote.transact(10, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().pauseByUriV2(uri, str);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public boolean resume(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{0, 92, 88, Ascii.ESC, Ascii.ESC, 90, 0, 10, 95, 89, Ascii.EM, 11, 2, 65, 94, 80, Ascii.ETB, Ascii.GS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, Ascii.DC4, 93, 89, 90, 2, 87, 44, 4, 92, 81, 80, 3, 17}, "c355c3"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(4, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().resume(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void resumeByUri(Uri uri) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{86, 95, 94, 26, 75, 88, 0, 10, 95, 89, Ascii.EM, 11, 84, 66, 88, 81, 71, Ascii.US, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 66, 94, 95, 91, 82, 85, 44, 4, 92, 81, 80, 3, 71}, "503431"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(7, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resumeByUri(uri);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void resumeByUriV2(Uri uri, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{80, 12, 93, Ascii.SYN, Ascii.EM, 89, 0, 10, 95, 89, Ascii.EM, 11, 82, 17, 91, 93, Ascii.NAK, Ascii.RS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 68, 13, 92, 87, 0, 84, 44, 4, 92, 81, 80, 3, 65}, "3c08a0"));
                    if (uri != null) {
                        obtain.writeInt(1);
                        uri.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (this.mRemote.transact(11, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().resumeByUriV2(uri, str);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.market.IAppDownloadManager
            public void trackMarketSdkEvent(Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{85, 92, 91, Ascii.CAN, Ascii.GS, 93, 0, 10, 95, 89, Ascii.EM, 11, 87, 65, 93, 83, 17, 26, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 65, 93, 90, 89, 4, 80, 44, 4, 92, 81, 80, 3, 68}, "6366e4"));
                    if (bundle != null) {
                        obtain.writeInt(1);
                        bundle.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.mRemote.transact(13, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().trackMarketSdkEvent(bundle);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{91, 9, 15, 74, SignedBytes.MAX_POWER_OF_TWO, 91, 0, 10, 95, 89, Ascii.EM, 11, 89, Ascii.DC4, 9, 1, 76, Ascii.FS, 40, 36, 66, SignedBytes.MAX_POWER_OF_TWO, 115, 9, 79, 8, 14, 11, 89, 86, 44, 4, 92, 81, 80, 3, 74}, "8fbd82"));
        }

        public static IAppDownloadManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAppDownloadManager)) ? new Proxy(iBinder) : (IAppDownloadManager) queryLocalInterface;
        }

        public static IAppDownloadManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAppDownloadManager iAppDownloadManager) {
            if (Proxy.sDefaultImpl != null || iAppDownloadManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAppDownloadManager;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(str);
                    download(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(str);
                    boolean cancel = cancel(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(cancel ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(str);
                    boolean pause = pause(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(pause ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(str);
                    boolean resume = resume(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(resume ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(str);
                    downloadByUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(str);
                    pauseByUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(str);
                    resumeByUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(str);
                    lifecycleChanged(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(str);
                    downloadByUriV2(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(str);
                    pauseByUriV2(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(str);
                    resumeByUriV2(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(str);
                    launchDirectPostPage(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(str);
                    trackMarketSdkEvent(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean cancel(String str, String str2);

    void download(Bundle bundle);

    void downloadByUri(Uri uri);

    void downloadByUriV2(Uri uri, String str);

    void launchDirectPostPage(Uri uri, String str);

    void lifecycleChanged(String str, int i);

    boolean pause(String str, String str2);

    void pauseByUri(Uri uri);

    void pauseByUriV2(Uri uri, String str);

    boolean resume(String str, String str2);

    void resumeByUri(Uri uri);

    void resumeByUriV2(Uri uri, String str);

    void trackMarketSdkEvent(Bundle bundle);
}
