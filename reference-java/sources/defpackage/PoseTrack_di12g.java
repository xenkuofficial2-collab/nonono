package defpackage;

import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_di12g {
    public static final yLL1s f6rOkeW = new yLL1s(1, 8192, 1);

    public static void ezDzCv6(int i, int i2, HZG6iE9 hZG6iE9, bcOBOeMNL bcoboemnl, Integer num, Integer num2, int i3) {
        if ((i3 & 16) != 0) {
            num = null;
        }
        if ((i3 & 32) != 0) {
            num2 = null;
        }
        int intValue = num != null ? num.intValue() : i;
        yLL1s yll1s = f6rOkeW;
        int IexGxNR = EffectDef_p54LN8d.IexGxNR(intValue, yll1s);
        int IexGxNR2 = EffectDef_p54LN8d.IexGxNR(num2 != null ? num2.intValue() : i2, yll1s);
        if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
            if (num != null && i > 0) {
                IexGxNR2 = EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj((IexGxNR / i) * i2), yll1s);
            } else if (num2 != null && i2 > 0) {
                IexGxNR = EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj((IexGxNR2 / i2) * i), yll1s);
            }
        }
        if (IexGxNR == i && IexGxNR2 == i2) {
            return;
        }
        hZG6iE9.invoke(Float.valueOf(IexGxNR), Float.valueOf(IexGxNR2));
    }

    public static final void f6rOkeW(final osrqzj57 osrqzj57Var, final int i, final int i2, final HZG6iE9 hZG6iE9, final dLG4I dlg4i, final List list, final Object obj, final dLG4I dlg4i2, final long j, final long j2, final dLG4I dlg4i3, final List list2, final dLG4I dlg4i4, final dLG4I dlg4i5, final dLG4I dlg4i6, final OeH2scV0n oeH2scV0n, final int i3, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i4) {
        hZG6iE9.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        dlg4i3.getClass();
        list2.getClass();
        dlg4i4.getClass();
        dlg4i5.getClass();
        dlg4i6.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(279409204);
        int i5 = i4 | (a9wpCYS.HFMOOd6dn(osrqzj57Var) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.l844Z(i2) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS.ADIKda(list) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ADIKda(obj) ? 1048576 : 524288) | (a9wpCYS.UgSSdblux(j) ? 67108864 : 33554432) | (a9wpCYS.UgSSdblux(j2) ? 536870912 : 268435456);
        int i6 = 196608 | (a9wpCYS.ADIKda(dlg4i3) ? 4 : 2) | (a9wpCYS.ADIKda(list2) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i4) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i5) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i6) ? 16384 : 8192) | (a9wpCYS.l844Z(i3) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 8388608 : 4194304);
        if (a9wpCYS.EdgpIq(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 4793491) == 4793490) ? false : true)) {
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = H6OWkXZ5h.yzolvGg(i3, a9wpCYS);
            }
            final DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            final bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf2;
            String str = (String) bcoboemnl.getValue();
            if (str != null) {
                a9wpCYS.rinpGNjq6(234102390);
                Object NypfFTf3 = a9wpCYS.NypfFTf();
                if (NypfFTf3 == ss1Var) {
                    NypfFTf3 = new WLwdfdEN(bcoboemnl, 26);
                    a9wpCYS.IlzY9q(NypfFTf3);
                }
                Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, (OeH2scV0n) NypfFTf3, null, null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(1952701204, new PtUQhzTIf(str, clntcv2m, osrqzj57Var, dlg4i3, list2, dlg4i4, dlg4i5, dlg4i6), a9wpCYS), a9wpCYS, ((i6 >> 18) & Token.DOT) | 100663686, 248);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    final int i7 = 0;
                    v1apS.ul9uLJUM = new HZG6iE9(osrqzj57Var, i, i2, hZG6iE9, dlg4i, list, obj, dlg4i2, j, j2, dlg4i3, list2, dlg4i4, dlg4i5, dlg4i6, oeH2scV0n, i3, xxxbs8, i4, i7) { // from class: XVo7raT
                        public final /* synthetic */ osrqzj57 AAWjF6fH;
                        public final /* synthetic */ int ADIKda;
                        public final /* synthetic */ int ETXmI;
                        public final /* synthetic */ Object K9OlLG;
                        public final /* synthetic */ dLG4I LjzdkTaiR;
                        public final /* synthetic */ dLG4I LyrUgTu;
                        public final /* synthetic */ List O6GpiiET;
                        public final /* synthetic */ int QVd7WzeM;
                        public final /* synthetic */ dLG4I VqSO4Lt;
                        public final /* synthetic */ xxxBs8 efpUr;
                        public final /* synthetic */ dLG4I kYyJL6z;
                        public final /* synthetic */ int nccOKIk2y;
                        public final /* synthetic */ long qLct9R1Ik;
                        public final /* synthetic */ dLG4I rGxYDgGQl;
                        public final /* synthetic */ long rj2oTU;
                        public final /* synthetic */ OeH2scV0n u7AVZt5;
                        public final /* synthetic */ dLG4I v1apS;
                        public final /* synthetic */ List wZgCypW;
                        public final /* synthetic */ HZG6iE9 yzolvGg;

                        {
                            this.ADIKda = i7;
                        }

                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj2, Object obj3) {
                            int Ads_i8 = this.ADIKda;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            switch (Ads_i8) {
                                case 0:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12582913);
                                    PoseTrack_di12g.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(12582913);
                                    PoseTrack_di12g.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(234102389);
            a9wpCYS.VqSO4Lt(false);
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(2107928220, new PoseTrack_mZyDjU(list, j, j2, rdgezzxe, obj), a9wpCYS), EffectDef_ahYTF0COw.ABtCvv(2107230261, new PoseTrack_QkIPdbYPU(clntcv2m, rdgezzxe, 1), a9wpCYS), null, null, null, EffectDef_ahYTF0COw.ABtCvv(1397616161, new GDlMcAC() { // from class: Owrgy
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj2, Object obj3, Object obj4) {
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    ((PoseTrack_jmuqr) obj2).getClass();
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                        int HFMOOd6dn = rdgezzxe.HFMOOd6dn();
                        osrqzj57 osrqzj57Var2 = osrqzj57.this;
                        if (HFMOOd6dn == 0) {
                            a9wpCYS2.rinpGNjq6(970172845);
                            PoseTrack_di12g.whjgU(osrqzj57Var2, i, i2, hZG6iE9, a9wpCYS2, 0);
                            Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, XcKdE5p6S.rGxYDgGQl, a9wpCYS2, 384, 3);
                            p6aM5 p6am5 = osrqzj57Var2.ul9uLJUM;
                            long j3 = osrqzj57Var2.f6rOkeW;
                            Object NypfFTf4 = a9wpCYS2.NypfFTf();
                            if (NypfFTf4 == FIgRr.f6rOkeW) {
                                NypfFTf4 = new LuV0X(bcoboemnl, 24);
                                a9wpCYS2.IlzY9q(NypfFTf4);
                            }
                            EffectDef_a21.QVd7WzeM(p6am5, j3, list, obj, dlg4i2, j, j2, dlg4i3, (dLG4I) NypfFTf4, a9wpCYS2, 100663296);
                            a9wpCYS2.VqSO4Lt(false);
                        } else {
                            a9wpCYS2.rinpGNjq6(-1215603481);
                            clnTCv2M clntcv2m2 = clntcv2m;
                            String color = clntcv2m2.getColor();
                            long j4 = osrqzj57Var2.f6rOkeW;
                            p6aM5 p6am52 = osrqzj57Var2.ul9uLJUM;
                            EffectDef_a21.ezDzCv6(color, j4, dlg4i, list2, dlg4i4, dlg4i5, dlg4i6, false, (p6am52 == null || !p6am52.f6rOkeW) ? null : clntcv2m2.VyNX2(), "fill", a9wpCYS2, 805306368, Token.CATCH);
                            a9wpCYS2.VqSO4Lt(false);
                        }
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 100690950 | ((i6 >> 18) & Token.DOT), 228);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            final int Ads_i8 = 1;
            v1apS2.ul9uLJUM = new HZG6iE9(osrqzj57Var, i, i2, hZG6iE9, dlg4i, list, obj, dlg4i2, j, j2, dlg4i3, list2, dlg4i4, dlg4i5, dlg4i6, oeH2scV0n, i3, xxxbs8, i4, Ads_i8) { // from class: XVo7raT
                public final /* synthetic */ osrqzj57 AAWjF6fH;
                public final /* synthetic */ int ADIKda;
                public final /* synthetic */ int ETXmI;
                public final /* synthetic */ Object K9OlLG;
                public final /* synthetic */ dLG4I LjzdkTaiR;
                public final /* synthetic */ dLG4I LyrUgTu;
                public final /* synthetic */ List O6GpiiET;
                public final /* synthetic */ int QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ xxxBs8 efpUr;
                public final /* synthetic */ dLG4I kYyJL6z;
                public final /* synthetic */ int nccOKIk2y;
                public final /* synthetic */ long qLct9R1Ik;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ long rj2oTU;
                public final /* synthetic */ OeH2scV0n u7AVZt5;
                public final /* synthetic */ dLG4I v1apS;
                public final /* synthetic */ List wZgCypW;
                public final /* synthetic */ HZG6iE9 yzolvGg;

                {
                    this.ADIKda = Ads_i8;
                }

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj2, Object obj3) {
                    int i82 = this.ADIKda;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i82) {
                        case 0:
                            ((Integer) obj3).getClass();
                            int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(12582913);
                            PoseTrack_di12g.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj2, YjE2wtb2);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int YjE2wtb22 = PoseTrack_m6rBuRHqC.YjE2wtb2(12582913);
                            PoseTrack_di12g.f6rOkeW(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, (PoseTrack_A9wpCYS) obj2, YjE2wtb22);
                            break;
                    }
                    return rHta768t;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0351, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r71.NypfFTf(), java.lang.Integer.valueOf(r14)) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(osrqzj57 osrqzj57Var, int i, int i2, final HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i3) {
        int i4;
        float f;
        int i5;
        GzURhGOF t6lqm57d;
        int hashCode;
        int i6;
        Ag92vGOx1 ag92vGOx1;
        long j;
        Object NypfFTf;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        tkGRjv tkgrjv;
        long j2;
        boolean l844Z;
        Object NypfFTf2;
        final int i7;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        final int Ads_i8;
        boolean Ads_z;
        bcOBOeMNL bcoboemnl;
        int UI_i9;
        boolean l844Z2;
        Object obj;
        final int i10;
        HZG6iE9 hZG6iE92;
        byte Ads_b;
        xxxBs8 HFMOOd6dn;
        Ag92vGOx1 ag92vGOx12;
        int hashCode2;
        KJ6awnFR5 kJ6awnFR52;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        int hashCode3;
        int i11 = i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-616256608);
        int i12 = i3 | (a9wpCYS2.HFMOOd6dn(osrqzj57Var) ? 4 : 2) | (a9wpCYS2.l844Z(i11) ? 32 : 16) | (a9wpCYS2.l844Z(i2) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(hZG6iE9) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i12 & 1, (i12 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf3;
            int JYycKj = ModelVideoImportPipeline.JYycKj(osrqzj57Var.whjgU);
            yLL1s yll1s = f6rOkeW;
            int IexGxNR = EffectDef_p54LN8d.IexGxNR(JYycKj, yll1s);
            int IexGxNR2 = EffectDef_p54LN8d.IexGxNR(ModelVideoImportPipeline.JYycKj(osrqzj57Var.ezDzCv6), yll1s);
            boolean z2 = IexGxNR == i11 && IexGxNR2 == i2;
            Ag92vGOx1 ag92vGOx13 = Ag92vGOx1.f6rOkeW;
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(ag92vGOx13, 1.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
            int hashCode4 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR53);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS2, hashCode4, b4nhmkOZi6);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, hnbcH);
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 44.0f), kw71SC.whjgU(8.0f));
            DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
            long j3 = XcKdE5p6S.wZgCypW;
            tkGRjv tkgrjv2 = EffectDef_vg0.l844Z;
            xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(kYyJL6z, j3, tkgrjv2);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.wZgCypW;
            BrWb7v ul9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, whjgU);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR53);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, ul9uLJUM);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi6);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, hnbcH2);
            float max = Math.max(IexGxNR, IexGxNR2);
            xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.K9OlLG(ag92vGOx13, (IexGxNR * 36.0f) / max, (IexGxNR2 * 36.0f) / max), kw71SC.whjgU(2.0f));
            p6aM5 p6am5 = osrqzj57Var.ul9uLJUM;
            if (p6am5 != null) {
                if (!p6am5.f6rOkeW) {
                    p6am5 = null;
                }
                if (p6am5 != null) {
                    i5 = IexGxNR;
                    f = 2.0f;
                    t6lqm57d = new JBZ1R(0L, 9187343241974906880L, null, oq9Xze3p.w1oFEcp8(new FLGa5(Timeline_an1.ezDzCv6(p6am5.ezDzCv6)), new FLGa5(Timeline_an1.ezDzCv6(p6am5.ul9uLJUM))));
                    xxxBs8 f6rOkeW3 = MediaCodec_X5PRUel.f6rOkeW(kYyJL6z2, t6lqm57d);
                    long j4 = XcKdE5p6S.rGxYDgGQl;
                    wu3fxQOM.f6rOkeW(EffectDef_rFNUJbAal.K9OlLG(f6rOkeW3, 1.0f, j4, kw71SC.whjgU(f)), a9wpCYS2, 0);
                    a9wpCYS2.VqSO4Lt(true);
                    gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
                    NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
                    uTZMx f6rOkeW4 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS2, 0);
                    hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.tbvUv();
                    } else {
                        a9wpCYS2.ETXmI(kJ6awnFR53);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, f6rOkeW4);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg3);
                    if (!a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                        v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi6);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, hnbcH3);
                    i6 = i5;
                    PoseTrack_SOH0xex.whjgU(clntcv2m.v4nM7k(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
                    String ADIKda = v9PYFr2V.ADIKda(" × ", i6, " px", IexGxNR2);
                    long j5 = XcKdE5p6S.nxY6Wnl;
                    PoseTrack_SOH0xex.whjgU(ADIKda, null, j5, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS.VqSO4Lt(true);
                    wu3fxQOM.f6rOkeW(new LayoutWeightElement(1.0f, true), a9wpCYS, 0);
                    xxxBs8 kYyJL6z3 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 32.0f), kw71SC.whjgU(8.0f));
                    if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                        ag92vGOx1 = ag92vGOx13;
                        j = XcKdE5p6S.qLct9R1Ik;
                    } else {
                        ag92vGOx1 = ag92vGOx13;
                        j = Timeline_an1.HyZdy(0.3f, XcKdE5p6S.qLct9R1Ik, XcKdE5p6S.LjzdkTaiR);
                    }
                    xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(kYyJL6z3, j, tkgrjv2);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (NypfFTf == ss1Var) {
                        NypfFTf = new WLwdfdEN(bcoboemnl2, 25);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    xxxBs8 HFMOOd6dn2 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15);
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                    int hashCode6 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn2);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        kJ6awnFR5 = kJ6awnFR53;
                        a9wpCYS.tbvUv();
                    } else {
                        kJ6awnFR5 = kJ6awnFR53;
                        a9wpCYS.ETXmI(kJ6awnFR5);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, ul9uLJUM2);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, yzolvGg4);
                    if (a9wpCYS.w1oFEcp8) {
                        b4nhmkOZi = b4nhmkOZi4;
                    } else {
                        b4nhmkOZi = b4nhmkOZi4;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS, hashCode6, b4nhmkOZi6);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH4);
                    PKZt48 JDp16 = !((Boolean) bcoboemnl2.getValue()).booleanValue() ? Timeline_lEaEuxc.JDp16() : ModelVideoImportPipeline.udFZ2CUi();
                    String wIIV3aQIC = clntcv2m.wIIV3aQIC();
                    if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                        tkgrjv = tkgrjv2;
                        j2 = j5;
                    } else {
                        tkgrjv = tkgrjv2;
                        j2 = XcKdE5p6S.LjzdkTaiR;
                    }
                    Ag92vGOx1 ag92vGOx14 = ag92vGOx1;
                    KJ6awnFR5 kJ6awnFR54 = kJ6awnFR5;
                    tkGRjv tkgrjv3 = tkgrjv;
                    PoseTrack_kDhNd.f6rOkeW(JDp16, wIIV3aQIC, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j2, a9wpCYS, 384, 0);
                    a9wpCYS.VqSO4Lt(true);
                    a9wpCYS.VqSO4Lt(true);
                    Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, j4, a9wpCYS, 384, 3);
                    String q6ROfh23L = clntcv2m.q6ROfh23L();
                    int i13 = i12 & 7168;
                    l844Z = a9wpCYS.l844Z(i6) | a9wpCYS.l844Z(IexGxNR2) | (i13 != 2048);
                    NypfFTf2 = a9wpCYS.NypfFTf();
                    if (!l844Z || NypfFTf2 == ss1Var) {
                        i7 = IexGxNR2;
                        final int i14 = 0;
                        b4nhmkOZi2 = b4nhmkOZi5;
                        Ads_i8 = i6;
                        Ads_z = true;
                        dLG4I dlg4i = new dLG4I() { // from class: A1rsM4
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj2) {
                                int i15 = i14;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                switch (i15) {
                                    case 0:
                                        Integer num = (Integer) obj2;
                                        num.getClass();
                                        PoseTrack_di12g.ezDzCv6(Ads_i8, i7, hZG6iE9, bcoboemnl2, num, null, 32);
                                        break;
                                    default:
                                        Integer num2 = (Integer) obj2;
                                        num2.getClass();
                                        PoseTrack_di12g.ezDzCv6(Ads_i8, i7, hZG6iE9, bcoboemnl2, null, num2, 16);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        bcoboemnl = bcoboemnl2;
                        a9wpCYS.IlzY9q(dlg4i);
                        NypfFTf2 = dlg4i;
                    } else {
                        b4nhmkOZi2 = b4nhmkOZi5;
                        bcoboemnl = bcoboemnl2;
                        Ads_i8 = i6;
                        Ads_z = true;
                        i7 = IexGxNR2;
                    }
                    UI_i9 = i7;
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = b4nhmkOZi;
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = b4nhmkOZi2;
                    PoseTrack_uQ1bq0.ul9uLJUM(q6ROfh23L, Ads_i8, (dLG4I) NypfFTf2, yll1s, false, false, false, null, null, 0, false, null, false, false, null, null, a9wpCYS, 0, 0, 65520);
                    String dJwVW = clntcv2m.dJwVW();
                    l844Z2 = a9wpCYS.l844Z(Ads_i8) | a9wpCYS.l844Z(UI_i9) | (i13 != 2048);
                    Object NypfFTf4 = a9wpCYS.NypfFTf();
                    if (!l844Z2 || NypfFTf4 == ss1Var) {
                        final int i15 = 1;
                        i10 = UI_i9;
                        final bcOBOeMNL bcoboemnl3 = bcoboemnl;
                        obj = new dLG4I() { // from class: A1rsM4
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj2) {
                                int i152 = i15;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                switch (i152) {
                                    case 0:
                                        Integer num = (Integer) obj2;
                                        num.getClass();
                                        PoseTrack_di12g.ezDzCv6(Ads_i8, i10, hZG6iE9, bcoboemnl3, num, null, 32);
                                        break;
                                    default:
                                        Integer num2 = (Integer) obj2;
                                        num2.getClass();
                                        PoseTrack_di12g.ezDzCv6(Ads_i8, i10, hZG6iE9, bcoboemnl3, null, num2, 16);
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        hZG6iE92 = hZG6iE9;
                        a9wpCYS.IlzY9q(obj);
                    } else {
                        obj = NypfFTf4;
                        i10 = UI_i9;
                        hZG6iE92 = hZG6iE9;
                    }
                    PoseTrack_uQ1bq0.ul9uLJUM(dJwVW, i10, (dLG4I) obj, yll1s, false, false, false, null, null, 0, false, null, false, false, null, null, a9wpCYS, 0, 0, 65520);
                    long HyZdy = !z2 ? Timeline_an1.HyZdy(0.18f, XcKdE5p6S.K9OlLG, XcKdE5p6S.LjzdkTaiR) : XcKdE5p6S.K9OlLG;
                    long j6 = !z2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR;
                    xxxBs8 whjgU3 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx14, 1.0f), XcKdE5p6S.UgSSdblux), kw71SC.whjgU(6.0f)), HyZdy, tkgrjv3);
                    if (z2) {
                        Ads_b = 0;
                        a9wpCYS.rinpGNjq6(483042885);
                        boolean z3 = ((i12 & Token.DOT) == 32) | (i13 == 2048) | ((i12 & 896) == 256);
                        Object NypfFTf5 = a9wpCYS.NypfFTf();
                        if (z3 || NypfFTf5 == ss1Var) {
                            i11 = i;
                            i4 = i2;
                            NypfFTf5 = new KnXUYu(i11, i4, hZG6iE92);
                            a9wpCYS.IlzY9q(NypfFTf5);
                        } else {
                            i11 = i;
                            i4 = i2;
                        }
                        HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(ag92vGOx14, false, null, null, (OeH2scV0n) NypfFTf5, 15);
                        ag92vGOx12 = ag92vGOx14;
                        a9wpCYS.VqSO4Lt(false);
                    } else {
                        a9wpCYS.rinpGNjq6(483040026);
                        Ads_b = 0;
                        a9wpCYS.VqSO4Lt(false);
                        i11 = i;
                        HFMOOd6dn = EffectDef_rFNUJbAal.K9OlLG(ag92vGOx14, 1.0f, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(6.0f));
                        ag92vGOx12 = ag92vGOx14;
                        i4 = i2;
                    }
                    xxxBs8 K9OlLG = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(whjgU3.l844Z(HFMOOd6dn), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                    wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
                    hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg5 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        kJ6awnFR52 = kJ6awnFR54;
                        a9wpCYS.tbvUv();
                    } else {
                        kJ6awnFR52 = kJ6awnFR54;
                        a9wpCYS.ETXmI(kJ6awnFR52);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi8, f6rOkeW5);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi9, yzolvGg5);
                    if (a9wpCYS.w1oFEcp8 && EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                        b4nhmkOZi3 = b4nhmkOZi6;
                    } else {
                        b4nhmkOZi3 = b4nhmkOZi6;
                        v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH5);
                    PoseTrack_B4nhmkOZi b4nhmkOZi10 = b4nhmkOZi3;
                    long j7 = j6;
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_mkhcLAB.nxY6Wnl(), null, K1RHrz.wZgCypW(ag92vGOx12, 18.0f), j7, a9wpCYS, 432, 0);
                    PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx12, 10.0f));
                    uTZMx f6rOkeW6 = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), ncUaWNd, a9wpCYS, 6);
                    hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
                    SLvc5Mh yzolvGg6 = a9wpCYS.yzolvGg();
                    xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx12);
                    a9wpCYS.WfEYtijf();
                    if (a9wpCYS.w1oFEcp8) {
                        a9wpCYS.tbvUv();
                    } else {
                        a9wpCYS.ETXmI(kJ6awnFR52);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi8, f6rOkeW6);
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi9, yzolvGg6);
                    if (!a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                        v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi10);
                    }
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH6);
                    PoseTrack_SOH0xex.whjgU(clntcv2m.vgWUZteRi(), null, j7, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                    PoseTrack_SOH0xex.whjgU(!z2 ? clntcv2m.WSW6ryj() : clntcv2m.XUKoRHI(i11, i4), null, j5, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.VqSO4Lt(true);
                    a9wpCYS2.VqSO4Lt(true);
                }
            }
            f = 2.0f;
            i5 = IexGxNR;
            t6lqm57d = new T6lqm57d(Timeline_an1.ezDzCv6(osrqzj57Var.f6rOkeW));
            xxxBs8 f6rOkeW32 = MediaCodec_X5PRUel.f6rOkeW(kYyJL6z2, t6lqm57d);
            long j42 = XcKdE5p6S.rGxYDgGQl;
            wu3fxQOM.f6rOkeW(EffectDef_rFNUJbAal.K9OlLG(f6rOkeW32, 1.0f, j42, kw71SC.whjgU(f)), a9wpCYS2, 0);
            a9wpCYS2.VqSO4Lt(true);
            gLNyYS glnyys2 = EffectDef_kpF3wsvz.ezDzCv6;
            NcUaWNd ncUaWNd2 = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW42 = f5wae.f6rOkeW(glnyys2, ncUaWNd2, a9wpCYS2, 0);
            hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg32 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH32 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx13);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, f6rOkeW42);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, yzolvGg32);
            if (!a9wpCYS2.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi6);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, hnbcH32);
            i6 = i5;
            PoseTrack_SOH0xex.whjgU(clntcv2m.v4nM7k(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(13), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262058);
            String ADIKda2 = v9PYFr2V.ADIKda(" × ", i6, " px", IexGxNR2);
            long j52 = XcKdE5p6S.nxY6Wnl;
            PoseTrack_SOH0xex.whjgU(ADIKda2, null, j52, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS.VqSO4Lt(true);
            wu3fxQOM.f6rOkeW(new LayoutWeightElement(1.0f, true), a9wpCYS, 0);
            xxxBs8 kYyJL6z32 = EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx13, 32.0f), kw71SC.whjgU(8.0f));
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
            }
            xxxBs8 whjgU22 = MediaCodec_X5PRUel.whjgU(kYyJL6z32, j, tkgrjv2);
            NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == ss1Var) {
            }
            xxxBs8 HFMOOd6dn22 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU22, false, null, null, (OeH2scV0n) NypfFTf, 15);
            BrWb7v ul9uLJUM22 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode62 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg42 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH42 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn22);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, ul9uLJUM22);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, yzolvGg42);
            if (a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode62, a9wpCYS, hashCode62, b4nhmkOZi6);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH42);
            PKZt48 JDp162 = !((Boolean) bcoboemnl2.getValue()).booleanValue() ? Timeline_lEaEuxc.JDp16() : ModelVideoImportPipeline.udFZ2CUi();
            String wIIV3aQIC2 = clntcv2m.wIIV3aQIC();
            if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
            }
            Ag92vGOx1 ag92vGOx142 = ag92vGOx1;
            KJ6awnFR5 kJ6awnFR542 = kJ6awnFR5;
            tkGRjv tkgrjv32 = tkgrjv;
            PoseTrack_kDhNd.f6rOkeW(JDp162, wIIV3aQIC2, K1RHrz.wZgCypW(ag92vGOx1, 16.0f), j2, a9wpCYS, 384, 0);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
            Timeline_vOY1MgJ.f6rOkeW(null, TimelineKeyframeEngine.ezDzCv6, j42, a9wpCYS, 384, 3);
            String q6ROfh23L2 = clntcv2m.q6ROfh23L();
            int i132 = i12 & 7168;
            l844Z = a9wpCYS.l844Z(i6) | a9wpCYS.l844Z(IexGxNR2) | (i132 != 2048);
            NypfFTf2 = a9wpCYS.NypfFTf();
            if (l844Z) {
            }
            i7 = IexGxNR2;
            final int i142 = 0;
            b4nhmkOZi2 = b4nhmkOZi5;
            Ads_i8 = i6;
            Ads_z = true;
            dLG4I dlg4i2 = new dLG4I() { // from class: A1rsM4
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj2) {
                    int i152 = i142;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i152) {
                        case 0:
                            Integer num = (Integer) obj2;
                            num.getClass();
                            PoseTrack_di12g.ezDzCv6(Ads_i8, i7, hZG6iE9, bcoboemnl2, num, null, 32);
                            break;
                        default:
                            Integer num2 = (Integer) obj2;
                            num2.getClass();
                            PoseTrack_di12g.ezDzCv6(Ads_i8, i7, hZG6iE9, bcoboemnl2, null, num2, 16);
                            break;
                    }
                    return rHta768t;
                }
            };
            bcoboemnl = bcoboemnl2;
            a9wpCYS.IlzY9q(dlg4i2);
            NypfFTf2 = dlg4i2;
            UI_i9 = i7;
            PoseTrack_B4nhmkOZi b4nhmkOZi82 = b4nhmkOZi;
            PoseTrack_B4nhmkOZi b4nhmkOZi92 = b4nhmkOZi2;
            PoseTrack_uQ1bq0.ul9uLJUM(q6ROfh23L2, Ads_i8, (dLG4I) NypfFTf2, yll1s, false, false, false, null, null, 0, false, null, false, false, null, null, a9wpCYS, 0, 0, 65520);
            String dJwVW2 = clntcv2m.dJwVW();
            l844Z2 = a9wpCYS.l844Z(Ads_i8) | a9wpCYS.l844Z(UI_i9) | (i132 != 2048);
            Object NypfFTf42 = a9wpCYS.NypfFTf();
            if (l844Z2) {
            }
            final int i152 = 1;
            i10 = UI_i9;
            final bcOBOeMNL bcoboemnl32 = bcoboemnl;
            obj = new dLG4I() { // from class: A1rsM4
                @Override // defpackage.dLG4I
                public final Object invoke(Object obj2) {
                    int i1522 = i152;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    switch (i1522) {
                        case 0:
                            Integer num = (Integer) obj2;
                            num.getClass();
                            PoseTrack_di12g.ezDzCv6(Ads_i8, i10, hZG6iE9, bcoboemnl32, num, null, 32);
                            break;
                        default:
                            Integer num2 = (Integer) obj2;
                            num2.getClass();
                            PoseTrack_di12g.ezDzCv6(Ads_i8, i10, hZG6iE9, bcoboemnl32, null, num2, 16);
                            break;
                    }
                    return rHta768t;
                }
            };
            hZG6iE92 = hZG6iE9;
            a9wpCYS.IlzY9q(obj);
            PoseTrack_uQ1bq0.ul9uLJUM(dJwVW2, i10, (dLG4I) obj, yll1s, false, false, false, null, null, 0, false, null, false, false, null, null, a9wpCYS, 0, 0, 65520);
            if (!z2) {
            }
            if (!z2) {
            }
            xxxBs8 whjgU32 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx142, 1.0f), XcKdE5p6S.UgSSdblux), kw71SC.whjgU(6.0f)), HyZdy, tkgrjv32);
            if (z2) {
            }
            xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(whjgU32.l844Z(HFMOOd6dn), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            wf0ukyY f6rOkeW52 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS, 48);
            hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg52 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH52 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi82, f6rOkeW52);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi92, yzolvGg52);
            if (a9wpCYS.w1oFEcp8) {
            }
            b4nhmkOZi3 = b4nhmkOZi6;
            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH52);
            PoseTrack_B4nhmkOZi b4nhmkOZi102 = b4nhmkOZi3;
            long j72 = j6;
            PoseTrack_kDhNd.f6rOkeW(EffectDef_mkhcLAB.nxY6Wnl(), null, K1RHrz.wZgCypW(ag92vGOx12, 18.0f), j72, a9wpCYS, 432, 0);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, K1RHrz.rj2oTU(ag92vGOx12, 10.0f));
            uTZMx f6rOkeW62 = f5wae.f6rOkeW(new xCKivj(2.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), ncUaWNd2, a9wpCYS, 6);
            hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg62 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH62 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx12);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi82, f6rOkeW62);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi92, yzolvGg62);
            if (!a9wpCYS.w1oFEcp8) {
            }
            v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi102);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi7, hnbcH62);
            PoseTrack_SOH0xex.whjgU(clntcv2m.vgWUZteRi(), null, j72, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.wZgCypW, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
            PoseTrack_SOH0xex.whjgU(!z2 ? clntcv2m.WSW6ryj() : clntcv2m.XUKoRHI(i11, i4), null, j52, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            i4 = i2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new tQnTlqg(osrqzj57Var, i11, i4, hZG6iE9, i3, 3);
        }
    }
}
