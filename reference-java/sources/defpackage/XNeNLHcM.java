package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class XNeNLHcM implements DzgBfVgY {
    public final /* synthetic */ dLG4I HFMOOd6dn;
    public final /* synthetic */ OeH2scV0n UgSSdblux;
    public final /* synthetic */ clnTCv2M ezDzCv6;
    public final String f6rOkeW;
    public final /* synthetic */ String l844Z;
    public final /* synthetic */ HZG6iE9 pCMOplmOO;
    public final /* synthetic */ BiWD0 ul9uLJUM;
    public final yLL1s whjgU = new yLL1s(0, 0, 1);

    public XNeNLHcM(clnTCv2M clntcv2m, BiWD0 biWD0, String str, OeH2scV0n oeH2scV0n, dLG4I dlg4i, HZG6iE9 hZG6iE9) {
        this.ezDzCv6 = clntcv2m;
        this.ul9uLJUM = biWD0;
        this.l844Z = str;
        this.UgSSdblux = oeH2scV0n;
        this.HFMOOd6dn = dlg4i;
        this.pCMOplmOO = hZG6iE9;
        this.f6rOkeW = clntcv2m.nwFVZElZ();
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        BiWD0 biWD0;
        String str;
        String str2;
        List list;
        I3SCFW i3scfw;
        List list2;
        List list3;
        yahm6B yahm6b;
        I3SCFW i3scfw2 = (I3SCFW) this.UgSSdblux.f6rOkeW();
        BiWD0 biWD02 = this.ul9uLJUM;
        String str3 = this.l844Z;
        List ADIKda = biWD02.ADIKda(str3, "pathShape");
        i3scfw2.getClass();
        List list4 = i3scfw2.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        for (Object obj : ADIKda) {
            if (((AXn6vn2N) obj).VqSO4Lt != null) {
                arrayList.add(obj);
            }
        }
        AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(j, j2, arrayList);
        if (jFnKp == null) {
            ArrayList j8bBm6Bc = EffectDef_VVuLd.j8bBm6Bc(EffectDef_VVuLd.nxY6Wnl(i3scfw2, ADIKda, j), iSrlW8ZYG.ADIKda);
            i3scfw = i3scfw2;
            list = ADIKda;
            list2 = list4;
            biWD0 = biWD02;
            str = str3;
            str2 = "pathShape";
            yahm6b = new yahm6B(list2, BVWVeKmIb.pKfbhz1(BVWVeKmIb.Iae6nVod2(list, new AXn6vn2N(null, j, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, j8bBm6Bc, null, null, 1785)), new H6eEapd(21)));
        } else {
            biWD0 = biWD02;
            str = str3;
            str2 = "pathShape";
            list = ADIKda;
            i3scfw = i3scfw2;
            list2 = list4;
            if (arrayList.size() == 1) {
                List list5 = jFnKp.VqSO4Lt;
                list5.getClass();
                list3 = EffectDef_VVuLd.j8bBm6Bc(list5, list2);
            } else {
                list3 = list2;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj2).ADIKda, jFnKp.ADIKda)) {
                    arrayList2.add(obj2);
                }
            }
            yahm6b = new yahm6B(list3, arrayList2);
        }
        if (!EffectDef_kpF3wsvz.efpUr(yahm6b.f6rOkeW, list2)) {
            this.HFMOOd6dn.invoke(I3SCFW.f6rOkeW(i3scfw, yahm6b.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022));
        }
        List list6 = yahm6b.whjgU;
        if (EffectDef_kpF3wsvz.efpUr(list6, list)) {
            return;
        }
        biWD0.UgSSdblux(str, str2, list6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.pCMOplmOO.invoke("pathShape", this.ezDzCv6.xud3bMvuI() + " · " + this.f6rOkeW);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        List<AXn6vn2N> ADIKda = this.ul9uLJUM.ADIKda(this.l844Z, "pathShape");
        if (ADIKda.isEmpty()) {
            return false;
        }
        for (AXn6vn2N aXn6vn2N : ADIKda) {
            if (aXn6vn2N.VqSO4Lt != null && Math.abs(aXn6vn2N.AAWjF6fH - j) <= j2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return new Graphics_Owk69U7t(18);
    }

    @Override // defpackage.DzgBfVgY
    public final /* bridge */ /* synthetic */ Object getKey() {
        return "pathShape";
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.f6rOkeW;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        List ADIKda = this.ul9uLJUM.ADIKda(this.l844Z, "pathShape");
        if (ADIKda.isEmpty()) {
            return false;
        }
        Iterator it = ADIKda.iterator();
        while (it.hasNext()) {
            if (((AXn6vn2N) it.next()).VqSO4Lt != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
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
