package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class UI_s6jImW7A implements SyYIMECNS {
    public static final /* synthetic */ int AAWjF6fH = 0;
    public static PKZt48 ADIKda;

    public static final boolean AAWjF6fH(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (LyrUgTu((wrznDVW) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static ZD4P9q ETXmI(yLL1s yll1s) {
        yll1s.getClass();
        return ((long) yll1s.AAWjF6fH) - ((long) yll1s.ADIKda) <= 30 ? ZD4P9q.HFMOOd6dn : ZD4P9q.l844Z;
    }

    public static void HFMOOd6dn(StringBuilder sb, Object obj, dLG4I dlg4i) {
        if (dlg4i != null) {
            sb.append((CharSequence) dlg4i.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static final boolean K9OlLG(J0ipPBO j0ipPBO, Object obj, Object obj2) {
        Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(obj);
        if (HFMOOd6dn == null) {
            return false;
        }
        if (!(HFMOOd6dn instanceof Kbp5XgXS7)) {
            if (!HFMOOd6dn.equals(obj2)) {
                return false;
            }
            j0ipPBO.QVd7WzeM(obj);
            return true;
        }
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) HFMOOd6dn;
        boolean ETXmI = kbp5XgXS7.ETXmI(obj2);
        if (ETXmI && kbp5XgXS7.HFMOOd6dn()) {
            j0ipPBO.QVd7WzeM(obj);
        }
        return ETXmI;
    }

    public static int LjzdkTaiR(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static final boolean LyrUgTu(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        ib3rYY ib3ryy = wrzndvw.K9OlLG;
        return (ib3ryy != null && ib3ryy.ezDzCv6()) || EffectDef_VVuLd.rDKpR1(wrzndvw);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object O6GpiiET(long j, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        J7tGwsp7 j7tGwsp7;
        int i;
        DataModel_EyVXRY eyVXRY;
        if (zoQjxgQI instanceof J7tGwsp7) {
            j7tGwsp7 = (J7tGwsp7) zoQjxgQI;
            int i2 = j7tGwsp7.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j7tGwsp7.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = j7tGwsp7.AAWjF6fH;
                i = j7tGwsp7.QVd7WzeM;
                if (i != 0) {
                    rGxYDgGQl(obj);
                    if (j > 0) {
                        DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                        try {
                            j7tGwsp7.ADIKda = eyVXRY2;
                            j7tGwsp7.QVd7WzeM = 1;
                            wW5EYZ ww5eyz = new wW5EYZ(j, j7tGwsp7);
                            eyVXRY2.ADIKda = ww5eyz;
                            Object rj2oTU = rj2oTU(ww5eyz, hZG6iE9);
                            cHVQD chvqd = cHVQD.ADIKda;
                            return rj2oTU == chvqd ? chvqd : rj2oTU;
                        } catch (m8mOYn e) {
                            e = e;
                            eyVXRY = eyVXRY2;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eyVXRY = j7tGwsp7.ADIKda;
                try {
                    rGxYDgGQl(obj);
                    return obj;
                } catch (m8mOYn e2) {
                    e = e2;
                }
                if (e.ADIKda != eyVXRY.ADIKda) {
                    throw e;
                }
                return null;
            }
        }
        j7tGwsp7 = new J7tGwsp7(zoQjxgQI);
        Object obj2 = j7tGwsp7.AAWjF6fH;
        i = j7tGwsp7.QVd7WzeM;
        if (i != 0) {
        }
        if (e.ADIKda != eyVXRY.ADIKda) {
        }
        return null;
    }

    public static final DataModel_QTFpCLH QVd7WzeM(Throwable th) {
        th.getClass();
        return new DataModel_QTFpCLH(th);
    }

    public static final void UgSSdblux(J0ipPBO j0ipPBO, Object obj, Object obj2) {
        int UgSSdblux = j0ipPBO.UgSSdblux(obj);
        boolean Ads_z = UgSSdblux < 0;
        Object obj3 = Ads_z ? null : j0ipPBO.ezDzCv6[UgSSdblux];
        if (obj3 != null) {
            if (obj3 instanceof Kbp5XgXS7) {
                ((Kbp5XgXS7) obj3).f6rOkeW(obj2);
            } else if (obj3 != obj2) {
                Kbp5XgXS7 kbp5XgXS7 = new Kbp5XgXS7();
                kbp5XgXS7.f6rOkeW(obj3);
                kbp5XgXS7.f6rOkeW(obj2);
                obj2 = kbp5XgXS7;
            }
            obj2 = obj3;
        }
        if (!Ads_z) {
            j0ipPBO.ezDzCv6[UgSSdblux] = obj2;
            return;
        }
        int i = ~UgSSdblux;
        j0ipPBO.whjgU[i] = obj;
        j0ipPBO.ezDzCv6[i] = obj2;
    }

    public static final void VqSO4Lt(J0ipPBO j0ipPBO, Object obj) {
        boolean Ads_z;
        long[] jArr = j0ipPBO.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = j0ipPBO.whjgU[i4];
                        Object obj3 = j0ipPBO.ezDzCv6[i4];
                        if (obj3 instanceof Kbp5XgXS7) {
                            Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj3;
                            kbp5XgXS7.ETXmI(obj);
                            Ads_z = kbp5XgXS7.HFMOOd6dn();
                        } else {
                            Ads_z = obj3 == obj;
                        }
                        if (Ads_z) {
                            j0ipPBO.ETXmI(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void ezDzCv6(long j, k9aSAXlAz k9asaxlaz, HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        long j2;
        k9aSAXlAz k9asaxlaz2;
        HZG6iE9 hZG6iE92;
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(396611577);
        int i2 = (a9wpCYS.UgSSdblux(j) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(k9asaxlaz) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(hZG6iE9) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            a9wpCYS2 = a9wpCYS;
            EffectDef_gFtJR2g0.wZgCypW(j, k9asaxlaz, hZG6iE9, a9wpCYS2, i2 & 1022);
            j2 = j;
            k9asaxlaz2 = k9asaxlaz;
            hZG6iE92 = hZG6iE9;
        } else {
            j2 = j;
            k9asaxlaz2 = k9asaxlaz;
            hZG6iE92 = hZG6iE9;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new msJyc6h(j2, k9asaxlaz2, hZG6iE92, i, 1);
        }
    }

    public static String kYyJL6z(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == TimelineKeyframeEngine.ezDzCv6) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final void l844Z(String str, List list, Object obj, dLG4I dlg4i, long j, long j2, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj2;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-557470038);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 32 : 16) | (a9wpCYS.ADIKda(obj) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j2) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i2 & 1, (4793489 & i2) != 4793488)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) obj2).getKey(), obj)) {
                        break;
                    }
                }
            }
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(181908754, new DhQ3Ik(3, j, j2, (DzgBfVgY) obj2), a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1428300759, new PoseTrack_c1PGRj(list, obj, dlg4i, j, j2, (DzgBfVgY) BVWVeKmIb.Jtx7w0m(list), clntcv2m), a9wpCYS), a9wpCYS, ((i2 >> 18) & Token.DOT) | 100666374, 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NmmMZ(str, list, obj, dlg4i, j, j2, oeH2scV0n, xxxbs8, i, 3);
        }
    }

    public static J0ipPBO pCMOplmOO() {
        long[] jArr = aJJ4oDESN.f6rOkeW;
        return new J0ipPBO();
    }

    public static final void qLct9R1Ik(PoseTrack_A9wpCYS a9wpCYS, HZG6iE9 hZG6iE9, Object obj) {
        if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), obj)) {
            a9wpCYS.IlzY9q(obj);
            a9wpCYS.whjgU(hZG6iE9, obj);
        }
    }

    public static final void rGxYDgGQl(Object obj) {
        if (obj instanceof DataModel_QTFpCLH) {
            throw ((DataModel_QTFpCLH) obj).ADIKda;
        }
    }

    public static final Object rj2oTU(wW5EYZ ww5eyz, HZG6iE9 hZG6iE9) {
        Object xVygzJb0X;
        Object EdgpIq;
        EffectDef_gFtJR2g0.Je7HgT(ww5eyz, true, new oIe4E(EffectDef_vg0.JDp16(ww5eyz.LyrUgTu.getContext()).ul9uLJUM(ww5eyz.wZgCypW, ww5eyz, ww5eyz.yzolvGg)));
        try {
            if (hZG6iE9 instanceof NiMjmtpSR) {
                GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
                xVygzJb0X = hZG6iE9.invoke(ww5eyz, ww5eyz);
            } else {
                xVygzJb0X = EffectDef_ahYTF0COw.nRQYckxJL(hZG6iE9, ww5eyz, ww5eyz);
            }
        } catch (Throwable th) {
            xVygzJb0X = new XVygzJb0X(th, false);
        }
        cHVQD chvqd = cHVQD.ADIKda;
        if (xVygzJb0X == chvqd || (EdgpIq = ww5eyz.EdgpIq(xVygzJb0X)) == EffectDef_ts0.l844Z) {
            return chvqd;
        }
        if (EdgpIq instanceof XVygzJb0X) {
            Throwable th2 = ((XVygzJb0X) EdgpIq).f6rOkeW;
            if (!(th2 instanceof m8mOYn)) {
                throw th2;
            }
            if (((m8mOYn) th2).ADIKda != ww5eyz) {
                throw th2;
            }
            if (xVygzJb0X instanceof XVygzJb0X) {
                throw ((XVygzJb0X) xVygzJb0X).f6rOkeW;
            }
        } else {
            xVygzJb0X = EffectDef_ts0.JYycKj(EdgpIq);
        }
        return xVygzJb0X;
    }

    public static int u7AVZt5(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 4;
        }
        return 3;
    }

    public static final void ul9uLJUM(xxxBs8 xxxbs8, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1854833411);
        int i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = PoseTrack_Onhx0.ADIKda;
                a9wpCYS.IlzY9q(NypfFTf);
            }
            BrWb7v brWb7v = (BrWb7v) NypfFTf;
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, xxxbs8);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, brWb7v);
            qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            lwH0w.O6GpiiET(6, i5TUgJER, a9wpCYS, true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_aKkBB3WU(xxxbs8, i5TUgJER, i, 16);
        }
    }

    public static byte v1apS(long j) {
        PoseTrack_ATPsxy9L.ABtCvv(j, "out Ads_of range: %s", (j >> 8) == 0);
        return (byte) j;
    }

    public static final float wZgCypW(PoseTrack_A9wpCYS a9wpCYS) {
        long j = ((UCCmvy) a9wpCYS.QVd7WzeM(YRG76mwM.f6rOkeW)).ETXmI.whjgU.ezDzCv6;
        long j2 = u9TAaBu1a.ETXmI;
        if ((1095216660480L & j) != 4294967296L) {
            j = j2;
        }
        return ((RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO)).wG8XtF(j) / 2.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:299:0x031b, code lost:
    
        if (r34 != false) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x02ec, code lost:
    
        if (r34 != false) goto L204;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0660 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x02f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(final CharSequence charSequence, final HZG6iE9 hZG6iE9, final Yri8mjhjx yri8mjhjx, final GDlMcAC gDlMcAC, final HZG6iE9 hZG6iE92, final HZG6iE9 hZG6iE93, final boolean Ads_z, final boolean z2, final boolean z3, final fz3a4 fz3a4Var, final zFzmRRpJ zfzmrrpj, final g1HAniyh g1haniyh, final PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        int i4;
        PoseTrack_A9wpCYS a9wpCYS2;
        float f;
        int ordinal;
        float f2;
        xrwK4I BeCsUfuE;
        xrwK4I BeCsUfuE2;
        int ordinal2;
        lmSQ2x lmsq2x;
        float f3;
        int ordinal3;
        float f4;
        int ordinal4;
        float f5;
        int ordinal5;
        float f6;
        boolean Ads_z4;
        boolean HFMOOd6dn;
        Object NypfFTf;
        ss1 ss1Var;
        boolean HFMOOd6dn2;
        Object NypfFTf2;
        Object NypfFTf3;
        PoseTrack_A9wpCYS a9wpCYS3;
        ss1 ss1Var2;
        k9aSAXlAz k9asaxlaz;
        int i5;
        boolean z5;
        g1HAniyh g1haniyh2;
        PoseTrack_I5TUgJER i5TUgJER2;
        Object NypfFTf4;
        PoseTrack_I5TUgJER i5TUgJER3;
        Object NypfFTf5;
        PoseTrack_I5TUgJER i5TUgJER4;
        Object NypfFTf6;
        int i6;
        boolean HFMOOd6dn3;
        Object NypfFTf7;
        a9wpCYS.tGbU5au(546805032);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.l844Z(1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(charSequence) ? 32 : 16;
        }
        int i7 = i & 384;
        int Ads_i8 = Token.CATCH;
        if (i7 == 0) {
            i3 |= a9wpCYS.ADIKda(hZG6iE9) ? 256 : 128;
        }
        int UI_i9 = i3;
        if ((i & 3072) == 0) {
            UI_i9 |= a9wpCYS.HFMOOd6dn(yri8mjhjx) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(gDlMcAC) ? 16384 : 8192;
        }
        int i10 = i & 196608;
        int i11 = Parser.ARGC_LIMIT;
        if (i10 == 0) {
            UI_i9 |= a9wpCYS.ADIKda(hZG6iE92) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(null) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(null) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            UI_i9 |= a9wpCYS.ADIKda(null) ? 536870912 : 268435456;
        }
        int i12 = UI_i9;
        if ((i2 & 6) == 0) {
            i4 = i2 | (a9wpCYS.ADIKda(hZG6iE93) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (a9wpCYS.pCMOplmOO(z2)) {
                Ads_i8 = 256;
            }
            i4 |= Ads_i8;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS.pCMOplmOO(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(fz3a4Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            if (a9wpCYS.HFMOOd6dn(zfzmrrpj)) {
                i11 = 131072;
            }
            i4 |= i11;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= a9wpCYS.HFMOOd6dn(g1haniyh) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= a9wpCYS.ADIKda(i5TUgJER) ? 8388608 : 4194304;
        }
        int i13 = i4;
        if (a9wpCYS.EdgpIq(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 4793491) == 4793490) ? false : true)) {
            boolean booleanValue = ((Boolean) EffectDef_merbN6e.LjzdkTaiR(fz3a4Var, a9wpCYS, (i13 >> 12) & 14).getValue()).booleanValue();
            AJvvaPL aJvvaPL = AJvvaPL.QVd7WzeM;
            AJvvaPL aJvvaPL2 = AJvvaPL.AAWjF6fH;
            AJvvaPL aJvvaPL3 = AJvvaPL.ADIKda;
            AJvvaPL aJvvaPL4 = booleanValue ? aJvvaPL3 : charSequence.length() == 0 ? aJvvaPL2 : aJvvaPL;
            long j = !z2 ? g1haniyh.nccOKIk2y : z3 ? g1haniyh.efpUr : booleanValue ? g1haniyh.kYyJL6z : g1haniyh.u7AVZt5;
            UCCmvy uCCmvy = (UCCmvy) a9wpCYS.QVd7WzeM(YRG76mwM.f6rOkeW);
            k9aSAXlAz k9asaxlaz2 = uCCmvy.AAWjF6fH;
            k9aSAXlAz k9asaxlaz3 = uCCmvy.ETXmI;
            long ezDzCv6 = k9asaxlaz2.ezDzCv6();
            int i14 = FLGa5.LyrUgTu;
            long j2 = FLGa5.yzolvGg;
            boolean z6 = (FLGa5.ul9uLJUM(ezDzCv6, j2) && !FLGa5.ul9uLJUM(k9asaxlaz3.ezDzCv6(), j2)) || (!FLGa5.ul9uLJUM(k9asaxlaz2.ezDzCv6(), j2) && FLGa5.ul9uLJUM(k9asaxlaz3.ezDzCv6(), j2));
            long ezDzCv62 = k9asaxlaz3.ezDzCv6();
            if (z6 && ezDzCv62 == 16) {
                ezDzCv62 = j;
            }
            long ezDzCv63 = k9asaxlaz2.ezDzCv6();
            long j3 = (z6 && ezDzCv63 == 16) ? j : ezDzCv63;
            boolean z7 = z6;
            boolean z8 = gDlMcAC != null;
            long j4 = ezDzCv62;
            makpzB l844Z = SQUvBp.l844Z(aJvvaPL4, "TextFieldInputState", a9wpCYS, 48, 0);
            DataModel_V5wTnZ v5wTnZ = l844Z.ul9uLJUM;
            xrwK4I BeCsUfuE3 = EffectDef_t4.BeCsUfuE(L3RpaCgi.AAWjF6fH, a9wpCYS);
            UXKMcjV uXKMcjV = EffectDef_uz.HFMOOd6dn;
            AJvvaPL aJvvaPL5 = (AJvvaPL) l844Z.ezDzCv6();
            a9wpCYS.rinpGNjq6(-1436405362);
            int ordinal6 = aJvvaPL5.ordinal();
            if (ordinal6 != 0) {
                if (ordinal6 != 1) {
                    if (ordinal6 != 2) {
                        Analytics_hLre3N.ADIKda();
                        return;
                    }
                } else if (z8) {
                    f = TimelineKeyframeEngine.ezDzCv6;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf = Float.valueOf(f);
                    AJvvaPL aJvvaPL6 = (AJvvaPL) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-1436405362);
                    ordinal = aJvvaPL6.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                Analytics_hLre3N.ADIKda();
                                return;
                            }
                        } else if (z8) {
                            f2 = TimelineKeyframeEngine.ezDzCv6;
                            a9wpCYS.VqSO4Lt(false);
                            Float valueOf2 = Float.valueOf(f2);
                            l844Z.UgSSdblux();
                            a9wpCYS.rinpGNjq6(-709912974);
                            a9wpCYS.VqSO4Lt(false);
                            lmSQ2x ezDzCv64 = SQUvBp.ezDzCv6(l844Z, valueOf, valueOf2, BeCsUfuE3, uXKMcjV, a9wpCYS, 196608);
                            L3RpaCgi l3RpaCgi = L3RpaCgi.ETXmI;
                            BeCsUfuE = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                            BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.yzolvGg, a9wpCYS);
                            AJvvaPL aJvvaPL7 = (AJvvaPL) l844Z.ezDzCv6();
                            a9wpCYS.rinpGNjq6(-1093194547);
                            ordinal2 = aJvvaPL7.ordinal();
                            if (ordinal2 != 0) {
                                lmsq2x = ezDzCv64;
                                if (ordinal2 != 1) {
                                    if (ordinal2 != 2) {
                                        Analytics_hLre3N.ADIKda();
                                        return;
                                    }
                                }
                                f3 = TimelineKeyframeEngine.ezDzCv6;
                                a9wpCYS.VqSO4Lt(false);
                                Float valueOf3 = Float.valueOf(f3);
                                AJvvaPL aJvvaPL8 = (AJvvaPL) v5wTnZ.getValue();
                                a9wpCYS.rinpGNjq6(-1093194547);
                                ordinal3 = aJvvaPL8.ordinal();
                                if (ordinal3 != 0) {
                                    if (ordinal3 != 1) {
                                        if (ordinal3 != 2) {
                                            Analytics_hLre3N.ADIKda();
                                            return;
                                        }
                                    }
                                    f4 = TimelineKeyframeEngine.ezDzCv6;
                                    a9wpCYS.VqSO4Lt(false);
                                    Float valueOf4 = Float.valueOf(f4);
                                    ZXFhL UgSSdblux = l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(-984009111);
                                    xrwK4I xrwk4i = (!UgSSdblux.f6rOkeW(aJvvaPL3, aJvvaPL2) && (UgSSdblux.f6rOkeW(aJvvaPL2, aJvvaPL3) || UgSSdblux.f6rOkeW(aJvvaPL, aJvvaPL2))) ? BeCsUfuE2 : BeCsUfuE;
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv65 = SQUvBp.ezDzCv6(l844Z, valueOf3, valueOf4, xrwk4i, uXKMcjV, a9wpCYS, 196608);
                                    AJvvaPL aJvvaPL9 = (AJvvaPL) l844Z.ezDzCv6();
                                    a9wpCYS.rinpGNjq6(-1258455321);
                                    ordinal4 = aJvvaPL9.ordinal();
                                    if (ordinal4 != 0) {
                                        if (ordinal4 != 1) {
                                            if (ordinal4 != 2) {
                                                Analytics_hLre3N.ADIKda();
                                                return;
                                            }
                                        } else if (z8) {
                                            f5 = TimelineKeyframeEngine.ezDzCv6;
                                            a9wpCYS.VqSO4Lt(false);
                                            Float valueOf5 = Float.valueOf(f5);
                                            AJvvaPL aJvvaPL10 = (AJvvaPL) v5wTnZ.getValue();
                                            a9wpCYS.rinpGNjq6(-1258455321);
                                            ordinal5 = aJvvaPL10.ordinal();
                                            if (ordinal5 != 0) {
                                                if (ordinal5 != 1) {
                                                    if (ordinal5 != 2) {
                                                        Analytics_hLre3N.ADIKda();
                                                        return;
                                                    }
                                                } else if (z8) {
                                                    Ads_z4 = false;
                                                    f6 = TimelineKeyframeEngine.ezDzCv6;
                                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                                    Float valueOf6 = Float.valueOf(f6);
                                                    l844Z.UgSSdblux();
                                                    a9wpCYS.rinpGNjq6(2126293195);
                                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                                    lmSQ2x ezDzCv66 = SQUvBp.ezDzCv6(l844Z, valueOf5, valueOf6, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                                                    xrwK4I BeCsUfuE4 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                                                    AJvvaPL aJvvaPL11 = (AJvvaPL) v5wTnZ.getValue();
                                                    a9wpCYS.rinpGNjq6(-12973394);
                                                    int[] iArr = orZub1XvG.f6rOkeW;
                                                    long j5 = iArr[aJvvaPL11.ordinal()] != 1 ? j4 : j3;
                                                    a9wpCYS.VqSO4Lt(false);
                                                    oCnYhsj HFMOOd6dn4 = FLGa5.HFMOOd6dn(j5);
                                                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn4);
                                                    NypfFTf = a9wpCYS.NypfFTf();
                                                    int i15 = 7;
                                                    ss1Var = FIgRr.f6rOkeW;
                                                    if (!HFMOOd6dn || NypfFTf == ss1Var) {
                                                        UXKMcjV uXKMcjV2 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i15, HFMOOd6dn4));
                                                        a9wpCYS.IlzY9q(uXKMcjV2);
                                                        NypfFTf = uXKMcjV2;
                                                    }
                                                    UXKMcjV uXKMcjV3 = (UXKMcjV) NypfFTf;
                                                    AJvvaPL aJvvaPL12 = (AJvvaPL) l844Z.ezDzCv6();
                                                    a9wpCYS.rinpGNjq6(-12973394);
                                                    long j6 = iArr[aJvvaPL12.ordinal()] != 1 ? j4 : j3;
                                                    a9wpCYS.VqSO4Lt(false);
                                                    FLGa5 fLGa5 = new FLGa5(j6);
                                                    AJvvaPL aJvvaPL13 = (AJvvaPL) v5wTnZ.getValue();
                                                    a9wpCYS.rinpGNjq6(-12973394);
                                                    long j7 = iArr[aJvvaPL13.ordinal()] != 1 ? j4 : j3;
                                                    a9wpCYS.VqSO4Lt(false);
                                                    FLGa5 fLGa52 = new FLGa5(j7);
                                                    l844Z.UgSSdblux();
                                                    a9wpCYS.rinpGNjq6(1954111929);
                                                    a9wpCYS.VqSO4Lt(false);
                                                    lmSQ2x ezDzCv67 = SQUvBp.ezDzCv6(l844Z, fLGa5, fLGa52, BeCsUfuE4, uXKMcjV3, a9wpCYS, 196608);
                                                    a9wpCYS.rinpGNjq6(-464752477);
                                                    a9wpCYS.VqSO4Lt(false);
                                                    oCnYhsj HFMOOd6dn5 = FLGa5.HFMOOd6dn(j);
                                                    HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn5);
                                                    NypfFTf2 = a9wpCYS.NypfFTf();
                                                    if (!HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                                                        UXKMcjV uXKMcjV4 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn5));
                                                        a9wpCYS.IlzY9q(uXKMcjV4);
                                                        NypfFTf2 = uXKMcjV4;
                                                    }
                                                    a9wpCYS.rinpGNjq6(-464752477);
                                                    a9wpCYS.VqSO4Lt(false);
                                                    FLGa5 fLGa53 = new FLGa5(j);
                                                    a9wpCYS.rinpGNjq6(-464752477);
                                                    a9wpCYS.VqSO4Lt(false);
                                                    FLGa5 fLGa54 = new FLGa5(j);
                                                    l844Z.UgSSdblux();
                                                    a9wpCYS.rinpGNjq6(1190923886);
                                                    a9wpCYS.VqSO4Lt(false);
                                                    lmSQ2x ezDzCv68 = SQUvBp.ezDzCv6(l844Z, fLGa53, fLGa54, BeCsUfuE4, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                                                    NypfFTf3 = a9wpCYS.NypfFTf();
                                                    if (NypfFTf3 == ss1Var) {
                                                        NypfFTf3 = new HZfjk();
                                                        a9wpCYS.IlzY9q(NypfFTf3);
                                                    }
                                                    HZfjk hZfjk = (HZfjk) NypfFTf3;
                                                    if (gDlMcAC != null) {
                                                        a9wpCYS.rinpGNjq6(-1891724857);
                                                        a9wpCYS.VqSO4Lt(false);
                                                        g1haniyh2 = g1haniyh;
                                                        a9wpCYS3 = a9wpCYS;
                                                        ss1Var2 = ss1Var;
                                                        i5TUgJER2 = null;
                                                        k9asaxlaz = k9asaxlaz2;
                                                        i5 = i12;
                                                        z5 = true;
                                                    } else {
                                                        a9wpCYS.rinpGNjq6(-1891724856);
                                                        a9wpCYS3 = a9wpCYS;
                                                        ss1Var2 = ss1Var;
                                                        k9asaxlaz = k9asaxlaz2;
                                                        i5 = i12;
                                                        z5 = true;
                                                        g1haniyh2 = g1haniyh;
                                                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1076580032, new PoseTrack_fwmjOX(k9asaxlaz, k9asaxlaz3, lmsq2x, ezDzCv68, z7, ezDzCv67, gDlMcAC, hZfjk), a9wpCYS3);
                                                        a9wpCYS3.VqSO4Lt(false);
                                                        i5TUgJER2 = ABtCvv;
                                                    }
                                                    long j8 = z2 ? g1haniyh2.wDcZsq : z3 ? g1haniyh2.JDp16 : booleanValue ? g1haniyh2.wG8XtF : g1haniyh2.YjE2wtb2;
                                                    NypfFTf4 = a9wpCYS3.NypfFTf();
                                                    if (NypfFTf4 == ss1Var2) {
                                                        NypfFTf4 = EffectDef_lpDEzQ097.rGxYDgGQl(new A5tzX(ezDzCv65, 20), Graphics_yhKfRoIU.nccOKIk2y);
                                                        a9wpCYS3.IlzY9q(NypfFTf4);
                                                    }
                                                    de0C1i de0c1i = (de0C1i) NypfFTf4;
                                                    if (hZG6iE92 == null && charSequence.length() == 0 && ((Boolean) de0c1i.getValue()).booleanValue()) {
                                                        a9wpCYS3.rinpGNjq6(-1890614312);
                                                        i5TUgJER3 = EffectDef_ahYTF0COw.ABtCvv(1405547205, new PoseTrack_RI5cdOLM(ezDzCv65, j8, k9asaxlaz, hZG6iE92), a9wpCYS3);
                                                        a9wpCYS3.VqSO4Lt(false);
                                                    } else {
                                                        a9wpCYS3.rinpGNjq6(-1890217110);
                                                        a9wpCYS3.VqSO4Lt(false);
                                                        i5TUgJER3 = null;
                                                    }
                                                    NypfFTf5 = a9wpCYS3.NypfFTf();
                                                    if (NypfFTf5 == ss1Var2) {
                                                        NypfFTf5 = EffectDef_lpDEzQ097.rGxYDgGQl(new A5tzX(ezDzCv66, 21), Graphics_yhKfRoIU.nccOKIk2y);
                                                        a9wpCYS3.IlzY9q(NypfFTf5);
                                                    }
                                                    a9wpCYS3.rinpGNjq6(-1889500886);
                                                    a9wpCYS3.VqSO4Lt(false);
                                                    a9wpCYS3.rinpGNjq6(-1888924534);
                                                    a9wpCYS3.VqSO4Lt(false);
                                                    a9wpCYS3.rinpGNjq6(-1888749663);
                                                    a9wpCYS3.VqSO4Lt(false);
                                                    a9wpCYS3.rinpGNjq6(-1888469888);
                                                    a9wpCYS3.VqSO4Lt(false);
                                                    long j9 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                                                    if (hZG6iE93 != null) {
                                                        a9wpCYS3.rinpGNjq6(-1888176380);
                                                        a9wpCYS3.VqSO4Lt(false);
                                                        i5TUgJER4 = null;
                                                    } else {
                                                        a9wpCYS3.rinpGNjq6(-1888176379);
                                                        PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(837168720, new Tz2dfeM(j9, k9asaxlaz3, hZG6iE93, 1), a9wpCYS3);
                                                        a9wpCYS3.VqSO4Lt(false);
                                                        i5TUgJER4 = ABtCvv2;
                                                    }
                                                    a9wpCYS3.rinpGNjq6(-1886778186);
                                                    NypfFTf6 = a9wpCYS3.NypfFTf();
                                                    if (NypfFTf6 == ss1Var2) {
                                                        NypfFTf6 = EffectDef_lpDEzQ097.Nz1TwXGk(new gGXc3OEx(0L));
                                                        a9wpCYS3.IlzY9q(NypfFTf6);
                                                    }
                                                    bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf6;
                                                    PoseTrack_I5TUgJER ABtCvv3 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                                                    lmSQ2x lmsq2x2 = lmsq2x;
                                                    yNGkBR yngkbr = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                                                    i6 = i5;
                                                    if ((i6 & 7168) != 2048) {
                                                        z5 = false;
                                                    }
                                                    HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x2);
                                                    NypfFTf7 = a9wpCYS3.NypfFTf();
                                                    if (!HFMOOd6dn3 || NypfFTf7 == ss1Var2) {
                                                        NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x2, bcoboemnl);
                                                        a9wpCYS3.IlzY9q(NypfFTf7);
                                                    }
                                                    EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr, (dLG4I) NypfFTf7, ABtCvv3, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                                                    a9wpCYS2 = a9wpCYS3;
                                                    a9wpCYS2.VqSO4Lt(false);
                                                }
                                            }
                                            f6 = 1.0f;
                                            Ads_z4 = false;
                                            a9wpCYS.VqSO4Lt(Ads_z4);
                                            Float valueOf62 = Float.valueOf(f6);
                                            l844Z.UgSSdblux();
                                            a9wpCYS.rinpGNjq6(2126293195);
                                            a9wpCYS.VqSO4Lt(Ads_z4);
                                            lmSQ2x ezDzCv662 = SQUvBp.ezDzCv6(l844Z, valueOf5, valueOf62, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                                            xrwK4I BeCsUfuE42 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                                            AJvvaPL aJvvaPL112 = (AJvvaPL) v5wTnZ.getValue();
                                            a9wpCYS.rinpGNjq6(-12973394);
                                            int[] iArr2 = orZub1XvG.f6rOkeW;
                                            if (iArr2[aJvvaPL112.ordinal()] != 1) {
                                            }
                                            a9wpCYS.VqSO4Lt(false);
                                            oCnYhsj HFMOOd6dn42 = FLGa5.HFMOOd6dn(j5);
                                            HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn42);
                                            NypfFTf = a9wpCYS.NypfFTf();
                                            int i152 = 7;
                                            ss1Var = FIgRr.f6rOkeW;
                                            if (!HFMOOd6dn) {
                                            }
                                            UXKMcjV uXKMcjV22 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i152, HFMOOd6dn42));
                                            a9wpCYS.IlzY9q(uXKMcjV22);
                                            NypfFTf = uXKMcjV22;
                                            UXKMcjV uXKMcjV32 = (UXKMcjV) NypfFTf;
                                            AJvvaPL aJvvaPL122 = (AJvvaPL) l844Z.ezDzCv6();
                                            a9wpCYS.rinpGNjq6(-12973394);
                                            if (iArr2[aJvvaPL122.ordinal()] != 1) {
                                            }
                                            a9wpCYS.VqSO4Lt(false);
                                            FLGa5 fLGa55 = new FLGa5(j6);
                                            AJvvaPL aJvvaPL132 = (AJvvaPL) v5wTnZ.getValue();
                                            a9wpCYS.rinpGNjq6(-12973394);
                                            if (iArr2[aJvvaPL132.ordinal()] != 1) {
                                            }
                                            a9wpCYS.VqSO4Lt(false);
                                            FLGa5 fLGa522 = new FLGa5(j7);
                                            l844Z.UgSSdblux();
                                            a9wpCYS.rinpGNjq6(1954111929);
                                            a9wpCYS.VqSO4Lt(false);
                                            lmSQ2x ezDzCv672 = SQUvBp.ezDzCv6(l844Z, fLGa55, fLGa522, BeCsUfuE42, uXKMcjV32, a9wpCYS, 196608);
                                            a9wpCYS.rinpGNjq6(-464752477);
                                            a9wpCYS.VqSO4Lt(false);
                                            oCnYhsj HFMOOd6dn52 = FLGa5.HFMOOd6dn(j);
                                            HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn52);
                                            NypfFTf2 = a9wpCYS.NypfFTf();
                                            if (!HFMOOd6dn2) {
                                            }
                                            UXKMcjV uXKMcjV42 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn52));
                                            a9wpCYS.IlzY9q(uXKMcjV42);
                                            NypfFTf2 = uXKMcjV42;
                                            a9wpCYS.rinpGNjq6(-464752477);
                                            a9wpCYS.VqSO4Lt(false);
                                            FLGa5 fLGa532 = new FLGa5(j);
                                            a9wpCYS.rinpGNjq6(-464752477);
                                            a9wpCYS.VqSO4Lt(false);
                                            FLGa5 fLGa542 = new FLGa5(j);
                                            l844Z.UgSSdblux();
                                            a9wpCYS.rinpGNjq6(1190923886);
                                            a9wpCYS.VqSO4Lt(false);
                                            lmSQ2x ezDzCv682 = SQUvBp.ezDzCv6(l844Z, fLGa532, fLGa542, BeCsUfuE42, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                                            NypfFTf3 = a9wpCYS.NypfFTf();
                                            if (NypfFTf3 == ss1Var) {
                                            }
                                            HZfjk hZfjk2 = (HZfjk) NypfFTf3;
                                            if (gDlMcAC != null) {
                                            }
                                            if (z2) {
                                            }
                                            NypfFTf4 = a9wpCYS3.NypfFTf();
                                            if (NypfFTf4 == ss1Var2) {
                                            }
                                            de0C1i de0c1i2 = (de0C1i) NypfFTf4;
                                            if (hZG6iE92 == null) {
                                            }
                                            a9wpCYS3.rinpGNjq6(-1890217110);
                                            a9wpCYS3.VqSO4Lt(false);
                                            i5TUgJER3 = null;
                                            NypfFTf5 = a9wpCYS3.NypfFTf();
                                            if (NypfFTf5 == ss1Var2) {
                                            }
                                            a9wpCYS3.rinpGNjq6(-1889500886);
                                            a9wpCYS3.VqSO4Lt(false);
                                            a9wpCYS3.rinpGNjq6(-1888924534);
                                            a9wpCYS3.VqSO4Lt(false);
                                            a9wpCYS3.rinpGNjq6(-1888749663);
                                            a9wpCYS3.VqSO4Lt(false);
                                            a9wpCYS3.rinpGNjq6(-1888469888);
                                            a9wpCYS3.VqSO4Lt(false);
                                            long j92 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                                            if (hZG6iE93 != null) {
                                            }
                                            a9wpCYS3.rinpGNjq6(-1886778186);
                                            NypfFTf6 = a9wpCYS3.NypfFTf();
                                            if (NypfFTf6 == ss1Var2) {
                                            }
                                            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf6;
                                            PoseTrack_I5TUgJER ABtCvv32 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl2, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                                            lmSQ2x lmsq2x22 = lmsq2x;
                                            yNGkBR yngkbr2 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                                            i6 = i5;
                                            if ((i6 & 7168) != 2048) {
                                            }
                                            HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x22);
                                            NypfFTf7 = a9wpCYS3.NypfFTf();
                                            if (!HFMOOd6dn3) {
                                            }
                                            NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x22, bcoboemnl2);
                                            a9wpCYS3.IlzY9q(NypfFTf7);
                                            EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr2, (dLG4I) NypfFTf7, ABtCvv32, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                                            a9wpCYS2 = a9wpCYS3;
                                            a9wpCYS2.VqSO4Lt(false);
                                        }
                                    }
                                    f5 = 1.0f;
                                    a9wpCYS.VqSO4Lt(false);
                                    Float valueOf52 = Float.valueOf(f5);
                                    AJvvaPL aJvvaPL102 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-1258455321);
                                    ordinal5 = aJvvaPL102.ordinal();
                                    if (ordinal5 != 0) {
                                    }
                                    f6 = 1.0f;
                                    Ads_z4 = false;
                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                    Float valueOf622 = Float.valueOf(f6);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(2126293195);
                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                    lmSQ2x ezDzCv6622 = SQUvBp.ezDzCv6(l844Z, valueOf52, valueOf622, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                                    xrwK4I BeCsUfuE422 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                                    AJvvaPL aJvvaPL1122 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    int[] iArr22 = orZub1XvG.f6rOkeW;
                                    if (iArr22[aJvvaPL1122.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    oCnYhsj HFMOOd6dn422 = FLGa5.HFMOOd6dn(j5);
                                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn422);
                                    NypfFTf = a9wpCYS.NypfFTf();
                                    int i1522 = 7;
                                    ss1Var = FIgRr.f6rOkeW;
                                    if (!HFMOOd6dn) {
                                    }
                                    UXKMcjV uXKMcjV222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i1522, HFMOOd6dn422));
                                    a9wpCYS.IlzY9q(uXKMcjV222);
                                    NypfFTf = uXKMcjV222;
                                    UXKMcjV uXKMcjV322 = (UXKMcjV) NypfFTf;
                                    AJvvaPL aJvvaPL1222 = (AJvvaPL) l844Z.ezDzCv6();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    if (iArr22[aJvvaPL1222.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa552 = new FLGa5(j6);
                                    AJvvaPL aJvvaPL1322 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    if (iArr22[aJvvaPL1322.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa5222 = new FLGa5(j7);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(1954111929);
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv6722 = SQUvBp.ezDzCv6(l844Z, fLGa552, fLGa5222, BeCsUfuE422, uXKMcjV322, a9wpCYS, 196608);
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    oCnYhsj HFMOOd6dn522 = FLGa5.HFMOOd6dn(j);
                                    HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn522);
                                    NypfFTf2 = a9wpCYS.NypfFTf();
                                    if (!HFMOOd6dn2) {
                                    }
                                    UXKMcjV uXKMcjV422 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn522));
                                    a9wpCYS.IlzY9q(uXKMcjV422);
                                    NypfFTf2 = uXKMcjV422;
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa5322 = new FLGa5(j);
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa5422 = new FLGa5(j);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(1190923886);
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv6822 = SQUvBp.ezDzCv6(l844Z, fLGa5322, fLGa5422, BeCsUfuE422, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                                    NypfFTf3 = a9wpCYS.NypfFTf();
                                    if (NypfFTf3 == ss1Var) {
                                    }
                                    HZfjk hZfjk22 = (HZfjk) NypfFTf3;
                                    if (gDlMcAC != null) {
                                    }
                                    if (z2) {
                                    }
                                    NypfFTf4 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf4 == ss1Var2) {
                                    }
                                    de0C1i de0c1i22 = (de0C1i) NypfFTf4;
                                    if (hZG6iE92 == null) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1890217110);
                                    a9wpCYS3.VqSO4Lt(false);
                                    i5TUgJER3 = null;
                                    NypfFTf5 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf5 == ss1Var2) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1889500886);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888924534);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888749663);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888469888);
                                    a9wpCYS3.VqSO4Lt(false);
                                    long j922 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                                    if (hZG6iE93 != null) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1886778186);
                                    NypfFTf6 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf6 == ss1Var2) {
                                    }
                                    bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) NypfFTf6;
                                    PoseTrack_I5TUgJER ABtCvv322 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl22, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                                    lmSQ2x lmsq2x222 = lmsq2x;
                                    yNGkBR yngkbr22 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                                    i6 = i5;
                                    if ((i6 & 7168) != 2048) {
                                    }
                                    HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x222);
                                    NypfFTf7 = a9wpCYS3.NypfFTf();
                                    if (!HFMOOd6dn3) {
                                    }
                                    NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x222, bcoboemnl22);
                                    a9wpCYS3.IlzY9q(NypfFTf7);
                                    EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr22, (dLG4I) NypfFTf7, ABtCvv322, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                                    a9wpCYS2 = a9wpCYS3;
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                                f4 = 1.0f;
                                a9wpCYS.VqSO4Lt(false);
                                Float valueOf42 = Float.valueOf(f4);
                                ZXFhL UgSSdblux2 = l844Z.UgSSdblux();
                                a9wpCYS.rinpGNjq6(-984009111);
                                if (UgSSdblux2.f6rOkeW(aJvvaPL3, aJvvaPL2)) {
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv652 = SQUvBp.ezDzCv6(l844Z, valueOf3, valueOf42, xrwk4i, uXKMcjV, a9wpCYS, 196608);
                                    AJvvaPL aJvvaPL92 = (AJvvaPL) l844Z.ezDzCv6();
                                    a9wpCYS.rinpGNjq6(-1258455321);
                                    ordinal4 = aJvvaPL92.ordinal();
                                    if (ordinal4 != 0) {
                                    }
                                    f5 = 1.0f;
                                    a9wpCYS.VqSO4Lt(false);
                                    Float valueOf522 = Float.valueOf(f5);
                                    AJvvaPL aJvvaPL1022 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-1258455321);
                                    ordinal5 = aJvvaPL1022.ordinal();
                                    if (ordinal5 != 0) {
                                    }
                                    f6 = 1.0f;
                                    Ads_z4 = false;
                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                    Float valueOf6222 = Float.valueOf(f6);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(2126293195);
                                    a9wpCYS.VqSO4Lt(Ads_z4);
                                    lmSQ2x ezDzCv66222 = SQUvBp.ezDzCv6(l844Z, valueOf522, valueOf6222, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                                    xrwK4I BeCsUfuE4222 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                                    AJvvaPL aJvvaPL11222 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    int[] iArr222 = orZub1XvG.f6rOkeW;
                                    if (iArr222[aJvvaPL11222.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    oCnYhsj HFMOOd6dn4222 = FLGa5.HFMOOd6dn(j5);
                                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn4222);
                                    NypfFTf = a9wpCYS.NypfFTf();
                                    int i15222 = 7;
                                    ss1Var = FIgRr.f6rOkeW;
                                    if (!HFMOOd6dn) {
                                    }
                                    UXKMcjV uXKMcjV2222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i15222, HFMOOd6dn4222));
                                    a9wpCYS.IlzY9q(uXKMcjV2222);
                                    NypfFTf = uXKMcjV2222;
                                    UXKMcjV uXKMcjV3222 = (UXKMcjV) NypfFTf;
                                    AJvvaPL aJvvaPL12222 = (AJvvaPL) l844Z.ezDzCv6();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    if (iArr222[aJvvaPL12222.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa5522 = new FLGa5(j6);
                                    AJvvaPL aJvvaPL13222 = (AJvvaPL) v5wTnZ.getValue();
                                    a9wpCYS.rinpGNjq6(-12973394);
                                    if (iArr222[aJvvaPL13222.ordinal()] != 1) {
                                    }
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa52222 = new FLGa5(j7);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(1954111929);
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv67222 = SQUvBp.ezDzCv6(l844Z, fLGa5522, fLGa52222, BeCsUfuE4222, uXKMcjV3222, a9wpCYS, 196608);
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    oCnYhsj HFMOOd6dn5222 = FLGa5.HFMOOd6dn(j);
                                    HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn5222);
                                    NypfFTf2 = a9wpCYS.NypfFTf();
                                    if (!HFMOOd6dn2) {
                                    }
                                    UXKMcjV uXKMcjV4222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn5222));
                                    a9wpCYS.IlzY9q(uXKMcjV4222);
                                    NypfFTf2 = uXKMcjV4222;
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa53222 = new FLGa5(j);
                                    a9wpCYS.rinpGNjq6(-464752477);
                                    a9wpCYS.VqSO4Lt(false);
                                    FLGa5 fLGa54222 = new FLGa5(j);
                                    l844Z.UgSSdblux();
                                    a9wpCYS.rinpGNjq6(1190923886);
                                    a9wpCYS.VqSO4Lt(false);
                                    lmSQ2x ezDzCv68222 = SQUvBp.ezDzCv6(l844Z, fLGa53222, fLGa54222, BeCsUfuE4222, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                                    NypfFTf3 = a9wpCYS.NypfFTf();
                                    if (NypfFTf3 == ss1Var) {
                                    }
                                    HZfjk hZfjk222 = (HZfjk) NypfFTf3;
                                    if (gDlMcAC != null) {
                                    }
                                    if (z2) {
                                    }
                                    NypfFTf4 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf4 == ss1Var2) {
                                    }
                                    de0C1i de0c1i222 = (de0C1i) NypfFTf4;
                                    if (hZG6iE92 == null) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1890217110);
                                    a9wpCYS3.VqSO4Lt(false);
                                    i5TUgJER3 = null;
                                    NypfFTf5 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf5 == ss1Var2) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1889500886);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888924534);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888749663);
                                    a9wpCYS3.VqSO4Lt(false);
                                    a9wpCYS3.rinpGNjq6(-1888469888);
                                    a9wpCYS3.VqSO4Lt(false);
                                    long j9222 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                                    if (hZG6iE93 != null) {
                                    }
                                    a9wpCYS3.rinpGNjq6(-1886778186);
                                    NypfFTf6 = a9wpCYS3.NypfFTf();
                                    if (NypfFTf6 == ss1Var2) {
                                    }
                                    bcOBOeMNL bcoboemnl222 = (bcOBOeMNL) NypfFTf6;
                                    PoseTrack_I5TUgJER ABtCvv3222 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl222, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                                    lmSQ2x lmsq2x2222 = lmsq2x;
                                    yNGkBR yngkbr222 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                                    i6 = i5;
                                    if ((i6 & 7168) != 2048) {
                                    }
                                    HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x2222);
                                    NypfFTf7 = a9wpCYS3.NypfFTf();
                                    if (!HFMOOd6dn3) {
                                    }
                                    NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x2222, bcoboemnl222);
                                    a9wpCYS3.IlzY9q(NypfFTf7);
                                    EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr222, (dLG4I) NypfFTf7, ABtCvv3222, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                                    a9wpCYS2 = a9wpCYS3;
                                    a9wpCYS2.VqSO4Lt(false);
                                }
                                a9wpCYS.VqSO4Lt(false);
                                lmSQ2x ezDzCv6522 = SQUvBp.ezDzCv6(l844Z, valueOf3, valueOf42, xrwk4i, uXKMcjV, a9wpCYS, 196608);
                                AJvvaPL aJvvaPL922 = (AJvvaPL) l844Z.ezDzCv6();
                                a9wpCYS.rinpGNjq6(-1258455321);
                                ordinal4 = aJvvaPL922.ordinal();
                                if (ordinal4 != 0) {
                                }
                                f5 = 1.0f;
                                a9wpCYS.VqSO4Lt(false);
                                Float valueOf5222 = Float.valueOf(f5);
                                AJvvaPL aJvvaPL10222 = (AJvvaPL) v5wTnZ.getValue();
                                a9wpCYS.rinpGNjq6(-1258455321);
                                ordinal5 = aJvvaPL10222.ordinal();
                                if (ordinal5 != 0) {
                                }
                                f6 = 1.0f;
                                Ads_z4 = false;
                                a9wpCYS.VqSO4Lt(Ads_z4);
                                Float valueOf62222 = Float.valueOf(f6);
                                l844Z.UgSSdblux();
                                a9wpCYS.rinpGNjq6(2126293195);
                                a9wpCYS.VqSO4Lt(Ads_z4);
                                lmSQ2x ezDzCv662222 = SQUvBp.ezDzCv6(l844Z, valueOf5222, valueOf62222, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                                xrwK4I BeCsUfuE42222 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                                AJvvaPL aJvvaPL112222 = (AJvvaPL) v5wTnZ.getValue();
                                a9wpCYS.rinpGNjq6(-12973394);
                                int[] iArr2222 = orZub1XvG.f6rOkeW;
                                if (iArr2222[aJvvaPL112222.ordinal()] != 1) {
                                }
                                a9wpCYS.VqSO4Lt(false);
                                oCnYhsj HFMOOd6dn42222 = FLGa5.HFMOOd6dn(j5);
                                HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn42222);
                                NypfFTf = a9wpCYS.NypfFTf();
                                int i152222 = 7;
                                ss1Var = FIgRr.f6rOkeW;
                                if (!HFMOOd6dn) {
                                }
                                UXKMcjV uXKMcjV22222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i152222, HFMOOd6dn42222));
                                a9wpCYS.IlzY9q(uXKMcjV22222);
                                NypfFTf = uXKMcjV22222;
                                UXKMcjV uXKMcjV32222 = (UXKMcjV) NypfFTf;
                                AJvvaPL aJvvaPL122222 = (AJvvaPL) l844Z.ezDzCv6();
                                a9wpCYS.rinpGNjq6(-12973394);
                                if (iArr2222[aJvvaPL122222.ordinal()] != 1) {
                                }
                                a9wpCYS.VqSO4Lt(false);
                                FLGa5 fLGa55222 = new FLGa5(j6);
                                AJvvaPL aJvvaPL132222 = (AJvvaPL) v5wTnZ.getValue();
                                a9wpCYS.rinpGNjq6(-12973394);
                                if (iArr2222[aJvvaPL132222.ordinal()] != 1) {
                                }
                                a9wpCYS.VqSO4Lt(false);
                                FLGa5 fLGa522222 = new FLGa5(j7);
                                l844Z.UgSSdblux();
                                a9wpCYS.rinpGNjq6(1954111929);
                                a9wpCYS.VqSO4Lt(false);
                                lmSQ2x ezDzCv672222 = SQUvBp.ezDzCv6(l844Z, fLGa55222, fLGa522222, BeCsUfuE42222, uXKMcjV32222, a9wpCYS, 196608);
                                a9wpCYS.rinpGNjq6(-464752477);
                                a9wpCYS.VqSO4Lt(false);
                                oCnYhsj HFMOOd6dn52222 = FLGa5.HFMOOd6dn(j);
                                HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn52222);
                                NypfFTf2 = a9wpCYS.NypfFTf();
                                if (!HFMOOd6dn2) {
                                }
                                UXKMcjV uXKMcjV42222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn52222));
                                a9wpCYS.IlzY9q(uXKMcjV42222);
                                NypfFTf2 = uXKMcjV42222;
                                a9wpCYS.rinpGNjq6(-464752477);
                                a9wpCYS.VqSO4Lt(false);
                                FLGa5 fLGa532222 = new FLGa5(j);
                                a9wpCYS.rinpGNjq6(-464752477);
                                a9wpCYS.VqSO4Lt(false);
                                FLGa5 fLGa542222 = new FLGa5(j);
                                l844Z.UgSSdblux();
                                a9wpCYS.rinpGNjq6(1190923886);
                                a9wpCYS.VqSO4Lt(false);
                                lmSQ2x ezDzCv682222 = SQUvBp.ezDzCv6(l844Z, fLGa532222, fLGa542222, BeCsUfuE42222, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                                NypfFTf3 = a9wpCYS.NypfFTf();
                                if (NypfFTf3 == ss1Var) {
                                }
                                HZfjk hZfjk2222 = (HZfjk) NypfFTf3;
                                if (gDlMcAC != null) {
                                }
                                if (z2) {
                                }
                                NypfFTf4 = a9wpCYS3.NypfFTf();
                                if (NypfFTf4 == ss1Var2) {
                                }
                                de0C1i de0c1i2222 = (de0C1i) NypfFTf4;
                                if (hZG6iE92 == null) {
                                }
                                a9wpCYS3.rinpGNjq6(-1890217110);
                                a9wpCYS3.VqSO4Lt(false);
                                i5TUgJER3 = null;
                                NypfFTf5 = a9wpCYS3.NypfFTf();
                                if (NypfFTf5 == ss1Var2) {
                                }
                                a9wpCYS3.rinpGNjq6(-1889500886);
                                a9wpCYS3.VqSO4Lt(false);
                                a9wpCYS3.rinpGNjq6(-1888924534);
                                a9wpCYS3.VqSO4Lt(false);
                                a9wpCYS3.rinpGNjq6(-1888749663);
                                a9wpCYS3.VqSO4Lt(false);
                                a9wpCYS3.rinpGNjq6(-1888469888);
                                a9wpCYS3.VqSO4Lt(false);
                                long j92222 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                                if (hZG6iE93 != null) {
                                }
                                a9wpCYS3.rinpGNjq6(-1886778186);
                                NypfFTf6 = a9wpCYS3.NypfFTf();
                                if (NypfFTf6 == ss1Var2) {
                                }
                                bcOBOeMNL bcoboemnl2222 = (bcOBOeMNL) NypfFTf6;
                                PoseTrack_I5TUgJER ABtCvv32222 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl2222, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                                lmSQ2x lmsq2x22222 = lmsq2x;
                                yNGkBR yngkbr2222 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                                i6 = i5;
                                if ((i6 & 7168) != 2048) {
                                }
                                HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x22222);
                                NypfFTf7 = a9wpCYS3.NypfFTf();
                                if (!HFMOOd6dn3) {
                                }
                                NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x22222, bcoboemnl2222);
                                a9wpCYS3.IlzY9q(NypfFTf7);
                                EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr2222, (dLG4I) NypfFTf7, ABtCvv32222, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                                a9wpCYS2 = a9wpCYS3;
                                a9wpCYS2.VqSO4Lt(false);
                            } else {
                                lmsq2x = ezDzCv64;
                            }
                            f3 = 1.0f;
                            a9wpCYS.VqSO4Lt(false);
                            Float valueOf32 = Float.valueOf(f3);
                            AJvvaPL aJvvaPL82 = (AJvvaPL) v5wTnZ.getValue();
                            a9wpCYS.rinpGNjq6(-1093194547);
                            ordinal3 = aJvvaPL82.ordinal();
                            if (ordinal3 != 0) {
                            }
                            f4 = 1.0f;
                            a9wpCYS.VqSO4Lt(false);
                            Float valueOf422 = Float.valueOf(f4);
                            ZXFhL UgSSdblux22 = l844Z.UgSSdblux();
                            a9wpCYS.rinpGNjq6(-984009111);
                            if (UgSSdblux22.f6rOkeW(aJvvaPL3, aJvvaPL2)) {
                            }
                            a9wpCYS.VqSO4Lt(false);
                            lmSQ2x ezDzCv65222 = SQUvBp.ezDzCv6(l844Z, valueOf32, valueOf422, xrwk4i, uXKMcjV, a9wpCYS, 196608);
                            AJvvaPL aJvvaPL9222 = (AJvvaPL) l844Z.ezDzCv6();
                            a9wpCYS.rinpGNjq6(-1258455321);
                            ordinal4 = aJvvaPL9222.ordinal();
                            if (ordinal4 != 0) {
                            }
                            f5 = 1.0f;
                            a9wpCYS.VqSO4Lt(false);
                            Float valueOf52222 = Float.valueOf(f5);
                            AJvvaPL aJvvaPL102222 = (AJvvaPL) v5wTnZ.getValue();
                            a9wpCYS.rinpGNjq6(-1258455321);
                            ordinal5 = aJvvaPL102222.ordinal();
                            if (ordinal5 != 0) {
                            }
                            f6 = 1.0f;
                            Ads_z4 = false;
                            a9wpCYS.VqSO4Lt(Ads_z4);
                            Float valueOf622222 = Float.valueOf(f6);
                            l844Z.UgSSdblux();
                            a9wpCYS.rinpGNjq6(2126293195);
                            a9wpCYS.VqSO4Lt(Ads_z4);
                            lmSQ2x ezDzCv6622222 = SQUvBp.ezDzCv6(l844Z, valueOf52222, valueOf622222, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                            xrwK4I BeCsUfuE422222 = EffectDef_t4.BeCsUfuE(l3RpaCgi, a9wpCYS);
                            AJvvaPL aJvvaPL1122222 = (AJvvaPL) v5wTnZ.getValue();
                            a9wpCYS.rinpGNjq6(-12973394);
                            int[] iArr22222 = orZub1XvG.f6rOkeW;
                            if (iArr22222[aJvvaPL1122222.ordinal()] != 1) {
                            }
                            a9wpCYS.VqSO4Lt(false);
                            oCnYhsj HFMOOd6dn422222 = FLGa5.HFMOOd6dn(j5);
                            HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn422222);
                            NypfFTf = a9wpCYS.NypfFTf();
                            int i1522222 = 7;
                            ss1Var = FIgRr.f6rOkeW;
                            if (!HFMOOd6dn) {
                            }
                            UXKMcjV uXKMcjV222222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i1522222, HFMOOd6dn422222));
                            a9wpCYS.IlzY9q(uXKMcjV222222);
                            NypfFTf = uXKMcjV222222;
                            UXKMcjV uXKMcjV322222 = (UXKMcjV) NypfFTf;
                            AJvvaPL aJvvaPL1222222 = (AJvvaPL) l844Z.ezDzCv6();
                            a9wpCYS.rinpGNjq6(-12973394);
                            if (iArr22222[aJvvaPL1222222.ordinal()] != 1) {
                            }
                            a9wpCYS.VqSO4Lt(false);
                            FLGa5 fLGa552222 = new FLGa5(j6);
                            AJvvaPL aJvvaPL1322222 = (AJvvaPL) v5wTnZ.getValue();
                            a9wpCYS.rinpGNjq6(-12973394);
                            if (iArr22222[aJvvaPL1322222.ordinal()] != 1) {
                            }
                            a9wpCYS.VqSO4Lt(false);
                            FLGa5 fLGa5222222 = new FLGa5(j7);
                            l844Z.UgSSdblux();
                            a9wpCYS.rinpGNjq6(1954111929);
                            a9wpCYS.VqSO4Lt(false);
                            lmSQ2x ezDzCv6722222 = SQUvBp.ezDzCv6(l844Z, fLGa552222, fLGa5222222, BeCsUfuE422222, uXKMcjV322222, a9wpCYS, 196608);
                            a9wpCYS.rinpGNjq6(-464752477);
                            a9wpCYS.VqSO4Lt(false);
                            oCnYhsj HFMOOd6dn522222 = FLGa5.HFMOOd6dn(j);
                            HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn522222);
                            NypfFTf2 = a9wpCYS.NypfFTf();
                            if (!HFMOOd6dn2) {
                            }
                            UXKMcjV uXKMcjV422222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn522222));
                            a9wpCYS.IlzY9q(uXKMcjV422222);
                            NypfFTf2 = uXKMcjV422222;
                            a9wpCYS.rinpGNjq6(-464752477);
                            a9wpCYS.VqSO4Lt(false);
                            FLGa5 fLGa5322222 = new FLGa5(j);
                            a9wpCYS.rinpGNjq6(-464752477);
                            a9wpCYS.VqSO4Lt(false);
                            FLGa5 fLGa5422222 = new FLGa5(j);
                            l844Z.UgSSdblux();
                            a9wpCYS.rinpGNjq6(1190923886);
                            a9wpCYS.VqSO4Lt(false);
                            lmSQ2x ezDzCv6822222 = SQUvBp.ezDzCv6(l844Z, fLGa5322222, fLGa5422222, BeCsUfuE422222, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                            NypfFTf3 = a9wpCYS.NypfFTf();
                            if (NypfFTf3 == ss1Var) {
                            }
                            HZfjk hZfjk22222 = (HZfjk) NypfFTf3;
                            if (gDlMcAC != null) {
                            }
                            if (z2) {
                            }
                            NypfFTf4 = a9wpCYS3.NypfFTf();
                            if (NypfFTf4 == ss1Var2) {
                            }
                            de0C1i de0c1i22222 = (de0C1i) NypfFTf4;
                            if (hZG6iE92 == null) {
                            }
                            a9wpCYS3.rinpGNjq6(-1890217110);
                            a9wpCYS3.VqSO4Lt(false);
                            i5TUgJER3 = null;
                            NypfFTf5 = a9wpCYS3.NypfFTf();
                            if (NypfFTf5 == ss1Var2) {
                            }
                            a9wpCYS3.rinpGNjq6(-1889500886);
                            a9wpCYS3.VqSO4Lt(false);
                            a9wpCYS3.rinpGNjq6(-1888924534);
                            a9wpCYS3.VqSO4Lt(false);
                            a9wpCYS3.rinpGNjq6(-1888749663);
                            a9wpCYS3.VqSO4Lt(false);
                            a9wpCYS3.rinpGNjq6(-1888469888);
                            a9wpCYS3.VqSO4Lt(false);
                            long j922222 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                            if (hZG6iE93 != null) {
                            }
                            a9wpCYS3.rinpGNjq6(-1886778186);
                            NypfFTf6 = a9wpCYS3.NypfFTf();
                            if (NypfFTf6 == ss1Var2) {
                            }
                            bcOBOeMNL bcoboemnl22222 = (bcOBOeMNL) NypfFTf6;
                            PoseTrack_I5TUgJER ABtCvv322222 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl22222, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                            lmSQ2x lmsq2x222222 = lmsq2x;
                            yNGkBR yngkbr22222 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                            i6 = i5;
                            if ((i6 & 7168) != 2048) {
                            }
                            HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x222222);
                            NypfFTf7 = a9wpCYS3.NypfFTf();
                            if (!HFMOOd6dn3) {
                            }
                            NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x222222, bcoboemnl22222);
                            a9wpCYS3.IlzY9q(NypfFTf7);
                            EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr22222, (dLG4I) NypfFTf7, ABtCvv322222, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                            a9wpCYS2 = a9wpCYS3;
                            a9wpCYS2.VqSO4Lt(false);
                        }
                    }
                    f2 = 1.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf22 = Float.valueOf(f2);
                    l844Z.UgSSdblux();
                    a9wpCYS.rinpGNjq6(-709912974);
                    a9wpCYS.VqSO4Lt(false);
                    lmSQ2x ezDzCv642 = SQUvBp.ezDzCv6(l844Z, valueOf, valueOf22, BeCsUfuE3, uXKMcjV, a9wpCYS, 196608);
                    L3RpaCgi l3RpaCgi2 = L3RpaCgi.ETXmI;
                    BeCsUfuE = EffectDef_t4.BeCsUfuE(l3RpaCgi2, a9wpCYS);
                    BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.yzolvGg, a9wpCYS);
                    AJvvaPL aJvvaPL72 = (AJvvaPL) l844Z.ezDzCv6();
                    a9wpCYS.rinpGNjq6(-1093194547);
                    ordinal2 = aJvvaPL72.ordinal();
                    if (ordinal2 != 0) {
                    }
                    f3 = 1.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf322 = Float.valueOf(f3);
                    AJvvaPL aJvvaPL822 = (AJvvaPL) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-1093194547);
                    ordinal3 = aJvvaPL822.ordinal();
                    if (ordinal3 != 0) {
                    }
                    f4 = 1.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf4222 = Float.valueOf(f4);
                    ZXFhL UgSSdblux222 = l844Z.UgSSdblux();
                    a9wpCYS.rinpGNjq6(-984009111);
                    if (UgSSdblux222.f6rOkeW(aJvvaPL3, aJvvaPL2)) {
                    }
                    a9wpCYS.VqSO4Lt(false);
                    lmSQ2x ezDzCv652222 = SQUvBp.ezDzCv6(l844Z, valueOf322, valueOf4222, xrwk4i, uXKMcjV, a9wpCYS, 196608);
                    AJvvaPL aJvvaPL92222 = (AJvvaPL) l844Z.ezDzCv6();
                    a9wpCYS.rinpGNjq6(-1258455321);
                    ordinal4 = aJvvaPL92222.ordinal();
                    if (ordinal4 != 0) {
                    }
                    f5 = 1.0f;
                    a9wpCYS.VqSO4Lt(false);
                    Float valueOf522222 = Float.valueOf(f5);
                    AJvvaPL aJvvaPL1022222 = (AJvvaPL) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-1258455321);
                    ordinal5 = aJvvaPL1022222.ordinal();
                    if (ordinal5 != 0) {
                    }
                    f6 = 1.0f;
                    Ads_z4 = false;
                    a9wpCYS.VqSO4Lt(Ads_z4);
                    Float valueOf6222222 = Float.valueOf(f6);
                    l844Z.UgSSdblux();
                    a9wpCYS.rinpGNjq6(2126293195);
                    a9wpCYS.VqSO4Lt(Ads_z4);
                    lmSQ2x ezDzCv66222222 = SQUvBp.ezDzCv6(l844Z, valueOf522222, valueOf6222222, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
                    xrwK4I BeCsUfuE4222222 = EffectDef_t4.BeCsUfuE(l3RpaCgi2, a9wpCYS);
                    AJvvaPL aJvvaPL11222222 = (AJvvaPL) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-12973394);
                    int[] iArr222222 = orZub1XvG.f6rOkeW;
                    if (iArr222222[aJvvaPL11222222.ordinal()] != 1) {
                    }
                    a9wpCYS.VqSO4Lt(false);
                    oCnYhsj HFMOOd6dn4222222 = FLGa5.HFMOOd6dn(j5);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn4222222);
                    NypfFTf = a9wpCYS.NypfFTf();
                    int i15222222 = 7;
                    ss1Var = FIgRr.f6rOkeW;
                    if (!HFMOOd6dn) {
                    }
                    UXKMcjV uXKMcjV2222222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i15222222, HFMOOd6dn4222222));
                    a9wpCYS.IlzY9q(uXKMcjV2222222);
                    NypfFTf = uXKMcjV2222222;
                    UXKMcjV uXKMcjV3222222 = (UXKMcjV) NypfFTf;
                    AJvvaPL aJvvaPL12222222 = (AJvvaPL) l844Z.ezDzCv6();
                    a9wpCYS.rinpGNjq6(-12973394);
                    if (iArr222222[aJvvaPL12222222.ordinal()] != 1) {
                    }
                    a9wpCYS.VqSO4Lt(false);
                    FLGa5 fLGa5522222 = new FLGa5(j6);
                    AJvvaPL aJvvaPL13222222 = (AJvvaPL) v5wTnZ.getValue();
                    a9wpCYS.rinpGNjq6(-12973394);
                    if (iArr222222[aJvvaPL13222222.ordinal()] != 1) {
                    }
                    a9wpCYS.VqSO4Lt(false);
                    FLGa5 fLGa52222222 = new FLGa5(j7);
                    l844Z.UgSSdblux();
                    a9wpCYS.rinpGNjq6(1954111929);
                    a9wpCYS.VqSO4Lt(false);
                    lmSQ2x ezDzCv67222222 = SQUvBp.ezDzCv6(l844Z, fLGa5522222, fLGa52222222, BeCsUfuE4222222, uXKMcjV3222222, a9wpCYS, 196608);
                    a9wpCYS.rinpGNjq6(-464752477);
                    a9wpCYS.VqSO4Lt(false);
                    oCnYhsj HFMOOd6dn5222222 = FLGa5.HFMOOd6dn(j);
                    HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn5222222);
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn2) {
                    }
                    UXKMcjV uXKMcjV4222222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn5222222));
                    a9wpCYS.IlzY9q(uXKMcjV4222222);
                    NypfFTf2 = uXKMcjV4222222;
                    a9wpCYS.rinpGNjq6(-464752477);
                    a9wpCYS.VqSO4Lt(false);
                    FLGa5 fLGa53222222 = new FLGa5(j);
                    a9wpCYS.rinpGNjq6(-464752477);
                    a9wpCYS.VqSO4Lt(false);
                    FLGa5 fLGa54222222 = new FLGa5(j);
                    l844Z.UgSSdblux();
                    a9wpCYS.rinpGNjq6(1190923886);
                    a9wpCYS.VqSO4Lt(false);
                    lmSQ2x ezDzCv68222222 = SQUvBp.ezDzCv6(l844Z, fLGa53222222, fLGa54222222, BeCsUfuE4222222, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
                    NypfFTf3 = a9wpCYS.NypfFTf();
                    if (NypfFTf3 == ss1Var) {
                    }
                    HZfjk hZfjk222222 = (HZfjk) NypfFTf3;
                    if (gDlMcAC != null) {
                    }
                    if (z2) {
                    }
                    NypfFTf4 = a9wpCYS3.NypfFTf();
                    if (NypfFTf4 == ss1Var2) {
                    }
                    de0C1i de0c1i222222 = (de0C1i) NypfFTf4;
                    if (hZG6iE92 == null) {
                    }
                    a9wpCYS3.rinpGNjq6(-1890217110);
                    a9wpCYS3.VqSO4Lt(false);
                    i5TUgJER3 = null;
                    NypfFTf5 = a9wpCYS3.NypfFTf();
                    if (NypfFTf5 == ss1Var2) {
                    }
                    a9wpCYS3.rinpGNjq6(-1889500886);
                    a9wpCYS3.VqSO4Lt(false);
                    a9wpCYS3.rinpGNjq6(-1888924534);
                    a9wpCYS3.VqSO4Lt(false);
                    a9wpCYS3.rinpGNjq6(-1888749663);
                    a9wpCYS3.VqSO4Lt(false);
                    a9wpCYS3.rinpGNjq6(-1888469888);
                    a9wpCYS3.VqSO4Lt(false);
                    long j9222222 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
                    if (hZG6iE93 != null) {
                    }
                    a9wpCYS3.rinpGNjq6(-1886778186);
                    NypfFTf6 = a9wpCYS3.NypfFTf();
                    if (NypfFTf6 == ss1Var2) {
                    }
                    bcOBOeMNL bcoboemnl222222 = (bcOBOeMNL) NypfFTf6;
                    PoseTrack_I5TUgJER ABtCvv3222222 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl222222, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
                    lmSQ2x lmsq2x2222222 = lmsq2x;
                    yNGkBR yngkbr222222 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
                    i6 = i5;
                    if ((i6 & 7168) != 2048) {
                    }
                    HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x2222222);
                    NypfFTf7 = a9wpCYS3.NypfFTf();
                    if (!HFMOOd6dn3) {
                    }
                    NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x2222222, bcoboemnl222222);
                    a9wpCYS3.IlzY9q(NypfFTf7);
                    EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr222222, (dLG4I) NypfFTf7, ABtCvv3222222, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
                    a9wpCYS2 = a9wpCYS3;
                    a9wpCYS2.VqSO4Lt(false);
                }
            }
            f = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf7 = Float.valueOf(f);
            AJvvaPL aJvvaPL62 = (AJvvaPL) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-1436405362);
            ordinal = aJvvaPL62.ordinal();
            if (ordinal != 0) {
            }
            f2 = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf222 = Float.valueOf(f2);
            l844Z.UgSSdblux();
            a9wpCYS.rinpGNjq6(-709912974);
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv6422 = SQUvBp.ezDzCv6(l844Z, valueOf7, valueOf222, BeCsUfuE3, uXKMcjV, a9wpCYS, 196608);
            L3RpaCgi l3RpaCgi22 = L3RpaCgi.ETXmI;
            BeCsUfuE = EffectDef_t4.BeCsUfuE(l3RpaCgi22, a9wpCYS);
            BeCsUfuE2 = EffectDef_t4.BeCsUfuE(L3RpaCgi.yzolvGg, a9wpCYS);
            AJvvaPL aJvvaPL722 = (AJvvaPL) l844Z.ezDzCv6();
            a9wpCYS.rinpGNjq6(-1093194547);
            ordinal2 = aJvvaPL722.ordinal();
            if (ordinal2 != 0) {
            }
            f3 = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf3222 = Float.valueOf(f3);
            AJvvaPL aJvvaPL8222 = (AJvvaPL) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-1093194547);
            ordinal3 = aJvvaPL8222.ordinal();
            if (ordinal3 != 0) {
            }
            f4 = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf42222 = Float.valueOf(f4);
            ZXFhL UgSSdblux2222 = l844Z.UgSSdblux();
            a9wpCYS.rinpGNjq6(-984009111);
            if (UgSSdblux2222.f6rOkeW(aJvvaPL3, aJvvaPL2)) {
            }
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv6522222 = SQUvBp.ezDzCv6(l844Z, valueOf3222, valueOf42222, xrwk4i, uXKMcjV, a9wpCYS, 196608);
            AJvvaPL aJvvaPL922222 = (AJvvaPL) l844Z.ezDzCv6();
            a9wpCYS.rinpGNjq6(-1258455321);
            ordinal4 = aJvvaPL922222.ordinal();
            if (ordinal4 != 0) {
            }
            f5 = 1.0f;
            a9wpCYS.VqSO4Lt(false);
            Float valueOf5222222 = Float.valueOf(f5);
            AJvvaPL aJvvaPL10222222 = (AJvvaPL) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-1258455321);
            ordinal5 = aJvvaPL10222222.ordinal();
            if (ordinal5 != 0) {
            }
            f6 = 1.0f;
            Ads_z4 = false;
            a9wpCYS.VqSO4Lt(Ads_z4);
            Float valueOf62222222 = Float.valueOf(f6);
            l844Z.UgSSdblux();
            a9wpCYS.rinpGNjq6(2126293195);
            a9wpCYS.VqSO4Lt(Ads_z4);
            lmSQ2x ezDzCv662222222 = SQUvBp.ezDzCv6(l844Z, valueOf5222222, valueOf62222222, BeCsUfuE, uXKMcjV, a9wpCYS, 196608);
            xrwK4I BeCsUfuE42222222 = EffectDef_t4.BeCsUfuE(l3RpaCgi22, a9wpCYS);
            AJvvaPL aJvvaPL112222222 = (AJvvaPL) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-12973394);
            int[] iArr2222222 = orZub1XvG.f6rOkeW;
            if (iArr2222222[aJvvaPL112222222.ordinal()] != 1) {
            }
            a9wpCYS.VqSO4Lt(false);
            oCnYhsj HFMOOd6dn42222222 = FLGa5.HFMOOd6dn(j5);
            HFMOOd6dn = a9wpCYS.HFMOOd6dn(HFMOOd6dn42222222);
            NypfFTf = a9wpCYS.NypfFTf();
            int i152222222 = 7;
            ss1Var = FIgRr.f6rOkeW;
            if (!HFMOOd6dn) {
            }
            UXKMcjV uXKMcjV22222222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(i152222222, HFMOOd6dn42222222));
            a9wpCYS.IlzY9q(uXKMcjV22222222);
            NypfFTf = uXKMcjV22222222;
            UXKMcjV uXKMcjV32222222 = (UXKMcjV) NypfFTf;
            AJvvaPL aJvvaPL122222222 = (AJvvaPL) l844Z.ezDzCv6();
            a9wpCYS.rinpGNjq6(-12973394);
            if (iArr2222222[aJvvaPL122222222.ordinal()] != 1) {
            }
            a9wpCYS.VqSO4Lt(false);
            FLGa5 fLGa55222222 = new FLGa5(j6);
            AJvvaPL aJvvaPL132222222 = (AJvvaPL) v5wTnZ.getValue();
            a9wpCYS.rinpGNjq6(-12973394);
            if (iArr2222222[aJvvaPL132222222.ordinal()] != 1) {
            }
            a9wpCYS.VqSO4Lt(false);
            FLGa5 fLGa522222222 = new FLGa5(j7);
            l844Z.UgSSdblux();
            a9wpCYS.rinpGNjq6(1954111929);
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv672222222 = SQUvBp.ezDzCv6(l844Z, fLGa55222222, fLGa522222222, BeCsUfuE42222222, uXKMcjV32222222, a9wpCYS, 196608);
            a9wpCYS.rinpGNjq6(-464752477);
            a9wpCYS.VqSO4Lt(false);
            oCnYhsj HFMOOd6dn52222222 = FLGa5.HFMOOd6dn(j);
            HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(HFMOOd6dn52222222);
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (!HFMOOd6dn2) {
            }
            UXKMcjV uXKMcjV42222222 = new UXKMcjV(PoseTrack_b2K87u.wG8XtF, new PoseTrack_mJxlXbh(7, HFMOOd6dn52222222));
            a9wpCYS.IlzY9q(uXKMcjV42222222);
            NypfFTf2 = uXKMcjV42222222;
            a9wpCYS.rinpGNjq6(-464752477);
            a9wpCYS.VqSO4Lt(false);
            FLGa5 fLGa532222222 = new FLGa5(j);
            a9wpCYS.rinpGNjq6(-464752477);
            a9wpCYS.VqSO4Lt(false);
            FLGa5 fLGa542222222 = new FLGa5(j);
            l844Z.UgSSdblux();
            a9wpCYS.rinpGNjq6(1190923886);
            a9wpCYS.VqSO4Lt(false);
            lmSQ2x ezDzCv682222222 = SQUvBp.ezDzCv6(l844Z, fLGa532222222, fLGa542222222, BeCsUfuE42222222, (UXKMcjV) NypfFTf2, a9wpCYS, 196608);
            NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
            }
            HZfjk hZfjk2222222 = (HZfjk) NypfFTf3;
            if (gDlMcAC != null) {
            }
            if (z2) {
            }
            NypfFTf4 = a9wpCYS3.NypfFTf();
            if (NypfFTf4 == ss1Var2) {
            }
            de0C1i de0c1i2222222 = (de0C1i) NypfFTf4;
            if (hZG6iE92 == null) {
            }
            a9wpCYS3.rinpGNjq6(-1890217110);
            a9wpCYS3.VqSO4Lt(false);
            i5TUgJER3 = null;
            NypfFTf5 = a9wpCYS3.NypfFTf();
            if (NypfFTf5 == ss1Var2) {
            }
            a9wpCYS3.rinpGNjq6(-1889500886);
            a9wpCYS3.VqSO4Lt(false);
            a9wpCYS3.rinpGNjq6(-1888924534);
            a9wpCYS3.VqSO4Lt(false);
            a9wpCYS3.rinpGNjq6(-1888749663);
            a9wpCYS3.VqSO4Lt(false);
            a9wpCYS3.rinpGNjq6(-1888469888);
            a9wpCYS3.VqSO4Lt(false);
            long j92222222 = z2 ? g1haniyh2.j8bBm6Bc : z3 ? g1haniyh2.Nz1TwXGk : booleanValue ? g1haniyh2.rDKpR1 : g1haniyh2.lfEweIeJ;
            if (hZG6iE93 != null) {
            }
            a9wpCYS3.rinpGNjq6(-1886778186);
            NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == ss1Var2) {
            }
            bcOBOeMNL bcoboemnl2222222 = (bcOBOeMNL) NypfFTf6;
            PoseTrack_I5TUgJER ABtCvv32222222 = EffectDef_ahYTF0COw.ABtCvv(528115858, new PoseTrack_EbtLQ(bcoboemnl2222222, yri8mjhjx, zfzmrrpj, i5TUgJER), a9wpCYS3);
            lmSQ2x lmsq2x22222222 = lmsq2x;
            yNGkBR yngkbr2222222 = new yNGkBR(new J6GPqv(0, 5, de0C1i.class, lmsq2x, ES6Iterator.VALUE_PROPERTY, "getValue()Ljava/lang/Object;"));
            i6 = i5;
            if ((i6 & 7168) != 2048) {
            }
            HFMOOd6dn3 = z5 | a9wpCYS3.HFMOOd6dn(lmsq2x22222222);
            NypfFTf7 = a9wpCYS3.NypfFTf();
            if (!HFMOOd6dn3) {
            }
            NypfFTf7 = new Graphics_HFC7p(15, yri8mjhjx, lmsq2x22222222, bcoboemnl2222222);
            a9wpCYS3.IlzY9q(NypfFTf7);
            EffectDef_IbZHUkiv.yzolvGg(hZG6iE9, i5TUgJER3, i5TUgJER2, null, null, null, null, Ads_z, yri8mjhjx, yngkbr2222222, (dLG4I) NypfFTf7, ABtCvv32222222, i5TUgJER4, zfzmrrpj, a9wpCYS3, ((i6 >> 3) & Token.DOT) | 6 | ((i13 << 21) & 234881024) | ((i6 << 18) & 1879048192), (57344 & (i13 >> 3)) | 384);
            a9wpCYS2 = a9wpCYS3;
            a9wpCYS2.VqSO4Lt(false);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: oPYq0nzUa
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1);
                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(i2);
                    UI_s6jImW7A.whjgU(charSequence, hZG6iE9, yri8mjhjx, gDlMcAC, hZG6iE92, hZG6iE93, Ads_z, z2, z3, fz3a4Var, zfzmrrpj, g1haniyh, i5TUgJER, (PoseTrack_A9wpCYS) obj, YjE2wtb2, YjE2wtb22);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final Z0dd3U1Ur yzolvGg(Yri8mjhjx yri8mjhjx) {
        if (yri8mjhjx instanceof Yri8mjhjx) {
            return yri8mjhjx.f6rOkeW;
        }
        MLInfer_w0AmcI.VqSO4Lt(yri8mjhjx, "Unknown position: ");
        return null;
    }
}
