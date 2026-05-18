package com.miui.systemAdSolution.landingPageV2.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.systemAdSolution.landingPageV2.listener.IActionTaskResultListener;
import com.miui.systemAdSolution.landingPageV2.listener.IDownloadListener;
import com.miui.systemAdSolution.landingPageV2.listener.IInstallListener;
import com.miui.zeus.mimo.sdk.a;
import ijiami_1011.s.s.s;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ILandingPageServiceV2 extends IInterface {

    public static class Default implements ILandingPageServiceV2 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean cancelDeeplink(String str, String str2) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean cancelDownload(String str) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public void cancelTask(String str) {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean downloadViaMarket(IDownloadListener iDownloadListener, String str, String str2) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean downloadViaMsa(IDownloadListener iDownloadListener, String str, String str2, String str3, int i, String str4) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public void executeTask(List<a> list, IActionTaskResultListener iActionTaskResultListener) {
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public long getNativeDownloadId(String str) {
            return 0L;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public int getPackageDownloadStatus(String str) {
            return 0;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public int getServiceVersion() {
            return 0;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public int getServiceVersionCode() {
            return 0;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean handleDeeplinkViaMsa(String str, String str2, String str3) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean handleDeeplinkViaMsa2(int i, String str, String str2, String str3) {
            return false;
        }

        @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
        public boolean installSilently(String str, String str2, IInstallListener iInstallListener) {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements ILandingPageServiceV2 {
        private static final String DESCRIPTOR = s.d(new byte[]{84, 94, 90, Ascii.SYN, 90, 94, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 84, 90, 121, 83, 100, 14, 9, 71, 68, 94, 9, 89, Ascii.US, 91, 89, 89, 83, 8, 11, 85, 96, 86, 1, 82, 103, 5, Ascii.SYN, 68, 82, 19, 19, 91, 83, 82, 72, 126, 125, 86, 86, 83, 94, 15, 2, 98, 81, 80, 3, 100, 84, 69, 78, 94, 84, 4, 51, 0}, "717877");
        public static final int TRANSACTION_cancelDeeplink = 11;
        public static final int TRANSACTION_cancelDownload = 9;
        public static final int TRANSACTION_cancelTask = 3;
        public static final int TRANSACTION_downloadViaMarket = 10;
        public static final int TRANSACTION_downloadViaMsa = 8;
        public static final int TRANSACTION_executeTask = 2;
        public static final int TRANSACTION_getNativeDownloadId = 5;
        public static final int TRANSACTION_getPackageDownloadStatus = 4;
        public static final int TRANSACTION_getServiceVersion = 1;
        public static final int TRANSACTION_getServiceVersionCode = 13;
        public static final int TRANSACTION_handleDeeplinkViaMsa = 7;
        public static final int TRANSACTION_handleDeeplinkViaMsa2 = 12;
        public static final int TRANSACTION_installSilently = 6;

        public static class Proxy implements ILandingPageServiceV2 {
            public static ILandingPageServiceV2 sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean cancelDeeplink(String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{7, 90, 12, 74, 90, 91, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 16, 80, 12, 37, 83, 97, 14, 9, 71, 68, 94, 9, 10, Ascii.ESC, 13, 5, 89, 86, 8, 11, 85, 96, 86, 1, 1, 99, 83, 74, 68, 87, 19, 19, 91, 83, 82, 72, 45, 121, 0, 10, 83, 91, 15, 2, 98, 81, 80, 3, 55, 80, 19, Ascii.DC2, 94, 81, 4, 51, 0}, "d5ad72"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(11, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().cancelDeeplink(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean cancelDownload(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{83, 94, 12, 76, 85, 13, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 68, 84, 12, 35, 92, 55, 14, 9, 71, 68, 94, 9, 94, Ascii.US, 13, 3, 86, 0, 8, 11, 85, 96, 86, 1, 85, 103, 83, 76, 75, 1, 19, 19, 91, 83, 82, 72, 121, 125, 0, 12, 92, 13, 15, 2, 98, 81, 80, 3, 99, 84, 19, Ascii.DC4, 81, 7, 4, 51, 0}, "01ab8d"));
                    obtain.writeString(str);
                    if (!this.mRemote.transact(9, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().cancelDownload(str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public void cancelTask(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{6, 14, 93, Ascii.US, 94, 93, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 17, 4, 93, 112, 87, 103, 14, 9, 71, 68, 94, 9, 11, 79, 92, 80, 93, 80, 8, 11, 85, 96, 86, 1, 0, 55, 2, Ascii.US, SignedBytes.MAX_POWER_OF_TWO, 81, 19, 19, 91, 83, 82, 72, 44, 45, 81, 95, 87, 93, 15, 2, 98, 81, 80, 3, 54, 4, 66, 71, 90, 87, 4, 51, 0}, "ea0134"));
                    obtain.writeString(str);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cancelTask(str);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean downloadViaMarket(IDownloadListener iDownloadListener, String str, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{87, 87, 8, 74, 93, 88, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 93, 8, 37, 84, 98, 14, 9, 71, 68, 94, 9, 90, Ascii.SYN, 9, 5, 94, 85, 8, 11, 85, 96, 86, 1, 81, 110, 87, 74, 67, 84, 19, 19, 91, 83, 82, 72, 125, 116, 4, 10, 84, 88, 15, 2, 98, 81, 80, 3, 103, 93, Ascii.ETB, Ascii.DC2, 89, 82, 4, 51, 0}, "48ed01"));
                    obtain.writeStrongBinder(iDownloadListener != null ? iDownloadListener.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.mRemote.transact(10, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean downloadViaMarket = Stub.getDefaultImpl().downloadViaMarket(iDownloadListener, str, str2);
                        obtain2.recycle();
                        obtain.recycle();
                        return downloadViaMarket;
                    }
                    obtain2.readException();
                    boolean z = obtain2.readInt() != 0;
                    obtain2.recycle();
                    obtain.recycle();
                    return z;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean downloadViaMsa(IDownloadListener iDownloadListener, String str, String str2, String str3, int i, String str4) {
                boolean z = true;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{82, 95, 8, 74, 93, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 69, 85, 8, 37, 84, 48, 14, 9, 71, 68, 94, 9, 95, Ascii.RS, 9, 5, 94, 7, 8, 11, 85, 96, 86, 1, 84, 102, 87, 74, 67, 6, 19, 19, 91, 83, 82, 72, 120, 124, 4, 10, 84, 10, 15, 2, 98, 81, 80, 3, 98, 85, Ascii.ETB, Ascii.DC2, 89, 0, 4, 51, 0}, "10ed0c"));
                    obtain.writeStrongBinder(iDownloadListener != null ? iDownloadListener.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i);
                    obtain.writeString(str4);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    if (this.mRemote.transact(8, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() == 0) {
                            z = false;
                        }
                    } else {
                        z = Stub.getDefaultImpl().downloadViaMsa(iDownloadListener, str, str2, str3, i, str4);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public void executeTask(List<a> list, IActionTaskResultListener iActionTaskResultListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{1, 13, 93, 76, 12, 10, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 7, 93, 35, 5, 48, 14, 9, 71, 68, 94, 9, 12, 76, 92, 3, 15, 7, 8, 11, 85, 96, 86, 1, 7, 52, 2, 76, Ascii.DC2, 6, 19, 19, 91, 83, 82, 72, 43, 46, 81, 12, 5, 10, 15, 2, 98, 81, 80, 3, 49, 7, 66, Ascii.DC4, 8, 0, 4, 51, 0}, "bb0bac"));
                    obtain.writeTypedList(list);
                    obtain.writeStrongBinder(iActionTaskResultListener != null ? iActionTaskResultListener.asBinder() : null);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().executeTask(list, iActionTaskResultListener);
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
                return s.d(new byte[]{5, 89, 15, 77, 8, 90, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.DC2, 83, 15, 34, 1, 96, 14, 9, 71, 68, 94, 9, 8, Ascii.CAN, 14, 2, 11, 87, 8, 11, 85, 96, 86, 1, 3, 96, 80, 77, Ascii.SYN, 86, 19, 19, 91, 83, 82, 72, 47, 122, 3, 13, 1, 90, 15, 2, 98, 81, 80, 3, 53, 83, 16, Ascii.NAK, 12, 80, 4, 51, 0}, "f6bce3");
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public long getNativeDownloadId(String str) {
                long readLong;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{81, 14, 91, 76, 84, 91, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 70, 4, 91, 35, 93, 97, 14, 9, 71, 68, 94, 9, 92, 79, 90, 3, 87, 86, 8, 11, 85, 96, 86, 1, 87, 55, 4, 76, 74, 87, 19, 19, 91, 83, 82, 72, 123, 45, 87, 12, 93, 91, 15, 2, 98, 81, 80, 3, 97, 4, 68, Ascii.DC4, 80, 81, 4, 51, 0}, "2a6b92"));
                    obtain.writeString(str);
                    if (this.mRemote.transact(5, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readLong = obtain2.readLong();
                    } else {
                        readLong = Stub.getDefaultImpl().getNativeDownloadId(str);
                    }
                    return readLong;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public int getPackageDownloadStatus(String str) {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{7, 12, 11, Ascii.CAN, 12, 94, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 16, 6, 11, 119, 5, 100, 14, 9, 71, 68, 94, 9, 10, 77, 10, 87, 15, 83, 8, 11, 85, 96, 86, 1, 1, 53, 84, Ascii.CAN, Ascii.DC2, 82, 19, 19, 91, 83, 82, 72, 45, 47, 7, 88, 5, 94, 15, 2, 98, 81, 80, 3, 55, 6, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 8, 84, 4, 51, 0}, "dcf6a7"));
                    obtain.writeString(str);
                    if (this.mRemote.transact(4, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().getPackageDownloadStatus(str);
                    }
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public int getServiceVersion() {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{0, 12, 92, 74, 14, 93, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.ETB, 6, 92, 37, 7, 103, 14, 9, 71, 68, 94, 9, 13, 77, 93, 5, 13, 80, 8, 11, 85, 96, 86, 1, 6, 53, 3, 74, 16, 81, 19, 19, 91, 83, 82, 72, 42, 47, 80, 10, 7, 93, 15, 2, 98, 81, 80, 3, 48, 6, 67, Ascii.DC2, 10, 87, 4, 51, 0}, "cc1dc4"));
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().getServiceVersion();
                    }
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public int getServiceVersionCode() {
                int readInt;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{7, 12, 84, Ascii.ESC, 14, 92, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 16, 6, 84, 116, 7, 102, 14, 9, 71, 68, 94, 9, 10, 77, 85, 84, 13, 81, 8, 11, 85, 96, 86, 1, 1, 53, 11, Ascii.ESC, 16, 80, 19, 19, 91, 83, 82, 72, 45, 47, 88, 91, 7, 92, 15, 2, 98, 81, 80, 3, 55, 6, 75, 67, 10, 86, 4, 51, 0}, "dc95c5"));
                    if (this.mRemote.transact(13, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                    } else {
                        readInt = Stub.getDefaultImpl().getServiceVersionCode();
                    }
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean handleDeeplinkViaMsa(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{86, 9, 90, Ascii.FS, 15, 92, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 65, 3, 90, 115, 6, 102, 14, 9, 71, 68, 94, 9, 91, 72, 91, 83, 12, 81, 8, 11, 85, 96, 86, 1, 80, 48, 5, Ascii.FS, 17, 80, 19, 19, 91, 83, 82, 72, 124, 42, 86, 92, 6, 92, 15, 2, 98, 81, 80, 3, 102, 3, 69, 68, 11, 86, 4, 51, 0}, "5f72b5"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (!this.mRemote.transact(7, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().handleDeeplinkViaMsa(str, str2, str3);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean handleDeeplinkViaMsa2(int i, String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{91, 9, 84, 26, 89, 11, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 76, 3, 84, 117, 80, 49, 14, 9, 71, 68, 94, 9, 86, 72, 85, 85, 90, 6, 8, 11, 85, 96, 86, 1, 93, 48, 11, 26, 71, 7, 19, 19, 91, 83, 82, 72, 113, 42, 88, 90, 80, 11, 15, 2, 98, 81, 80, 3, 107, 3, 75, 66, 93, 1, 4, 51, 0}, "8f944b"));
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (!this.mRemote.transact(12, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().handleDeeplinkViaMsa2(i, str, str2, str3);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2
            public boolean installSilently(String str, String str2, IInstallListener iInstallListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{87, 10, 91, Ascii.EM, 14, 8, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 0, 91, 118, 7, 50, 14, 9, 71, 68, 94, 9, 90, 75, 90, 86, 13, 5, 8, 11, 85, 96, 86, 1, 81, 51, 4, Ascii.EM, 16, 4, 19, 19, 91, 83, 82, 72, 125, 41, 87, 89, 7, 8, 15, 2, 98, 81, 80, 3, 103, 0, 68, 65, 10, 2, 4, 51, 0}, "4e67ca"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(iInstallListener != null ? iInstallListener.asBinder() : null);
                    if (!this.mRemote.transact(6, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean installSilently = Stub.getDefaultImpl().installSilently(str, str2, iInstallListener);
                        obtain2.recycle();
                        obtain.recycle();
                        return installSilently;
                    }
                    obtain2.readException();
                    boolean z = obtain2.readInt() != 0;
                    obtain2.recycle();
                    obtain.recycle();
                    return z;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{84, 10, 94, Ascii.SYN, 91, 80, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 67, 0, 94, 121, 82, 106, 14, 9, 71, 68, 94, 9, 89, 75, 95, 89, 88, 93, 8, 11, 85, 96, 86, 1, 82, 51, 1, Ascii.SYN, 69, 92, 19, 19, 91, 83, 82, 72, 126, 41, 82, 86, 82, 80, 15, 2, 98, 81, 80, 3, 100, 0, 65, 78, 95, 90, 4, 51, 0}, "7e3869"));
        }

        public static ILandingPageServiceV2 asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ILandingPageServiceV2)) ? new Proxy(iBinder) : (ILandingPageServiceV2) queryLocalInterface;
        }

        public static ILandingPageServiceV2 getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ILandingPageServiceV2 iLandingPageServiceV2) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{17, 92, 69, 115, 3, 3, 0, 16, 94, 68, 126, 11, Ascii.DC2, 85, Ascii.EM, Ascii.RS, 70, 6, 0, 9, 94, 85, 83, 70, Ascii.SYN, 78, 88, 84, 3}, "b917fe"));
            }
            if (iLandingPageServiceV2 == null) {
                return false;
            }
            Proxy.sDefaultImpl = iLandingPageServiceV2;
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
                    int serviceVersion = getServiceVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(serviceVersion);
                    return true;
                case 2:
                    parcel.enforceInterface(str);
                    executeTask(parcel.createTypedArrayList(a.CREATOR), IActionTaskResultListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(str);
                    cancelTask(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(str);
                    int packageDownloadStatus = getPackageDownloadStatus(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(packageDownloadStatus);
                    return true;
                case 5:
                    parcel.enforceInterface(str);
                    long nativeDownloadId = getNativeDownloadId(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeLong(nativeDownloadId);
                    return true;
                case 6:
                    parcel.enforceInterface(str);
                    boolean installSilently = installSilently(parcel.readString(), parcel.readString(), IInstallListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(installSilently ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(str);
                    boolean handleDeeplinkViaMsa = handleDeeplinkViaMsa(parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(handleDeeplinkViaMsa ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface(str);
                    boolean downloadViaMsa = downloadViaMsa(IDownloadListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(downloadViaMsa ? 1 : 0);
                    return true;
                case 9:
                    parcel.enforceInterface(str);
                    boolean cancelDownload = cancelDownload(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(cancelDownload ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface(str);
                    boolean downloadViaMarket = downloadViaMarket(IDownloadListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(downloadViaMarket ? 1 : 0);
                    return true;
                case 11:
                    parcel.enforceInterface(str);
                    boolean cancelDeeplink = cancelDeeplink(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(cancelDeeplink ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface(str);
                    boolean handleDeeplinkViaMsa2 = handleDeeplinkViaMsa2(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(handleDeeplinkViaMsa2 ? 1 : 0);
                    return true;
                case 13:
                    parcel.enforceInterface(str);
                    int serviceVersionCode = getServiceVersionCode();
                    parcel2.writeNoException();
                    parcel2.writeInt(serviceVersionCode);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    boolean cancelDeeplink(String str, String str2);

    boolean cancelDownload(String str);

    void cancelTask(String str);

    boolean downloadViaMarket(IDownloadListener iDownloadListener, String str, String str2);

    boolean downloadViaMsa(IDownloadListener iDownloadListener, String str, String str2, String str3, int i, String str4);

    void executeTask(List<a> list, IActionTaskResultListener iActionTaskResultListener);

    long getNativeDownloadId(String str);

    int getPackageDownloadStatus(String str);

    int getServiceVersion();

    int getServiceVersionCode();

    boolean handleDeeplinkViaMsa(String str, String str2, String str3);

    boolean handleDeeplinkViaMsa2(int i, String str, String str2, String str3);

    boolean installSilently(String str, String str2, IInstallListener iInstallListener);
}
