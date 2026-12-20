package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ObGgiBn73 implements DzgBfVgY {
    public final boolean AAWjF6fH;
    public final ToI0c9rWw ADIKda;
    public final /* synthetic */ N1fObMQ ETXmI;
    public final boolean HFMOOd6dn;
    public final /* synthetic */ HZG6iE9 LyrUgTu;
    public final /* synthetic */ u6rhnCywH QVd7WzeM;
    public final ZD4P9q UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final yLL1s l844Z;
    public final boolean pCMOplmOO;
    public final String ul9uLJUM;
    public final /* synthetic */ HZG6iE9 wZgCypW;
    public final String whjgU;
    public final /* synthetic */ bfH7b6 yzolvGg;

    public ObGgiBn73(N1fObMQ n1fObMQ, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92, bfH7b6 bfh7b6, u6rhnCywH u6rhncywh, clnTCv2M clntcv2m) {
        this.QVd7WzeM = u6rhncywh;
        this.ETXmI = n1fObMQ;
        this.yzolvGg = bfh7b6;
        this.LyrUgTu = hZG6iE9;
        this.wZgCypW = hZG6iE92;
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", u6rhncywh.f6rOkeW, ":front");
        this.f6rOkeW = VqSO4Lt;
        this.whjgU = VqSO4Lt;
        this.ezDzCv6 = clntcv2m.mfpnsH1J();
        this.ul9uLJUM = u6rhncywh.whjgU;
        this.l844Z = new yLL1s(-100, 100, 1);
        this.UgSSdblux = ZD4P9q.l844Z;
        this.HFMOOd6dn = true;
        this.pCMOplmOO = true;
        this.ADIKda = new ToI0c9rWw(29);
        this.AAWjF6fH = true;
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return this.UgSSdblux;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        return ModelVideoImportPipeline.JYycKj(this.yzolvGg.pCMOplmOO(this.QVd7WzeM, j));
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return this.ul9uLJUM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [BiWD0] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        ?? QVd7WzeM;
        String str = this.QVd7WzeM.f6rOkeW;
        bfH7b6 bfh7b6 = this.yzolvGg;
        RVPYx rVPYx = bfh7b6.whjgU;
        u6rhnCywH O6GpiiET = bfh7b6.O6GpiiET(str);
        if (O6GpiiET == null) {
            return;
        }
        Zd3i3HDas UgSSdblux = rVPYx.UgSSdblux();
        String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", str, ":front");
        ?? r0 = rVPYx.ETXmI;
        String str2 = bfh7b6.f6rOkeW;
        List ADIKda = r0.ADIKda(str2, VqSO4Lt);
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
            QVd7WzeM = DepthMeshTextureRenderer.QVd7WzeM(ADIKda, HFMOOd6dn, bfh7b6.pCMOplmOO(O6GpiiET, HFMOOd6dn), d24Zke.LINEAR, j3);
        }
        r0.UgSSdblux(str2, VqSO4Lt, QVd7WzeM);
        rVPYx.whjgU(UgSSdblux);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.LyrUgTu.invoke(this.f6rOkeW, this.QVd7WzeM.whjgU + " · " + this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        String str = this.QVd7WzeM.f6rOkeW;
        bfH7b6 bfh7b6 = this.yzolvGg;
        RVPYx rVPYx = bfh7b6.whjgU;
        BiWD0 biWD0 = rVPYx.ETXmI;
        String str2 = bfh7b6.f6rOkeW;
        StringBuilder sb = new StringBuilder("pin:");
        sb.append(str);
        sb.append(":front");
        return DepthMeshTextureRenderer.jFnKp(j, rVPYx.wZgCypW, biWD0.ADIKda(str2, sb.toString())) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        this.yzolvGg.YjE2wtb2(this.QVd7WzeM.f6rOkeW, i);
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        z55NQeg whjgU = this.ETXmI.whjgU(this.yzolvGg.f6rOkeW, this.f6rOkeW);
        return whjgU != null && whjgU.ezDzCv6();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        String str = this.QVd7WzeM.f6rOkeW;
        bfH7b6 bfh7b6 = this.yzolvGg;
        BiWD0 biWD0 = bfh7b6.whjgU.ETXmI;
        String str2 = bfh7b6.f6rOkeW;
        return !biWD0.ADIKda(str2, "pin:" + str + ":front").isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.l844Z;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        this.yzolvGg.kYyJL6z(this.QVd7WzeM.f6rOkeW);
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        this.wZgCypW.invoke(this.f6rOkeW, this.QVd7WzeM.whjgU + " · " + this.ezDzCv6);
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
