package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class MB9Ba implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 2;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ MB9Ba(wrznDVW wrzndvw, DataModel_ku1nCC8J ku1ncc8j, NVU1I76T nvu1i76t, Context context, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl3) {
        this.qLct9R1Ik = wrzndvw;
        this.AAWjF6fH = ku1ncc8j;
        this.QVd7WzeM = nvu1i76t;
        this.ETXmI = context;
        this.yzolvGg = clntcv2m;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
        this.VqSO4Lt = rdgezzxe;
        this.K9OlLG = bcoboemnl3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        int i;
        boolean Ads_z;
        int Nz1TwXGk;
        BR5hKZl9 bR5hKZl9;
        List rGxYDgGQl;
        Object obj4;
        Object obj5;
        Timeline_xsf5Ve8AE xsf5ve8ae2;
        int i2;
        boolean z2;
        int Nz1TwXGk2;
        List list;
        Object obj6;
        int i3 = this.ADIKda;
        char c = 2;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj7 = this.VqSO4Lt;
        Object obj8 = this.K9OlLG;
        Object obj9 = this.wZgCypW;
        Object obj10 = this.LyrUgTu;
        Object obj11 = this.yzolvGg;
        Object obj12 = this.ETXmI;
        Object obj13 = this.QVd7WzeM;
        Object obj14 = this.AAWjF6fH;
        Object obj15 = this.qLct9R1Ik;
        switch (i3) {
            case 0:
                NVU1I76T nvu1i76t = (NVU1I76T) obj13;
                Context context = (Context) obj12;
                clnTCv2M clntcv2m = (clnTCv2M) obj11;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj10;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj9;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj7;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj8;
                String str = (String) obj;
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) obj2;
                str.getClass();
                ixqarvkbd.getClass();
                String str2 = ((wrznDVW) obj15).f6rOkeW;
                ListIterator listIterator = ((DataModel_ku1nCC8J) obj14).listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (l3yuamda6.hasNext()) {
                        obj3 = l3yuamda6.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, str2)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) obj3;
                if (wrzndvw == null || (bR5hKZl9 = wrzndvw.ul9uLJUM) == null || (rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9)) == null) {
                    xsf5ve8ae = null;
                } else {
                    Iterator it = rGxYDgGQl.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj4 = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj4).f6rOkeW, str)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    xsf5ve8ae = (Timeline_xsf5Ve8AE) obj4;
                }
                iSrlW8ZYG UgSSdblux = xsf5ve8ae != null ? xsf5ve8ae.UgSSdblux(ixqarvkbd) : null;
                if (UgSSdblux != null) {
                    isrlw8zyg = UgSSdblux;
                }
                long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
                if (isrlw8zyg.size() < 2) {
                    Ads_z = false;
                    Nz1TwXGk = -1;
                } else {
                    List pKfbhz1 = BVWVeKmIb.pKfbhz1(isrlw8zyg, new hmdnWs(20));
                    ListIterator listIterator2 = pKfbhz1.listIterator(pKfbhz1.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            i = -1;
                        } else if (((AXn6vn2N) listIterator2.previous()).AAWjF6fH <= HFMOOd6dn) {
                            i = listIterator2.nextIndex();
                        }
                    }
                    Ads_z = false;
                    Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 0, pKfbhz1.size() - 2);
                }
                if (Nz1TwXGk >= 0) {
                    bcoboemnl.setValue(str);
                    bcoboemnl2.setValue(ixqarvkbd);
                    rdgezzxe.ADIKda(Nz1TwXGk);
                    Timeline_G5BExk.RB9Whqf(bcoboemnl3, true);
                    break;
                } else {
                    UI_exqX7Ra.whjgU(context, clntcv2m.J62M4L58q(), Ads_z);
                    break;
                }
                break;
            case 1:
                NVU1I76T nvu1i76t2 = (NVU1I76T) obj13;
                Context context2 = (Context) obj12;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj11;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj10;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj9;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj8;
                DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) obj7;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj15;
                String str3 = (String) obj;
                ixQaRVkBD ixqarvkbd2 = (ixQaRVkBD) obj2;
                str3.getClass();
                ixqarvkbd2.getClass();
                ListIterator listIterator3 = ((DataModel_ku1nCC8J) obj14).listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator3;
                    if (l3yuamda62.hasNext()) {
                        obj5 = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj5).f6rOkeW, (String) bcoboemnl4.getValue())) {
                        }
                    } else {
                        obj5 = null;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj5;
                BR5hKZl9 bR5hKZl92 = wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null;
                yNf4kkN ynf4kkn = bR5hKZl92 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl92 : null;
                if (ynf4kkn == null || (list = ynf4kkn.LyrUgTu) == null) {
                    xsf5ve8ae2 = null;
                } else {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj6 = it2.next();
                            if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) obj6).f6rOkeW, str3)) {
                            }
                        } else {
                            obj6 = null;
                        }
                    }
                    xsf5ve8ae2 = (Timeline_xsf5Ve8AE) obj6;
                }
                iSrlW8ZYG UgSSdblux2 = xsf5ve8ae2 != null ? xsf5ve8ae2.UgSSdblux(ixqarvkbd2) : null;
                if (UgSSdblux2 != null) {
                    isrlw8zyg = UgSSdblux2;
                }
                long HFMOOd6dn2 = nvu1i76t2.HFMOOd6dn();
                if (isrlw8zyg.size() < 2) {
                    z2 = false;
                    Nz1TwXGk2 = -1;
                } else {
                    List pKfbhz12 = BVWVeKmIb.pKfbhz1(isrlw8zyg, new hmdnWs(20));
                    ListIterator listIterator4 = pKfbhz12.listIterator(pKfbhz12.size());
                    while (true) {
                        if (listIterator4.hasPrevious()) {
                            char c2 = c;
                            ListIterator listIterator5 = listIterator4;
                            if (((AXn6vn2N) listIterator4.previous()).AAWjF6fH <= HFMOOd6dn2) {
                                i2 = listIterator5.nextIndex();
                            } else {
                                listIterator4 = listIterator5;
                                c = c2;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    z2 = false;
                    Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(i2, 0, pKfbhz12.size() - 2);
                }
                if (Nz1TwXGk2 >= 0) {
                    bcoboemnl5.setValue(str3);
                    bcoboemnl6.setValue(ixqarvkbd2);
                    rdgezzxe2.ADIKda(Nz1TwXGk2);
                    Timeline_G5BExk.RB9Whqf(bcoboemnl7, true);
                    break;
                } else {
                    UI_exqX7Ra.whjgU(context2, clntcv2m2.J62M4L58q(), z2);
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                Timeline_an1.LyrUgTu((String) obj15, (String) obj14, (ArrayList) obj13, (qR9uKQjPj) obj12, (dLG4I) obj11, (String) obj10, (dLG4I) obj9, (OeH2scV0n) obj8, (OeH2scV0n) obj7, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(100687873));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ MB9Ba(DataModel_ku1nCC8J ku1ncc8j, NVU1I76T nvu1i76t, Context context, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl4) {
        this.AAWjF6fH = ku1ncc8j;
        this.QVd7WzeM = nvu1i76t;
        this.ETXmI = context;
        this.yzolvGg = clntcv2m;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
        this.K9OlLG = bcoboemnl3;
        this.VqSO4Lt = rdgezzxe;
        this.qLct9R1Ik = bcoboemnl4;
    }

    public /* synthetic */ MB9Ba(String str, String str2, ArrayList arrayList, qR9uKQjPj qr9ukqjpj, dLG4I dlg4i, String str3, dLG4I dlg4i2, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, int i) {
        this.qLct9R1Ik = str;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = arrayList;
        this.ETXmI = qr9ukqjpj;
        this.yzolvGg = dlg4i;
        this.LyrUgTu = str3;
        this.wZgCypW = dlg4i2;
        this.K9OlLG = oeH2scV0n;
        this.VqSO4Lt = oeH2scV0n2;
    }
}
