package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_NsY7FF5b {
    public static long ezDzCv6;
    public static long f6rOkeW;
    public static String[] l844Z;
    public static long ul9uLJUM;
    public static long whjgU;

    static {
        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
        f6rOkeW = XcKdE5p6S.wZgCypW;
        whjgU = XcKdE5p6S.K9OlLG;
        ezDzCv6 = XcKdE5p6S.rDKpR1;
        ul9uLJUM = XcKdE5p6S.nxY6Wnl;
        l844Z = new String[]{"image/vnd.adobe.photoshop", "application/x-photoshop", "application/photoshop", "application/psd", "image/psd", "application/octet-stream"};
    }

    public static final boolean AAWjF6fH(bcOBOeMNL bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0408, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r0.NypfFTf(), java.lang.Integer.valueOf(r11)) == false) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(dLG4I dlg4i, OeH2scV0n oeH2scV0n, final dLG4I dlg4i2, final boolean Ads_z, final boolean z2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        Object vcrhxp;
        Context context;
        bcOBOeMNL bcoboemnl;
        sqkxMv2h sqkxmv2h;
        List list;
        bcOBOeMNL bcoboemnl2;
        Object ryQn1YFc;
        dxk4a dxk4aVar;
        bcOBOeMNL bcoboemnl3;
        String str;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        Context context2;
        List list2;
        boolean z3;
        ?? r12;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        dlg4i2.getClass();
        a9wpCYS3.tGbU5au(-1223326626);
        int i2 = i | (a9wpCYS3.ADIKda(dlg4i2) ? 256 : Token.CATCH) | (a9wpCYS3.pCMOplmOO(Ads_z) ? 2048 : 1024) | (a9wpCYS3.pCMOplmOO(z2) ? 16384 : 8192);
        if (a9wpCYS3.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            Context context3 = (Context) a9wpCYS3.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            fFCP1 ffcp1 = (fFCP1) a9wpCYS3.QVd7WzeM(RyRPy.ADIKda);
            final clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS3.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = Build.VERSION.SDK_INT >= 33 ? Timeline_xc1.LjzdkTaiR("android.permission.READ_MEDIA_AUDIO") : Timeline_xc1.LjzdkTaiR("android.permission.READ_EXTERNAL_STORAGE");
                a9wpCYS3.IlzY9q(NypfFTf);
            }
            List list3 = (List) NypfFTf;
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(K9OlLG(context3, list3)));
                a9wpCYS3.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf3;
            JnfqfOBx jnfqfOBx = new JnfqfOBx(4);
            boolean ADIKda = a9wpCYS3.ADIKda(context3) | a9wpCYS3.ADIKda(list3);
            Object NypfFTf4 = a9wpCYS3.NypfFTf();
            if (ADIKda || NypfFTf4 == ss1Var) {
                vcrhxp = new UI_vCrHxP(context3, list3, bcoboemnl8, bcoboemnl9, 27);
                context = context3;
                bcoboemnl = bcoboemnl9;
                a9wpCYS3.IlzY9q(vcrhxp);
            } else {
                vcrhxp = NypfFTf4;
                context = context3;
                bcoboemnl = bcoboemnl9;
            }
            sqkxMv2h QsFrG = EffectDef_ts0.QsFrG(jnfqfOBx, (dLG4I) vcrhxp, a9wpCYS3, 0);
            Object NypfFTf5 = a9wpCYS3.NypfFTf();
            if (NypfFTf5 == ss1Var) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(0);
                a9wpCYS3.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) NypfFTf5;
            JnfqfOBx jnfqfOBx2 = new JnfqfOBx(3);
            Object NypfFTf6 = a9wpCYS3.NypfFTf();
            if (NypfFTf6 == ss1Var) {
                NypfFTf6 = new iQi7puyI(dlg4i, 9);
                a9wpCYS3.IlzY9q(NypfFTf6);
            }
            final sqkxMv2h QsFrG2 = EffectDef_ts0.QsFrG(jnfqfOBx2, (dLG4I) NypfFTf6, a9wpCYS3, 0);
            l2KHd l2khd = new l2KHd();
            Object NypfFTf7 = a9wpCYS3.NypfFTf();
            if (NypfFTf7 == ss1Var) {
                NypfFTf7 = new iQi7puyI(dlg4i, 10);
                a9wpCYS3.IlzY9q(NypfFTf7);
            }
            final sqkxMv2h QsFrG3 = EffectDef_ts0.QsFrG(l2khd, (dLG4I) NypfFTf7, a9wpCYS3, 0);
            JnfqfOBx jnfqfOBx3 = new JnfqfOBx(2);
            Object NypfFTf8 = a9wpCYS3.NypfFTf();
            if (NypfFTf8 == ss1Var) {
                NypfFTf8 = new iQi7puyI(dlg4i, 11);
                a9wpCYS3.IlzY9q(NypfFTf8);
            }
            final sqkxMv2h QsFrG4 = EffectDef_ts0.QsFrG(jnfqfOBx3, (dLG4I) NypfFTf8, a9wpCYS3, 0);
            JnfqfOBx jnfqfOBx4 = new JnfqfOBx(1);
            Object NypfFTf9 = a9wpCYS3.NypfFTf();
            if (NypfFTf9 == ss1Var) {
                NypfFTf9 = new iQi7puyI(dlg4i, 12);
                a9wpCYS3.IlzY9q(NypfFTf9);
            }
            final sqkxMv2h QsFrG5 = EffectDef_ts0.QsFrG(jnfqfOBx4, (dLG4I) NypfFTf9, a9wpCYS3, 0);
            Integer valueOf = Integer.valueOf(((Number) bcoboemnl10.getValue()).intValue());
            boolean ADIKda2 = a9wpCYS3.ADIKda(QsFrG) | a9wpCYS3.ADIKda(list3);
            Object NypfFTf10 = a9wpCYS3.NypfFTf();
            if (ADIKda2 || NypfFTf10 == ss1Var) {
                NypfFTf10 = new JmGljJ(QsFrG, list3, bcoboemnl10, bcoboemnl8, null, 8);
                sqkxmv2h = QsFrG;
                list = list3;
                bcoboemnl2 = bcoboemnl8;
                a9wpCYS3.IlzY9q(NypfFTf10);
            } else {
                sqkxmv2h = QsFrG;
                list = list3;
                bcoboemnl2 = bcoboemnl8;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf10, valueOf);
            Object NypfFTf11 = a9wpCYS3.NypfFTf();
            if (NypfFTf11 == ss1Var) {
                NypfFTf11 = EffectDef_lpDEzQ097.Nz1TwXGk(iSrlW8ZYG.ADIKda);
                a9wpCYS3.IlzY9q(NypfFTf11);
            }
            bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) NypfFTf11;
            Object NypfFTf12 = a9wpCYS3.NypfFTf();
            Skjdi skjdi = null;
            if (NypfFTf12 == ss1Var) {
                NypfFTf12 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS3.IlzY9q(NypfFTf12);
            }
            bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) NypfFTf12;
            Object NypfFTf13 = a9wpCYS3.NypfFTf();
            if (NypfFTf13 == ss1Var) {
                NypfFTf13 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS3.IlzY9q(NypfFTf13);
            }
            bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) NypfFTf13;
            Object NypfFTf14 = a9wpCYS3.NypfFTf();
            if (NypfFTf14 == ss1Var) {
                NypfFTf14 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS3.IlzY9q(NypfFTf14);
            }
            bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) NypfFTf14;
            Object[] objArr = new Object[0];
            Object NypfFTf15 = a9wpCYS3.NypfFTf();
            if (NypfFTf15 == ss1Var) {
                NypfFTf15 = new Ovbvbxug(8);
                a9wpCYS3.IlzY9q(NypfFTf15);
            }
            final bcOBOeMNL bcoboemnl15 = (bcOBOeMNL) MediaCodec_L8WylxF6.K9OlLG(objArr, (OeH2scV0n) NypfFTf15, a9wpCYS3);
            Integer valueOf2 = Integer.valueOf(((Number) bcoboemnl10.getValue()).intValue());
            dxk4a dxk4aVar2 = (dxk4a) bcoboemnl14.getValue();
            boolean ADIKda3 = a9wpCYS3.ADIKda(ffcp1);
            Object NypfFTf16 = a9wpCYS3.NypfFTf();
            if (ADIKda3 || NypfFTf16 == ss1Var) {
                dxk4aVar = dxk4aVar2;
                ryQn1YFc = new Graphics_RyQn1YFc(ffcp1, bcoboemnl10, bcoboemnl14, skjdi, 19);
                bcoboemnl3 = bcoboemnl14;
                str = null;
                bcoboemnl10 = bcoboemnl10;
                a9wpCYS3.IlzY9q(ryQn1YFc);
            } else {
                bcoboemnl3 = bcoboemnl14;
                str = null;
                ryQn1YFc = NypfFTf16;
                dxk4aVar = dxk4aVar2;
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(valueOf2, dxk4aVar, (HZG6iE9) ryQn1YFc, a9wpCYS3);
            Boolean valueOf3 = Boolean.valueOf(AAWjF6fH(bcoboemnl2));
            Integer valueOf4 = Integer.valueOf(((Number) bcoboemnl10.getValue()).intValue());
            boolean ADIKda4 = a9wpCYS3.ADIKda(context);
            Object NypfFTf17 = a9wpCYS3.NypfFTf();
            if (ADIKda4 || NypfFTf17 == ss1Var) {
                bcOBOeMNL bcoboemnl16 = bcoboemnl2;
                bcOBOeMNL bcoboemnl17 = bcoboemnl10;
                Context context4 = context;
                Uh7pZ uh7pZ = new Uh7pZ(3, (Skjdi) null, bcoboemnl16, bcoboemnl13, bcoboemnl12, bcoboemnl17, bcoboemnl11, context4);
                bcoboemnl4 = bcoboemnl16;
                bcoboemnl5 = bcoboemnl13;
                bcoboemnl6 = bcoboemnl12;
                bcoboemnl7 = bcoboemnl17;
                context2 = context4;
                a9wpCYS3.IlzY9q(uh7pZ);
                NypfFTf17 = uh7pZ;
            } else {
                context2 = context;
                bcoboemnl6 = bcoboemnl12;
                bcoboemnl4 = bcoboemnl2;
                bcoboemnl7 = bcoboemnl10;
                bcoboemnl5 = bcoboemnl13;
            }
            EffectDef_wMIEmhTEE.DeqBrqJkz(valueOf3, valueOf4, (HZG6iE9) NypfFTf17, a9wpCYS3);
            boolean HFMOOd6dn = a9wpCYS3.HFMOOd6dn((List) bcoboemnl11.getValue());
            Object NypfFTf18 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn || NypfFTf18 == ss1Var) {
                List list4 = (List) bcoboemnl11.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    String str2 = ((dxk4a) it.next()).UgSSdblux;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                NypfFTf18 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList)), new hmdnWs(12));
                a9wpCYS3.IlzY9q(NypfFTf18);
            }
            List list5 = (List) NypfFTf18;
            boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn((List) bcoboemnl11.getValue()) | a9wpCYS3.HFMOOd6dn((String) bcoboemnl6.getValue()) | a9wpCYS3.HFMOOd6dn((String) bcoboemnl15.getValue());
            Object NypfFTf19 = a9wpCYS3.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf19 == ss1Var) {
                String obj = FrFCZD.KGq6Kc274((String) bcoboemnl15.getValue()).toString();
                List list6 = (List) bcoboemnl11.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list6) {
                    dxk4a dxk4aVar3 = (dxk4a) obj2;
                    if (((String) bcoboemnl6.getValue()) == null || EffectDef_kpF3wsvz.efpUr(dxk4aVar3.UgSSdblux, (String) bcoboemnl6.getValue())) {
                        if (obj.length() != 0 && !FrFCZD.UhKhm3qDn(dxk4aVar3.whjgU, obj, true)) {
                            String str3 = dxk4aVar3.l844Z;
                            if (str3 != null) {
                                if (str3.equals("<unknown>")) {
                                    str3 = str;
                                }
                                if (str3 != null && FrFCZD.UhKhm3qDn(str3, obj, true)) {
                                }
                            }
                        }
                        arrayList2.add(obj2);
                    }
                }
                a9wpCYS3.IlzY9q(arrayList2);
                NypfFTf19 = arrayList2;
            }
            final List list7 = (List) NypfFTf19;
            FillElement fillElement = K1RHrz.ezDzCv6;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(fillElement, f6rOkeW, EffectDef_vg0.l844Z);
            Object NypfFTf20 = a9wpCYS3.NypfFTf();
            if (NypfFTf20 == ss1Var) {
                NypfFTf20 = new Ovbvbxug(9);
                a9wpCYS3.IlzY9q(NypfFTf20);
            }
            xxxBs8 HFMOOd6dn3 = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf20, 14);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, HFMOOd6dn3);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8) {
                list2 = list5;
            } else {
                list2 = list5;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS3, hashCode, b4nhmkOZi4);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH);
            xxxBs8 JYycKj = EffectDef_wMIEmhTEE.JYycKj(fillElement, new PoseTrack_Bzea5(9));
            gLNyYS glnyys = EffectDef_kpF3wsvz.ezDzCv6;
            NcUaWNd ncUaWNd = DepthMeshTextureRenderer.LjzdkTaiR;
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS3, 0);
            int hashCode2 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, JYycKj);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg2);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS3, hashCode2, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH2);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_t4HKSl2w.yzolvGg(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f)), 8.0f, 8.0f);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS3, 48);
            int hashCode3 = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS3.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS3, wZgCypW);
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS3.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi2, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi3, yzolvGg3);
            if (a9wpCYS3.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS3, hashCode3, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS3, b4nhmkOZi5, hnbcH3);
            pCMOplmOO(EffectDef_vg0.wDcZsq(), clntcv2m.NsycAc6(), oeH2scV0n, a9wpCYS3, 384);
            String KmX01S = z2 ? clntcv2m.KmX01S() : clntcv2m.wGv8e();
            int i3 = FLGa5.LyrUgTu;
            long j = FLGa5.l844Z;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(17);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            PoseTrack_JBDvxFC jBDvxFC = PoseTrack_JBDvxFC.f6rOkeW;
            PoseTrack_SOH0xex.whjgU(KmX01S, androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), 4.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), j, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262056);
            a9wpCYS.VqSO4Lt(true);
            final bcOBOeMNL bcoboemnl18 = bcoboemnl4;
            final bcOBOeMNL bcoboemnl19 = bcoboemnl7;
            final bcOBOeMNL bcoboemnl20 = bcoboemnl5;
            PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(199771786, new PoseTrack_SaYuz(z2, Ads_z, bcoboemnl15, list2, clntcv2m, bcoboemnl19, bcoboemnl18, bcoboemnl20, bcoboemnl6), a9wpCYS);
            PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
            final bcOBOeMNL bcoboemnl21 = bcoboemnl;
            final List list8 = list;
            final sqkxMv2h sqkxmv2h2 = sqkxmv2h;
            final bcOBOeMNL bcoboemnl22 = bcoboemnl3;
            final Context context5 = context2;
            PoseTrack_I5TUgJER ABtCvv2 = EffectDef_ahYTF0COw.ABtCvv(275622424, new HZG6iE9() { // from class: fVLbfQOYe
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    bcOBOeMNL bcoboemnl23;
                    PoseTrack_A9wpCYS a9wpCYS5 = (PoseTrack_A9wpCYS) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    int i4 = 2;
                    if (a9wpCYS5.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                        FillElement fillElement2 = K1RHrz.ezDzCv6;
                        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
                        int hashCode4 = Long.hashCode(a9wpCYS5.UhKhm3qDn);
                        SLvc5Mh yzolvGg4 = a9wpCYS5.yzolvGg();
                        xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS5, fillElement2);
                        msyZfDThs.whjgU.getClass();
                        KJ6awnFR5 kJ6awnFR53 = aeKBw8qF.whjgU;
                        a9wpCYS5.WfEYtijf();
                        if (a9wpCYS5.w1oFEcp8) {
                            a9wpCYS5.ETXmI(kJ6awnFR53);
                        } else {
                            a9wpCYS5.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.UgSSdblux, ul9uLJUM3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.l844Z, yzolvGg4);
                        PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS5.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS5.NypfFTf(), Integer.valueOf(hashCode4))) {
                            v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS5, hashCode4, b4nhmkOZi6);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS5, aeKBw8qF.ul9uLJUM, hnbcH4);
                        final bcOBOeMNL bcoboemnl24 = bcoboemnl19;
                        int intValue2 = ((Number) bcoboemnl24.getValue()).intValue();
                        ss1 ss1Var2 = FIgRr.f6rOkeW;
                        if (intValue2 != 2) {
                            a9wpCYS5.rinpGNjq6(-442241746);
                            final boolean Ads_z4 = Ads_z;
                            boolean pCMOplmOO = a9wpCYS5.pCMOplmOO(Ads_z4);
                            final sqkxMv2h sqkxmv2h3 = QsFrG3;
                            boolean ADIKda5 = pCMOplmOO | a9wpCYS5.ADIKda(sqkxmv2h3);
                            final sqkxMv2h sqkxmv2h4 = QsFrG2;
                            boolean ADIKda6 = ADIKda5 | a9wpCYS5.ADIKda(sqkxmv2h4);
                            Object NypfFTf21 = a9wpCYS5.NypfFTf();
                            if (ADIKda6 || NypfFTf21 == ss1Var2) {
                                NndLk2 nndLk2 = new NndLk2(5, sqkxmv2h3, sqkxmv2h4, bcoboemnl24, Ads_z4);
                                Ads_z4 = Ads_z4;
                                a9wpCYS5.IlzY9q(nndLk2);
                                NypfFTf21 = nndLk2;
                            }
                            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf21;
                            final boolean z5 = z2;
                            boolean pCMOplmOO2 = a9wpCYS5.pCMOplmOO(z5) | a9wpCYS5.pCMOplmOO(Ads_z4);
                            final sqkxMv2h sqkxmv2h5 = QsFrG4;
                            boolean ADIKda7 = pCMOplmOO2 | a9wpCYS5.ADIKda(sqkxmv2h5);
                            final sqkxMv2h sqkxmv2h6 = QsFrG5;
                            boolean ADIKda8 = a9wpCYS5.ADIKda(sqkxmv2h6) | ADIKda7 | a9wpCYS5.ADIKda(sqkxmv2h3) | a9wpCYS5.ADIKda(sqkxmv2h4);
                            Object NypfFTf22 = a9wpCYS5.NypfFTf();
                            if (ADIKda8 || NypfFTf22 == ss1Var2) {
                                OeH2scV0n oeH2scV0n3 = new OeH2scV0n() { // from class: WtiZZGAVD
                                    @Override // defpackage.OeH2scV0n
                                    public final Object f6rOkeW() {
                                        String[] strArr;
                                        sqkxMv2h sqkxmv2h7 = sqkxmv2h5;
                                        sqkxMv2h sqkxmv2h8 = sqkxmv2h6;
                                        bcOBOeMNL bcoboemnl25 = bcoboemnl24;
                                        if (((Number) bcoboemnl25.getValue()).intValue() == 1) {
                                            strArr = new String[]{"video/*"};
                                        } else if (z5) {
                                            strArr = new String[]{"image/*"};
                                        } else {
                                            String[] strArr2 = PoseTrack_NsY7FF5b.l844Z;
                                            strArr2.getClass();
                                            int length = strArr2.length;
                                            Object[] copyOf = Arrays.copyOf(new String[]{"image/*"}, 1 + length);
                                            System.arraycopy(strArr2, 0, copyOf, 1, length);
                                            strArr = (String[]) copyOf;
                                        }
                                        boolean z6 = Ads_z4;
                                        try {
                                            if (z6) {
                                                sqkxmv2h7.tbvUv(strArr, null);
                                            } else {
                                                sqkxmv2h8.tbvUv(strArr, null);
                                            }
                                        } catch (ActivityNotFoundException unused) {
                                            PoseTrack_NsY7FF5b.QVd7WzeM(z6, sqkxmv2h3, sqkxmv2h4, bcoboemnl25);
                                        }
                                        return RHta768t.f6rOkeW;
                                    }
                                };
                                bcoboemnl23 = bcoboemnl24;
                                a9wpCYS5.IlzY9q(oeH2scV0n3);
                                NypfFTf22 = oeH2scV0n3;
                            } else {
                                bcoboemnl23 = bcoboemnl24;
                            }
                            PoseTrack_NsY7FF5b.LyrUgTu(0, a9wpCYS5, oeH2scV0n2, (OeH2scV0n) NypfFTf22, ((Number) bcoboemnl23.getValue()).intValue() == 0 && !z5);
                            a9wpCYS5.VqSO4Lt(false);
                        } else {
                            bcOBOeMNL bcoboemnl25 = bcoboemnl18;
                            boolean booleanValue = ((Boolean) bcoboemnl25.getValue()).booleanValue();
                            Context context6 = context5;
                            if (booleanValue || !((Boolean) bcoboemnl21.getValue()).booleanValue()) {
                                boolean booleanValue2 = ((Boolean) bcoboemnl25.getValue()).booleanValue();
                                clnTCv2M clntcv2m2 = clntcv2m;
                                if (!booleanValue2) {
                                    a9wpCYS5.rinpGNjq6(-442219161);
                                    PoseTrack_NsY7FF5b.ul9uLJUM(clntcv2m2.eIQ1zDi(), a9wpCYS5, 0);
                                    a9wpCYS5.VqSO4Lt(false);
                                } else if (((Boolean) bcoboemnl20.getValue()).booleanValue()) {
                                    a9wpCYS5.rinpGNjq6(-442216831);
                                    PoseTrack_NsY7FF5b.ul9uLJUM(clntcv2m2.Br5F9bqv(), a9wpCYS5, 0);
                                    a9wpCYS5.VqSO4Lt(false);
                                } else {
                                    List list9 = list7;
                                    if (list9.isEmpty() && !FrFCZD.M2b6zB((String) bcoboemnl15.getValue())) {
                                        a9wpCYS5.rinpGNjq6(-442212634);
                                        PoseTrack_NsY7FF5b.ul9uLJUM(clntcv2m2.LUtSgM(), a9wpCYS5, 0);
                                        a9wpCYS5.VqSO4Lt(false);
                                    } else if (list9.isEmpty()) {
                                        a9wpCYS5.rinpGNjq6(-442209141);
                                        int intValue3 = ((Number) bcoboemnl24.getValue()).intValue();
                                        String lowerCase = (intValue3 != 1 ? intValue3 != 2 ? clntcv2m2.h0DQcd() : clntcv2m2.SeEEn4uU() : clntcv2m2.PDbfi()).toLowerCase(Locale.ROOT);
                                        lowerCase.getClass();
                                        PoseTrack_NsY7FF5b.ul9uLJUM(clntcv2m2.B7IKWc(lowerCase), a9wpCYS5, 0);
                                        a9wpCYS5.VqSO4Lt(false);
                                    } else {
                                        a9wpCYS5.rinpGNjq6(-442205776);
                                        Object NypfFTf23 = a9wpCYS5.NypfFTf();
                                        if (NypfFTf23 == ss1Var2) {
                                            NypfFTf23 = new UI_b87gYzZ(bcoboemnl22, 2);
                                            a9wpCYS5.IlzY9q(NypfFTf23);
                                        }
                                        PoseTrack_NsY7FF5b.f6rOkeW(context6, list9, (dLG4I) NypfFTf23, a9wpCYS5, 384);
                                        a9wpCYS5.VqSO4Lt(false);
                                    }
                                }
                            } else {
                                a9wpCYS5.rinpGNjq6(-442232044);
                                sqkxMv2h sqkxmv2h7 = sqkxmv2h2;
                                boolean ADIKda9 = a9wpCYS5.ADIKda(sqkxmv2h7);
                                List list10 = list8;
                                boolean ADIKda10 = ADIKda9 | a9wpCYS5.ADIKda(list10);
                                Object NypfFTf24 = a9wpCYS5.NypfFTf();
                                if (ADIKda10 || NypfFTf24 == ss1Var2) {
                                    NypfFTf24 = new Billing_d7QC5z58(sqkxmv2h7, 2, list10);
                                    a9wpCYS5.IlzY9q(NypfFTf24);
                                }
                                OeH2scV0n oeH2scV0n4 = (OeH2scV0n) NypfFTf24;
                                boolean ADIKda11 = a9wpCYS5.ADIKda(context6);
                                Object NypfFTf25 = a9wpCYS5.NypfFTf();
                                if (ADIKda11 || NypfFTf25 == ss1Var2) {
                                    NypfFTf25 = new Analytics_XYyjqFp(context6, i4);
                                    a9wpCYS5.IlzY9q(NypfFTf25);
                                }
                                OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf25;
                                dLG4I dlg4i4 = dlg4i2;
                                boolean HFMOOd6dn4 = a9wpCYS5.HFMOOd6dn(dlg4i4);
                                Object NypfFTf26 = a9wpCYS5.NypfFTf();
                                if (HFMOOd6dn4 || NypfFTf26 == ss1Var2) {
                                    NypfFTf26 = new NDgmBkj(dlg4i4, 17);
                                    a9wpCYS5.IlzY9q(NypfFTf26);
                                }
                                PoseTrack_NsY7FF5b.yzolvGg(oeH2scV0n4, oeH2scV0n5, (OeH2scV0n) NypfFTf26, a9wpCYS5, 0);
                                a9wpCYS5.VqSO4Lt(false);
                            }
                        }
                        a9wpCYS5.VqSO4Lt(true);
                    } else {
                        a9wpCYS5.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS4);
            long f6rOkeW4 = ((OSk2R) ((NBaEN) a9wpCYS4.QVd7WzeM(RyRPy.rGxYDgGQl))).f6rOkeW();
            if (((int) (f6rOkeW4 >> 32)) > ((int) (f6rOkeW4 & 4294967295L))) {
                a9wpCYS4.rinpGNjq6(972136989);
                wf0ukyY f6rOkeW5 = CLSlJ9DB.f6rOkeW(pn7nluk0v, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS4, 0);
                int hashCode4 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg4 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, fillElement);
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    kJ6awnFR5 = kJ6awnFR52;
                    a9wpCYS4.ETXmI(kJ6awnFR5);
                } else {
                    kJ6awnFR5 = kJ6awnFR52;
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW5);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg4);
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode4))) {
                    b4nhmkOZi = b4nhmkOZi4;
                    v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS4, hashCode4, b4nhmkOZi);
                } else {
                    b4nhmkOZi = b4nhmkOZi4;
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH4);
                xxxBs8 yzolvGg5 = PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6(jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS4), true);
                uTZMx f6rOkeW6 = f5wae.f6rOkeW(glnyys, ncUaWNd, a9wpCYS4, 0);
                int hashCode5 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg6 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, yzolvGg5);
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, f6rOkeW6);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg6);
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode5))) {
                    v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS4, hashCode5, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH5);
                ABtCvv.invoke(a9wpCYS4, 6);
                a9wpCYS4.VqSO4Lt(true);
                xxxBs8 ezDzCv62 = K1RHrz.ezDzCv6(jBDvxFC.ezDzCv6(ag92vGOx1, 1.0f, true), 1.0f);
                BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                int hashCode6 = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg7 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH6 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, ezDzCv62);
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi2, ul9uLJUM3);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi3, yzolvGg7);
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode6))) {
                    v9PYFr2V.rGxYDgGQl(hashCode6, a9wpCYS4, hashCode6, b4nhmkOZi);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, b4nhmkOZi5, hnbcH6);
                ABtCvv2.invoke(a9wpCYS4, 6);
                z3 = true;
                a9wpCYS4.VqSO4Lt(true);
                a9wpCYS4.VqSO4Lt(true);
                r12 = 0;
                a9wpCYS4.VqSO4Lt(false);
            } else {
                z3 = true;
                r12 = 0;
                a9wpCYS4.rinpGNjq6(71701796);
                ABtCvv.invoke(a9wpCYS4, 6);
                ABtCvv2.invoke(a9wpCYS4, 6);
                a9wpCYS4.VqSO4Lt(false);
            }
            a9wpCYS4.VqSO4Lt(z3);
            dxk4a dxk4aVar4 = (dxk4a) bcoboemnl22.getValue();
            if (dxk4aVar4 == null) {
                a9wpCYS4.rinpGNjq6(-1368052887);
                a9wpCYS4.VqSO4Lt(r12);
                dlg4i3 = dlg4i;
            } else {
                a9wpCYS4.rinpGNjq6(-1368052886);
                Object NypfFTf21 = a9wpCYS4.NypfFTf();
                if (NypfFTf21 == ss1Var) {
                    NypfFTf21 = new UeIFbT8(bcoboemnl22, r12);
                    a9wpCYS4.IlzY9q(NypfFTf21);
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf21;
                boolean ADIKda5 = a9wpCYS4.ADIKda(dxk4aVar4);
                Object NypfFTf22 = a9wpCYS4.NypfFTf();
                if (ADIKda5 || NypfFTf22 == ss1Var) {
                    dlg4i3 = dlg4i;
                    NypfFTf22 = new GLRender_p0i3W26S(13, dlg4i3, dxk4aVar4, bcoboemnl22);
                    a9wpCYS4.IlzY9q(NypfFTf22);
                } else {
                    dlg4i3 = dlg4i;
                }
                ETXmI(dxk4aVar4, oeH2scV0n2, (OeH2scV0n) NypfFTf22, a9wpCYS4, 48);
                a9wpCYS4.VqSO4Lt(false);
            }
            a9wpCYS4.VqSO4Lt(true);
            a9wpCYS2 = a9wpCYS4;
        } else {
            dlg4i3 = dlg4i;
            a9wpCYS3.VIhQS3();
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new cABbVyey9(dlg4i3, oeH2scV0n, dlg4i2, Ads_z, z2, i);
        }
    }

    public static final void ETXmI(dxk4a dxk4aVar, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-2096563423);
        int i2 = i | (a9wpCYS2.ADIKda(dxk4aVar) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            FillElement fillElement = K1RHrz.ezDzCv6;
            long j = FLGa5.whjgU;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(fillElement, j, tkgrjv);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Ovbvbxug(7);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 14);
            dJrprtRJ djrprtrj = DepthMeshTextureRenderer.QVd7WzeM;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM2);
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi4);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, fillElement);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH2);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 LyrUgTu = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(EffectDef_t4HKSl2w.yzolvGg(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f)), 8.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, LyrUgTu);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg3);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode3))) {
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS2, hashCode3, b4nhmkOZi4);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, hnbcH3);
            pCMOplmOO(EffectDef_mkhcLAB.jFnKp(), clntcv2m.xcKpPL(), oeH2scV0n, a9wpCYS2, 384);
            String str = dxk4aVar.whjgU;
            long j2 = FLGa5.l844Z;
            PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(new LayoutWeightElement(1.0f, true), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2), j2, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 24960, 24960, 241640);
            a9wpCYS.VqSO4Lt(true);
            xxxBs8 UgSSdblux = K1RHrz.UgSSdblux(new LayoutWeightElement(1.0f, true), 1.0f);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                b4nhmkOZi = b4nhmkOZi4;
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi);
            } else {
                b4nhmkOZi = b4nhmkOZi4;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH4);
            whjgU(dxk4aVar, a9wpCYS, i2 & 14);
            a9wpCYS.VqSO4Lt(true);
            xxxBs8 LyrUgTu2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(EffectDef_merbN6e.qLct9R1Ik(a9wpCYS, K1RHrz.UgSSdblux(ag92vGOx1, 1.0f)), 16.0f);
            BrWb7v ul9uLJUM4 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int hashCode5 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, ul9uLJUM4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, yzolvGg5);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS, hashCode5, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, hnbcH5);
            PoseTrack_SOH0xex.whjgU(clntcv2m.fjIlagHg(), androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(12.0f)), ezDzCv6, tkgrjv), false, null, null, oeH2scV0n2, 15), TimelineKeyframeEngine.ezDzCv6, 14.0f, 1), j2, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 261032);
            a9wpCYS2 = a9wpCYS;
            x81uH1X.qLct9R1Ik(a9wpCYS2, true, true, true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4((Object) dxk4aVar, oeH2scV0n, oeH2scV0n2, i, 22);
        }
    }

    public static final void HFMOOd6dn(List list, String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(2117085761);
        int i2 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(EffectDef_yk.vnhhF08tq(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), PoseTrack_fr1.QVd7WzeM(a9wpCYS)), 12.0f, 4.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, wZgCypW);
            msyZfDThs.whjgU.getClass();
            OeH2scV0n oeH2scV0n = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            String zEUxL725 = ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).zEUxL725();
            boolean Ads_z = str == null;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = new NDgmBkj(dlg4i, 16);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            UgSSdblux(0, a9wpCYS, (OeH2scV0n) NypfFTf, zEUxL725, Ads_z);
            a9wpCYS.rinpGNjq6(2097977826);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(str, str2);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(str2);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn || NypfFTf2 == obj) {
                    NypfFTf2 = new p7OO9Q(dlg4i, str2, 3);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                UgSSdblux(0, a9wpCYS, (OeH2scV0n) NypfFTf2, str2, efpUr);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4(list, str, dlg4i, i, 25);
        }
    }

    public static final boolean K9OlLG(Context context, List list) {
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (context.checkSelfPermission((String) it.next()) == 0) {
                return true;
            }
        }
        return false;
    }

    public static final void LyrUgTu(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, boolean Ads_z) {
        OeH2scV0n oeH2scV0n3;
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1230149059);
        int i2 = i | (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6, PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 32.0f, 16.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            String iRWUz = clntcv2m.iRWUz();
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(14);
            SZcY8lIx sZcY8lIx = new SZcY8lIx(3);
            long j = ul9uLJUM;
            PoseTrack_SOH0xex.whjgU(iRWUz, null, j, kYyJL6z, null, null, null, 0L, sZcY8lIx, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
            a9wpCYS2 = a9wpCYS;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 20.0f));
            l844Z(clntcv2m.kFC8G(), ezDzCv6, oeH2scV0n, a9wpCYS2, ((i2 << 6) & 896) | 48);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
            l844Z(clntcv2m.oX71EPP1j(), whjgU, oeH2scV0n2, a9wpCYS2, ((i2 << 3) & 896) | 48);
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(-1739851083);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
                oeH2scV0n3 = oeH2scV0n2;
                PoseTrack_SOH0xex.whjgU(clntcv2m.pCMOplmOO(), null, j, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
                a9wpCYS2 = a9wpCYS;
                z2 = false;
            } else {
                oeH2scV0n3 = oeH2scV0n2;
                z2 = false;
                a9wpCYS2.rinpGNjq6(-1763709489);
            }
            a9wpCYS2.VqSO4Lt(z2);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            oeH2scV0n3 = oeH2scV0n2;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Si1fwwQ3(oeH2scV0n, oeH2scV0n3, Ads_z, i);
        }
    }

    public static final void QVd7WzeM(boolean Ads_z, sqkxMv2h sqkxmv2h, sqkxMv2h sqkxmv2h2, bcOBOeMNL bcoboemnl) {
        ZplQt zplQt = ((Number) bcoboemnl.getValue()).intValue() == 1 ? uRaX9pM.f6rOkeW : uLOvAxv.f6rOkeW;
        umkzn53g0 umkzn53g0Var = new umkzn53g0();
        umkzn53g0Var.f6rOkeW = zplQt;
        if (Ads_z) {
            sqkxmv2h.tbvUv(umkzn53g0Var, null);
        } else {
            sqkxmv2h2.tbvUv(umkzn53g0Var, null);
        }
    }

    public static final void UgSSdblux(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(-1457784693);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(16.0f)), Ads_z ? XcKdE5p6S.O6GpiiET : whjgU, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 14.0f, 6.0f), Ads_z ? FLGa5.l844Z : ul9uLJUM, EffectDef_swMCD5Wa.kYyJL6z(13), null, Ads_z ? ZSYDwg6.LyrUgTu : ZSYDwg6.yzolvGg, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, (i2 & 14) | 24576, 24960, 241576);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new afaSqG95r(str, Ads_z, oeH2scV0n, i, 2);
        }
    }

    public static final void ezDzCv6(String str, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-409093720);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16);
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            fFCP1 ffcp1 = (fFCP1) a9wpCYS.QVd7WzeM(RyRPy.ADIKda);
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            Mh1YfN8t mh1YfN8t = new Mh1YfN8t(0, 3, Token.CASE);
            boolean ADIKda = a9wpCYS.ADIKda(ffcp1);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new oh2sV(ffcp1, 2);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            ZQ9rhrD.whjgU(str, dlg4i, K1RHrz.pCMOplmOO(androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 12.0f, 8.0f), 48.0f), false, k9asaxlaz, mh1YfN8t, new XpHwyHLfo(null, (dLG4I) NypfFTf, 47), true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(629735115, new Graphics_fy48f(str, dlg4i, clntcv2m, i3), a9wpCYS), a9wpCYS, (i2 & Token.DOT) | (i2 & 14) | 102433152, 221184, 15896);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_IBowIUW(str, dlg4i, i, 29);
        }
    }

    public static final void f6rOkeW(Context context, List list, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dLG4I dlg4i2;
        a9wpCYS.tGbU5au(543857114);
        int i2 = 16;
        int i3 = i | (a9wpCYS.ADIKda(context) ? 4 : 2) | (a9wpCYS.ADIKda(list) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            Avma1e avma1e = new Avma1e(12.0f, 12.0f, 12.0f, 12.0f);
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b));
            FillElement fillElement = K1RHrz.ezDzCv6;
            boolean ADIKda = a9wpCYS.ADIKda(list) | a9wpCYS.ADIKda(context);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                dlg4i2 = dlg4i;
                NypfFTf = new M6ZM7EjC(i2, list, dlg4i2, context);
                a9wpCYS.IlzY9q(NypfFTf);
            } else {
                dlg4i2 = dlg4i;
            }
            EffectDef_gFtJR2g0.QVd7WzeM(fillElement, null, avma1e, xckivj, null, null, false, null, (dLG4I) NypfFTf, a9wpCYS, 24966, 490);
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4(context, list, dlg4i2, i, 24);
        }
    }

    public static final void l844Z(String str, long j, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        String str2;
        int i2;
        a9wpCYS.tGbU5au(-1491872495);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (a9wpCYS.HFMOOd6dn(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PoseTrack_SOH0xex.whjgU(str2, androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), kw71SC.whjgU(12.0f)), j, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), TimelineKeyframeEngine.ezDzCv6, 13.0f, 1), ThemeColorManager.resolveContrastComposeColor(j), EffectDef_swMCD5Wa.kYyJL6z(15), null, ZSYDwg6.LyrUgTu, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 1597824, 0, 261032);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new XNl3m(str, j, oeH2scV0n, i, 1);
        }
    }

    public static final void pCMOplmOO(PKZt48 pKZt48, String str, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PKZt48 pKZt482;
        int i2;
        a9wpCYS.tGbU5au(1558542307);
        if ((i & 6) == 0) {
            pKZt482 = pKZt48;
            i2 = (a9wpCYS.HFMOOd6dn(pKZt482) ? 4 : 2) | i;
        } else {
            pKZt482 = pKZt48;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 HFMOOd6dn = MediaCodec_X5PRUel.HFMOOd6dn(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 40.0f), kw71SC.f6rOkeW), false, null, null, oeH2scV0n, 15);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_kDhNd.f6rOkeW(pKZt482, str, K1RHrz.wZgCypW(ag92vGOx1, 24.0f), FLGa5.l844Z, a9wpCYS, (i2 & Token.DOT) | (i2 & 14) | 3456, 0);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Ie9iLa8va(pKZt48, str, oeH2scV0n, i, 0);
        }
    }

    public static final void ul9uLJUM(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(729136853);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            FillElement fillElement = K1RHrz.ezDzCv6;
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, fillElement);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, null, ul9uLJUM, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262122);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_skLZXB(str, i, 9);
        }
    }

    public static final void wZgCypW(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, String str, boolean Ads_z) {
        a9wpCYS.tGbU5au(-395514794);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(Ads_z) ? 32 : 16);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            PoseTrack_SOH0xex.whjgU(str, androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(MediaCodec_X5PRUel.HFMOOd6dn(MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(Ag92vGOx1.f6rOkeW, kw71SC.whjgU(18.0f)), Ads_z ? ezDzCv6 : whjgU, EffectDef_vg0.l844Z), false, null, null, oeH2scV0n, 15), 18.0f, 8.0f), Ads_z ? ThemeColorManager.getOnAccentComposeColor() : ul9uLJUM, EffectDef_swMCD5Wa.kYyJL6z(14), null, Ads_z ? ZSYDwg6.K9OlLG : ZSYDwg6.yzolvGg, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (14 & i2) | 24576, 0, 262056);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new afaSqG95r(str, Ads_z, oeH2scV0n, i, 1);
        }
    }

    public static final void whjgU(dxk4a dxk4aVar, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        Context context;
        MediaPlayer mediaPlayer;
        bcOBOeMNL bcoboemnl;
        boolean Ads_z;
        a9wpCYS.tGbU5au(153472427);
        int i2 = i | (a9wpCYS.ADIKda(dxk4aVar) ? 4 : 2);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Context context2 = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new MediaPlayer();
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            MediaPlayer mediaPlayer2 = (MediaPlayer) NypfFTf2;
            Uri uri = dxk4aVar.f6rOkeW;
            boolean ADIKda = a9wpCYS.ADIKda(mediaPlayer2) | a9wpCYS.ADIKda(context2) | a9wpCYS.ADIKda(dxk4aVar);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf3 == ss1Var) {
                context = context2;
                JmGljJ jmGljJ = new JmGljJ(mediaPlayer2, context, dxk4aVar, bcoboemnl2, null, 7);
                mediaPlayer = mediaPlayer2;
                bcoboemnl = bcoboemnl2;
                a9wpCYS.IlzY9q(jmGljJ);
                NypfFTf3 = jmGljJ;
            } else {
                mediaPlayer = mediaPlayer2;
                bcoboemnl = bcoboemnl2;
                context = context2;
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf3, uri);
            boolean ADIKda2 = a9wpCYS.ADIKda(mediaPlayer);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new knpFlr2(8, mediaPlayer);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf4, a9wpCYS);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(20.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.kYyJL6z, a9wpCYS, 54);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            Graphics_Zhxy6.f6rOkeW(context, dxk4aVar, 360, EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 120.0f), kw71SC.whjgU(20.0f)), EffectDef_lr.ezDzCv6, a9wpCYS, ((i2 << 3) & Token.DOT) | 24960);
            bcOBOeMNL bcoboemnl3 = bcoboemnl;
            MediaPlayer mediaPlayer3 = mediaPlayer;
            PoseTrack_SOH0xex.whjgU(dxk4aVar.whjgU, null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, null, 0L, 2, false, 2, 0, null, null, a9wpCYS, 24960, 24960, 241642);
            a9wpCYS2 = a9wpCYS;
            PKZt48 IexGxNR = ((Boolean) bcoboemnl3.getValue()).booleanValue() ? EffectDef_ahYTF0COw.IexGxNR() : EffectDef_lr.YjE2wtb2();
            String AyRzAj = ((Boolean) bcoboemnl3.getValue()).booleanValue() ? clntcv2m.AyRzAj() : clntcv2m.z5X76();
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 64.0f), kw71SC.f6rOkeW), ezDzCv6, EffectDef_vg0.l844Z);
            boolean ADIKda3 = a9wpCYS2.ADIKda(mediaPlayer3);
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf5 == ss1Var) {
                Ads_z = true;
                NypfFTf5 = new Billing_d7QC5z58(mediaPlayer3, 1 == true ? 1 : 0, bcoboemnl3);
                a9wpCYS2.IlzY9q(NypfFTf5);
            } else {
                Ads_z = true;
            }
            PoseTrack_kDhNd.f6rOkeW(IexGxNR, AyRzAj, androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf5, 15), 14.0f), ThemeColorManager.getOnAccentComposeColor(), a9wpCYS2, 3072, 0);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_CemLrv(dxk4aVar, i, 13);
        }
    }

    public static final void yzolvGg(OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1862684323);
        int i2 = i | (a9wpCYS2.ADIKda(oeH2scV0n) ? 4 : 2) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 32 : 16) | (a9wpCYS2.ADIKda(oeH2scV0n3) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 wZgCypW = androidx.compose.foundation.layout.MediaCodec_X5PRUel.wZgCypW(PoseTrack_fr1.yzolvGg(K1RHrz.ezDzCv6, PoseTrack_fr1.QVd7WzeM(a9wpCYS2), true), 32.0f, 16.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ul9uLJUM, DepthMeshTextureRenderer.kYyJL6z, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, wZgCypW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(clntcv2m.QENyu4(), null, FLGa5.l844Z, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, 0L, new SZcY8lIx(3), 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 261098);
            a9wpCYS2 = a9wpCYS;
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 20.0f));
            l844Z(clntcv2m.fNGboM(), ezDzCv6, oeH2scV0n, a9wpCYS2, ((i2 << 6) & 896) | 48);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
            String oTNiDHzwU = clntcv2m.oTNiDHzwU();
            int i3 = ((i2 << 3) & 896) | 48;
            long j = whjgU;
            l844Z(oTNiDHzwU, j, oeH2scV0n2, a9wpCYS2, i3);
            PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.pCMOplmOO(ag92vGOx1, 10.0f));
            l844Z(clntcv2m.w0hAi(), j, oeH2scV0n3, a9wpCYS2, (i2 & 896) | 48);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4((Object) oeH2scV0n, (Object) oeH2scV0n2, (Object) oeH2scV0n3, i, 23);
        }
    }
}
