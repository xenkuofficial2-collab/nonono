package defpackage;

import android.os.ParcelFileDescriptor;
import android.util.Base64;
import java.Ads_io.InputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final /* synthetic */ class M5e2D implements o71 {
    public final /* synthetic */ int f6rOkeW;
    public static final /* synthetic */ M5e2D whjgU = new M5e2D(0);
    public static final /* synthetic */ M5e2D ezDzCv6 = new M5e2D(1);
    public static final /* synthetic */ M5e2D ul9uLJUM = new M5e2D(3);
    public static final /* synthetic */ M5e2D l844Z = new M5e2D(4);
    public static final /* synthetic */ M5e2D UgSSdblux = new M5e2D(5);
    public static final /* synthetic */ M5e2D HFMOOd6dn = new M5e2D(6);
    public static final /* synthetic */ M5e2D pCMOplmOO = new M5e2D(7);
    public static final /* synthetic */ M5e2D ADIKda = new M5e2D(9);
    public static final /* synthetic */ M5e2D AAWjF6fH = new M5e2D(10);
    public static final /* synthetic */ M5e2D QVd7WzeM = new M5e2D(11);
    public static final /* synthetic */ M5e2D ETXmI = new M5e2D(12);
    public static final /* synthetic */ M5e2D yzolvGg = new M5e2D(13);
    public static final /* synthetic */ M5e2D LyrUgTu = new M5e2D(14);
    public static final /* synthetic */ M5e2D wZgCypW = new M5e2D(16);

    public /* synthetic */ M5e2D(int i) {
        this.f6rOkeW = i;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        int i = -1;
        String str = "";
        int i2 = 0;
        String str2 = null;
        int i3 = 1;
        switch (this.f6rOkeW) {
            case 0:
                return (h2YQEP) ((sv) obj).whjgU.ul9uLJUM();
            case 1:
                Throwable th = (Throwable) obj;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Txec8rBhB)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.UgSSdblux("GetTopicsApiWithRecordObservationActionHandlerUnsampled", th);
                } else {
                    h32.YjE2wtb2.pCMOplmOO.l844Z("GetTopicsApiWithRecordObservationActionHandler", th);
                }
                d41 d41Var = h41.AAWjF6fH;
                return PoseTrack_fr1.YjE2wtb2(new skEnbBKLI(l51.yzolvGg));
            case 2:
                s90.whjgU();
                return c81.AAWjF6fH;
            case 3:
                Throwable th2 = (ExecutionException) obj;
                if (th2.getCause() != null) {
                    th2 = th2.getCause();
                }
                return PoseTrack_fr1.j8bBm6Bc(th2);
            case 4:
                return PoseTrack_fr1.j8bBm6Bc(new gc0(5));
            case 5:
                return PoseTrack_fr1.YjE2wtb2(((cd0) obj).f6rOkeW);
            case 6:
                return c81.AAWjF6fH;
            case 7:
                Throwable th3 = (ExecutionException) obj;
                if (th3.getCause() != null) {
                    th3 = th3.getCause();
                }
                return PoseTrack_fr1.j8bBm6Bc(th3);
            case 8:
                ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
                kq.f6rOkeW.execute(new UI_ut((InputStream) obj, 20, createPipe[1]));
                return PoseTrack_fr1.YjE2wtb2(parcelFileDescriptor);
            case 9:
                return ((Throwable) obj) instanceof TimeoutException ? PoseTrack_fr1.YjE2wtb2(new ci0(Integer.toString(17), i3)) : PoseTrack_fr1.YjE2wtb2(new ci0(str2, i3));
            case 10:
                return PoseTrack_fr1.YjE2wtb2(new ci0((String) obj, i3));
            case 11:
                sIi4PQFt sii4pqft = (sIi4PQFt) obj;
                return sii4pqft == null ? PoseTrack_fr1.YjE2wtb2(new qi0(str2, i, i2)) : PoseTrack_fr1.YjE2wtb2(new qi0(sii4pqft.f6rOkeW, sii4pqft.whjgU, i2));
            case 12:
                skEnbBKLI skenbbkli = (skEnbBKLI) obj;
                if (skenbbkli == null) {
                    return PoseTrack_fr1.YjE2wtb2(new qi0(str, i3, i3));
                }
                dp1 nccOKIk2y = ep1.nccOKIk2y();
                for (AdX6gYaVb adX6gYaVb : skenbbkli.f6rOkeW) {
                    bp1 nccOKIk2y2 = cp1.nccOKIk2y();
                    int i4 = adX6gYaVb.ezDzCv6;
                    nccOKIk2y2.whjgU();
                    ((cp1) nccOKIk2y2.AAWjF6fH).efpUr(i4);
                    long j = adX6gYaVb.whjgU;
                    nccOKIk2y2.whjgU();
                    ((cp1) nccOKIk2y2.AAWjF6fH).wG8XtF(j);
                    long j2 = adX6gYaVb.f6rOkeW;
                    nccOKIk2y2.whjgU();
                    ((cp1) nccOKIk2y2.AAWjF6fH).YjE2wtb2(j2);
                    cp1 cp1Var = (cp1) nccOKIk2y2.ezDzCv6();
                    nccOKIk2y.whjgU();
                    ((ep1) nccOKIk2y.AAWjF6fH).efpUr(cp1Var);
                }
                return PoseTrack_fr1.YjE2wtb2(new qi0(Base64.encodeToString(((ep1) nccOKIk2y.ezDzCv6()).whjgU(), 1), i3, i3));
            case 13:
                sIi4PQFt sii4pqft2 = (sIi4PQFt) obj;
                int i5 = 2;
                return sii4pqft2 == null ? PoseTrack_fr1.YjE2wtb2(new qi0(str2, i, i5)) : PoseTrack_fr1.YjE2wtb2(new qi0(sii4pqft2.f6rOkeW, sii4pqft2.whjgU, i5));
            case 14:
                return c81.AAWjF6fH;
            case 15:
                return PoseTrack_fr1.YjE2wtb2("");
            default:
                UI_ix0 ix0Var = (UI_ix0) obj;
                return PoseTrack_fr1.vnhhF08tq(ix0Var.ul9uLJUM(), new N8jPnP9z(9, ix0Var), t71.ADIKda);
        }
    }
}
