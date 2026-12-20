package androidx.compose.animation;

import defpackage.A9wpCYS;
import defpackage.Ag92vGOx1;
import defpackage.AkL4EL2G4;
import defpackage.Aws96;
import defpackage.B4nhmkOZi;
import defpackage.FIgRr;
import defpackage.FomSV;
import defpackage.GDlMcAC;
import defpackage.GWilsr;
import defpackage.GrIF41zF;
import defpackage.H6OWkXZ5h;
import defpackage.HFC7p;
import defpackage.HZG6iE9;
import defpackage.I5TUgJER;
import defpackage.KJ6awnFR5;
import defpackage.MPkTA3x;
import defpackage.OeH2scV0n;
import defpackage.OsQUgce;
import defpackage.OyROpxXu;
import defpackage.PLJptS;
import defpackage.QXZcO;
import defpackage.SLvc5Mh;
import defpackage.SQUvBp;
import defpackage.Skjdi;
import defpackage.TLID7F;
import defpackage.UXKMcjV;
import defpackage.V5wTnZ;
import defpackage.VUmIO4Fy;
import defpackage.VpsVD;
import defpackage.YycEtMW9G;
import defpackage.aeKBw8qF;
import defpackage.b2K87u;
import defpackage.bcOBOeMNL;
import defpackage.cQjvd1e;
import defpackage.d1j8kzvbl;
import defpackage.dLG4I;
import defpackage.dw;
import defpackage.hao1Yv;
import defpackage.iXgMV;
import defpackage.kpF3wsvz;
import defpackage.lVLK6S;
import defpackage.lpDEzQ097;
import defpackage.makpzB;
import defpackage.msyZfDThs;
import defpackage.s6jImW7A;
import defpackage.ss1;
import defpackage.swH9a;
import defpackage.uz;
import defpackage.v9PYFr2V;
import defpackage.vg0;
import defpackage.w9Pcw;
import defpackage.wMIEmhTEE;
import defpackage.xCH0laY5;
import defpackage.xxxBs8;
import java.util.Map;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class X5PRUel {
    public static xxxBs8 HFMOOd6dn(xxxBs8 xxxbs8) {
        Map map = hao1Yv.f6rOkeW;
        return dw.u7AVZt5(xxxbs8).l844Z(new SizeAnimationModifierElement(vg0.nATouEU(MPkTA3x.ezDzCv6, 400.0f, 1, new YycEtMW9G(4294967297L))));
    }

    public static final void UgSSdblux(makpzB makpzb, dLG4I dlg4i, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i) {
        int i2;
        PLJptS pLJptS2;
        FomSV fomSV2;
        I5TUgJER i5TUgJER2;
        a9wpCYS.tGbU5au(1706321816);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(makpzb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            pLJptS2 = pLJptS;
            i2 |= a9wpCYS.HFMOOd6dn(pLJptS2) ? 2048 : 1024;
        } else {
            pLJptS2 = pLJptS;
        }
        if ((i & 24576) == 0) {
            fomSV2 = fomSV;
            i2 |= a9wpCYS.HFMOOd6dn(fomSV2) ? 16384 : 8192;
        } else {
            fomSV2 = fomSV;
        }
        if ((i & 196608) == 0) {
            i5TUgJER2 = i5TUgJER;
            i2 |= a9wpCYS.ADIKda(i5TUgJER2) ? 131072 : Parser.ARGC_LIMIT;
        } else {
            i5TUgJER2 = i5TUgJER;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            int i3 = i2 & Token.DOT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z || NypfFTf == ss1Var) {
                NypfFTf = new cQjvd1e(dlg4i, makpzb);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 whjgU = androidx.compose.ui.layout.X5PRUel.whjgU(xxxbs8, (GDlMcAC) NypfFTf);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = B4nhmkOZi.qLct9R1Ik;
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            f6rOkeW(makpzb, dlg4i, whjgU, pLJptS2, fomSV2, (HZG6iE9) NypfFTf2, i5TUgJER2, a9wpCYS, 196608 | i4 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new lVLK6S(makpzb, dlg4i, xxxbs8, pLJptS, fomSV, i5TUgJER, i);
        }
    }

    public static final void ezDzCv6(makpzB makpzb, dLG4I dlg4i, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(-1699747442);
        int i2 = i | (a9wpCYS.HFMOOd6dn(makpzb) ? 4 : 2) | 384 | (a9wpCYS.HFMOOd6dn(pLJptS) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(fomSV) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            UgSSdblux(makpzb, dlg4i, ag92vGOx1, pLJptS, fomSV, i5TUgJER, a9wpCYS, i2 & 524286);
            xxxbs82 = ag92vGOx1;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new OsQUgce(makpzb, dlg4i, xxxbs82, pLJptS, fomSV, i5TUgJER, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v33, types: [I5TUgJER] */
    /* JADX WARN: Type inference failed for: r35v0, types: [A9wpCYS, java.lang.Object] */
    public static final void f6rOkeW(makpzB makpzb, dLG4I dlg4i, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, HZG6iE9 hZG6iE9, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i) {
        int i2;
        I5TUgJER i5TUgJER2;
        int i3;
        int i4;
        xCH0laY5 xch0lay5;
        xCH0laY5 xch0lay52;
        xCH0laY5 xch0lay53;
        xCH0laY5 xch0lay54;
        boolean z;
        xCH0laY5 xch0lay55;
        xCH0laY5 xch0lay56;
        makpzB makpzb2;
        FomSV fomSV2;
        PLJptS pLJptS2;
        boolean z2;
        I5TUgJER i5TUgJER3;
        a9wpCYS.tGbU5au(1912839215);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(makpzb) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(pLJptS) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(fomSV) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 131072 : Parser.ARGC_LIMIT;
        }
        int i5 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i5 |= a9wpCYS.ADIKda(i5TUgJER) ? 8388608 : 4194304;
        }
        if (!a9wpCYS.EdgpIq(i5 & 1, (4793491 & i5) != 4793490)) {
            i5TUgJER2 = i5TUgJER;
            a9wpCYS.VIhQS3();
        } else if (((Boolean) dlg4i.invoke(makpzb.ul9uLJUM.getValue())).booleanValue() || ((Boolean) dlg4i.invoke(makpzb.ezDzCv6())).booleanValue() || makpzb.HFMOOd6dn() || makpzb.ul9uLJUM()) {
            a9wpCYS.rinpGNjq6(-232323267);
            int i6 = i5 & 14;
            int i7 = i6 | 48;
            int i8 = i7 & 14;
            boolean z3 = ((i8 ^ 6) > 4 && a9wpCYS.HFMOOd6dn(makpzb)) || (i7 & 6) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (z3 || NypfFTf == ss1Var) {
                NypfFTf = makpzb.ezDzCv6();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            if (makpzb.HFMOOd6dn()) {
                NypfFTf = makpzb.ezDzCv6();
            }
            a9wpCYS.rinpGNjq6(1844425648);
            swH9a pCMOplmOO = pCMOplmOO(makpzb, dlg4i, NypfFTf, a9wpCYS);
            a9wpCYS.VqSO4Lt(false);
            Object value = makpzb.ul9uLJUM.getValue();
            a9wpCYS.rinpGNjq6(1844425648);
            swH9a pCMOplmOO2 = pCMOplmOO(makpzb, dlg4i, value, a9wpCYS);
            a9wpCYS.VqSO4Lt(false);
            int i9 = i8 | 3072;
            int i10 = SQUvBp.f6rOkeW;
            int i11 = (i9 & 14) ^ 6;
            boolean z4 = (i11 > 4 && a9wpCYS.HFMOOd6dn(makpzb)) || (i9 & 6) == 4;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (z4 || NypfFTf2 == ss1Var) {
                i3 = i5;
                i4 = i9;
                NypfFTf2 = new makpzB(new GrIF41zF(pCMOplmOO), makpzb, H6OWkXZ5h.rGxYDgGQl(makpzb.ezDzCv6, " > EnterExitTransition", new StringBuilder()));
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                i3 = i5;
                i4 = i9;
            }
            makpzB makpzb3 = (makpzB) NypfFTf2;
            boolean HFMOOd6dn = ((i11 > 4 && a9wpCYS.HFMOOd6dn(makpzb)) || (i4 & 6) == 4) | a9wpCYS.HFMOOd6dn(makpzb3);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf3 == ss1Var) {
                NypfFTf3 = new HFC7p(makpzb, 26, makpzb3);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            wMIEmhTEE.pCMOplmOO(makpzb3, (dLG4I) NypfFTf3, a9wpCYS);
            if (makpzb.HFMOOd6dn()) {
                makpzb3.AAWjF6fH(pCMOplmOO, pCMOplmOO2);
            } else {
                makpzb3.QVd7WzeM(pCMOplmOO2);
                makpzb3.QVd7WzeM.setValue(Boolean.FALSE);
            }
            bcOBOeMNL nxY6Wnl = lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS);
            Object ezDzCv6 = makpzb3.ezDzCv6();
            V5wTnZ v5wTnZ = makpzb3.ul9uLJUM;
            Object invoke = hZG6iE9.invoke(ezDzCv6, v5wTnZ.getValue());
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(makpzb3) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            if (HFMOOd6dn2 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new AkL4EL2G4(makpzb3, nxY6Wnl, skjdi, 5);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL BeCsUfuE = lpDEzQ097.BeCsUfuE(a9wpCYS, (HZG6iE9) NypfFTf4, invoke);
            Object ezDzCv62 = makpzb3.ezDzCv6();
            swH9a swh9a = swH9a.QVd7WzeM;
            if (ezDzCv62 == swh9a && v5wTnZ.getValue() == swh9a && ((Boolean) BeCsUfuE.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(-230155437);
                a9wpCYS.VqSO4Lt(false);
                i5TUgJER3 = i5TUgJER;
                z2 = false;
            } else {
                a9wpCYS.rinpGNjq6(-231293261);
                boolean z5 = i6 == 4;
                Object NypfFTf5 = a9wpCYS.NypfFTf();
                if (z5 || NypfFTf5 == ss1Var) {
                    NypfFTf5 = new TLID7F();
                    a9wpCYS.IlzY9q(NypfFTf5);
                }
                TLID7F tlid7f = (TLID7F) NypfFTf5;
                UXKMcjV uXKMcjV = Aws96.f6rOkeW;
                Object NypfFTf6 = a9wpCYS.NypfFTf();
                if (NypfFTf6 == ss1Var) {
                    NypfFTf6 = KJ6awnFR5.rj2oTU;
                    a9wpCYS.IlzY9q(NypfFTf6);
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf6;
                boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(makpzb3);
                Object NypfFTf7 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn3 || NypfFTf7 == ss1Var) {
                    NypfFTf7 = lpDEzQ097.Nz1TwXGk(pLJptS);
                    a9wpCYS.IlzY9q(NypfFTf7);
                }
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf7;
                Object ezDzCv63 = makpzb3.ezDzCv6();
                Object value2 = v5wTnZ.getValue();
                swH9a swh9a2 = swH9a.AAWjF6fH;
                if (ezDzCv63 == value2 && makpzb3.ezDzCv6() == swh9a2) {
                    if (makpzb3.HFMOOd6dn()) {
                        bcoboemnl.setValue(pLJptS);
                    } else {
                        bcoboemnl.setValue(PLJptS.whjgU);
                    }
                } else if (v5wTnZ.getValue() == swh9a2) {
                    bcoboemnl.setValue(((PLJptS) bcoboemnl.getValue()).f6rOkeW(pLJptS));
                }
                PLJptS pLJptS3 = (PLJptS) bcoboemnl.getValue();
                boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(makpzb3);
                Object NypfFTf8 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf8 == ss1Var) {
                    NypfFTf8 = lpDEzQ097.Nz1TwXGk(fomSV);
                    a9wpCYS.IlzY9q(NypfFTf8);
                }
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf8;
                if (makpzb3.ezDzCv6() == v5wTnZ.getValue() && makpzb3.ezDzCv6() == swh9a2) {
                    if (makpzb3.HFMOOd6dn()) {
                        bcoboemnl2.setValue(fomSV);
                    } else {
                        bcoboemnl2.setValue(FomSV.whjgU);
                    }
                } else if (v5wTnZ.getValue() != swh9a2) {
                    bcoboemnl2.setValue(((FomSV) bcoboemnl2.getValue()).f6rOkeW(fomSV));
                }
                FomSV fomSV3 = (FomSV) bcoboemnl2.getValue();
                OyROpxXu oyROpxXu = pLJptS3.f6rOkeW;
                OyROpxXu oyROpxXu2 = fomSV3.f6rOkeW;
                boolean z6 = (oyROpxXu.whjgU == null && oyROpxXu2.whjgU == null) ? false : true;
                a9wpCYS.rinpGNjq6(133944080);
                a9wpCYS.VqSO4Lt(false);
                if (z6) {
                    a9wpCYS.rinpGNjq6(134035871);
                    UXKMcjV uXKMcjV2 = uz.LyrUgTu;
                    Object NypfFTf9 = a9wpCYS.NypfFTf();
                    if (NypfFTf9 == ss1Var) {
                        NypfFTf9 = "Built-in shrink/expand";
                        a9wpCYS.IlzY9q("Built-in shrink/expand");
                    }
                    xch0lay5 = SQUvBp.whjgU(makpzb3, uXKMcjV2, (String) NypfFTf9, a9wpCYS);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(134146695);
                    a9wpCYS.VqSO4Lt(false);
                    xch0lay5 = null;
                }
                if (z6) {
                    a9wpCYS.rinpGNjq6(134220321);
                    UXKMcjV uXKMcjV3 = uz.yzolvGg;
                    xch0lay52 = xch0lay5;
                    Object NypfFTf10 = a9wpCYS.NypfFTf();
                    if (NypfFTf10 == ss1Var) {
                        NypfFTf10 = "Built-in InterruptionHandlingOffset";
                        a9wpCYS.IlzY9q("Built-in InterruptionHandlingOffset");
                    }
                    xch0lay53 = SQUvBp.whjgU(makpzb3, uXKMcjV3, (String) NypfFTf10, a9wpCYS);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    xch0lay52 = xch0lay5;
                    a9wpCYS.rinpGNjq6(134390727);
                    a9wpCYS.VqSO4Lt(false);
                    xch0lay53 = null;
                }
                boolean z7 = !z6;
                UXKMcjV uXKMcjV4 = uz.HFMOOd6dn;
                xCH0laY5 xch0lay57 = xch0lay53;
                boolean z8 = (oyROpxXu.f6rOkeW == null && oyROpxXu2.f6rOkeW == null) ? false : true;
                boolean z9 = (oyROpxXu.ezDzCv6 == null && oyROpxXu2.ezDzCv6 == null) ? false : true;
                if (z8) {
                    a9wpCYS.rinpGNjq6(-703859581);
                    Object NypfFTf11 = a9wpCYS.NypfFTf();
                    if (NypfFTf11 == ss1Var) {
                        NypfFTf11 = "Built-in alpha";
                        a9wpCYS.IlzY9q("Built-in alpha");
                    }
                    xch0lay54 = SQUvBp.whjgU(makpzb3, uXKMcjV4, (String) NypfFTf11, a9wpCYS);
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    a9wpCYS.rinpGNjq6(-703690136);
                    a9wpCYS.VqSO4Lt(false);
                    xch0lay54 = null;
                }
                if (z9) {
                    a9wpCYS.rinpGNjq6(-703622493);
                    Object NypfFTf12 = a9wpCYS.NypfFTf();
                    if (NypfFTf12 == ss1Var) {
                        NypfFTf12 = "Built-in scale";
                        a9wpCYS.IlzY9q("Built-in scale");
                    }
                    xch0lay55 = SQUvBp.whjgU(makpzb3, uXKMcjV4, (String) NypfFTf12, a9wpCYS);
                    z = false;
                    a9wpCYS.VqSO4Lt(false);
                } else {
                    z = false;
                    a9wpCYS.rinpGNjq6(-703453048);
                    a9wpCYS.VqSO4Lt(false);
                    xch0lay55 = null;
                }
                if (z9) {
                    a9wpCYS.rinpGNjq6(-703375392);
                    xch0lay56 = SQUvBp.whjgU(makpzb3, Aws96.f6rOkeW, "TransformOriginInterruptionHandling", a9wpCYS);
                    a9wpCYS.VqSO4Lt(z);
                } else {
                    a9wpCYS.rinpGNjq6(-703203064);
                    a9wpCYS.VqSO4Lt(z);
                    xch0lay56 = null;
                }
                boolean ADIKda = a9wpCYS.ADIKda(xch0lay54) | a9wpCYS.HFMOOd6dn(pLJptS3) | a9wpCYS.HFMOOd6dn(fomSV3) | a9wpCYS.ADIKda(xch0lay55) | a9wpCYS.HFMOOd6dn(makpzb3) | a9wpCYS.ADIKda(xch0lay56);
                Object NypfFTf13 = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf13 == ss1Var) {
                    makpzb2 = makpzb3;
                    fomSV2 = fomSV3;
                    pLJptS2 = pLJptS3;
                    NypfFTf13 = new VpsVD(xch0lay54, xch0lay55, makpzb2, pLJptS2, fomSV2, xch0lay56);
                    a9wpCYS.IlzY9q(NypfFTf13);
                } else {
                    makpzb2 = makpzb3;
                    fomSV2 = fomSV3;
                    pLJptS2 = pLJptS3;
                }
                VpsVD vpsVD = (VpsVD) NypfFTf13;
                boolean pCMOplmOO3 = a9wpCYS.pCMOplmOO(z7) | a9wpCYS.HFMOOd6dn(oeH2scV0n);
                Object NypfFTf14 = a9wpCYS.NypfFTf();
                if (pCMOplmOO3 || NypfFTf14 == ss1Var) {
                    NypfFTf14 = new QXZcO(oeH2scV0n, z7);
                    a9wpCYS.IlzY9q(NypfFTf14);
                }
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 l844Z = androidx.compose.ui.graphics.X5PRUel.f6rOkeW(ag92vGOx1, (dLG4I) NypfFTf14).l844Z(new EnterExitTransitionElement(makpzb2, xch0lay52, xch0lay57, pLJptS2, fomSV2, oeH2scV0n, vpsVD));
                a9wpCYS.rinpGNjq6(-7429769);
                a9wpCYS.VqSO4Lt(false);
                xxxBs8 l844Z2 = xxxbs8.l844Z(l844Z.l844Z(ag92vGOx1));
                Object NypfFTf15 = a9wpCYS.NypfFTf();
                if (NypfFTf15 == ss1Var) {
                    NypfFTf15 = new iXgMV(tlid7f);
                    a9wpCYS.IlzY9q(NypfFTf15);
                }
                iXgMV ixgmv = (iXgMV) NypfFTf15;
                int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
                xxxBs8 hnbcH = wMIEmhTEE.hnbcH(a9wpCYS, l844Z2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ixgmv);
                s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
                B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS.w1oFEcp8 || !kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
                }
                s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
                ?? r2 = i5TUgJER;
                r2.whjgU(tlid7f, a9wpCYS, Integer.valueOf((i3 >> 18) & Token.DOT));
                a9wpCYS.VqSO4Lt(true);
                z2 = false;
                a9wpCYS.VqSO4Lt(false);
                i5TUgJER3 = r2;
            }
            a9wpCYS.VqSO4Lt(z2);
            i5TUgJER2 = i5TUgJER3;
        } else {
            a9wpCYS.rinpGNjq6(-230149485);
            a9wpCYS.VqSO4Lt(false);
            i5TUgJER2 = i5TUgJER;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new VUmIO4Fy(makpzb, dlg4i, xxxbs8, pLJptS, fomSV, hZG6iE9, i5TUgJER2, i);
        }
    }

    public static final void l844Z(boolean z, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, String str, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i, int i2) {
        int i3;
        xxxBs8 xxxbs82;
        PLJptS pLJptS2;
        FomSV fomSV2;
        String str2;
        a9wpCYS.tGbU5au(1799879339);
        if ((i & 48) == 0) {
            i3 = (a9wpCYS.pCMOplmOO(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 384;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 3456;
        } else if ((i & 3072) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(pLJptS) ? 2048 : 1024;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(fomSV) ? 16384 : 8192;
        }
        int i7 = i4 | 196608;
        if ((1572864 & i) == 0) {
            i7 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
        }
        if (a9wpCYS.EdgpIq(i7 & 1, (599185 & i7) != 599184)) {
            if (i5 != 0) {
                pLJptS = Aws96.ul9uLJUM(null, 3).f6rOkeW(Aws96.ezDzCv6(null, 15));
            }
            fomSV2 = i6 != 0 ? Aws96.l844Z(null, 3).f6rOkeW(Aws96.pCMOplmOO(null, 15)) : fomSV;
            int i8 = i7 >> 3;
            makpzB l844Z = SQUvBp.l844Z(Boolean.valueOf(z), "AnimatedVisibility", a9wpCYS, (i8 & 14) | ((i7 >> 12) & Token.DOT), 0);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = b2K87u.u7AVZt5;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxbs82 = Ag92vGOx1.f6rOkeW;
            pLJptS2 = pLJptS;
            UgSSdblux(l844Z, (dLG4I) NypfFTf, xxxbs82, pLJptS2, fomSV2, i5TUgJER, a9wpCYS, (i7 & 57344) | (i7 & 896) | 48 | (i7 & 7168) | (i8 & 458752));
            str2 = "AnimatedVisibility";
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            pLJptS2 = pLJptS;
            fomSV2 = fomSV;
            str2 = str;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new GWilsr(z, xxxbs82, pLJptS2, fomSV2, str2, i5TUgJER, i, i2);
        }
    }

    public static final swH9a pCMOplmOO(makpzB makpzb, dLG4I dlg4i, Object obj, A9wpCYS a9wpCYS) {
        a9wpCYS.QsFrG(-422486105, makpzb);
        boolean HFMOOd6dn = makpzb.HFMOOd6dn();
        swH9a swh9a = swH9a.ADIKda;
        swH9a swh9a2 = swH9a.QVd7WzeM;
        swH9a swh9a3 = swH9a.AAWjF6fH;
        if (HFMOOd6dn) {
            a9wpCYS.rinpGNjq6(-212146657);
            a9wpCYS.VqSO4Lt(false);
            if (((Boolean) dlg4i.invoke(obj)).booleanValue()) {
                swh9a = swh9a3;
            } else if (((Boolean) dlg4i.invoke(makpzb.ezDzCv6())).booleanValue()) {
                swh9a = swh9a2;
            }
        } else {
            a9wpCYS.rinpGNjq6(-211872524);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            if (((Boolean) dlg4i.invoke(makpzb.ezDzCv6())).booleanValue()) {
                bcoboemnl.setValue(Boolean.TRUE);
            }
            if (((Boolean) dlg4i.invoke(obj)).booleanValue()) {
                swh9a = swh9a3;
            } else if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                swh9a = swh9a2;
            }
            a9wpCYS.VqSO4Lt(false);
        }
        a9wpCYS.VqSO4Lt(false);
        return swh9a;
    }

    public static final void ul9uLJUM(boolean z, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, String str, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i) {
        String str2;
        a9wpCYS.tGbU5au(-1448730565);
        int i2 = i | (a9wpCYS.pCMOplmOO(z) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(pLJptS) ? 256 : Token.CATCH) | (a9wpCYS.HFMOOd6dn(fomSV) ? 2048 : 1024) | 24576;
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            makpzB l844Z = SQUvBp.l844Z(Boolean.valueOf(z), "AnimatedVisibility", a9wpCYS, (i2 & 14) | 48, 0);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = b2K87u.kYyJL6z;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            int i3 = i2 << 3;
            UgSSdblux(l844Z, (dLG4I) NypfFTf, xxxbs8, pLJptS, fomSV, i5TUgJER, a9wpCYS, (i3 & 57344) | (i3 & 7168) | 432 | 196608);
            str2 = "AnimatedVisibility";
        } else {
            a9wpCYS.VIhQS3();
            str2 = str;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new w9Pcw(z, xxxbs8, pLJptS, fomSV, str2, i5TUgJER, i);
        }
    }

    public static final void whjgU(GrIF41zF grIF41zF, xxxBs8 xxxbs8, PLJptS pLJptS, FomSV fomSV, String str, I5TUgJER i5TUgJER, A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        String str2;
        a9wpCYS.tGbU5au(657024243);
        int i2 = i | (a9wpCYS.HFMOOd6dn(grIF41zF) ? 4 : 2) | 48 | (a9wpCYS.HFMOOd6dn(pLJptS) ? 256 : Token.CATCH) | 24576;
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            makpzB ul9uLJUM = SQUvBp.ul9uLJUM(grIF41zF, "AnimatedVisibility", a9wpCYS, (i2 & 14) | 48);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = b2K87u.nccOKIk2y;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            UgSSdblux(ul9uLJUM, (dLG4I) NypfFTf, ag92vGOx1, pLJptS, fomSV, i5TUgJER, a9wpCYS, ((i2 << 3) & 7168) | 221616);
            xxxbs82 = ag92vGOx1;
            str2 = "AnimatedVisibility";
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
            str2 = str;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new OsQUgce(grIF41zF, xxxbs82, pLJptS, fomSV, str2, i5TUgJER, i);
        }
    }
}
