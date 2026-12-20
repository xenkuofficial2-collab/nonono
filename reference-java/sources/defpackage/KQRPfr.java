package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class KQRPfr implements y71 {
    public final /* synthetic */ vm AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Ads_gRs0vE ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    public /* synthetic */ KQRPfr(Ads_gRs0vE grs0ve, vm vmVar, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = vmVar;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = grs0ve;
    }

    @Override // defpackage.y71
    public final void efpUr(Throwable th) {
        int i = this.ADIKda;
        vm vmVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                try {
                    String message = th.getMessage();
                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 16);
                    sb.append("Internal error: ");
                    sb.append(message);
                    String sb2 = sb.toString();
                    tm tmVar = (tm) vmVar;
                    Parcel ZcicS = tmVar.ZcicS();
                    ZcicS.writeString(sb2);
                    tmVar.WAs82OgJ(ZcicS, 2);
                    break;
                } catch (RemoteException unused) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                }
            default:
                try {
                    String message2 = th.getMessage();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 16);
                    sb3.append("Internal error: ");
                    sb3.append(message2);
                    String sb4 = sb3.toString();
                    tm tmVar2 = (tm) vmVar;
                    Parcel ZcicS2 = tmVar2.ZcicS();
                    ZcicS2.writeString(sb4);
                    tmVar2.WAs82OgJ(ZcicS2, 2);
                    break;
                } catch (RemoteException unused2) {
                    int i3 = s90.whjgU;
                    s90.l844Z();
                    return;
                }
        }
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public final void mo311rGxYDgGQl(Object obj) {
        int i = this.ADIKda;
        boolean Ads_z = this.QVd7WzeM;
        Ads_gRs0vE grs0ve = this.ETXmI;
        vm vmVar = this.AAWjF6fH;
        switch (i) {
            case 0:
                List<Uri> list = (List) obj;
                try {
                    grs0ve.getClass();
                    ArrayList arrayList = grs0ve.lfEweIeJ;
                    ArrayList arrayList2 = grs0ve.rDKpR1;
                    rq0 rq0Var = grs0ve.O6GpiiET;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Ads_gRs0vE.kcz1d((Uri) it.next(), arrayList2, arrayList)) {
                                grs0ve.wG8XtF.getAndIncrement();
                            }
                        }
                    }
                    tm tmVar = (tm) vmVar;
                    Parcel ZcicS = tmVar.ZcicS();
                    ZcicS.writeTypedList(list);
                    tmVar.WAs82OgJ(ZcicS, 1);
                    if (grs0ve.LjzdkTaiR || Ads_z) {
                        for (Uri uri : list) {
                            if (Ads_gRs0vE.kcz1d(uri, arrayList2, arrayList)) {
                                rq0Var.whjgU(Ads_gRs0vE.mtpd5pOCx(uri, grs0ve.JDp16, "1").toString(), null, null, null);
                            } else {
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bqTDh76uC)).booleanValue()) {
                                    rq0Var.whjgU(uri.toString(), null, null, null);
                                }
                            }
                        }
                        break;
                    }
                } catch (RemoteException unused) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                    return;
                }
            default:
                ArrayList arrayList3 = (ArrayList) obj;
                try {
                    tm tmVar2 = (tm) vmVar;
                    Parcel ZcicS2 = tmVar2.ZcicS();
                    ZcicS2.writeTypedList(arrayList3);
                    tmVar2.WAs82OgJ(ZcicS2, 1);
                    boolean z2 = grs0ve.v1apS;
                    rq0 rq0Var2 = grs0ve.O6GpiiET;
                    if (z2 || Ads_z) {
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList3.get(i3);
                            i3++;
                            Uri uri2 = (Uri) obj2;
                            if (Ads_gRs0vE.kcz1d(uri2, grs0ve.j8bBm6Bc, grs0ve.Nz1TwXGk)) {
                                rq0Var2.whjgU(Ads_gRs0vE.mtpd5pOCx(uri2, grs0ve.JDp16, "1").toString(), null, null, null);
                            } else {
                                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bqTDh76uC)).booleanValue()) {
                                    rq0Var2.whjgU(uri2.toString(), null, null, null);
                                }
                            }
                        }
                        break;
                    }
                } catch (RemoteException unused2) {
                    int i4 = s90.whjgU;
                    s90.l844Z();
                }
        }
    }
}
