package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zOFGtpDgC implements DzgBfVgY {
    public final /* synthetic */ String AAWjF6fH;
    public final boolean ADIKda;
    public final /* synthetic */ boolean ETXmI;
    public final boolean HFMOOd6dn;
    public final /* synthetic */ HZG6iE9 K9OlLG;
    public final /* synthetic */ bfH7b6 LyrUgTu;
    public final /* synthetic */ u6rhnCywH QVd7WzeM;
    public final boolean UgSSdblux;
    public final /* synthetic */ HZG6iE9 VqSO4Lt;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final ZD4P9q l844Z;
    public final tWZdrgNAJ pCMOplmOO;
    public final yLL1s ul9uLJUM;
    public final /* synthetic */ String wZgCypW;
    public final String whjgU;
    public final /* synthetic */ N1fObMQ yzolvGg;

    public zOFGtpDgC(String str, String str2, u6rhnCywH u6rhncywh, boolean Ads_z, N1fObMQ n1fObMQ, bfH7b6 bfh7b6, String str3, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92) {
        this.AAWjF6fH = str;
        this.QVd7WzeM = u6rhncywh;
        this.ETXmI = Ads_z;
        this.yzolvGg = n1fObMQ;
        this.LyrUgTu = bfh7b6;
        this.wZgCypW = str3;
        this.K9OlLG = hZG6iE9;
        this.VqSO4Lt = hZG6iE92;
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = u6rhncywh.whjgU;
        this.ul9uLJUM = Ads_z ? new yLL1s(-720, 720, 1) : new yLL1s(5, 2000, 1);
        this.l844Z = ZD4P9q.l844Z;
        this.UgSSdblux = true;
        this.HFMOOd6dn = true;
        this.pCMOplmOO = new tWZdrgNAJ(16, Ads_z);
        this.ADIKda = true;
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return this.l844Z;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        return ModelVideoImportPipeline.JYycKj(this.LyrUgTu.K9OlLG(this.QVd7WzeM, this.AAWjF6fH, j));
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return this.ezDzCv6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bfH7b6] */
    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        ?? QVd7WzeM;
        String str = this.QVd7WzeM.f6rOkeW;
        ?? r11 = this.LyrUgTu;
        RVPYx rVPYx = r11.whjgU;
        String str2 = this.AAWjF6fH;
        str2.getClass();
        u6rhnCywH O6GpiiET = r11.O6GpiiET(str);
        if (O6GpiiET == null) {
            return;
        }
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        List ADIKda = rVPYx.ETXmI.ADIKda(r11.f6rOkeW, str2);
        long HFMOOd6dn = rVPYx.UgSSdblux.HFMOOd6dn();
        long j3 = rVPYx.wZgCypW;
        AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(HFMOOd6dn, j3, ADIKda);
        if (jFnKp != null) {
            QVd7WzeM = new ArrayList();
            for (Object obj : ADIKda) {
                if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj).ADIKda, jFnKp.ADIKda)) {
                    QVd7WzeM.add(obj);
                }
            }
        } else {
            QVd7WzeM = DepthMeshTextureRenderer.QVd7WzeM(ADIKda, HFMOOd6dn, r11.K9OlLG(O6GpiiET, str2, HFMOOd6dn), d24Zke.LINEAR, j3);
        }
        r11.BeCsUfuE(str2, QVd7WzeM);
        rVPYx.whjgU(UgSSdblux);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return this.UgSSdblux;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.K9OlLG.invoke(this.AAWjF6fH, this.QVd7WzeM.whjgU + " · " + this.whjgU);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        String str = this.AAWjF6fH;
        str.getClass();
        bfH7b6 bfh7b6 = this.LyrUgTu;
        RVPYx rVPYx = bfh7b6.whjgU;
        return DepthMeshTextureRenderer.jFnKp(j, rVPYx.wZgCypW, rVPYx.ETXmI.ADIKda(bfh7b6.f6rOkeW, str)) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        this.LyrUgTu.JDp16(i, this.QVd7WzeM.f6rOkeW, this.AAWjF6fH, this.wZgCypW);
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.f6rOkeW;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        z55NQeg whjgU = this.yzolvGg.whjgU(this.LyrUgTu.f6rOkeW, this.AAWjF6fH);
        return whjgU != null && whjgU.ezDzCv6();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        this.AAWjF6fH.getClass();
        bfH7b6 bfh7b6 = this.LyrUgTu;
        return !bfh7b6.whjgU.ETXmI.ADIKda(bfh7b6.f6rOkeW, r0).isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        this.LyrUgTu.JDp16(this.ETXmI ? TimelineKeyframeEngine.ezDzCv6 : 100.0f, this.QVd7WzeM.f6rOkeW, this.AAWjF6fH, this.wZgCypW);
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        this.VqSO4Lt.invoke(this.AAWjF6fH, this.QVd7WzeM.whjgU + " · " + this.whjgU);
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
