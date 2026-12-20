package defpackage;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class msSkXUQ {
    public long AAWjF6fH;
    public long ADIKda;
    public long ETXmI;
    public final WQyzhWFgF HFMOOd6dn;
    public zi QVd7WzeM;
    public final rFwXNpFs UgSSdblux;
    public final sEvrn f6rOkeW;
    public final MediaCodec_CMVPZf8S l844Z;
    public long pCMOplmOO;
    public final WorkMgr_kKz4q yzolvGg;
    public final WMevd whjgU = new WMevd(3);
    public final UI_gvdXcGa4 ezDzCv6 = new UI_gvdXcGa4(7, (byte) 0);
    public final UI_gvdXcGa4 ul9uLJUM = new UI_gvdXcGa4(7, (byte) 0);

    public msSkXUQ(WorkMgr_kKz4q kkz4q, sEvrn sevrn, rFwXNpFs rfwxnpfs, WQyzhWFgF wQyzhWFgF) {
        this.yzolvGg = kkz4q;
        this.f6rOkeW = sevrn;
        this.UgSSdblux = rfwxnpfs;
        this.HFMOOd6dn = wQyzhWFgF;
        MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S();
        int i = 16;
        if (Integer.bitCount(16) != 1) {
            int highestOneBit = Integer.highestOneBit(15);
            i = highestOneBit + highestOneBit;
        }
        cMVPZf8S.AAWjF6fH = 0;
        cMVPZf8S.QVd7WzeM = -1;
        cMVPZf8S.ETXmI = 0;
        cMVPZf8S.LyrUgTu = new long[i];
        cMVPZf8S.yzolvGg = i - 1;
        this.l844Z = cMVPZf8S;
        this.pCMOplmOO = -9223372036854775807L;
        this.QVd7WzeM = zi.ul9uLJUM;
        this.ADIKda = -9223372036854775807L;
        this.AAWjF6fH = -9223372036854775807L;
    }

    public final void f6rOkeW(long j, long j2) {
        WorkMgr_kKz4q kkz4q = this.yzolvGg;
        ImoVNI imoVNI = (ImoVNI) kkz4q.QVd7WzeM;
        while (true) {
            MediaCodec_CMVPZf8S cMVPZf8S = this.l844Z;
            int i = cMVPZf8S.ETXmI;
            if (i == 0) {
                return;
            }
            if (i == 0) {
                Analytics_hLre3N.yzolvGg();
                return;
            }
            long j3 = ((long[]) cMVPZf8S.LyrUgTu)[cMVPZf8S.AAWjF6fH];
            Long l = (Long) this.ul9uLJUM.rGxYDgGQl(j3);
            if (l != null && l.longValue() != this.ETXmI) {
                this.ETXmI = l.longValue();
                this.f6rOkeW.f6rOkeW(2);
            }
            WQyzhWFgF wQyzhWFgF = this.HFMOOd6dn;
            wQyzhWFgF.f6rOkeW(1000 * j3);
            long j4 = this.ETXmI;
            long whjgU = wQyzhWFgF.whjgU();
            long j5 = wQyzhWFgF.UgSSdblux;
            sEvrn sevrn = this.f6rOkeW;
            WMevd wMevd = this.whjgU;
            int l844Z = sevrn.l844Z(j3, j, j2, j4, false, false, whjgU, j5, wMevd);
            if (l844Z != 5 && l844Z != 4) {
                this.UgSSdblux.f6rOkeW(j3, wMevd.f6rOkeW);
            }
            if (l844Z == 0 || l844Z == 1) {
                this.ADIKda = j3;
                long rj2oTU = cMVPZf8S.rj2oTU();
                zi ziVar = (zi) this.ezDzCv6.rGxYDgGQl(rj2oTU);
                if (ziVar != null && !ziVar.equals(zi.ul9uLJUM) && !ziVar.equals(this.QVd7WzeM)) {
                    this.QVd7WzeM = ziVar;
                    f32 f32Var = new f32();
                    f32Var.O6GpiiET = ziVar.f6rOkeW;
                    f32Var.v1apS = ziVar.whjgU;
                    f32Var.l844Z("video/raw");
                    kkz4q.AAWjF6fH = new i42(f32Var);
                    imoVNI.AAWjF6fH.execute(new iEtDMud(kkz4q, ziVar));
                }
                long nanoTime = l844Z == 0 ? System.nanoTime() : wMevd.whjgU;
                int i2 = sevrn.ul9uLJUM;
                sevrn.ul9uLJUM = 3;
                sevrn.pCMOplmOO.getClass();
                sevrn.UgSSdblux = to0.O6GpiiET(SystemClock.elapsedRealtime());
                int i3 = 0;
                if ((i2 == 3 ? 0 : 1) != 0 && imoVNI.UgSSdblux != null) {
                    imoVNI.AAWjF6fH.execute(new iEtDMud(kkz4q, i3));
                }
                i42 i42Var = (i42) kkz4q.AAWjF6fH;
                long j6 = nanoTime;
                imoVNI.QVd7WzeM.f6rOkeW(rj2oTU, j6, i42Var == null ? new i42(new f32()) : i42Var, null);
                v4y6Ng v4y6ng = (v4y6Ng) imoVNI.ul9uLJUM.remove();
                v4y6ng.ezDzCv6.RB9Whqf(v4y6ng.f6rOkeW, v4y6ng.whjgU, j6);
            } else if (l844Z == 2 || l844Z == 3) {
                this.ADIKda = j3;
                cMVPZf8S.rj2oTU();
                imoVNI.AAWjF6fH.execute(new iEtDMud(kkz4q, r12));
                ((v4y6Ng) imoVNI.ul9uLJUM.remove()).f6rOkeW();
            } else if (l844Z != 4) {
                return;
            } else {
                this.ADIKda = j3;
            }
        }
    }
}
