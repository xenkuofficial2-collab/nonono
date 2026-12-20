package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class zsgyfLsog {
    public gmEdy1 AAWjF6fH;
    public eZ6IHhe ADIKda;
    public Map HFMOOd6dn;
    public float UgSSdblux;
    public String ezDzCv6;
    public final umLoksz f6rOkeW;
    public Rm7UYhg l844Z;
    public dLG4I pCMOplmOO;
    public AQxJ86p36 ul9uLJUM;
    public Model3D_eCfmV whjgU;

    public zsgyfLsog(umLoksz umloksz) {
        umloksz.getClass();
        this.f6rOkeW = umloksz;
        this.l844Z = new Rm7UYhg();
        this.UgSSdblux = 1.0f;
        this.HFMOOd6dn = LQieKsISC.ADIKda;
        this.pCMOplmOO = new tSurZN(1);
    }

    public final void ezDzCv6(eZ6IHhe ez6ihhe) {
        Object qTFpCLH;
        XehbNexV xehbNexV = ez6ihhe.ul9uLJUM;
        if (xehbNexV == null) {
            return;
        }
        if (ez6ihhe.UgSSdblux == TimelineKeyframeEngine.ezDzCv6 && ez6ihhe.HFMOOd6dn == TimelineKeyframeEngine.ezDzCv6 && ez6ihhe.pCMOplmOO == TimelineKeyframeEngine.ezDzCv6 && ez6ihhe.ADIKda == TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        H2ruV h2ruV = xehbNexV.ul9uLJUM;
        double[] rj2oTU = h2ruV != null ? Graphics_k91.rj2oTU(h2ruV, ez6ihhe.pCMOplmOO) : null;
        float f = ez6ihhe.ADIKda + (rj2oTU == null ? ez6ihhe.pCMOplmOO : 0.0f);
        if (rj2oTU == null) {
            rj2oTU = Graphics_k91.YjE2wtb2();
        }
        ez6ihhe.QVd7WzeM = Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(rj2oTU, Graphics_k91.BeCsUfuE(Graphics_k91.rj2oTU(xehbNexV.ezDzCv6, f), Graphics_k91.BeCsUfuE(Graphics_k91.rj2oTU(xehbNexV.whjgU, ez6ihhe.HFMOOd6dn * 0.4f), Graphics_k91.rj2oTU(xehbNexV.f6rOkeW, ez6ihhe.UgSSdblux * 0.4f)))), ez6ihhe.QVd7WzeM);
        ez6ihhe.UgSSdblux = TimelineKeyframeEngine.ezDzCv6;
        ez6ihhe.HFMOOd6dn = TimelineKeyframeEngine.ezDzCv6;
        ez6ihhe.pCMOplmOO = TimelineKeyframeEngine.ezDzCv6;
        ez6ihhe.ADIKda = TimelineKeyframeEngine.ezDzCv6;
        Model3D_eCfmV ecfmv = this.whjgU;
        if (ecfmv != null) {
            if (!ecfmv.VqSO4Lt.equals(ez6ihhe.f6rOkeW)) {
                ecfmv = null;
            }
            if (ecfmv != null) {
                try {
                    qTFpCLH = Graphics_k91.OR3ZV9Ue(Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(Graphics_k91.NypfFTf(ez6ihhe.ezDzCv6), ez6ihhe.QVd7WzeM)), ez6ihhe.ETXmI);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                H2ruV h2ruV2 = (H2ruV) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                if (h2ruV2 == null) {
                    return;
                }
                ez6ihhe.ETXmI = h2ruV2;
                Model3D_eCfmV rDKpR1 = ecfmv.rDKpR1(ez6ihhe.whjgU, h2ruV2);
                this.whjgU = rDKpR1;
                this.pCMOplmOO.invoke(rDKpR1);
                return;
            }
        }
        ez6ihhe.l844Z = true;
    }

    public final boolean f6rOkeW(float f, float f2, float f3, float f4) {
        eZ6IHhe ez6ihhe = this.ADIKda;
        if (ez6ihhe == null || ez6ihhe.l844Z) {
            return false;
        }
        Float valueOf = Float.valueOf(f4);
        if (f4 <= TimelineKeyframeEngine.ezDzCv6) {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
        ez6ihhe.UgSSdblux = (f / floatValue) + ez6ihhe.UgSSdblux;
        ez6ihhe.HFMOOd6dn = (f2 / floatValue) + ez6ihhe.HFMOOd6dn;
        if (Math.abs(f3) <= Float.MAX_VALUE) {
            ez6ihhe.pCMOplmOO += f3;
        }
        ezDzCv6(ez6ihhe);
        return !ez6ihhe.l844Z;
    }

    public final void whjgU() {
        gmEdy1 gmedy1 = this.AAWjF6fH;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        this.AAWjF6fH = null;
        this.ADIKda = null;
    }
}
