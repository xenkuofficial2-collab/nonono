package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class gB7v92j implements dLG4I {
    public final /* synthetic */ P4hquGJ AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ gB7v92j(P4hquGJ p4hquGJ, ve0l8Zy8R ve0l8zy8r) {
        this.ADIKda = 3;
        this.AAWjF6fH = p4hquGJ;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        boolean Ads_z = false;
        P4hquGJ p4hquGJ = this.AAWjF6fH;
        switch (i) {
            case 0:
                DataModel_V5wTnZ v5wTnZ = p4hquGJ.efpUr.rGxYDgGQl;
                Boolean bool = Boolean.TRUE;
                v5wTnZ.setValue(bool);
                p4hquGJ.efpUr.rj2oTU.setValue(bool);
                P4hquGJ.GzHHoVv(p4hquGJ.efpUr, ((Zmx3Uz2p) obj).AAWjF6fH, p4hquGJ.wG8XtF);
                return bool;
            case 1:
                List list = (List) obj;
                if (p4hquGJ.efpUr.ul9uLJUM() != null) {
                    Op8KtroR ul9uLJUM = p4hquGJ.efpUr.ul9uLJUM();
                    ul9uLJUM.getClass();
                    list.add(ul9uLJUM.f6rOkeW);
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
            case 2:
                P4hquGJ.GzHHoVv(p4hquGJ.efpUr, ((Zmx3Uz2p) obj).AAWjF6fH, p4hquGJ.wG8XtF);
                return Boolean.TRUE;
            default:
                Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) obj;
                if (p4hquGJ.wG8XtF) {
                    IgWn7pu igWn7pu = p4hquGJ.efpUr.l844Z;
                    if (igWn7pu != null) {
                        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new rXOYoBFek(), new ovfyZe(zmx3Uz2p, 1));
                        JA4Hu jA4Hu = p4hquGJ.efpUr;
                        MediaCodec_y40 y40Var = jA4Hu.ul9uLJUM;
                        Net9bky9 net9bky9 = jA4Hu.v1apS;
                        TYxuuP HFMOOd6dn = y40Var.HFMOOd6dn(w1oFEcp8);
                        igWn7pu.f6rOkeW(null, HFMOOd6dn);
                        net9bky9.invoke(HFMOOd6dn);
                    } else {
                        TYxuuP tYxuuP = p4hquGJ.nccOKIk2y;
                        String str = tYxuuP.f6rOkeW.AAWjF6fH;
                        long j = tYxuuP.whjgU;
                        int i2 = daAp3zg.ezDzCv6;
                        String obj2 = FrFCZD.tbvUv(str, (int) (j >> 32), (int) (j & 4294967295L), zmx3Uz2p).toString();
                        int length = zmx3Uz2p.AAWjF6fH.length() + ((int) (p4hquGJ.nccOKIk2y.whjgU >> 32));
                        p4hquGJ.efpUr.v1apS.invoke(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length), obj2));
                    }
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
        }
    }

    public /* synthetic */ gB7v92j(P4hquGJ p4hquGJ, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = p4hquGJ;
    }
}
