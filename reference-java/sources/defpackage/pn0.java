package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pn0 {
    public final sw UgSSdblux;
    public final rq0 ezDzCv6;
    public final zm0 f6rOkeW;
    public final kp0 l844Z;
    public final pq0 ul9uLJUM;
    public final bn0 whjgU;

    public pn0(rq0 rq0Var, pq0 pq0Var, zm0 zm0Var, bn0 bn0Var, sw swVar, kp0 kp0Var) {
        this.f6rOkeW = zm0Var;
        this.whjgU = bn0Var;
        this.ezDzCv6 = rq0Var;
        this.ul9uLJUM = pq0Var;
        this.UgSSdblux = swVar;
        this.l844Z = kp0Var;
    }

    public final void f6rOkeW(ArrayList arrayList, h20 h20Var) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            zm0 zm0Var = this.f6rOkeW;
            if (zm0Var.nATouEU) {
                String str2 = this.whjgU.whjgU;
                pq0 pq0Var = this.ul9uLJUM;
                pq0Var.getClass();
                h32.YjE2wtb2.QVd7WzeM.getClass();
                HRz2F9a hRz2F9a = new HRz2F9a(2, System.currentTimeMillis(), str2, str);
                be0 be0Var = pq0Var.f6rOkeW;
                be0Var.getClass();
                be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
            } else {
                kp0 kp0Var = this.l844Z;
                this.ezDzCv6.whjgU(str, zm0Var.qKXwb9, kp0Var, h20Var);
            }
        }
    }

    public final void whjgU(int i, ArrayList arrayList) {
        h2YQEP YjE2wtb2;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str = (String) obj;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HWwJL)).booleanValue() && sw.whjgU(str)) {
                YjE2wtb2 = this.UgSSdblux.f6rOkeW(str, Ads_k3.HFMOOd6dn.l844Z);
            } else {
                YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(str);
            }
            YjE2wtb2.l844Z(new Ads_z71(YjE2wtb2, i2, new pv(this, i, 11)), kq.f6rOkeW);
        }
    }
}
