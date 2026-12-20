package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PoseTrack_I5TUgJER implements HZG6iE9, GDlMcAC, vcdmTr, kmkB5Mu2w, YsV9M, DMmlvZrp, uuCIKQ, InrBp, opumC, nPAygCndc, XXCGk6r, WV2aqH, UftsY, VIdnNesEt, a9Ig0kYq, V23xdQX, DTLZnwC3, AE07N0, ouRKf1 {
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public d1j8kzvbl ETXmI;
    public Object QVd7WzeM;
    public ArrayList yzolvGg;

    public PoseTrack_I5TUgJER(Object obj, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = obj;
    }

    @Override // defpackage.uuCIKQ
    public final /* bridge */ /* synthetic */ Object AAWjF6fH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Integer num) {
        return wZgCypW(obj, obj2, obj3, obj4, obj5, obj6, (PoseTrack_A9wpCYS) obj7, num.intValue());
    }

    @Override // defpackage.nPAygCndc
    public final /* bridge */ /* synthetic */ Object ADIKda(Object obj, Float f, Long l, Long l2, Float f2, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Number number) {
        return QVd7WzeM(obj, f, l, l2, f2, obj2, obj3, obj4, obj5, (PoseTrack_A9wpCYS) obj6, number.intValue());
    }

    public final Object ETXmI(Object obj, Object obj2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 2) : EffectDef_ahYTF0COw.kYyJL6z(1, 2);
        Object obj3 = this.QVd7WzeM;
        obj3.getClass();
        GLRender_Nah0nt.QVd7WzeM(4, obj3);
        Object l844Z = ((vcdmTr) obj3).l844Z(obj, obj2, a9wpCYS, Integer.valueOf(kYyJL6z | i));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(this, obj, obj2, i, 5);
        }
        return l844Z;
    }

    @Override // defpackage.kmkB5Mu2w
    public final /* bridge */ /* synthetic */ Object HFMOOd6dn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return yzolvGg(obj, obj2, obj3, (PoseTrack_A9wpCYS) obj4, ((Number) obj5).intValue());
    }

    public final void K9OlLG(PoseTrack_A9wpCYS a9wpCYS) {
        d1j8kzvbl wG8XtF;
        if (!this.AAWjF6fH || (wG8XtF = a9wpCYS.wG8XtF()) == null) {
            return;
        }
        wG8XtF.whjgU |= 1;
        d1j8kzvbl d1j8kzvblVar = this.ETXmI;
        if (d1j8kzvblVar == null || !d1j8kzvblVar.f6rOkeW() || d1j8kzvblVar == wG8XtF || EffectDef_kpF3wsvz.efpUr(d1j8kzvblVar.ezDzCv6, wG8XtF.ezDzCv6)) {
            this.ETXmI = wG8XtF;
            return;
        }
        ArrayList arrayList = this.yzolvGg;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.yzolvGg = arrayList2;
            arrayList2.add(wG8XtF);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d1j8kzvbl d1j8kzvblVar2 = (d1j8kzvbl) arrayList.get(i);
            if (d1j8kzvblVar2 == null || !d1j8kzvblVar2.f6rOkeW() || d1j8kzvblVar2 == wG8XtF || EffectDef_kpF3wsvz.efpUr(d1j8kzvblVar2.ezDzCv6, wG8XtF.ezDzCv6)) {
                arrayList.set(i, wG8XtF);
                return;
            }
        }
        arrayList.add(wG8XtF);
    }

    public final Object LyrUgTu(Object obj, Object obj2, Object obj3, Object obj4, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 4) : EffectDef_ahYTF0COw.kYyJL6z(1, 4);
        Object obj5 = this.QVd7WzeM;
        obj5.getClass();
        GLRender_Nah0nt.QVd7WzeM(6, obj5);
        Object UgSSdblux = ((YsV9M) obj5).UgSSdblux(obj, obj2, obj3, obj4, a9wpCYS, Integer.valueOf(i | kYyJL6z));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Bg9QtG(this, obj, obj2, obj3, obj4, i, 0);
        }
        return UgSSdblux;
    }

    public final Object QVd7WzeM(Object obj, Float f, Long l, Long l2, Float f2, Object obj2, Object obj3, Object obj4, Object obj5, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 9) : EffectDef_ahYTF0COw.kYyJL6z(1, 9);
        Object obj6 = this.QVd7WzeM;
        obj6.getClass();
        GLRender_Nah0nt.QVd7WzeM(11, obj6);
        Object ADIKda = ((nPAygCndc) obj6).ADIKda(obj, f, l, l2, f2, obj2, obj3, obj4, obj5, a9wpCYS, Integer.valueOf(i | kYyJL6z));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new kK68jSJK(this, obj, f, l, l2, f2, obj2, obj3, obj4, obj5, i);
        }
        return ADIKda;
    }

    @Override // defpackage.YsV9M
    public final /* bridge */ /* synthetic */ Object UgSSdblux(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return LyrUgTu(obj, obj2, obj3, obj4, (PoseTrack_A9wpCYS) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.HZG6iE9
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ul9uLJUM(((Number) obj2).intValue(), (PoseTrack_A9wpCYS) obj);
    }

    @Override // defpackage.vcdmTr
    public final /* bridge */ /* synthetic */ Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        return ETXmI(obj, obj2, (PoseTrack_A9wpCYS) obj3, ((Number) obj4).intValue());
    }

    public final Object pCMOplmOO(Object obj, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 1) : EffectDef_ahYTF0COw.kYyJL6z(1, 1);
        Object obj2 = this.QVd7WzeM;
        obj2.getClass();
        GLRender_Nah0nt.QVd7WzeM(3, obj2);
        Object whjgU = ((GDlMcAC) obj2).whjgU(obj, a9wpCYS, Integer.valueOf(kYyJL6z | i));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new xPNig(this, obj, i, 0);
        }
        return whjgU;
    }

    public final Object ul9uLJUM(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = i | (a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 0) : EffectDef_ahYTF0COw.kYyJL6z(1, 0));
        Object obj = this.QVd7WzeM;
        obj.getClass();
        GLRender_Nah0nt.QVd7WzeM(2, obj);
        Object invoke = ((HZG6iE9) obj).invoke(a9wpCYS, Integer.valueOf(kYyJL6z));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new kd8oJ(2, this, PoseTrack_I5TUgJER.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 0);
        }
        return invoke;
    }

    public final Object wZgCypW(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 6) : EffectDef_ahYTF0COw.kYyJL6z(1, 6);
        Object obj7 = this.QVd7WzeM;
        obj7.getClass();
        GLRender_Nah0nt.QVd7WzeM(8, obj7);
        Object AAWjF6fH = ((uuCIKQ) obj7).AAWjF6fH(obj, obj2, obj3, obj4, obj5, obj6, a9wpCYS, Integer.valueOf(i | kYyJL6z));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_hHIvn(this, obj, obj2, obj3, obj4, obj5, obj6, i);
        }
        return AAWjF6fH;
    }

    @Override // defpackage.GDlMcAC
    public final /* bridge */ /* synthetic */ Object whjgU(Object obj, Object obj2, Object obj3) {
        return pCMOplmOO(obj, (PoseTrack_A9wpCYS) obj2, ((Number) obj3).intValue());
    }

    public final Object yzolvGg(Object obj, Object obj2, Object obj3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(this.ADIKda);
        K9OlLG(a9wpCYS);
        int kYyJL6z = a9wpCYS.HFMOOd6dn(this) ? EffectDef_ahYTF0COw.kYyJL6z(2, 3) : EffectDef_ahYTF0COw.kYyJL6z(1, 3);
        Object obj4 = this.QVd7WzeM;
        obj4.getClass();
        GLRender_Nah0nt.QVd7WzeM(5, obj4);
        Object HFMOOd6dn = ((kmkB5Mu2w) obj4).HFMOOd6dn(obj, obj2, obj3, a9wpCYS, Integer.valueOf(kYyJL6z | i));
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(this, obj, obj2, obj3, i);
        }
        return HFMOOd6dn;
    }
}
