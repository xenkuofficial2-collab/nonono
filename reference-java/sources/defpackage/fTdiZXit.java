package defpackage;

import android.text.TextUtils;
import java.Ads_io.IOException;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class fTdiZXit implements Runnable {
    public final /* synthetic */ Net_H9416mMY AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ fTdiZXit(Net_H9416mMY h9416mMY, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = h9416mMY;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Analytics_eOiE4Zo19 K9OlLG;
        Analytics_eOiE4Zo19 HFMOOd6dn;
        int i = this.ADIKda;
        Net_H9416mMY h9416mMY = this.AAWjF6fH;
        switch (i) {
            case 0:
                Object obj = Net_H9416mMY.yzolvGg;
                synchronized (obj) {
                    try {
                        Analytics_xAHeaZ xaheaz = h9416mMY.f6rOkeW;
                        xaheaz.f6rOkeW();
                        MediaCodec_khwFzL ETXmI = MediaCodec_khwFzL.ETXmI(xaheaz.f6rOkeW);
                        try {
                            K9OlLG = h9416mMY.ezDzCv6.K9OlLG();
                            if (ETXmI != null) {
                                ETXmI.O6GpiiET();
                            }
                        } catch (Throwable th) {
                            if (ETXmI != null) {
                                ETXmI.O6GpiiET();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
                try {
                    int i2 = K9OlLG.whjgU;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (h9416mMY.ul9uLJUM.f6rOkeW(K9OlLG)) {
                                HFMOOd6dn = h9416mMY.whjgU(K9OlLG);
                                synchronized (obj) {
                                    try {
                                        Analytics_xAHeaZ xaheaz2 = h9416mMY.f6rOkeW;
                                        xaheaz2.f6rOkeW();
                                        MediaCodec_khwFzL ETXmI2 = MediaCodec_khwFzL.ETXmI(xaheaz2.f6rOkeW);
                                        try {
                                            h9416mMY.ezDzCv6.ETXmI(HFMOOd6dn);
                                            if (ETXmI2 != null) {
                                                ETXmI2.O6GpiiET();
                                            }
                                        } catch (Throwable th2) {
                                            if (ETXmI2 != null) {
                                                ETXmI2.O6GpiiET();
                                            }
                                            throw th2;
                                        }
                                    } finally {
                                    }
                                }
                                synchronized (h9416mMY) {
                                    try {
                                        boolean Ads_z = HFMOOd6dn.whjgU == 4;
                                        String str = HFMOOd6dn.f6rOkeW;
                                        if (Ads_z && !TextUtils.isEmpty(str)) {
                                            if (TextUtils.equals(K9OlLG.f6rOkeW, str)) {
                                                r4 = !(K9OlLG.whjgU == 4);
                                            } else {
                                                r4 = true;
                                            }
                                        }
                                        if (r4) {
                                            Iterator it = h9416mMY.QVd7WzeM.iterator();
                                            if (it.hasNext()) {
                                                if (it.next() != null) {
                                                    throw new ClassCastException();
                                                }
                                                throw null;
                                            }
                                        }
                                    } finally {
                                    }
                                }
                                if (HFMOOd6dn.whjgU == 4) {
                                    String str2 = HFMOOd6dn.f6rOkeW;
                                    synchronized (h9416mMY) {
                                        h9416mMY.AAWjF6fH = str2;
                                    }
                                }
                                int i3 = HFMOOd6dn.whjgU;
                                if (i3 == 5) {
                                    h9416mMY.pCMOplmOO(new ibhfVfH());
                                    return;
                                } else if (i3 == 2 || i3 == 1) {
                                    h9416mMY.pCMOplmOO(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    h9416mMY.ADIKda(HFMOOd6dn);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    HFMOOd6dn = h9416mMY.HFMOOd6dn(K9OlLG);
                    synchronized (obj) {
                    }
                } catch (ibhfVfH e) {
                    h9416mMY.pCMOplmOO(e);
                    return;
                }
                break;
            case 1:
                h9416mMY.f6rOkeW();
                return;
            default:
                h9416mMY.f6rOkeW();
                return;
        }
    }
}
