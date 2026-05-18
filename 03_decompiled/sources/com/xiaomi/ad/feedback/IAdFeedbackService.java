package com.xiaomi.ad.feedback;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.ad.feedback.IAdFeedbackListener;
import ijiami_1011.s.s.s;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IAdFeedbackService extends IInterface {

    public static class Default implements IAdFeedbackService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.xiaomi.ad.feedback.IAdFeedbackService
        public void showFeedbackWindow(IAdFeedbackListener iAdFeedbackListener) {
        }

        @Override // com.xiaomi.ad.feedback.IAdFeedbackService
        public void showFeedbackWindowAndTrackResult(IAdFeedbackListener iAdFeedbackListener, String str, String str2, String str3) {
        }

        @Override // com.xiaomi.ad.feedback.IAdFeedbackService
        public void showFeedbackWindowAndTrackResultForMultiAds(IAdFeedbackListener iAdFeedbackListener, String str, String str2, List<String> list) {
        }
    }

    public static abstract class Stub extends Binder implements IAdFeedbackService {
        private static final String DESCRIPTOR = s.d(new byte[]{81, 14, 95, 74, 65, 80, 0, 10, 95, 89, Ascii.EM, 7, 86, 79, 84, 1, 92, 93, 3, 4, 81, 91, Ascii.EM, 47, 115, 5, 116, 1, 92, 93, 3, 4, 81, 91, 100, 3, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 91, 7, 92}, "2a2d99");
        public static final int TRANSACTION_showFeedbackWindow = 1;
        public static final int TRANSACTION_showFeedbackWindowAndTrackResult = 2;
        public static final int TRANSACTION_showFeedbackWindowAndTrackResultForMultiAds = 3;

        public static class Proxy implements IAdFeedbackService {
            public static IAdFeedbackService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{87, 9, 90, 79, 77, 81, 0, 10, 95, 89, Ascii.EM, 7, 80, 72, 81, 4, 80, 92, 3, 4, 81, 91, Ascii.EM, 47, 117, 2, 113, 4, 80, 92, 3, 4, 81, 91, 100, 3, 70, 16, 94, 2, 80}, "4f7a58");
            }

            @Override // com.xiaomi.ad.feedback.IAdFeedbackService
            public void showFeedbackWindow(IAdFeedbackListener iAdFeedbackListener) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{87, 93, 91, 72, Ascii.ESC, 81, 0, 10, 95, 89, Ascii.EM, 7, 80, Ascii.FS, 80, 3, 6, 92, 3, 4, 81, 91, Ascii.EM, 47, 117, 86, 112, 3, 6, 92, 3, 4, 81, 91, 100, 3, 70, 68, 95, 5, 6}, "426fc8"));
                    obtain.writeStrongBinder(iAdFeedbackListener != null ? iAdFeedbackListener.asBinder() : null);
                    if (this.mRemote.transact(1, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().showFeedbackWindow(iAdFeedbackListener);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.ad.feedback.IAdFeedbackService
            public void showFeedbackWindowAndTrackResult(IAdFeedbackListener iAdFeedbackListener, String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{81, 89, 8, Ascii.RS, Ascii.FS, 89, 0, 10, 95, 89, Ascii.EM, 7, 86, Ascii.CAN, 3, 85, 1, 84, 3, 4, 81, 91, Ascii.EM, 47, 115, 82, 35, 85, 1, 84, 3, 4, 81, 91, 100, 3, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 12, 83, 1}, "26e0d0"));
                    obtain.writeStrongBinder(iAdFeedbackListener != null ? iAdFeedbackListener.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (this.mRemote.transact(2, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().showFeedbackWindowAndTrackResult(iAdFeedbackListener, str, str2, str3);
                    }
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.xiaomi.ad.feedback.IAdFeedbackService
            public void showFeedbackWindowAndTrackResultForMultiAds(IAdFeedbackListener iAdFeedbackListener, String str, String str2, List<String> list) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{80, 88, 94, Ascii.EM, 73, 88, 0, 10, 95, 89, Ascii.EM, 7, 87, Ascii.EM, 85, 82, 84, 85, 3, 4, 81, 91, Ascii.EM, 47, 114, 83, 117, 82, 84, 85, 3, 4, 81, 91, 100, 3, 65, 65, 90, 84, 84}, "373711"));
                    obtain.writeStrongBinder(iAdFeedbackListener != null ? iAdFeedbackListener.asBinder() : null);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStringList(list);
                    if (this.mRemote.transact(3, obtain, obtain2, 0) || Stub.getDefaultImpl() == null) {
                        obtain2.readException();
                    } else {
                        Stub.getDefaultImpl().showFeedbackWindowAndTrackResultForMultiAds(iAdFeedbackListener, str, str2, list);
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
            attachInterface(this, s.d(new byte[]{0, 93, 94, Ascii.SYN, Ascii.GS, 8, 0, 10, 95, 89, Ascii.EM, 7, 7, Ascii.FS, 85, 93, 0, 5, 3, 4, 81, 91, Ascii.EM, 47, 34, 86, 117, 93, 0, 5, 3, 4, 81, 91, 100, 3, 17, 68, 90, 91, 0}, "c238ea"));
        }

        public static IAdFeedbackService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IAdFeedbackService)) ? new Proxy(iBinder) : (IAdFeedbackService) queryLocalInterface;
        }

        public static IAdFeedbackService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IAdFeedbackService iAdFeedbackService) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException(s.d(new byte[]{71, 0, 70, 38, 83, 3, 0, 16, 94, 68, 126, 11, 68, 9, 26, 75, Ascii.SYN, 6, 0, 9, 94, 85, 83, 70, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 91, 1, 83}, "4e2b6e"));
            }
            if (iAdFeedbackService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iAdFeedbackService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i == 1) {
                parcel.enforceInterface(str);
                showFeedbackWindow(IAdFeedbackListener.Stub.asInterface(parcel.readStrongBinder()));
            } else if (i == 2) {
                parcel.enforceInterface(str);
                showFeedbackWindowAndTrackResult(IAdFeedbackListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString());
            } else {
                if (i != 3) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString(str);
                    return true;
                }
                parcel.enforceInterface(str);
                showFeedbackWindowAndTrackResultForMultiAds(IAdFeedbackListener.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void showFeedbackWindow(IAdFeedbackListener iAdFeedbackListener);

    void showFeedbackWindowAndTrackResult(IAdFeedbackListener iAdFeedbackListener, String str, String str2, String str3);

    void showFeedbackWindowAndTrackResultForMultiAds(IAdFeedbackListener iAdFeedbackListener, String str, String str2, List<String> list);
}
