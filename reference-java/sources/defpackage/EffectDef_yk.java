package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Shader;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.MediaCodec_X5PRUel;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alluka.keyflawx.clipboard.KeyflawPresetEffectsHelper;
import com.alluka.keyflawx.ui.ThemeColorManager;
import com.eureka.keytools.R;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.DataInputStream;
import java.Ads_io.DataOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_yk {
    public static PKZt48 AAWjF6fH;
    public static PKZt48 ADIKda;
    public static Method ETXmI;
    public static PKZt48 HFMOOd6dn;
    public static boolean QVd7WzeM;
    public static PKZt48 pCMOplmOO;
    public static final PoseTrack_I5TUgJER f6rOkeW = new PoseTrack_I5TUgJER(new Graphics_Gae5Nh5(7), false, 1134906508);
    public static final ss1 whjgU = new ss1(22);
    public static final QU1NFV ezDzCv6 = new QU1NFV(4);
    public static final JLJstn ul9uLJUM = new JLJstn(1022);
    public static final a9 l844Z = new a9(14);
    public static final ak0 UgSSdblux = new ak0(5);

    public static int A05T2PMh(rQxAQQ rqxaqq) {
        rqxaqq.getClass();
        int i = rqxaqq.whjgU;
        if (i <= 100000) {
            return Token.CATCH;
        }
        if (i <= 300000) {
            return 256;
        }
        return i <= 1000000 ? 384 : 512;
    }

    public static final String AAWjF6fH(clnTCv2M clntcv2m, String str) {
        int hashCode = str.hashCode();
        if (hashCode != 0) {
            if (hashCode != 82801103) {
                if (hashCode == 991194915 && str.equals("plugin:shelf")) {
                    return clntcv2m.DZiAEa8a();
                }
            } else if (str.equals("preset:shelf")) {
                return clntcv2m.o46sS24v();
            }
        } else if (str.equals("")) {
            return clntcv2m.S5wclW72E();
        }
        return EffectDef_merbN6e.nccOKIk2y(clntcv2m, str);
    }

    public static void ABtCvv(P5zpAoD p5zpAoD, String str, String str2, Integer num, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        Nz1TwXGk(p5zpAoD, str, new PoseTrack_I5TUgJER(new PoseTrack_VBxM8JI(str2, 7, num), true, -1130167674));
    }

    /* JADX WARN: Removed duplicated region for block: B:272:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ADIKda(String str, dLG4I dlg4i, final OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, rMiNPd rminpd, final dLG4I dlg4i2, final HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean Ads_z;
        Object obj;
        int i2;
        clnTCv2M clntcv2m;
        String str2;
        boolean z2;
        Object obj2;
        List list;
        umLoksz umloksz;
        boolean z3;
        List list2;
        Object obj3;
        List list3;
        Object obj4;
        List list4;
        boolean Ads_z4;
        List list5;
        Object bqgnMmMZ;
        Object obj5;
        bcOBOeMNL bcoboemnl;
        List list6;
        List list7;
        dlg4i.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-1105899689);
        int i3 = i | (a9wpCYS.ADIKda(dlg4i) ? 32 : 16) | (a9wpCYS.l844Z(rminpd == null ? -1 : rminpd.ordinal()) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i3 & 1, (599185 & i3) != 599184)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj6 = FIgRr.f6rOkeW;
            if (NypfFTf == obj6) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk("");
                a9wpCYS.IlzY9q(NypfFTf);
            }
            final bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj6) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf2;
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == obj6) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            final bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) NypfFTf3;
            final bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == obj6) {
                context.getClass();
                Ads_z = true;
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_recent_effects").AAWjF6fH).getString("ids", null);
                if (string == null) {
                    string = "";
                }
                List K54fJgGL = FrFCZD.K54fJgGL(string, new String[]{","});
                ArrayList arrayList = new ArrayList();
                for (Object obj7 : K54fJgGL) {
                    if (!FrFCZD.M2b6zB((String) obj7)) {
                        arrayList.add(obj7);
                    }
                }
                a9wpCYS.IlzY9q(arrayList);
                obj = arrayList;
            } else {
                Ads_z = true;
                obj = NypfFTf4;
            }
            List list8 = (List) obj;
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == obj6) {
                ArrayList arrayList2 = EffectDef_X5eGk7w.VqSO4Lt;
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size = arrayList2.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj8 = arrayList2.get(i4);
                    i4++;
                    arrayList3.add(((ObpsH) obj8).ezDzCv6);
                    i3 = i3;
                }
                i2 = i3;
                NypfFTf5 = BVWVeKmIb.pKfbhz1(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)), new hmdnWs(4));
                a9wpCYS.IlzY9q(NypfFTf5);
            } else {
                i2 = i3;
            }
            List list9 = (List) NypfFTf5;
            t1WXl4G t1wxl4g = t1WXl4G.whjgU;
            t1wxl4g.f6rOkeW.getClass();
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn((List) EffectDef_lpDEzQ097.wZgCypW(Timeline_EckHGY.ul9uLJUM, a9wpCYS).getValue()) | a9wpCYS.pCMOplmOO(((Boolean) wZgCypW.getValue()).booleanValue());
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf6 == obj6) {
                ArrayList f6rOkeW2 = t1wxl4g.f6rOkeW();
                ArrayList arrayList4 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                HashMap hashMap = new HashMap();
                int size2 = f6rOkeW2.size();
                clntcv2m = clntcv2m2;
                int i5 = 0;
                while (i5 < size2) {
                    Object obj9 = f6rOkeW2.get(i5);
                    int i6 = i5 + 1;
                    ArrayList arrayList5 = f6rOkeW2;
                    ObpsH obpsH = (ObpsH) obj9;
                    int i7 = size2;
                    String str3 = obpsH.f6rOkeW;
                    str3.getClass();
                    FwjSc l844Z2 = t1WXl4G.whjgU.l844Z(str3);
                    if (l844Z2 != null) {
                        String str4 = l844Z2.f6rOkeW;
                        if (linkedHashMap.put(str4, l844Z2) == null) {
                            arrayList4.add(str4);
                        }
                        Object obj10 = hashMap.get(str4);
                        if (obj10 == null) {
                            obj10 = new ArrayList();
                            hashMap.put(str4, obj10);
                        }
                        ((Collection) obj10).add(obpsH);
                    }
                    size2 = i7;
                    f6rOkeW2 = arrayList5;
                    i5 = i6;
                }
                ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                int size3 = arrayList4.size();
                int Ads_i8 = 0;
                while (Ads_i8 < size3) {
                    Object obj11 = arrayList4.get(Ads_i8);
                    Ads_i8++;
                    ArrayList arrayList7 = arrayList4;
                    String str5 = (String) obj11;
                    arrayList6.add(new jXGss((FwjSc) P70L5.EdgpIq(str5, linkedHashMap), (List) P70L5.EdgpIq(str5, hashMap)));
                    size3 = size3;
                    arrayList4 = arrayList7;
                    linkedHashMap = linkedHashMap;
                }
                ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList6, 10));
                int size4 = arrayList6.size();
                int UI_i9 = 0;
                while (UI_i9 < size4) {
                    Object obj12 = arrayList6.get(UI_i9);
                    int i10 = UI_i9 + 1;
                    jXGss jxgss = (jXGss) obj12;
                    FwjSc fwjSc = jxgss.f6rOkeW;
                    List list10 = jxgss.whjgU;
                    ArrayList arrayList9 = arrayList6;
                    int i11 = size4;
                    ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(list10, 10));
                    Iterator it = list10.iterator();
                    while (it.hasNext()) {
                        ObpsH obpsH2 = (ObpsH) it.next();
                        String str6 = obpsH2.f6rOkeW;
                        Iterator it2 = it;
                        String str7 = obpsH2.whjgU;
                        String str8 = obpsH2.ezDzCv6;
                        PKZt48 pKZt48 = (PKZt48) jW6AA4Gg.QVd7WzeM.getValue();
                        long ADIKda2 = Timeline_lw0.ADIKda(obpsH2.f6rOkeW);
                        boolean ul9uLJUM2 = obpsH2.ul9uLJUM();
                        boolean booleanValue = ((Boolean) wZgCypW.getValue()).booleanValue();
                        ARK7g aRK7g = ARK7g.QVd7WzeM;
                        if (booleanValue) {
                            str2 = str6;
                        } else {
                            ARK7g aRK7g2 = fwjSc.pCMOplmOO;
                            str2 = str6;
                            if (aRK7g2 != ARK7g.ADIKda && aRK7g2 != aRK7g) {
                                z2 = Ads_z;
                                arrayList10.add(new yJVlCeuoc(str2, str7, str8, pKZt48, ADIKda2, ul9uLJUM2, z2, false, fwjSc.pCMOplmOO != aRK7g ? Ads_z : false, Token.CATCH));
                                it = it2;
                            }
                        }
                        z2 = false;
                        arrayList10.add(new yJVlCeuoc(str2, str7, str8, pKZt48, ADIKda2, ul9uLJUM2, z2, false, fwjSc.pCMOplmOO != aRK7g ? Ads_z : false, Token.CATCH));
                        it = it2;
                    }
                    arrayList8.add(new DataModel_yluye(fwjSc, arrayList10));
                    arrayList6 = arrayList9;
                    size4 = i11;
                    UI_i9 = i10;
                }
                ArrayList arrayList11 = new ArrayList();
                int size5 = arrayList8.size();
                int i12 = 0;
                while (i12 < size5) {
                    Object obj13 = arrayList8.get(i12);
                    i12++;
                    if (!((Collection) ((DataModel_yluye) obj13).AAWjF6fH).isEmpty()) {
                        arrayList11.add(obj13);
                    }
                }
                a9wpCYS.IlzY9q(arrayList11);
                obj2 = arrayList11;
            } else {
                clntcv2m = clntcv2m2;
                obj2 = NypfFTf6;
            }
            List list11 = (List) obj2;
            boolean HFMOOd6dn3 = a9wpCYS.HFMOOd6dn(list11);
            Object NypfFTf7 = a9wpCYS.NypfFTf();
            Object obj14 = NypfFTf7;
            if (HFMOOd6dn3 || NypfFTf7 == obj6) {
                ArrayList arrayList12 = new ArrayList();
                Iterator it3 = list11.iterator();
                while (it3.hasNext()) {
                    kD6XDyk.rinpGNjq6((Iterable) ((DataModel_yluye) it3.next()).AAWjF6fH, arrayList12);
                }
                a9wpCYS.IlzY9q(arrayList12);
                obj14 = arrayList12;
            }
            List list12 = (List) obj14;
            boolean pCMOplmOO2 = a9wpCYS.pCMOplmOO(!list11.isEmpty()) | a9wpCYS.HFMOOd6dn(list9) | a9wpCYS.pCMOplmOO(hZG6iE9 != null ? Ads_z : false);
            Object NypfFTf8 = a9wpCYS.NypfFTf();
            if (pCMOplmOO2 || NypfFTf8 == obj6) {
                List LjzdkTaiR = Timeline_xc1.LjzdkTaiR("");
                List list13 = iSrlW8ZYG.ADIKda;
                ArrayList UwABhz = BVWVeKmIb.UwABhz(list9, BVWVeKmIb.UwABhz(hZG6iE9 != null ? Timeline_xc1.LjzdkTaiR("preset:shelf") : list13, LjzdkTaiR));
                if (!list11.isEmpty()) {
                    list13 = Timeline_xc1.LjzdkTaiR("plugin:shelf");
                }
                NypfFTf8 = BVWVeKmIb.UwABhz(list13, UwABhz);
                a9wpCYS.IlzY9q(NypfFTf8);
            }
            List list14 = (List) NypfFTf8;
            boolean ADIKda3 = a9wpCYS.ADIKda(list14);
            Object NypfFTf9 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf9 == obj6) {
                NypfFTf9 = new XZ0nn4ut(list14, 2);
                a9wpCYS.IlzY9q(NypfFTf9);
            }
            OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf9;
            DFY8Tr9 dFY8Tr9 = iP7rfu.f6rOkeW;
            Object[] objArr = new Object[0];
            WorkMgr_kKz4q kkz4q = LZbDahwo4.Nz1TwXGk;
            boolean l844Z3 = a9wpCYS.l844Z(0) | a9wpCYS.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6) | a9wpCYS.HFMOOd6dn(oeH2scV0n2);
            Object NypfFTf10 = a9wpCYS.NypfFTf();
            if (l844Z3 || NypfFTf10 == obj6) {
                list = list9;
                NypfFTf10 = new GLRender_yfKa3Cq9(12, oeH2scV0n2);
                a9wpCYS.IlzY9q(NypfFTf10);
            } else {
                list = list9;
            }
            final LZbDahwo4 lZbDahwo4 = (LZbDahwo4) MediaCodec_L8WylxF6.VqSO4Lt(objArr, kkz4q, (OeH2scV0n) NypfFTf10, a9wpCYS, 0);
            lZbDahwo4.j8bBm6Bc.setValue(oeH2scV0n2);
            Object NypfFTf11 = a9wpCYS.NypfFTf();
            if (NypfFTf11 == obj6) {
                NypfFTf11 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf11);
            }
            umLoksz umloksz2 = (umLoksz) NypfFTf11;
            int QVd7WzeM2 = lZbDahwo4.QVd7WzeM();
            int NypfFTf12 = oq9Xze3p.NypfFTf(list14);
            if (QVd7WzeM2 > NypfFTf12) {
                QVd7WzeM2 = NypfFTf12;
            }
            final String str9 = (String) list14.get(QVd7WzeM2);
            Set set = OxPs1.f6rOkeW;
            boolean z5 = (rminpd == null || !OxPs1.f6rOkeW.contains(rminpd)) ? Ads_z : false;
            boolean pCMOplmOO3 = a9wpCYS.pCMOplmOO(((Boolean) wZgCypW.getValue()).booleanValue()) | a9wpCYS.pCMOplmOO(z5);
            Object NypfFTf13 = a9wpCYS.NypfFTf();
            if (pCMOplmOO3 || NypfFTf13 == obj6) {
                ArrayList arrayList13 = EffectDef_X5eGk7w.VqSO4Lt;
                umloksz = umloksz2;
                ArrayList arrayList14 = new ArrayList(vughN.nRQYckxJL(arrayList13, 10));
                int size6 = arrayList13.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj15 = arrayList13.get(i13);
                    int i14 = i13 + 1;
                    ArrayList arrayList15 = arrayList13;
                    ObpsH obpsH3 = (ObpsH) obj15;
                    int i15 = size6;
                    String str10 = obpsH3.f6rOkeW;
                    String str11 = obpsH3.whjgU;
                    String str12 = obpsH3.ezDzCv6;
                    PKZt48 Nz1TwXGk = Timeline_lw0.Nz1TwXGk(str10);
                    long ADIKda4 = Timeline_lw0.ADIKda(str10);
                    boolean ul9uLJUM3 = obpsH3.ul9uLJUM();
                    boolean z6 = (((Boolean) wZgCypW.getValue()).booleanValue() || !f60d5.f6rOkeW.contains(str10)) ? false : Ads_z;
                    if (!z5) {
                        JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                        if (JmgJQgjg.ezDzCv6.contains(str10)) {
                            z3 = Ads_z;
                            arrayList14.add(new yJVlCeuoc(str10, str11, str12, Nz1TwXGk, ADIKda4, ul9uLJUM3, z6, z3, false, 256));
                            size6 = i15;
                            arrayList13 = arrayList15;
                            i13 = i14;
                        }
                    }
                    z3 = false;
                    arrayList14.add(new yJVlCeuoc(str10, str11, str12, Nz1TwXGk, ADIKda4, ul9uLJUM3, z6, z3, false, 256));
                    size6 = i15;
                    arrayList13 = arrayList15;
                    i13 = i14;
                }
                a9wpCYS.IlzY9q(arrayList14);
                NypfFTf13 = arrayList14;
            } else {
                umloksz = umloksz2;
            }
            final List list15 = (List) NypfFTf13;
            boolean HFMOOd6dn4 = a9wpCYS.HFMOOd6dn(list15);
            Object NypfFTf14 = a9wpCYS.NypfFTf();
            Object obj16 = NypfFTf14;
            if (HFMOOd6dn4 || NypfFTf14 == obj6) {
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list15, 10));
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                for (Iterator it4 = list15.iterator(); it4.hasNext(); it4 = it4) {
                    Object next = it4.next();
                    linkedHashMap2.put(((yJVlCeuoc) next).f6rOkeW, next);
                }
                a9wpCYS.IlzY9q(linkedHashMap2);
                obj16 = linkedHashMap2;
            }
            Map map = (Map) obj16;
            boolean HFMOOd6dn5 = a9wpCYS.HFMOOd6dn(list15);
            Object NypfFTf15 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn5 || NypfFTf15 == obj6) {
                ArrayList arrayList16 = new ArrayList();
                Iterator it5 = list15.iterator();
                while (it5.hasNext()) {
                    Iterator it6 = it5;
                    Object next2 = it6.next();
                    List list16 = list14;
                    if (((yJVlCeuoc) next2).UgSSdblux) {
                        arrayList16.add(next2);
                    }
                    it5 = it6;
                    list14 = list16;
                }
                list2 = list14;
                a9wpCYS.IlzY9q(arrayList16);
                obj3 = arrayList16;
            } else {
                list2 = list14;
                obj3 = NypfFTf15;
            }
            List list17 = (List) obj3;
            boolean HFMOOd6dn6 = a9wpCYS.HFMOOd6dn(list15);
            Object NypfFTf16 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn6 || NypfFTf16 == obj6) {
                ArrayList arrayList17 = new ArrayList();
                Iterator it7 = list15.iterator();
                while (it7.hasNext()) {
                    Iterator it8 = it7;
                    Object next3 = it8.next();
                    List list18 = list11;
                    if (!((yJVlCeuoc) next3).UgSSdblux) {
                        arrayList17.add(next3);
                    }
                    it7 = it8;
                    list11 = list18;
                }
                list3 = list11;
                a9wpCYS.IlzY9q(arrayList17);
                obj4 = arrayList17;
            } else {
                list3 = list11;
                obj4 = NypfFTf16;
            }
            List list19 = (List) obj4;
            boolean HFMOOd6dn7 = a9wpCYS.HFMOOd6dn(list15);
            Object NypfFTf17 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn7 || NypfFTf17 == obj6) {
                ArrayList arrayList18 = new ArrayList();
                Iterator it9 = list8.iterator();
                while (it9.hasNext()) {
                    yJVlCeuoc yjvlceuoc = (yJVlCeuoc) map.get((String) it9.next());
                    if (yjvlceuoc != null) {
                        arrayList18.add(yjvlceuoc);
                    }
                }
                ArrayList arrayList19 = new ArrayList();
                int size7 = arrayList18.size();
                list4 = list19;
                int i16 = 0;
                while (i16 < size7) {
                    boolean z7 = z5;
                    Object obj17 = arrayList18.get(i16);
                    i16++;
                    ArrayList arrayList20 = arrayList18;
                    if (((yJVlCeuoc) obj17).UgSSdblux) {
                        arrayList19.add(obj17);
                    }
                    arrayList18 = arrayList20;
                    z5 = z7;
                }
                Ads_z4 = z5;
                NypfFTf17 = BVWVeKmIb.tDwmhV29(arrayList19, 3);
                a9wpCYS.IlzY9q(NypfFTf17);
            } else {
                list4 = list19;
                Ads_z4 = z5;
            }
            List list20 = (List) NypfFTf17;
            boolean HFMOOd6dn8 = a9wpCYS.HFMOOd6dn(list15);
            Object NypfFTf18 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn8 || NypfFTf18 == obj6) {
                List list21 = EffectDef_X5eGk7w.whjgU;
                ArrayList arrayList21 = new ArrayList();
                Iterator it10 = list21.iterator();
                while (it10.hasNext()) {
                    yJVlCeuoc yjvlceuoc2 = (yJVlCeuoc) map.get((String) it10.next());
                    if (yjvlceuoc2 != null) {
                        arrayList21.add(yjvlceuoc2);
                    }
                }
                ArrayList arrayList22 = new ArrayList();
                int size8 = arrayList21.size();
                int i17 = 0;
                while (i17 < size8) {
                    Object obj18 = arrayList21.get(i17);
                    i17++;
                    int i18 = size8;
                    if (((yJVlCeuoc) obj18).UgSSdblux) {
                        arrayList22.add(obj18);
                    }
                    size8 = i18;
                }
                a9wpCYS.IlzY9q(arrayList22);
                NypfFTf18 = arrayList22;
            }
            final List list22 = (List) NypfFTf18;
            final String obj19 = FrFCZD.KGq6Kc274((String) bcoboemnl2.getValue()).toString();
            boolean HFMOOd6dn9 = a9wpCYS.HFMOOd6dn(str9) | a9wpCYS.ADIKda(list20) | a9wpCYS.ADIKda(list22) | a9wpCYS.ADIKda(list17) | a9wpCYS.ADIKda(list12) | a9wpCYS.ADIKda(context);
            Object NypfFTf19 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn9 || NypfFTf19 == obj6) {
                list5 = list17;
                obj5 = obj6;
                bcoboemnl = bcoboemnl3;
                list6 = list20;
                bqgnMmMZ = new BqgnMmMZ(str9, list6, list22, list5, list12, context, null, 1);
                list7 = list12;
                a9wpCYS.IlzY9q(bqgnMmMZ);
            } else {
                list5 = list17;
                obj5 = obj6;
                bqgnMmMZ = NypfFTf19;
                list7 = list12;
                bcoboemnl = bcoboemnl3;
                list6 = list20;
            }
            EffectDef_wMIEmhTEE.nxY6Wnl(str9, list15, list7, (HZG6iE9) bqgnMmMZ, a9wpCYS);
            boolean ADIKda5 = a9wpCYS.ADIKda(context);
            Object NypfFTf20 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf20 == obj5) {
                NypfFTf20 = new YE3WO(context, 2);
                a9wpCYS.IlzY9q(NypfFTf20);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf20, a9wpCYS);
            boolean ADIKda6 = a9wpCYS.ADIKda(context);
            if ((i2 & Token.DOT) != 32) {
                Ads_z = false;
            }
            boolean z8 = ADIKda6 | Ads_z;
            Object NypfFTf21 = a9wpCYS.NypfFTf();
            if (z8 || NypfFTf21 == obj5) {
                NypfFTf21 = new Graphics_LOUczobE(context, 8, dlg4i);
                a9wpCYS.IlzY9q(NypfFTf21);
            }
            final dLG4I dlg4i3 = (dLG4I) NypfFTf21;
            boolean booleanValue2 = ((Boolean) bcoboemnl.getValue()).booleanValue();
            Object NypfFTf22 = a9wpCYS.NypfFTf();
            if (NypfFTf22 == obj5) {
                NypfFTf22 = new Timeline_puc7ir8(bcoboemnl, bcoboemnl2, 17);
                a9wpCYS.IlzY9q(NypfFTf22);
            }
            EffectDef_wMIEmhTEE.whjgU(booleanValue2, (OeH2scV0n) NypfFTf22, a9wpCYS, 48, 0);
            final List list23 = list7;
            final List list24 = list6;
            final List list25 = list5;
            final clnTCv2M clntcv2m3 = clntcv2m;
            final List list26 = list;
            final umLoksz umloksz3 = umloksz;
            final List list27 = list2;
            final List list28 = list3;
            final List list29 = list4;
            final boolean z9 = Ads_z4;
            final bcOBOeMNL bcoboemnl5 = bcoboemnl;
            EffectDef_kkE67MZZm.ezDzCv6(xxxbs8.l844Z(K1RHrz.ezDzCv6), null, null, null, null, 0, XcKdE5p6S.ADIKda, 0L, null, EffectDef_ahYTF0COw.ABtCvv(-1023445144, new GDlMcAC() { // from class: oQulDTlEi
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj20, Object obj21, Object obj22) {
                    zFzmRRpJ zfzmrrpj = (zFzmRRpJ) obj20;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj21;
                    int intValue = ((Integer) obj22).intValue();
                    zfzmrrpj.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(zfzmrrpj) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        xxxBs8 yzolvGg = MediaCodec_X5PRUel.yzolvGg(K1RHrz.ezDzCv6, zfzmrrpj);
                        uTZMx f6rOkeW3 = f5wae.f6rOkeW(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 0);
                        int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, yzolvGg);
                        msyZfDThs.whjgU.getClass();
                        OeH2scV0n oeH2scV0n3 = aeKBw8qF.whjgU;
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(oeH2scV0n3);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                        PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
                        bcOBOeMNL bcoboemnl6 = bcoboemnl5;
                        boolean booleanValue3 = ((Boolean) bcoboemnl6.getValue()).booleanValue();
                        bcOBOeMNL bcoboemnl7 = bcoboemnl2;
                        String str13 = (String) bcoboemnl7.getValue();
                        Object NypfFTf23 = a9wpCYS2.NypfFTf();
                        Object obj23 = FIgRr.f6rOkeW;
                        if (NypfFTf23 == obj23) {
                            NypfFTf23 = new vQg7V(bcoboemnl7, 20);
                            a9wpCYS2.IlzY9q(NypfFTf23);
                        }
                        dLG4I dlg4i4 = (dLG4I) NypfFTf23;
                        OeH2scV0n oeH2scV0n4 = OeH2scV0n.this;
                        boolean HFMOOd6dn10 = a9wpCYS2.HFMOOd6dn(oeH2scV0n4);
                        Object NypfFTf24 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn10 || NypfFTf24 == obj23) {
                            NypfFTf24 = new Xp2aC(oeH2scV0n4, bcoboemnl6, bcoboemnl7, 0);
                            a9wpCYS2.IlzY9q(NypfFTf24);
                        }
                        OeH2scV0n oeH2scV0n5 = (OeH2scV0n) NypfFTf24;
                        Object NypfFTf25 = a9wpCYS2.NypfFTf();
                        if (NypfFTf25 == obj23) {
                            NypfFTf25 = new c6RPsOJ(bcoboemnl6, 9);
                            a9wpCYS2.IlzY9q(NypfFTf25);
                        }
                        OeH2scV0n oeH2scV0n6 = (OeH2scV0n) NypfFTf25;
                        Object NypfFTf26 = a9wpCYS2.NypfFTf();
                        if (NypfFTf26 == obj23) {
                            NypfFTf26 = new c6RPsOJ(bcoboemnl7, 10);
                            a9wpCYS2.IlzY9q(NypfFTf26);
                        }
                        EffectDef_yk.ETXmI(booleanValue3, str13, dlg4i4, oeH2scV0n5, oeH2scV0n6, (OeH2scV0n) NypfFTf26, a9wpCYS2, 221568);
                        final String str14 = obj19;
                        int length = str14.length();
                        final List list30 = list27;
                        final clnTCv2M clntcv2m4 = clntcv2m3;
                        LZbDahwo4 lZbDahwo42 = lZbDahwo4;
                        if (length == 0) {
                            a9wpCYS2.rinpGNjq6(1209489184);
                            boolean ADIKda7 = a9wpCYS2.ADIKda(clntcv2m4);
                            Object NypfFTf27 = a9wpCYS2.NypfFTf();
                            if (ADIKda7 || NypfFTf27 == obj23) {
                                NypfFTf27 = new ROs9uS2J(25, clntcv2m4);
                                a9wpCYS2.IlzY9q(NypfFTf27);
                            }
                            dLG4I dlg4i5 = (dLG4I) NypfFTf27;
                            Object obj24 = umloksz3;
                            boolean ADIKda8 = a9wpCYS2.ADIKda(obj24) | a9wpCYS2.HFMOOd6dn(lZbDahwo42) | a9wpCYS2.ADIKda(list30);
                            Object NypfFTf28 = a9wpCYS2.NypfFTf();
                            if (ADIKda8 || NypfFTf28 == obj23) {
                                NypfFTf28 = new M6ZM7EjC(6, obj24, lZbDahwo42, list30);
                                a9wpCYS2.IlzY9q(NypfFTf28);
                            }
                            EffectDef_yk.ul9uLJUM(list30, str9, dlg4i5, (dLG4I) NypfFTf28, a9wpCYS2, 0);
                        } else {
                            a9wpCYS2.rinpGNjq6(1198176292);
                        }
                        a9wpCYS2.VqSO4Lt(false);
                        boolean z10 = str14.length() == 0;
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                        boolean ADIKda9 = a9wpCYS2.ADIKda(list30);
                        Object NypfFTf29 = a9wpCYS2.NypfFTf();
                        if (ADIKda9 || NypfFTf29 == obj23) {
                            NypfFTf29 = new pck673Gn(list30, 3);
                            a9wpCYS2.IlzY9q(NypfFTf29);
                        }
                        final HZG6iE9 hZG6iE92 = hZG6iE9;
                        final List list31 = list15;
                        final List list32 = list23;
                        final dLG4I dlg4i6 = dlg4i3;
                        final List list33 = list24;
                        final List list34 = list22;
                        final List list35 = list26;
                        final boolean z11 = z9;
                        final bcOBOeMNL bcoboemnl8 = wZgCypW;
                        final dLG4I dlg4i7 = dlg4i2;
                        final List list36 = list28;
                        final List list37 = list25;
                        final List list38 = list29;
                        final bcOBOeMNL bcoboemnl9 = bcoboemnl4;
                        EffectDef_t4.whjgU(lZbDahwo42, layoutWeightElement, null, null, null, null, z10, (dLG4I) NypfFTf29, null, null, null, EffectDef_ahYTF0COw.ABtCvv(455839007, new vcdmTr() { // from class: Y55U5T
                            @Override // defpackage.vcdmTr
                            public final Object l844Z(Object obj25, Object obj26, Object obj27, Object obj28) {
                                HZG6iE9 hZG6iE93;
                                int intValue2 = ((Integer) obj26).intValue();
                                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj27;
                                ((Integer) obj28).getClass();
                                ((lqDzA) obj25).getClass();
                                final String str15 = (String) list30.get(intValue2);
                                boolean efpUr = EffectDef_kpF3wsvz.efpUr(str15, "preset:shelf");
                                final String str16 = str14;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                if (efpUr && str16.length() == 0 && (hZG6iE93 = hZG6iE92) != null) {
                                    a9wpCYS3.rinpGNjq6(-786570686);
                                    hZG6iE93.invoke(a9wpCYS3, 0);
                                    a9wpCYS3.VqSO4Lt(false);
                                    return rHta768t;
                                }
                                a9wpCYS3.rinpGNjq6(-798572925);
                                a9wpCYS3.VqSO4Lt(false);
                                PoseTrack_SJR6O0 f6rOkeW4 = kwmO43.f6rOkeW(a9wpCYS3);
                                boolean HFMOOd6dn11 = a9wpCYS3.HFMOOd6dn(f6rOkeW4);
                                Object NypfFTf30 = a9wpCYS3.NypfFTf();
                                ss1 ss1Var = FIgRr.f6rOkeW;
                                if (HFMOOd6dn11 || NypfFTf30 == ss1Var) {
                                    NypfFTf30 = new PoseTrack_ZxVdY7M(f6rOkeW4, null);
                                    a9wpCYS3.IlzY9q(NypfFTf30);
                                }
                                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf30, str16);
                                sYfYW q6gmn8ll = varqfz4.f6rOkeW() ? new q6GMn8ll(124.0f) : new iB7TqLo(3);
                                Avma1e avma1e = new Avma1e(16.0f, 4.0f, 16.0f, 32.0f);
                                xCKivj xckivj = new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
                                xCKivj xckivj2 = new xCKivj(10.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
                                FillElement fillElement = K1RHrz.ezDzCv6;
                                boolean HFMOOd6dn12 = a9wpCYS3.HFMOOd6dn(str16);
                                final List list39 = list31;
                                boolean ADIKda10 = HFMOOd6dn12 | a9wpCYS3.ADIKda(list39);
                                final List list40 = list32;
                                boolean ADIKda11 = ADIKda10 | a9wpCYS3.ADIKda(list40);
                                final clnTCv2M clntcv2m5 = clntcv2m4;
                                boolean ADIKda12 = ADIKda11 | a9wpCYS3.ADIKda(clntcv2m5);
                                final dLG4I dlg4i8 = dlg4i6;
                                boolean HFMOOd6dn13 = ADIKda12 | a9wpCYS3.HFMOOd6dn(dlg4i8) | a9wpCYS3.HFMOOd6dn(str15);
                                final List list41 = list33;
                                boolean ADIKda13 = HFMOOd6dn13 | a9wpCYS3.ADIKda(list41);
                                final List list42 = list34;
                                boolean ADIKda14 = ADIKda13 | a9wpCYS3.ADIKda(list42);
                                final List list43 = list35;
                                boolean ADIKda15 = ADIKda14 | a9wpCYS3.ADIKda(list43);
                                final boolean z12 = z11;
                                boolean pCMOplmOO4 = ADIKda15 | a9wpCYS3.pCMOplmOO(z12);
                                final bcOBOeMNL bcoboemnl10 = bcoboemnl8;
                                boolean HFMOOd6dn14 = pCMOplmOO4 | a9wpCYS3.HFMOOd6dn(bcoboemnl10);
                                final dLG4I dlg4i9 = dlg4i7;
                                boolean HFMOOd6dn15 = HFMOOd6dn14 | a9wpCYS3.HFMOOd6dn(dlg4i9);
                                final List list44 = list36;
                                boolean ADIKda16 = HFMOOd6dn15 | a9wpCYS3.ADIKda(list44);
                                final List list45 = list37;
                                boolean ADIKda17 = ADIKda16 | a9wpCYS3.ADIKda(list45);
                                final List list46 = list38;
                                boolean ADIKda18 = ADIKda17 | a9wpCYS3.ADIKda(list46);
                                Object NypfFTf31 = a9wpCYS3.NypfFTf();
                                if (ADIKda18 || NypfFTf31 == ss1Var) {
                                    final bcOBOeMNL bcoboemnl11 = bcoboemnl9;
                                    dLG4I dlg4i10 = new dLG4I() { // from class: mlEPpxPoh
                                        @Override // defpackage.dLG4I
                                        public final Object invoke(Object obj29) {
                                            List list47;
                                            bcOBOeMNL bcoboemnl12;
                                            int i19;
                                            clnTCv2M clntcv2m6;
                                            P5zpAoD p5zpAoD = (P5zpAoD) obj29;
                                            p5zpAoD.getClass();
                                            String str17 = str16;
                                            int length2 = str17.length();
                                            List list48 = list39;
                                            List list49 = list40;
                                            dLG4I dlg4i11 = dlg4i8;
                                            clnTCv2M clntcv2m7 = clntcv2m5;
                                            if (length2 > 0) {
                                                ArrayList UwABhz2 = BVWVeKmIb.UwABhz(list49, list48);
                                                ArrayList arrayList23 = new ArrayList();
                                                int size9 = UwABhz2.size();
                                                int i20 = 0;
                                                while (i20 < size9) {
                                                    Object obj30 = UwABhz2.get(i20);
                                                    i20++;
                                                    yJVlCeuoc yjvlceuoc3 = (yJVlCeuoc) obj30;
                                                    if (FrFCZD.UhKhm3qDn(yjvlceuoc3.whjgU, str17, true) || FrFCZD.UhKhm3qDn(EffectDef_yk.AAWjF6fH(clntcv2m7, yjvlceuoc3.ezDzCv6), str17, true)) {
                                                        arrayList23.add(obj30);
                                                    }
                                                }
                                                List pKfbhz1 = BVWVeKmIb.pKfbhz1(arrayList23, new hmdnWs(5));
                                                if (pKfbhz1.isEmpty()) {
                                                    EffectDef_yk.Nz1TwXGk(p5zpAoD, "search:empty", new PoseTrack_I5TUgJER(new PoseTrack_VBxM8JI(clntcv2m7, 8, str17), true, -1487688510));
                                                } else {
                                                    EffectDef_yk.j8bBm6Bc(p5zpAoD, "search", pKfbhz1, dlg4i11);
                                                }
                                            } else {
                                                String str18 = str15;
                                                boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(str18, "");
                                                List list50 = list44;
                                                boolean z13 = z12;
                                                dLG4I dlg4i12 = dlg4i9;
                                                bcOBOeMNL bcoboemnl13 = bcoboemnl10;
                                                if (efpUr2) {
                                                    List list51 = list41;
                                                    if (list51.isEmpty()) {
                                                        list47 = list49;
                                                        bcoboemnl12 = bcoboemnl13;
                                                        i19 = 12;
                                                    } else {
                                                        list47 = list49;
                                                        bcoboemnl12 = bcoboemnl13;
                                                        i19 = 12;
                                                        EffectDef_yk.ABtCvv(p5zpAoD, "h:recent", clntcv2m7.IgLI0pL(), null, 12);
                                                        EffectDef_yk.j8bBm6Bc(p5zpAoD, "recent", list51, dlg4i11);
                                                    }
                                                    List list52 = list42;
                                                    if (!list52.isEmpty()) {
                                                        EffectDef_yk.ABtCvv(p5zpAoD, "h:popular", clntcv2m7.v6y7L(), null, i19);
                                                        EffectDef_yk.j8bBm6Bc(p5zpAoD, "popular", list52, dlg4i11);
                                                    }
                                                    Iterator it11 = list43.iterator();
                                                    while (it11.hasNext()) {
                                                        String str19 = (String) it11.next();
                                                        ArrayList arrayList24 = new ArrayList();
                                                        for (Object obj31 : list48) {
                                                            Iterator it12 = it11;
                                                            if (EffectDef_kpF3wsvz.efpUr(((yJVlCeuoc) obj31).ezDzCv6, str19)) {
                                                                arrayList24.add(obj31);
                                                            }
                                                            it11 = it12;
                                                        }
                                                        Iterator it13 = it11;
                                                        if (arrayList24.isEmpty()) {
                                                            clntcv2m6 = clntcv2m7;
                                                        } else {
                                                            clntcv2m6 = clntcv2m7;
                                                            EffectDef_yk.ABtCvv(p5zpAoD, lwH0w.ETXmI("h:", str19), EffectDef_yk.AAWjF6fH(clntcv2m7, str19), Integer.valueOf(arrayList24.size()), 8);
                                                            EffectDef_yk.j8bBm6Bc(p5zpAoD, "shelf:".concat(str19), arrayList24, dlg4i11);
                                                            if (str19.equals("Repeater")) {
                                                                EffectDef_yk.EdgpIq(p5zpAoD, "all", z13, ((Boolean) bcoboemnl12.getValue()).booleanValue(), dlg4i12);
                                                            }
                                                        }
                                                        it11 = it13;
                                                        clntcv2m7 = clntcv2m6;
                                                    }
                                                    clnTCv2M clntcv2m8 = clntcv2m7;
                                                    if (!list50.isEmpty()) {
                                                        EffectDef_yk.ABtCvv(p5zpAoD, "h:plugin:shelf", clntcv2m8.DZiAEa8a(), Integer.valueOf(list47.size()), 8);
                                                        EffectDef_yk.w1oFEcp8(p5zpAoD, "all", list50, dlg4i11);
                                                    }
                                                } else if (EffectDef_kpF3wsvz.efpUr(str18, "plugin:shelf")) {
                                                    EffectDef_yk.ABtCvv(p5zpAoD, "h:plugin:shelf", clntcv2m7.DZiAEa8a(), Integer.valueOf(list49.size()), 8);
                                                    EffectDef_yk.w1oFEcp8(p5zpAoD, "page", list50, dlg4i11);
                                                } else {
                                                    ArrayList arrayList25 = new ArrayList();
                                                    for (Object obj32 : list45) {
                                                        if (EffectDef_kpF3wsvz.efpUr(((yJVlCeuoc) obj32).ezDzCv6, str18)) {
                                                            arrayList25.add(obj32);
                                                        }
                                                    }
                                                    EffectDef_yk.ABtCvv(p5zpAoD, lwH0w.ETXmI("h:", str18), EffectDef_yk.AAWjF6fH(clntcv2m7, str18), Integer.valueOf(arrayList25.size()), 8);
                                                    EffectDef_yk.j8bBm6Bc(p5zpAoD, "shelf:".concat(str18), arrayList25, dlg4i11);
                                                    if (str18.equals("Repeater")) {
                                                        EffectDef_yk.EdgpIq(p5zpAoD, "page", z13, ((Boolean) bcoboemnl13.getValue()).booleanValue(), dlg4i12);
                                                    }
                                                    String concat = "soon:".concat(str18);
                                                    ArrayList arrayList26 = new ArrayList();
                                                    for (Object obj33 : list46) {
                                                        if (EffectDef_kpF3wsvz.efpUr(((yJVlCeuoc) obj33).ezDzCv6, str18)) {
                                                            arrayList26.add(obj33);
                                                        }
                                                    }
                                                    bcOBOeMNL bcoboemnl14 = bcoboemnl11;
                                                    boolean booleanValue4 = ((Boolean) bcoboemnl14.getValue()).booleanValue();
                                                    c6RPsOJ c6rpsoj = new c6RPsOJ(bcoboemnl14, 8);
                                                    if (!arrayList26.isEmpty()) {
                                                        EffectDef_yk.Nz1TwXGk(p5zpAoD, concat.concat(":toggle"), new PoseTrack_I5TUgJER(new PoseTrack_wciieALH(c6rpsoj, arrayList26, booleanValue4), true, 28310820));
                                                        if (booleanValue4) {
                                                            EffectDef_yk.j8bBm6Bc(p5zpAoD, concat, arrayList26, new KdoVZ(2));
                                                        }
                                                    }
                                                }
                                            }
                                            return RHta768t.f6rOkeW;
                                        }
                                    };
                                    a9wpCYS3.IlzY9q(dlg4i10);
                                    NypfFTf31 = dlg4i10;
                                }
                                EffectDef_IbZHUkiv.AAWjF6fH(q6gmn8ll, fillElement, f6rOkeW4, avma1e, xckivj2, xckivj, null, false, null, (dLG4I) NypfFTf31, a9wpCYS3, 1769520, 912);
                                return rHta768t;
                            }
                        }, a9wpCYS2), a9wpCYS2, 0);
                        a9wpCYS2.VqSO4Lt(true);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), a9wpCYS, 806879232, 446);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new jxkiy26d(str, dlg4i, oeH2scV0n, xxxbs8, rminpd, dlg4i2, hZG6iE9, i);
        }
    }

    public static final trJvN1QP BeCsUfuE(QshAU5w3 qshAU5w3, int i, long j, yQaKd yqakd, long j2, Rn7KVJ rn7KVJ, bf7HG bf7hg, int i2, Gd97N gd97N) {
        List list;
        Object ezDzCv62 = yqakd.ezDzCv6(i);
        List list2 = (List) gd97N.whjgU(i);
        if (list2 != null) {
            list = list2;
        } else {
            List whjgU2 = qshAU5w3.whjgU(i);
            int size = whjgU2.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((udNi3OR) whjgU2.get(i3)).efpUr(j));
            }
            gd97N.pCMOplmOO(i, arrayList);
            list = arrayList;
        }
        return new trJvN1QP(i, i2, list, j2, ezDzCv62, rn7KVJ, bf7hg);
    }

    public static final PKZt48 DeqBrqJkz() {
        PKZt48 pKZt48 = AAWjF6fH;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(10.0f, 4.0f);
        ol8hshfc.UgSSdblux(4.0f);
        ol8hshfc.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -1.99f, 0.9f, -1.99f, 2.0f);
        ol8hshfc.pCMOplmOO(2.0f, 18.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        ol8hshfc.HFMOOd6dn(16.0f);
        ol8hshfc.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        ol8hshfc.yzolvGg(8.0f);
        ol8hshfc.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        ol8hshfc.HFMOOd6dn(-8.0f);
        ol8hshfc.ADIKda(-2.0f, -2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        AAWjF6fH = whjgU2;
        return whjgU2;
    }

    public static final void ETXmI(boolean Ads_z, String str, dLG4I dlg4i, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, PoseTrack_A9wpCYS a9wpCYS, int i) {
        boolean z2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(1160933944);
        int i2 = 2;
        int i3 = i | (a9wpCYS2.pCMOplmOO(Ads_z) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i3 & 1, (74899 & i3) != 74898)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            xxxBs8 qLct9R1Ik = MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), 56.0f), 4.0f, TimelineKeyframeEngine.ezDzCv6, Ads_z ? 16.0f : 4.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, qLct9R1Ik);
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
            EffectDef_ts0.ADIKda(oeH2scV0n, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(-548891078, new EffectDef_ZiYWu(i2, clntcv2m), a9wpCYS2), a9wpCYS2, ((i3 >> 9) & 14) | 1572864, 62);
            if (Ads_z) {
                a9wpCYS2.rinpGNjq6(-289513233);
                if (1.0f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                v1apS(str, dlg4i, oeH2scV0n3, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), a9wpCYS2, ((i3 >> 3) & Token.VAR) | 384);
                a9wpCYS2.VqSO4Lt(false);
                z2 = true;
            } else {
                a9wpCYS2.rinpGNjq6(-289283337);
                String K1ZYs = clntcv2m.K1ZYs();
                long j = XcKdE5p6S.IexGxNR;
                long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(18);
                ZSYDwg6 zSYDwg6 = ZSYDwg6.wZgCypW;
                if (1.0f <= 0.0d) {
                    v5QFy.f6rOkeW("invalid weight; must be greater than zero");
                }
                PoseTrack_SOH0xex.whjgU(K1ZYs, MediaCodec_X5PRUel.qLct9R1Ik(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 14), j, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262056);
                a9wpCYS2 = a9wpCYS;
                EffectDef_ts0.ADIKda(oeH2scV0n2, null, false, null, null, EffectDef_ahYTF0COw.ABtCvv(1838713822, new EffectDef_ZiYWu(3, clntcv2m), a9wpCYS2), a9wpCYS2, 1572870, 62);
                a9wpCYS2.VqSO4Lt(false);
                z2 = true;
            }
            a9wpCYS2.VqSO4Lt(z2);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_rKEKClb(Ads_z, str, dlg4i, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, i);
        }
    }

    public static final void EdgpIq(P5zpAoD p5zpAoD, String str, boolean Ads_z, boolean z2, dLG4I dlg4i) {
        Nz1TwXGk(p5zpAoD, "recipes:".concat(str), new PoseTrack_I5TUgJER(new y9j8jZK(0, dlg4i, Ads_z, z2), true, -111348255));
    }

    public static final void HFMOOd6dn(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(-961535331);
        int i2 = 2;
        int i3 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            Graphics_d1CbL HyZdy = EffectDef_lr.HyZdy(str, a9wpCYS);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.K9OlLG(Ag92vGOx1.f6rOkeW, 72.0f, 56.0f), kw71SC.whjgU(8.0f)), XcKdE5p6S.wZgCypW, EffectDef_vg0.l844Z);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, whjgU2);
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
            if (HyZdy != null) {
                a9wpCYS.rinpGNjq6(-251714042);
                a9wpCYS2 = a9wpCYS;
                Timeline_an1.AAWjF6fH(HyZdy, ((clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW)).Q2clnpx("environment"), K1RHrz.ezDzCv6, pK9WRK.f6rOkeW, a9wpCYS2, 24960, 232);
            } else {
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.rinpGNjq6(-256376597);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_skLZXB(str, i, i2);
        }
    }

    public static final PKZt48 HyZdy() {
        PKZt48 pKZt48 = ADIKda;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(16.0f, 1.0f, 4.0f, 1.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.pCMOplmOO(4.0f, 3.0f);
        HFMOOd6dn2.HFMOOd6dn(12.0f);
        HFMOOd6dn2.pCMOplmOO(16.0f, 1.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 5.0f);
        HFMOOd6dn2.pCMOplmOO(8.0f, 5.0f);
        HFMOOd6dn2.l844Z(-1.1f, TimelineKeyframeEngine.ezDzCv6, -2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.HFMOOd6dn(11.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.pCMOplmOO(21.0f, 7.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 21.0f);
        HFMOOd6dn2.pCMOplmOO(8.0f, 21.0f);
        HFMOOd6dn2.pCMOplmOO(8.0f, 7.0f);
        HFMOOd6dn2.HFMOOd6dn(11.0f);
        HFMOOd6dn2.LyrUgTu(14.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ADIKda = whjgU2;
        return whjgU2;
    }

    public static final PKZt48 IexGxNR() {
        PKZt48 pKZt48 = HFMOOd6dn;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.AccessibilityNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(20.5f, 6.0f);
        HFMOOd6dn2.l844Z(-2.61f, 0.7f, -5.67f, 1.0f, -8.5f, 1.0f);
        HFMOOd6dn2.ETXmI(-5.89f, -0.3f, -8.5f, -1.0f);
        HFMOOd6dn2.pCMOplmOO(3.0f, 8.0f);
        HFMOOd6dn2.l844Z(1.86f, 0.5f, 4.0f, 0.83f, 6.0f, 1.0f);
        HFMOOd6dn2.LyrUgTu(13.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.LyrUgTu(-6.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.LyrUgTu(6.0f);
        HFMOOd6dn2.HFMOOd6dn(2.0f);
        HFMOOd6dn2.yzolvGg(9.0f);
        HFMOOd6dn2.l844Z(2.0f, -0.17f, 4.14f, -0.5f, 6.0f, -1.0f);
        HFMOOd6dn2.ADIKda(-0.5f, -2.0f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 6.0f);
        HFMOOd6dn2.l844Z(1.1f, TimelineKeyframeEngine.ezDzCv6, 2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-0.9f, -2.0f, -2.0f, -2.0f);
        HFMOOd6dn2.ETXmI(-2.0f, 0.9f, -2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        HFMOOd6dn = whjgU2;
        return whjgU2;
    }

    public static boolean JDp16(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        Field field = UI_YLklNBk9A.f6rOkeW;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = UI_omvMSLp.ul9uLJUM;
            UI_omvMSLp omvmslp = (UI_omvMSLp) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (omvmslp == null) {
                omvmslp = new UI_omvMSLp();
                omvmslp.f6rOkeW = null;
                omvmslp.whjgU = null;
                omvmslp.ezDzCv6 = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, omvmslp);
            }
            WeakReference weakReference2 = omvmslp.ezDzCv6;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                omvmslp.ezDzCv6 = new WeakReference(keyEvent);
                if (omvmslp.whjgU == null) {
                    omvmslp.whjgU = new SparseArray();
                }
                SparseArray sparseArray = omvmslp.whjgU;
                if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
                    sparseArray.removeAt(indexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    Analytics_hLre3N.K9OlLG();
                    return false;
                }
            }
        }
        return false;
    }

    public static String Je7HgT(int i) {
        return i == 0 ? "Clear" : i == 1 ? "Src" : i == 2 ? "Dst" : i == 3 ? "SrcOver" : i == 4 ? "DstOver" : i == 5 ? "SrcIn" : i == 6 ? "DstIn" : i == 7 ? "SrcOut" : i == 8 ? "DstOut" : i == 9 ? "SrcAtop" : i == 10 ? "DstAtop" : i == 11 ? "Xor" : i == 12 ? "Plus" : i == 13 ? "Modulate" : i == 14 ? "Screen" : i == 15 ? "Overlay" : i == 16 ? "Darken" : i == 17 ? "Lighten" : i == 18 ? "ColorDodge" : i == 19 ? "ColorBurn" : i == 20 ? "HardLight" : i == 21 ? "Softlight" : i == 22 ? "Difference" : i == 23 ? "Exclusion" : i == 24 ? "Multiply" : i == 25 ? "Hue" : i == 26 ? "Saturation" : i == 27 ? "Color" : i == 28 ? "Luminosity" : "Unknown";
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0171, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r8.NypfFTf(), java.lang.Integer.valueOf(r12)) == false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void K9OlLG(INj0gv iNj0gv, boolean Ads_z, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, OeH2scV0n oeH2scV0n3, OeH2scV0n oeH2scV0n4, OeH2scV0n oeH2scV0n5, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        boolean z2;
        INj0gv iNj0gv2 = iNj0gv;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-286699932);
        int i3 = i | (a9wpCYS2.ADIKda(iNj0gv2) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n3) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n4) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS2.ADIKda(oeH2scV0n5) ? 1048576 : 524288);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) NypfFTf;
            boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(iNj0gv2);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = iNj0gv2.ezDzCv6();
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            List list = (List) NypfFTf2;
            boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(iNj0gv2);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (HFMOOd6dn3 || NypfFTf3 == ss1Var) {
                NypfFTf3 = Boolean.valueOf(iNj0gv2.whjgU() > 0);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            boolean booleanValue = ((Boolean) NypfFTf3).booleanValue();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 kYyJL6z = EffectDef_dw.kYyJL6z(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), kw71SC.whjgU(8.0f));
            long j = XcKdE5p6S.K9OlLG;
            tkGRjv tkgrjv = EffectDef_vg0.l844Z;
            xxxBs8 VqSO4Lt = MediaCodec_X5PRUel.VqSO4Lt(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(kYyJL6z, j, tkgrjv), false, null, new wiscaxPx(0), oeH2scV0n, 11), 12.0f, 6.0f, 4.0f, 10.0f);
            uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, VqSO4Lt);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW2);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                i2 = i3;
            } else {
                i2 = i3;
            }
            v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi5);
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH);
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, rn7KVJ, a9wpCYS2, 48);
            int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                b4nhmkOZi = b4nhmkOZi5;
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi);
            } else {
                b4nhmkOZi = b4nhmkOZi5;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH2);
            PoseTrack_B4nhmkOZi b4nhmkOZi7 = b4nhmkOZi;
            PoseTrack_SOH0xex.whjgU(iNj0gv2.whjgU, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(14), null, ZSYDwg6.LyrUgTu, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 24960, 241576);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                b4nhmkOZi2 = b4nhmkOZi7;
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi2);
            } else {
                b4nhmkOZi2 = b4nhmkOZi7;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(EffectDef_dw.kYyJL6z(K1RHrz.wZgCypW(ag92vGOx1, 32.0f), kw71SC.whjgU(16.0f)), ((Boolean) bcoboemnl3.getValue()).booleanValue() ? XcKdE5p6S.qLct9R1Ik : j, tkgrjv);
            wiscaxPx wiscaxpx = new wiscaxPx(0);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (NypfFTf4 == ss1Var) {
                bcoboemnl = bcoboemnl3;
                NypfFTf4 = new PnLjT(bcoboemnl, 13);
                a9wpCYS.IlzY9q(NypfFTf4);
            } else {
                bcoboemnl = bcoboemnl3;
            }
            xxxBs8 HFMOOd6dn4 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, wiscaxpx, (OeH2scV0n) NypfFTf4, 11);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, HFMOOd6dn4);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH4);
            bcOBOeMNL bcoboemnl4 = bcoboemnl;
            PoseTrack_kDhNd.f6rOkeW(EffectDef_merbN6e.lfEweIeJ(), clntcv2m.iU0xvO(), K1RHrz.wZgCypW(ag92vGOx1, 18.0f), XcKdE5p6S.nxY6Wnl, a9wpCYS, 3456, 0);
            a9wpCYS.VqSO4Lt(true);
            boolean booleanValue2 = ((Boolean) bcoboemnl4.getValue()).booleanValue();
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (NypfFTf5 == ss1Var) {
                bcoboemnl2 = bcoboemnl4;
                NypfFTf5 = new PnLjT(bcoboemnl2, 14);
                a9wpCYS.IlzY9q(NypfFTf5);
            } else {
                bcoboemnl2 = bcoboemnl4;
            }
            xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(ag92vGOx1, XcKdE5p6S.LyrUgTu, tkgrjv);
            KeyflawPresetEffectsHelper.bindPresetMenu(bcoboemnl2, iNj0gv);
            PoseTrack_B4nhmkOZi b4nhmkOZi8 = b4nhmkOZi2;
            bXf5na.f6rOkeW(booleanValue2, (OeH2scV0n) NypfFTf5, whjgU3, 0L, null, null, null, 0L, TimelineKeyframeEngine.ezDzCv6, EffectDef_ahYTF0COw.ABtCvv(935217471, new JeNv1(clntcv2m, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, bcoboemnl2), a9wpCYS), a9wpCYS, 432, 2040);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
            wZgCypW(list, a9wpCYS2, 0);
            wf0ukyY f6rOkeW4 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0)), rn7KVJ, a9wpCYS2, 54);
            int hashCode5 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg5 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH5 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, f6rOkeW4);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, yzolvGg5);
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode5))) {
                v9PYFr2V.rGxYDgGQl(hashCode5, a9wpCYS2, hashCode5, b4nhmkOZi8);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, hnbcH5);
            if (booleanValue && Ads_z) {
                a9wpCYS2.rinpGNjq6(2010989001);
                EffectDef_vg0.QVd7WzeM(null, 12.0f, a9wpCYS2, 48, 1);
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS2.rinpGNjq6(-2094116305);
            }
            a9wpCYS2.VqSO4Lt(z2);
            iNj0gv2 = iNj0gv;
            O6GpiiET(iNj0gv2, clntcv2m, a9wpCYS2, i2 & 14);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ezmZP4ul(iNj0gv2, Ads_z, oeH2scV0n, oeH2scV0n2, oeH2scV0n3, oeH2scV0n4, oeH2scV0n5, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0080 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0083 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object LjzdkTaiR(List list, MLaHk mLaHk, ZoQjxgQI zoQjxgQI) {
        jM5Mi0k jm5mi0k;
        int i;
        List list2;
        DataModel_EyVXRY eyVXRY;
        Iterator it;
        Throwable th;
        if (zoQjxgQI instanceof jM5Mi0k) {
            jm5mi0k = (jM5Mi0k) zoQjxgQI;
            int i2 = jm5mi0k.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jm5mi0k.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = jm5mi0k.QVd7WzeM;
                i = jm5mi0k.ETXmI;
                Skjdi skjdi = null;
                int i3 = 1;
                Object obj2 = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ArrayList arrayList = new ArrayList();
                    UI_ruZAPGb ruzapgb = new UI_ruZAPGb(list, arrayList, skjdi, i3);
                    jm5mi0k.ADIKda = arrayList;
                    jm5mi0k.ETXmI = 1;
                    if (mLaHk.f6rOkeW(ruzapgb, jm5mi0k) == obj2) {
                        return obj2;
                    }
                    list2 = arrayList;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = jm5mi0k.AAWjF6fH;
                        eyVXRY = (DataModel_EyVXRY) jm5mi0k.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        } catch (Throwable th2) {
                            Object obj3 = eyVXRY.ADIKda;
                            if (obj3 == null) {
                                eyVXRY.ADIKda = th2;
                            } else {
                                AudioDecodeAAC_Merged.yzolvGg((Throwable) obj3, th2);
                            }
                        }
                        while (it.hasNext()) {
                            dLG4I dlg4i = (dLG4I) it.next();
                            jm5mi0k.ADIKda = eyVXRY;
                            jm5mi0k.AAWjF6fH = it;
                            jm5mi0k.ETXmI = 2;
                            if (dlg4i.invoke(jm5mi0k) == obj2) {
                                return obj2;
                            }
                        }
                        th = (Throwable) eyVXRY.ADIKda;
                        if (th == null) {
                            return RHta768t.f6rOkeW;
                        }
                        throw th;
                    }
                    list2 = (List) jm5mi0k.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                eyVXRY = new DataModel_EyVXRY();
                it = list2.iterator();
                while (it.hasNext()) {
                }
                th = (Throwable) eyVXRY.ADIKda;
                if (th == null) {
                }
            }
        }
        jm5mi0k = new jM5Mi0k(zoQjxgQI);
        Object obj4 = jm5mi0k.QVd7WzeM;
        i = jm5mi0k.ETXmI;
        Skjdi skjdi2 = null;
        int i32 = 1;
        Object obj22 = cHVQD.ADIKda;
        if (i != 0) {
        }
        eyVXRY = new DataModel_EyVXRY();
        it = list2.iterator();
        while (it.hasNext()) {
        }
        th = (Throwable) eyVXRY.ADIKda;
        if (th == null) {
        }
    }

    public static final void LyrUgTu(OeH2scV0n oeH2scV0n, long j, Rqvhd1mq rqvhd1mq, trRDpaY trrdpay, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        long j2;
        Rqvhd1mq rqvhd1mq2;
        int i3;
        bf7HG bf7hg;
        int i4;
        boolean Ads_z;
        boolean z2;
        Object obj;
        a9wpCYS.tGbU5au(766784632);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            j2 = j;
            i2 |= a9wpCYS.UgSSdblux(j2) ? 32 : 16;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            rqvhd1mq2 = rqvhd1mq;
            i2 |= a9wpCYS.HFMOOd6dn(rqvhd1mq2) ? 256 : Token.CATCH;
        } else {
            rqvhd1mq2 = rqvhd1mq;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? a9wpCYS.HFMOOd6dn(trrdpay) : a9wpCYS.ADIKda(trrdpay) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            View view = (View) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.UgSSdblux);
            RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            bf7HG bf7hg2 = (bf7HG) a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu);
            obTvKK6 nxY6Wnl = Timeline_lEaEuxc.nxY6Wnl(a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(i5TUgJER, a9wpCYS);
            Object[] objArr = new Object[0];
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = FIgRr.f6rOkeW;
            if (NypfFTf == obj2) {
                i3 = i2;
                NypfFTf = new GLRender_PvFTkx0(17);
                a9wpCYS.IlzY9q(NypfFTf);
            } else {
                i3 = i2;
            }
            UUID uuid = (UUID) MediaCodec_L8WylxF6.K9OlLG(objArr, (OeH2scV0n) NypfFTf, a9wpCYS);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == obj2) {
                NypfFTf2 = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            umLoksz umloksz = (umLoksz) NypfFTf2;
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(view) | a9wpCYS.HFMOOd6dn(rIs4oPKOG);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == obj2) {
                bf7hg = bf7hg2;
                i4 = i3;
                Ads_z = true;
                z2 = false;
                PoseTrack_ILRvN iLRvN = new PoseTrack_ILRvN(oeH2scV0n, rqvhd1mq2, j2, view, bf7hg, rIs4oPKOG, uuid, trrdpay, umloksz);
                PoseTrack_I5TUgJER i5TUgJER2 = new PoseTrack_I5TUgJER(new PoseTrack_hMEUaPL4p(5, nxY6Wnl2), true, -1051373467);
                s53WsjMDv s53wsjmdv = iLRvN.K9OlLG;
                s53wsjmdv.setParentCompositionContext(nxY6Wnl);
                s53wsjmdv.qLct9R1Ik.setValue(i5TUgJER2);
                s53wsjmdv.rj2oTU = true;
                s53wsjmdv.ezDzCv6();
                a9wpCYS.IlzY9q(iLRvN);
                obj = iLRvN;
            } else {
                bf7hg = bf7hg2;
                i4 = i3;
                Ads_z = true;
                z2 = false;
                obj = NypfFTf3;
            }
            Object obj3 = (PoseTrack_ILRvN) obj;
            boolean ADIKda2 = a9wpCYS.ADIKda(obj3);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf4 == obj2) {
                NypfFTf4 = new knpFlr2(20, obj3);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(obj3, (dLG4I) NypfFTf4, a9wpCYS);
            int i5 = i4;
            boolean ADIKda3 = a9wpCYS.ADIKda(obj3) | ((i5 & 14) == 4 ? Ads_z : z2) | ((i5 & 896) == 256 ? Ads_z : z2) | ((i5 & Token.DOT) == 32 ? Ads_z : z2) | a9wpCYS.l844Z(bf7hg.ordinal());
            Object NypfFTf5 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf5 == obj2) {
                NypfFTf5 = new dXFyw(obj3, oeH2scV0n, rqvhd1mq, j, bf7hg, 3);
                a9wpCYS.IlzY9q(NypfFTf5);
            }
            EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf5, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new GvrTTi7(oeH2scV0n, j, rqvhd1mq, trrdpay, i5TUgJER, i);
        }
    }

    public static void NypfFTf(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static final void Nz1TwXGk(P5zpAoD p5zpAoD, String str, PoseTrack_I5TUgJER i5TUgJER) {
        P5zpAoD.CaRhJh1(p5zpAoD, str, new KdoVZ(1), i5TUgJER);
    }

    public static final void O6GpiiET(INj0gv iNj0gv, clnTCv2M clntcv2m, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        iNj0gv.getClass();
        long j = iNj0gv.UgSSdblux;
        clntcv2m.getClass();
        a9wpCYS2.tGbU5au(-1791015738);
        int i2 = i | (a9wpCYS2.ADIKda(iNj0gv) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(clntcv2m) ? 32 : 16);
        byte Ads_b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 54);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, ag92vGOx1);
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
            boolean Ads_z = iNj0gv.ul9uLJUM;
            if (Ads_z && j > 0) {
                a9wpCYS2.rinpGNjq6(1713257267);
                xxxBs8 wDcZsq = EffectDef_SzY3wFc.wDcZsq(K1RHrz.wZgCypW(ag92vGOx1, 5.0f));
                long j2 = XcKdE5p6S.vnhhF08tq;
                wu3fxQOM.f6rOkeW(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(wDcZsq, j2, EffectDef_vg0.l844Z), a9wpCYS2, 6);
                long j3 = (j + 50) / 100;
                PoseTrack_SOH0xex.whjgU(clntcv2m.aAVitH((j3 / 10) + "." + (j3 % 10)), null, j2, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else if (!Ads_z || iNj0gv.pCMOplmOO.ul9uLJUM.isEmpty()) {
                a9wpCYS2.rinpGNjq6(-360357896);
                PoseTrack_SOH0xex.whjgU(clntcv2m.osynhCxY(), null, XcKdE5p6S.vnhhF08tq, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(1713540731);
                long j4 = XcKdE5p6S.vnhhF08tq;
                PoseTrack_SOH0xex.whjgU("ƒx", null, j4, EffectDef_swMCD5Wa.kYyJL6z(11), new guTeYB(1), ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597830, 0, 262026);
                PoseTrack_SOH0xex.whjgU(clntcv2m.kNDuw(), null, j4, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_aKkBB3WU(iNj0gv, clntcv2m, i, 8);
        }
    }

    public static final void QVd7WzeM(String str, final String str2, final String str3, final z55NQeg z55nqeg, final dLG4I dlg4i, final OeH2scV0n oeH2scV0n, final String str4, final List list, dLG4I dlg4i2, final xxxBs8 xxxbs8, final HZG6iE9 hZG6iE9, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        String str5;
        dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS2;
        String str6;
        boolean Ads_z;
        dLG4I dlg4i4;
        PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
        str3.getClass();
        dlg4i.getClass();
        oeH2scV0n.getClass();
        list.getClass();
        dlg4i2.getClass();
        a9wpCYS3.tGbU5au(996914135);
        int i2 = i | (a9wpCYS3.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS3.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS3.HFMOOd6dn(str3) ? 256 : Token.CATCH) | (a9wpCYS3.HFMOOd6dn(z55nqeg) ? 2048 : 1024) | (a9wpCYS3.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS3.HFMOOd6dn(str4) ? 1048576 : 524288) | (a9wpCYS3.ADIKda(list) ? 8388608 : 4194304) | (a9wpCYS3.ADIKda(dlg4i2) ? 67108864 : 33554432) | (a9wpCYS3.HFMOOd6dn(xxxbs8) ? 536870912 : 268435456);
        if (a9wpCYS3.EdgpIq(i2 & 1, ((i2 & 306783379) == 306783378 && ((a9wpCYS3.ADIKda(hZG6iE9) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            String ETXmI2 = v9PYFr2V.ETXmI(str, "/", str2);
            if (z55nqeg == null || (str6 = z55nqeg.f6rOkeW) == null) {
                str6 = "";
            }
            boolean z2 = z55nqeg != null ? z55nqeg.whjgU : true;
            int ETXmI3 = EffectDef_Vc02bE4.ETXmI(str2);
            Boolean bool = (Boolean) tDnLZ.f6rOkeW.getValue();
            boolean booleanValue = bool.booleanValue();
            boolean HFMOOd6dn2 = a9wpCYS3.HFMOOd6dn(ETXmI2);
            Object NypfFTf = a9wpCYS3.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                if (!booleanValue) {
                    GUl4V DeqBrqJkz = EffectDef_Vc02bE4.DeqBrqJkz(str6);
                    if (DeqBrqJkz == null || DeqBrqJkz.f6rOkeW != ETXmI3) {
                        DeqBrqJkz = null;
                    }
                    if (DeqBrqJkz == null) {
                        Ads_z = false;
                        NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                        a9wpCYS3.IlzY9q(NypfFTf);
                    }
                }
                Ads_z = true;
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                a9wpCYS3.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            boolean pCMOplmOO2 = a9wpCYS3.pCMOplmOO(booleanValue) | a9wpCYS3.HFMOOd6dn(bcoboemnl);
            Object NypfFTf2 = a9wpCYS3.NypfFTf();
            if (pCMOplmOO2 || NypfFTf2 == obj) {
                NypfFTf2 = new WKaIVV(booleanValue, bcoboemnl, null, 1);
                a9wpCYS3.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS3, (HZG6iE9) NypfFTf2, bool);
            boolean HFMOOd6dn3 = a9wpCYS3.HFMOOd6dn(list) | ((i2 & 14) == 4);
            Object NypfFTf3 = a9wpCYS3.NypfFTf();
            Object obj2 = NypfFTf3;
            if (HFMOOd6dn3 || NypfFTf3 == obj) {
                List<wrznDVW> pKfbhz1 = BVWVeKmIb.pKfbhz1(list, new nfyz2(str, 2));
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
                for (wrznDVW wrzndvw : pKfbhz1) {
                    arrayList.add(new Fqod6(wrzndvw.f6rOkeW, pE6DD.ul9uLJUM(wrzndvw)));
                }
                a9wpCYS3.IlzY9q(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS3.rinpGNjq6(-628305185);
                int i3 = i2 & 57344;
                boolean pCMOplmOO3 = a9wpCYS3.pCMOplmOO(z2) | (i3 == 16384);
                Object NypfFTf4 = a9wpCYS3.NypfFTf();
                if (pCMOplmOO3 || NypfFTf4 == obj) {
                    NypfFTf4 = new qJNJ3uPxw(0, dlg4i, z2);
                    a9wpCYS3.IlzY9q(NypfFTf4);
                }
                dLG4I dlg4i5 = (dLG4I) ((igZqu) NypfFTf4);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    wrznDVW wrzndvw2 = (wrznDVW) it.next();
                    arrayList2.add(new Fqod6(wrzndvw2.f6rOkeW, pE6DD.ul9uLJUM(wrzndvw2)));
                }
                boolean HFMOOd6dn4 = a9wpCYS3.HFMOOd6dn(bcoboemnl);
                Object NypfFTf5 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn4 || NypfFTf5 == obj) {
                    NypfFTf5 = new c6RPsOJ(bcoboemnl, 22);
                    a9wpCYS3.IlzY9q(NypfFTf5);
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf5;
                boolean pCMOplmOO4 = (i3 == 16384) | a9wpCYS3.pCMOplmOO(z2) | a9wpCYS3.HFMOOd6dn(str6) | a9wpCYS3.HFMOOd6dn(bcoboemnl);
                Object NypfFTf6 = a9wpCYS3.NypfFTf();
                if (pCMOplmOO4 || NypfFTf6 == obj) {
                    NypfFTf6 = new NndLk2(str6, dlg4i, z2, bcoboemnl);
                    a9wpCYS3.IlzY9q(NypfFTf6);
                }
                int i4 = i2 >> 3;
                EffectDef_s4.yzolvGg(ETXmI2, str3, str2, str6, dlg4i5, str, arrayList2, dlg4i2, str4, oeH2scV0n2, (OeH2scV0n) NypfFTf6, oeH2scV0n, xxxbs8, a9wpCYS3, (i4 & 29360128) | (i4 & Token.DOT) | ((i2 << 3) & 896) | ((i2 << 15) & 458752) | ((i2 << 6) & 234881024), ((i2 >> 21) & 896) | 48);
                dlg4i3 = dlg4i2;
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS3;
                str5 = str;
                a9wpCYS4.VqSO4Lt(false);
                a9wpCYS2 = a9wpCYS4;
            } else {
                str5 = str;
                String str7 = str6;
                dlg4i3 = dlg4i2;
                a9wpCYS3.rinpGNjq6(-627651178);
                list2.getClass();
                dlg4i3.getClass();
                PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq();
                bwRocq.ADIKda = str5;
                bwRocq.AAWjF6fH = list2;
                bwRocq.QVd7WzeM = dlg4i3;
                bwRocq.ETXmI = hZG6iE9;
                int i5 = i2 & 57344;
                boolean pCMOplmOO5 = (i5 == 16384) | a9wpCYS3.pCMOplmOO(z2);
                Object NypfFTf7 = a9wpCYS3.NypfFTf();
                if (pCMOplmOO5 || NypfFTf7 == obj) {
                    dlg4i4 = dlg4i;
                    NypfFTf7 = new qJNJ3uPxw(1, dlg4i4, z2);
                    a9wpCYS3.IlzY9q(NypfFTf7);
                } else {
                    dlg4i4 = dlg4i;
                }
                dLG4I dlg4i6 = (dLG4I) ((igZqu) NypfFTf7);
                boolean z3 = ((i2 & 7168) == 2048) | (i5 == 16384);
                Object NypfFTf8 = a9wpCYS3.NypfFTf();
                if (z3 || NypfFTf8 == obj) {
                    NypfFTf8 = new Graphics_LOUczobE(z55nqeg, 13, dlg4i4);
                    a9wpCYS3.IlzY9q(NypfFTf8);
                }
                dLG4I dlg4i7 = (dLG4I) NypfFTf8;
                boolean HFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(bcoboemnl);
                Object NypfFTf9 = a9wpCYS3.NypfFTf();
                if (HFMOOd6dn5 || NypfFTf9 == obj) {
                    NypfFTf9 = new c6RPsOJ(bcoboemnl, 23);
                    a9wpCYS3.IlzY9q(NypfFTf9);
                }
                PoseTrack_XMgOicf.ezDzCv6(str3, str7, dlg4i6, z2, dlg4i7, oeH2scV0n, xxxbs8, str4, (OeH2scV0n) NypfFTf9, bwRocq, a9wpCYS3, ((i2 >> 6) & 14) | 196608 | ((i2 >> 9) & 3670016) | ((i2 << 3) & 29360128));
                a9wpCYS3.VqSO4Lt(false);
                a9wpCYS2 = a9wpCYS3;
            }
        } else {
            str5 = str;
            dlg4i3 = dlg4i2;
            a9wpCYS3.VIhQS3();
            a9wpCYS2 = a9wpCYS3;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final String str8 = str5;
            final dLG4I dlg4i8 = dlg4i3;
            v1apS.ul9uLJUM = new HZG6iE9(str8, str2, str3, z55nqeg, dlg4i, oeH2scV0n, str4, list, dlg4i8, xxxbs8, hZG6iE9, i) { // from class: eW5VDW9U
                public final /* synthetic */ String AAWjF6fH;
                public final /* synthetic */ String ADIKda;
                public final /* synthetic */ z55NQeg ETXmI;
                public final /* synthetic */ List K9OlLG;
                public final /* synthetic */ OeH2scV0n LyrUgTu;
                public final /* synthetic */ String QVd7WzeM;
                public final /* synthetic */ dLG4I VqSO4Lt;
                public final /* synthetic */ xxxBs8 qLct9R1Ik;
                public final /* synthetic */ HZG6iE9 rj2oTU;
                public final /* synthetic */ String wZgCypW;
                public final /* synthetic */ dLG4I yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(196609);
                    EffectDef_yk.QVd7WzeM(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final long UgSSdblux(float f, boolean Ads_z, boolean z2) {
        return (((Ads_z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final String UhKhm3qDn() {
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        return uuid;
    }

    public static final Shader.TileMode VIhQS3(int i) {
        Shader.TileMode tileMode;
        if (i == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i == 3 && Build.VERSION.SDK_INT >= 31) {
            tileMode = Shader.TileMode.DECAL;
            return tileMode;
        }
        return Shader.TileMode.CLAMP;
    }

    public static final void VqSO4Lt(String str, String str2, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        str.getClass();
        str2.getClass();
        oeH2scV0n.getClass();
        oeH2scV0n2.getClass();
        a9wpCYS.tGbU5au(-2016991729);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.ADIKda(oeH2scV0n2) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            qLct9R1Ik(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-534915979, new AV32p(str, str2, oeH2scV0n, oeH2scV0n2), a9wpCYS), a9wpCYS, 54);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new AV32p(str, str2, oeH2scV0n, oeH2scV0n2, i);
        }
    }

    public static final List YjE2wtb2(prLbgvk prlbgvk, YUeN5ejVD yUeN5ejVD, UI_UCRH6ME ucrh6me) {
        yLL1s yll1s;
        vu2EyTO vu2eyto = (vu2EyTO) ucrh6me.AAWjF6fH;
        if (!(vu2eyto.QVd7WzeM != 0) && yUeN5ejVD.ADIKda.isEmpty()) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList();
        if (((vu2EyTO) ucrh6me.AAWjF6fH).QVd7WzeM != 0) {
            int i = vu2eyto.QVd7WzeM;
            if (i == 0) {
                MLInfer_w0AmcI.rGxYDgGQl("MutableVector Net_is empty.");
                return null;
            }
            Object[] objArr = vu2eyto.ADIKda;
            int i2 = ((G8BXUPk) objArr[0]).f6rOkeW;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = ((G8BXUPk) objArr[i3]).f6rOkeW;
                if (i4 < i2) {
                    i2 = i4;
                }
            }
            if (i2 < 0) {
                DpV6Uo.f6rOkeW("negative minIndex");
            }
            int i5 = vu2eyto.QVd7WzeM;
            if (i5 == 0) {
                MLInfer_w0AmcI.rGxYDgGQl("MutableVector Net_is empty.");
                return null;
            }
            Object[] objArr2 = vu2eyto.ADIKda;
            int i6 = ((G8BXUPk) objArr2[0]).whjgU;
            for (int i7 = 0; i7 < i5; i7++) {
                int Ads_i8 = ((G8BXUPk) objArr2[i7]).whjgU;
                if (Ads_i8 > i6) {
                    i6 = Ads_i8;
                }
            }
            yll1s = new yLL1s(i2, Math.min(i6, prlbgvk.f6rOkeW() - 1), 1);
        } else {
            yll1s = yLL1s.ETXmI;
        }
        int size = yUeN5ejVD.ADIKda.size();
        for (int UI_i9 = 0; UI_i9 < size; UI_i9++) {
            PoseTrack_Zfyyh2riz zfyyh2riz = (PoseTrack_Zfyyh2riz) yUeN5ejVD.get(UI_i9);
            int v1apS = EffectDef_uz.v1apS(zfyyh2riz.ezDzCv6, prlbgvk, zfyyh2riz.f6rOkeW);
            int i10 = yll1s.ADIKda;
            if ((v1apS > yll1s.AAWjF6fH || i10 > v1apS) && v1apS >= 0 && v1apS < prlbgvk.f6rOkeW()) {
                arrayList.add(Integer.valueOf(v1apS));
            }
        }
        int i11 = yll1s.ADIKda;
        int i12 = yll1s.AAWjF6fH;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    public static final int efpUr(HashMap hashMap, ArrayList arrayList, DataModel_EyVXRY eyVXRY, Set set, int i, int i2) {
        long rDKpR1 = rDKpR1(i, i2);
        Long valueOf = Long.valueOf(rDKpR1);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            bLo1z0 blo1z0 = ((MU5A3q3) arrayList.get(i)).f6rOkeW;
            bLo1z0 blo1z02 = ((MU5A3q3) arrayList.get(i2)).f6rOkeW;
            int size = arrayList.size();
            arrayList.add(new MU5A3q3(bLo1z0.f6rOkeW(blo1z0, blo1z0.f6rOkeW.ul9uLJUM(blo1z02.f6rOkeW).l844Z(0.5f), null, null, TimelineKeyframeEngine.ezDzCv6, (blo1z0.l844Z + blo1z02.l844Z) * 0.5f, 0.5f * (blo1z0.UgSSdblux + blo1z02.UgSSdblux), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 16334), ((Set) eyVXRY.ADIKda).contains(Long.valueOf(rDKpR1))));
            if (((Set) eyVXRY.ADIKda).contains(Long.valueOf(rDKpR1))) {
                set.remove(Long.valueOf(rDKpR1));
                set.add(Long.valueOf(rDKpR1(i, size)));
                set.add(Long.valueOf(rDKpR1(size, i2)));
            }
            obj = Integer.valueOf(size);
            hashMap.put(valueOf, obj);
        }
        return ((Number) obj).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ezDzCv6(int i, PoseTrack_A9wpCYS a9wpCYS, final dLG4I dlg4i, String str, String str2, boolean Ads_z) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        boolean z2 = Ads_z;
        a9wpCYS2.tGbU5au(442911284);
        int i2 = 2048;
        int i3 = i | (a9wpCYS2.pCMOplmOO(z2) ? 4 : 2) | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS2.HFMOOd6dn(str2) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i) ? 2048 : 1024);
        boolean z3 = false;
        Object[] objArr = 0;
        boolean Ads_z4 = true;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            xCKivj xckivj = new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, objArr == true ? 1 : 0));
            float f = 1.0f;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(xckivj, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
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
            a9wpCYS2.rinpGNjq6(-1753477549);
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(Boolean.FALSE, str), new DataModel_yluye(Boolean.TRUE, str2))) {
                final boolean booleanValue = ((Boolean) yluyeVar.ADIKda).booleanValue();
                String str3 = (String) yluyeVar.AAWjF6fH;
                final boolean z5 = booleanValue == z2 ? Ads_z4 : z3;
                xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(new LayoutWeightElement(f, Ads_z4), 30.0f), z5 ? FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.18f) : XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
                boolean pCMOplmOO2 = a9wpCYS2.pCMOplmOO(z5) | ((i3 & 7168) == i2 ? Ads_z4 : z3) | a9wpCYS2.pCMOplmOO(booleanValue);
                Object NypfFTf = a9wpCYS2.NypfFTf();
                if (pCMOplmOO2 || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new OeH2scV0n() { // from class: SWqjSFLd
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            if (!z5) {
                                dlg4i.invoke(Boolean.valueOf(booleanValue));
                            }
                            return RHta768t.f6rOkeW;
                        }
                    };
                    a9wpCYS2.IlzY9q(NypfFTf);
                }
                xxxBs8 HFMOOd6dn2 = androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15);
                BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, z3);
                int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, HFMOOd6dn2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR52);
                } else {
                    a9wpCYS2.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                    v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi2);
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH2);
                PoseTrack_SOH0xex.whjgU(str3, null, z5 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597440, 0, 262058);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                z2 = Ads_z;
                Ads_z4 = true;
                f = f;
                i3 = i3;
                i2 = 2048;
                z3 = false;
            }
            a9wpCYS2.VqSO4Lt(z3);
            a9wpCYS2.VqSO4Lt(Ads_z4);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new YMl85qf(Ads_z, str, str2, dlg4i, i);
        }
    }

    public static final void f6rOkeW(NcFkgVSma ncFkgVSma, Object obj, dLG4I dlg4i, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object obj2;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        bcOBOeMNL bcoboemnl;
        String rGxYDgGQl;
        NcFkgVSma ncFkgVSma2 = ncFkgVSma;
        pn7NluK0v pn7nluk0v = EffectDef_kpF3wsvz.f6rOkeW;
        Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
        a9wpCYS.tGbU5au(-134148986);
        int i2 = i | (a9wpCYS.ADIKda(ncFkgVSma2) ? 4 : 2) | (a9wpCYS.ADIKda(obj) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024) | (a9wpCYS.UgSSdblux(1L) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
            xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 32.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, pCMOplmOO2);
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
            PoseTrack_B4nhmkOZi b4nhmkOZi2 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi2);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(clntcv2m.l1c2FP(), new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262056);
            boolean Ads_z = ncFkgVSma2.whjgU;
            ArrayList arrayList = (ArrayList) ncFkgVSma2.ul9uLJUM;
            androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(Ads_z, (UI_vCrHxP) ncFkgVSma2.ezDzCv6, K1RHrz.pCMOplmOO(ag92vGOx1, 24.0f), false, PoseTrack_HQZUzW.K9OlLG(ThemeColorManager.getOnAccentComposeColor(), XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.nxY6Wnl, XcKdE5p6S.qLct9R1Ik, 0L, a9wpCYS, 65484), a9wpCYS, 384, 88);
            a9wpCYS.VqSO4Lt(true);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf;
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i3);
                i3++;
                if (EffectDef_kpF3wsvz.efpUr(((Iobgjo) obj2).f6rOkeW, (String) ncFkgVSma2.f6rOkeW)) {
                    break;
                }
            }
            Iobgjo iobgjo = (Iobgjo) obj2;
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
            wf0ukyY f6rOkeW3 = CLSlJ9DB.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS, 48);
            int hashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS.tbvUv();
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi3 = aeKBw8qF.UgSSdblux;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, f6rOkeW3);
            PoseTrack_B4nhmkOZi b4nhmkOZi4 = aeKBw8qF.l844Z;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi5 = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode2))) {
                v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS, hashCode2, b4nhmkOZi5);
            }
            PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.ul9uLJUM;
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH2);
            String e2Vg6c = clntcv2m.e2Vg6c();
            long j2 = XcKdE5p6S.nxY6Wnl;
            long kYyJL6z = EffectDef_swMCD5Wa.kYyJL6z(11);
            ZSYDwg6 zSYDwg6 = ZSYDwg6.K9OlLG;
            PoseTrack_SOH0xex.whjgU(e2Vg6c, new LayoutWeightElement(1.0f, true), j2, kYyJL6z, null, zSYDwg6, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 1597824, 0, 262056);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg3 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH3 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, ag92vGOx1);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg3);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode3))) {
                b4nhmkOZi = b4nhmkOZi5;
                v9PYFr2V.rGxYDgGQl(hashCode3, a9wpCYS, hashCode3, b4nhmkOZi);
            } else {
                b4nhmkOZi = b4nhmkOZi5;
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH3);
            xxxBs8 whjgU2 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(K1RHrz.pCMOplmOO(K1RHrz.O6GpiiET(ag92vGOx1, 120.0f, TimelineKeyframeEngine.ezDzCv6, 2), 30.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                bcoboemnl = bcoboemnl2;
                NypfFTf2 = new br8pDS(bcoboemnl, 4);
                a9wpCYS.IlzY9q(NypfFTf2);
            } else {
                bcoboemnl = bcoboemnl2;
            }
            xxxBs8 K9OlLG = MediaCodec_X5PRUel.K9OlLG(androidx.compose.foundation.MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf2, 15), 10.0f, TimelineKeyframeEngine.ezDzCv6, 2);
            BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.LyrUgTu, false);
            int hashCode4 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg4 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH4 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, K9OlLG);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR52);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi3, ul9uLJUM3);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, yzolvGg4);
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode4))) {
                v9PYFr2V.rGxYDgGQl(hashCode4, a9wpCYS, hashCode4, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, b4nhmkOZi6, hnbcH4);
            if (iobgjo == null || (rGxYDgGQl = iobgjo.whjgU) == null) {
                rGxYDgGQl = clntcv2m.rGxYDgGQl();
            }
            bcOBOeMNL bcoboemnl3 = bcoboemnl;
            PoseTrack_SOH0xex.whjgU(rGxYDgGQl, null, iobgjo != null ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), null, zSYDwg6, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, 1597440, 24576, 245674);
            PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            boolean booleanValue = ((Boolean) bcoboemnl3.getValue()).booleanValue();
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new br8pDS(bcoboemnl3, 5);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            ncFkgVSma2 = ncFkgVSma;
            Timeline_xc1.ul9uLJUM(booleanValue, (OeH2scV0n) NypfFTf3, arrayList, (String) ncFkgVSma2.f6rOkeW, (f1nT5) ncFkgVSma2.l844Z, null, a9wpCYS2, 48, 32);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
            Integer num = (Integer) ncFkgVSma2.UgSSdblux;
            if (num == null) {
                a9wpCYS2.rinpGNjq6(-2110366105);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(-2110366104);
                PoseTrack_SOH0xex.whjgU(clntcv2m.kZeqQfM(num.intValue()), null, XcKdE5p6S.udFZ2CUi, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            EffectDef_rFNUJbAal.ul9uLJUM((List) ncFkgVSma2.HFMOOd6dn, obj, dlg4i, j, 1L, null, 0, null, a9wpCYS2, i2 & 65520, 224);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new GFKaCYw(ncFkgVSma2, obj, dlg4i, j, i);
        }
    }

    public static final void j8bBm6Bc(P5zpAoD p5zpAoD, String str, List list, dLG4I dlg4i) {
        p5zpAoD.rinpGNjq6(list.size(), new XEMW9VXbz(new kBLQA7O(str, 10), 5, list), new FywltTJoz(list, 4), new PoseTrack_I5TUgJER(new WW8flNW(0, dlg4i, list), true, -1117249557));
    }

    public static final PKZt48 jFnKp() {
        PKZt48 pKZt48 = pCMOplmOO;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Circle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new bLzE5q(12.0f, 2.0f));
        arrayList.add(new MTla2sKeD(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f));
        arrayList.add(new cnpAqWaz(4.47f, 10.0f, 10.0f, 10.0f));
        arrayList.add(new cnpAqWaz(10.0f, -4.47f, 10.0f, -10.0f));
        arrayList.add(new k11uA(17.53f, 2.0f, 12.0f, 2.0f));
        arrayList.add(t9lJdj.ezDzCv6);
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, arrayList, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        pCMOplmOO = whjgU2;
        return whjgU2;
    }

    public static final H2ruV kYyJL6z(float[] fArr, H2ruV h2ruV) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || Math.abs(f3) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f4 = fArr[4];
        float f5 = fArr[5];
        float f6 = fArr[6];
        if (Math.abs(f4) > Float.MAX_VALUE || Math.abs(f5) > Float.MAX_VALUE || Math.abs(f6) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float UI_f7 = fArr[8];
        float f8 = fArr[9];
        float Ads_f9 = fArr[10];
        if (Math.abs(UI_f7) > Float.MAX_VALUE || Math.abs(f8) > Float.MAX_VALUE || Math.abs(Ads_f9) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f10 = (f5 * Ads_f9) - (f6 * f8);
        float f11 = (f6 * UI_f7) - (f4 * Ads_f9);
        float f12 = (f4 * f8) - (f5 * UI_f7);
        if (Math.abs(f10) > Float.MAX_VALUE || Math.abs(f11) > Float.MAX_VALUE || Math.abs(f12) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f13 = h2ruV.f6rOkeW;
        H2ruV h2ruV2 = new H2ruV(f10 * f13, f11 * f13, f12 * f13);
        float f14 = (f8 * f3) - (Ads_f9 * f2);
        float f15 = (Ads_f9 * f) - (UI_f7 * f3);
        float f16 = (UI_f7 * f2) - (f8 * f);
        if (Math.abs(f14) > Float.MAX_VALUE || Math.abs(f15) > Float.MAX_VALUE || Math.abs(f16) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f17 = h2ruV.whjgU;
        H2ruV ul9uLJUM2 = h2ruV2.ul9uLJUM(new H2ruV(f14 * f17, f15 * f17, f16 * f17));
        float f18 = (f2 * f6) - (f3 * f5);
        float f19 = (f3 * f4) - (f6 * f);
        float f20 = (f * f5) - (f2 * f4);
        if (Math.abs(f18) > Float.MAX_VALUE || Math.abs(f19) > Float.MAX_VALUE || Math.abs(f20) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Nonfinite model vector");
            return null;
        }
        float f21 = h2ruV.ezDzCv6;
        return ul9uLJUM2.ul9uLJUM(new H2ruV(f18 * f21, f19 * f21, f20 * f21)).l844Z(1.0f / Timeline_t78RT.VqSO4Lt(fArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(String str, boolean Ads_z, boolean z2, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        boolean z3;
        int i3;
        boolean Ads_z4;
        d1j8kzvbl v1apS;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-85382744);
        int i4 = (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            z3 = z2;
            i4 |= a9wpCYS2.pCMOplmOO(z3) ? 256 : Token.CATCH;
            i3 = i4 | (!a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (!a9wpCYS2.ADIKda(oeH2scV0n2) ? 16384 : 8192);
            if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
                a9wpCYS2.VIhQS3();
                Ads_z4 = z3;
            } else {
                boolean z5 = i5 == 0 ? z3 : false;
                clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx1, 1.0f);
                wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.whjgU, DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS2, 6);
                int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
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
                boolean z6 = z5;
                EffectDef_q6Jrxn.yzolvGg(oeH2scV0n, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-1609332599, new PoseTrack_X6DnFSA29(11, clntcv2m), a9wpCYS2), a9wpCYS2, ((i3 >> 9) & 14) | 805306368, 510);
                a9wpCYS2 = a9wpCYS2;
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, K1RHrz.rj2oTU(ag92vGOx1, 4.0f));
                EffectDef_q6Jrxn.yzolvGg(oeH2scV0n2, null, Ads_z, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-943280320, new y9j8jZK(str, Ads_z, z6), a9wpCYS2), a9wpCYS2, ((i3 >> 12) & 14) | 805306368 | ((i3 << 3) & 896), 506);
                a9wpCYS2.VqSO4Lt(true);
                Ads_z4 = z6;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new PoseTrack_o95rx(str, Ads_z, Ads_z4, oeH2scV0n, oeH2scV0n2, i, i2);
                return;
            }
            return;
        }
        z3 = z2;
        i3 = i4 | (!a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (!a9wpCYS2.ADIKda(oeH2scV0n2) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) == 9362)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static void lfEweIeJ(double[] dArr, int i, double[] dArr2, int[] iArr, double[] dArr3) {
        double d;
        double d2;
        iArr[0] = 0;
        dArr3[0] = -1.0E20d;
        int i2 = 1;
        dArr3[1] = 1.0E20d;
        int i3 = 0;
        while (i2 < i) {
            while (true) {
                int i4 = iArr[i3];
                double d3 = i2;
                double d4 = i4;
                d = (((d3 * d3) + dArr[i2]) - ((d4 * d4) + dArr[i4])) / ((i2 - i4) * 2.0d);
                d2 = dArr3[i3];
                if (d > d2 || i3 <= 0) {
                    break;
                } else {
                    i3--;
                }
            }
            if (d <= d2) {
                d = d2;
            }
            int i5 = i3 + 1;
            iArr[i5] = i2;
            dArr3[i5] = d;
            dArr3[i3 + 2] = 1.0E20d;
            i2++;
            i3 = i5;
        }
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            while (true) {
                int Ads_i8 = i6 + 1;
                if (dArr3[Ads_i8] >= i7) {
                    break;
                } else {
                    i6 = Ads_i8;
                }
            }
            int UI_i9 = iArr[i6];
            double d5 = i7 - UI_i9;
            double d6 = (d5 * d5) + dArr[UI_i9];
            if (d6 >= 1.0E20d) {
                d6 = 1.0E20d;
            }
            dArr2[i7] = d6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e1  */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.Ads_io.ByteArrayOutputStream, java.Ads_io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v25, types: [int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.Ads_io.FileInputStream, java.Ads_io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void nRQYckxJL(Context context, dSta2FfV2 dsta2ffv2, e5Ajv e5ajv, boolean Ads_z) {
        boolean z2;
        ?? r7;
        PVgTG89K[] pVgTG89KArr;
        PVgTG89K[] pVgTG89KArr2;
        PVgTG89K[] pVgTG89KArr3;
        byte[] bArr;
        boolean z3;
        boolean Ads_z4;
        Throwable th;
        Throwable th2;
        boolean z5;
        boolean z6;
        ?? r72;
        boolean z7;
        NcFkgVSma ncFkgVSma;
        String str;
        String str2;
        FileInputStream yzolvGg;
        boolean z8;
        boolean z9;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!Ads_z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z9 = readLong == packageInfo.lastUpdateTime;
                            if (z9) {
                                e5ajv.ADIKda(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z9) {
                        context.getPackageName();
                        n4dzo.ezDzCv6(context, false);
                        return;
                    }
                }
                z9 = false;
                if (z9) {
                }
            }
            context.getPackageName();
            byte[] bArr2 = EffectDef_lr.l844Z;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            NcFkgVSma ncFkgVSma2 = new NcFkgVSma(assets, dsta2ffv2, e5ajv, name, file2);
            byte[] bArr3 = (byte[]) ncFkgVSma2.ul9uLJUM;
            if (bArr3 != null) {
                if (file2.exists()) {
                    if (!file2.canWrite()) {
                        ncFkgVSma2.K9OlLG(4, null);
                    }
                    ncFkgVSma2.whjgU = true;
                    try {
                        try {
                            r7 = ncFkgVSma2.yzolvGg(assets, "dexopt/baseline.prof");
                        } catch (FileNotFoundException e) {
                            e5ajv.ADIKda(6, e);
                            r7 = 0;
                            if (r7 != 0) {
                            }
                            pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                            if (pVgTG89KArr2 != null) {
                            }
                            e5Ajv e5ajv2 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                            pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                            byte[] bArr4 = (byte[]) ncFkgVSma2.ul9uLJUM;
                            boolean z10 = r7;
                            z10 = r7;
                            if (pVgTG89KArr3 != null) {
                            }
                            bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                            if (bArr != null) {
                            }
                            if (Ads_z4) {
                            }
                            z6 = Ads_z4;
                            z8 = z5;
                            n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                        } catch (IOException e2) {
                            e5ajv.ADIKda(7, e2);
                            r7 = 0;
                            if (r7 != 0) {
                            }
                            pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                            if (pVgTG89KArr2 != null) {
                            }
                            e5Ajv e5ajv22 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                            pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                            byte[] bArr42 = (byte[]) ncFkgVSma2.ul9uLJUM;
                            boolean z102 = r7;
                            z102 = r7;
                            if (pVgTG89KArr3 != null) {
                            }
                            bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                            if (bArr != null) {
                            }
                            if (Ads_z4) {
                            }
                            z6 = Ads_z4;
                            z8 = z5;
                            n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                        }
                        if (r7 != 0) {
                            try {
                            } catch (IOException e3) {
                                e5ajv.ADIKda(7, e3);
                                try {
                                    r7.close();
                                } catch (IOException e4) {
                                    e5ajv.ADIKda(7, e4);
                                }
                                pVgTG89KArr = null;
                                ncFkgVSma2.UgSSdblux = pVgTG89KArr;
                                pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                                if (pVgTG89KArr2 != null) {
                                }
                                e5Ajv e5ajv222 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                                pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                                byte[] bArr422 = (byte[]) ncFkgVSma2.ul9uLJUM;
                                boolean z1022 = r7;
                                z1022 = r7;
                                if (pVgTG89KArr3 != null) {
                                }
                                bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                                if (bArr != null) {
                                }
                                if (Ads_z4) {
                                }
                                z6 = Ads_z4;
                                z8 = z5;
                                n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                            } catch (IllegalStateException e5) {
                                e5ajv.ADIKda(8, e5);
                                r7.close();
                                pVgTG89KArr = null;
                                ncFkgVSma2.UgSSdblux = pVgTG89KArr;
                                pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                                if (pVgTG89KArr2 != null) {
                                }
                                e5Ajv e5ajv2222 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                                pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                                byte[] bArr4222 = (byte[]) ncFkgVSma2.ul9uLJUM;
                                boolean z10222 = r7;
                                z10222 = r7;
                                if (pVgTG89KArr3 != null) {
                                }
                                bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                                if (bArr != null) {
                                }
                                if (Ads_z4) {
                                }
                                z6 = Ads_z4;
                                z8 = z5;
                                n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                            }
                            if (!Arrays.equals(bArr2, EffectDef_b22.jFnKp(r7, 4))) {
                                throw new IllegalStateException("Invalid magic");
                            }
                            pVgTG89KArr = EffectDef_lr.BeCsUfuE(r7, EffectDef_b22.jFnKp(r7, 4), (String) ncFkgVSma2.f6rOkeW);
                            try {
                                r7.close();
                            } catch (IOException PoseTrack_e6) {
                                e5ajv.ADIKda(7, PoseTrack_e6);
                            }
                            ncFkgVSma2.UgSSdblux = pVgTG89KArr;
                        }
                        pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                        if (pVgTG89KArr2 != null && (r7 = Build.VERSION.SDK_INT) >= 31) {
                            try {
                                str2 = "dexopt/baseline.profm";
                                yzolvGg = ncFkgVSma2.yzolvGg(assets, "dexopt/baseline.profm");
                                str = str2;
                            } catch (FileNotFoundException e7) {
                                e5ajv.ADIKda(9, e7);
                                str = r7;
                            } catch (IOException e8) {
                                e5ajv.ADIKda(7, e8);
                                str = r7;
                            } catch (IllegalStateException e9) {
                                ncFkgVSma2.UgSSdblux = null;
                                e5ajv.ADIKda(8, e9);
                                str = r7;
                            }
                            if (yzolvGg == null) {
                                try {
                                    if (!Arrays.equals(EffectDef_lr.UgSSdblux, EffectDef_b22.jFnKp(yzolvGg, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] jFnKp = EffectDef_b22.jFnKp(yzolvGg, 4);
                                    ncFkgVSma2.UgSSdblux = EffectDef_lr.j8bBm6Bc(yzolvGg, jFnKp, bArr3, pVgTG89KArr2);
                                    yzolvGg.close();
                                    ncFkgVSma = ncFkgVSma2;
                                    r7 = jFnKp;
                                    if (ncFkgVSma != null) {
                                        ncFkgVSma2 = ncFkgVSma;
                                    }
                                } finally {
                                }
                            } else {
                                if (yzolvGg != null) {
                                    yzolvGg.close();
                                    str = str2;
                                }
                                ncFkgVSma = null;
                                r7 = str;
                                if (ncFkgVSma != null) {
                                }
                            }
                        }
                        e5Ajv e5ajv22222 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                        pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                        byte[] bArr42222 = (byte[]) ncFkgVSma2.ul9uLJUM;
                        boolean z102222 = r7;
                        z102222 = r7;
                        if (pVgTG89KArr3 != null && bArr42222 != null) {
                            r72 = ncFkgVSma2.whjgU;
                            if (r72 != 0) {
                                Analytics_xd5R7wH.UgSSdblux("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                r72 = new ByteArrayOutputStream();
                                try {
                                    r72.write(bArr2);
                                    r72.write(bArr42222);
                                } finally {
                                }
                            } catch (IOException e10) {
                                e5ajv22222.ADIKda(7, e10);
                                z7 = r72;
                            } catch (IllegalStateException UI_e11) {
                                e5ajv22222.ADIKda(8, UI_e11);
                                z7 = r72;
                            }
                            if (EffectDef_lr.EdgpIq(r72, bArr42222, pVgTG89KArr3)) {
                                ncFkgVSma2.HFMOOd6dn = r72.toByteArray();
                                r72.close();
                                z7 = r72;
                                ncFkgVSma2.UgSSdblux = null;
                                z102222 = z7;
                            } else {
                                e5ajv22222.ADIKda(5, null);
                                ncFkgVSma2.UgSSdblux = null;
                                r72.close();
                                z102222 = r72;
                            }
                        }
                        bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                        if (bArr != null) {
                            Ads_z4 = false;
                            z5 = true;
                        } else {
                            try {
                                if (!ncFkgVSma2.whjgU) {
                                    Analytics_xd5R7wH.UgSSdblux("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                        try {
                                            try {
                                                FileOutputStream fileOutputStream = new FileOutputStream((File) ncFkgVSma2.l844Z);
                                                try {
                                                    try {
                                                        FileChannel channel = fileOutputStream.getChannel();
                                                        try {
                                                            FileLock tryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (tryLock != null) {
                                                                        try {
                                                                            if (tryLock.isValid()) {
                                                                                byte[] bArr5 = new byte[512];
                                                                                while (true) {
                                                                                    int read = byteArrayInputStream.read(bArr5);
                                                                                    if (read <= 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr5, 0, read);
                                                                                    }
                                                                                }
                                                                                z5 = true;
                                                                                ncFkgVSma2.K9OlLG(1, null);
                                                                                tryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                ncFkgVSma2.HFMOOd6dn = null;
                                                                                ncFkgVSma2.UgSSdblux = null;
                                                                                Ads_z4 = true;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Throwable th4 = th;
                                                                            if (tryLock == null) {
                                                                                throw th4;
                                                                            }
                                                                            try {
                                                                                tryLock.close();
                                                                                throw th4;
                                                                            } catch (Throwable th5) {
                                                                                th4.addSuppressed(th5);
                                                                                throw th4;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th6) {
                                                                    th = th6;
                                                                    Throwable th7 = th;
                                                                    if (channel == null) {
                                                                        throw th7;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th7;
                                                                    } catch (Throwable th8) {
                                                                        th7.addSuppressed(th8);
                                                                        throw th7;
                                                                    }
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th12) {
                                                            th2.addSuppressed(th12);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th15) {
                                                    th.addSuppressed(th15);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        ncFkgVSma2.K9OlLG(6, e);
                                        z3 = z102222;
                                        Ads_z4 = false;
                                        z5 = z3;
                                        if (Ads_z4) {
                                        }
                                        z6 = Ads_z4;
                                        z8 = z5;
                                        n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                                    } catch (IOException e13) {
                                        e = e13;
                                        ncFkgVSma2.K9OlLG(7, e);
                                        z3 = z102222;
                                        Ads_z4 = false;
                                        z5 = z3;
                                        if (Ads_z4) {
                                        }
                                        z6 = Ads_z4;
                                        z8 = z5;
                                        n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    z102222 = true;
                                    ncFkgVSma2.K9OlLG(6, e);
                                    z3 = z102222;
                                    Ads_z4 = false;
                                    z5 = z3;
                                    if (Ads_z4) {
                                    }
                                    z6 = Ads_z4;
                                    z8 = z5;
                                    n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                                } catch (IOException e15) {
                                    e = e15;
                                    z102222 = true;
                                    ncFkgVSma2.K9OlLG(7, e);
                                    z3 = z102222;
                                    Ads_z4 = false;
                                    z5 = z3;
                                    if (Ads_z4) {
                                    }
                                    z6 = Ads_z4;
                                    z8 = z5;
                                    n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
                                }
                            } finally {
                                ncFkgVSma2.HFMOOd6dn = null;
                                ncFkgVSma2.UgSSdblux = null;
                            }
                        }
                        if (Ads_z4) {
                            NypfFTf(packageInfo, filesDir);
                        }
                        z6 = Ads_z4;
                        z8 = z5;
                    } finally {
                    }
                } else {
                    try {
                        if (!file2.createNewFile()) {
                            ncFkgVSma2.K9OlLG(4, null);
                        }
                        ncFkgVSma2.whjgU = true;
                        r7 = ncFkgVSma2.yzolvGg(assets, "dexopt/baseline.prof");
                        if (r7 != 0) {
                        }
                        pVgTG89KArr2 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                        if (pVgTG89KArr2 != null) {
                            str2 = "dexopt/baseline.profm";
                            yzolvGg = ncFkgVSma2.yzolvGg(assets, "dexopt/baseline.profm");
                            str = str2;
                            if (yzolvGg == null) {
                            }
                        }
                        e5Ajv e5ajv222222 = (e5Ajv) ncFkgVSma2.ezDzCv6;
                        pVgTG89KArr3 = (PVgTG89K[]) ncFkgVSma2.UgSSdblux;
                        byte[] bArr422222 = (byte[]) ncFkgVSma2.ul9uLJUM;
                        boolean z1022222 = r7;
                        z1022222 = r7;
                        if (pVgTG89KArr3 != null) {
                            r72 = ncFkgVSma2.whjgU;
                            if (r72 != 0) {
                            }
                        }
                        bArr = (byte[]) ncFkgVSma2.HFMOOd6dn;
                        if (bArr != null) {
                        }
                        if (Ads_z4) {
                        }
                        z6 = Ads_z4;
                        z8 = z5;
                    } catch (IOException unused2) {
                        z2 = true;
                        ncFkgVSma2.K9OlLG(4, null);
                    }
                }
                n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
            }
            ncFkgVSma2.K9OlLG(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z6 = false;
            z8 = z2;
            n4dzo.ezDzCv6(context, (z6 || !Ads_z) ? false : z8);
        } catch (PackageManager.NameNotFoundException e16) {
            e5ajv.ADIKda(7, e16);
            n4dzo.ezDzCv6(context, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0428, code lost:
    
        r8 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x05b3, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x05be, code lost:
    
        r50.f6rOkeW();
        r0 = r8.size();
        r3 = new float[r0];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x05c8, code lost:
    
        if (r4 >= r0) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x05ca, code lost:
    
        r5 = r8.get(r4);
        r5.getClass();
        r5 = (defpackage.MU5A3q3) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x05d5, code lost:
    
        if (r5.whjgU == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x05d7, code lost:
    
        r46 = r0;
        EffectDef_r20 = r3;
        r14 = defpackage.TimelineKeyframeEngine.ezDzCv6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0652, code lost:
    
        EffectDef_r20[r4] = r14;
        r4 = r4 + 1;
        r0 = r46;
        r3 = EffectDef_r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x05df, code lost:
    
        r5 = r5.f6rOkeW;
        UI_r6 = r5.l844Z;
        r5 = r5.UgSSdblux;
        r10 = r2.whjgU;
        r13 = r10;
        UI_r6 = defpackage.EffectDef_p54LN8d.j8bBm6Bc((UI_r6 * r13) - 0.5f, defpackage.TimelineKeyframeEngine.ezDzCv6, r13 - 1.0f);
        r13 = r2.ezDzCv6;
        r14 = r13;
        r5 = defpackage.EffectDef_p54LN8d.j8bBm6Bc((r5 * r14) - 0.5f, defpackage.TimelineKeyframeEngine.ezDzCv6, r14 - 1.0f);
        r14 = (int) UI_r6;
        r15 = (int) r5;
        r46 = r0;
        EffectDef_r20 = r3;
        r0 = java.lang.Math.min(r14 + 1, r10 - 1);
        r3 = java.lang.Math.min(r15 + 1, r13 - 1);
        r13 = r2.f6rOkeW;
        r21 = r15 * r10;
        UI_r6 = UI_r6 - r14;
        r0 = 1.0f - UI_r6;
        r3 = r3 * r10;
        r5 = r5 - r15;
        r0 = (((r13[r3 + r0] * UI_r6) + (r13[r14 + r3] * r0)) * r5) + ((1.0f - r5) * ((r13[r21 + r0] * UI_r6) + (r13[r21 + r14] * r0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x064c, code lost:
    
        if (r47.UgSSdblux == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x064e, code lost:
    
        r14 = 1.0f - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0651, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x065c, code lost:
    
        EffectDef_r20 = r3;
        r0 = new double[r8.size()];
        r1 = new double[r8.size()];
        r2 = new double[r8.size()];
        r3 = defpackage.EffectDef_P7QN3tBz.efpUr(0, r11.length - 1, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0679, code lost:
    
        if (r3 < 0) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x067b, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x067e, code lost:
    
        if ((r4 % 12288) != 0) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0680, code lost:
    
        r50.f6rOkeW();
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0683, code lost:
    
        UI_r6 = r11[r4];
        r10 = r11[r4 + 1];
        r13 = r11[r4 + 2];
        r14 = ((defpackage.MU5A3q3) r8.get(UI_r6)).f6rOkeW.f6rOkeW;
        r15 = ((defpackage.MU5A3q3) r8.get(r10)).f6rOkeW.f6rOkeW;
        r5 = ((defpackage.MU5A3q3) r8.get(r13)).f6rOkeW.f6rOkeW;
        r16 = r0;
        r0 = r15.f6rOkeW;
        r0 = r14.f6rOkeW;
        r21 = r1;
        r15 = r15.whjgU;
        r14 = r14.whjgU;
        r33 = r0 - r0;
        r0 = r15 - r14;
        r15 = EffectDef_r20[r10];
        r23 = EffectDef_r20[UI_r6];
        r35 = r15 - r23;
        r0 = r5.f6rOkeW - r0;
        r14 = r5.whjgU - r14;
        r0 = EffectDef_r20[r13] - r23;
        r5 = new int[]{UI_r6, r10, r13};
        UI_r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x06e5, code lost:
    
        if (UI_r6 >= 3) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x06e7, code lost:
    
        r13 = r5[UI_r6];
        r37 = r14;
        r26 = r35;
        r16[r13] = defpackage.x81uH1X.nccOKIk2y(r35, r37, r0 * r0, r16[r13]);
        r35 = r0;
        r14 = r33;
        r21[r13] = defpackage.x81uH1X.nccOKIk2y(r33, r35, r26 * r0, r21[r13]);
        r2[r13] = defpackage.x81uH1X.nccOKIk2y(r0, r0, r14 * r37, r2[r13]);
        UI_r6 = UI_r6 + 1;
        r0 = r35;
        r33 = r14;
        r35 = r26;
        r14 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0722, code lost:
    
        if (r4 == r3) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0724, code lost:
    
        r4 = r4 + 3;
        r0 = r16;
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0731, code lost:
    
        r0 = defpackage.BVWVeKmIb.Dvw0y(r28);
        r1 = r0.size();
        r3 = r8.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x073e, code lost:
    
        if (r4 >= r3) goto L291;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0740, code lost:
    
        r5 = r16[r4];
        r13 = r21[r4];
        r13 = (r13 * r13) + (r5 * r5);
        r5 = r2[r4];
        r5 = java.lang.Math.sqrt((r5 * r5) + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0756, code lost:
    
        if (r5 <= 1.0E-30d) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0758, code lost:
    
        r10 = new defpackage.H2ruV((float) (r16[r4] / r5), (float) (r21[r4] / r5), (float) (r2[r4] / r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0779, code lost:
    
        r0.add(defpackage.bLo1z0.f6rOkeW(((defpackage.MU5A3q3) r8.get(r4)).f6rOkeW, null, r10, null, defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, EffectDef_r20[r4], 1.0f, null, null, 13309));
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0770, code lost:
    
        r10 = new defpackage.H2ruV(defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, 1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x07a1, code lost:
    
        r2 = new int[64];
        r3 = new java.util.ArrayList();
        r4 = r19.iterator();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x07b3, code lost:
    
        if (r4.hasNext() == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x07b5, code lost:
    
        UI_r6 = (defpackage.WZGFILxZ1) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x07bb, code lost:
    
        if (UI_r6 != r7) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x07bd, code lost:
    
        r8 = r11.length;
        r13 = r5;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x07c0, code lost:
    
        if (r10 >= r8) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x07c2, code lost:
    
        r14 = r11[r10] + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x07c6, code lost:
    
        if (r13 != r2.length) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x07c8, code lost:
    
        r2 = java.util.Arrays.copyOf(r2, r13 * 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x07ce, code lost:
    
        r2[r13] = r14;
        r10 = r10 + 1;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x07d6, code lost:
    
        r8 = r9.ezDzCv6;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x07d9, code lost:
    
        if (r10 >= r8) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x07db, code lost:
    
        r14 = r9.whjgU[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x07e0, code lost:
    
        if (r13 != r2.length) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x07e2, code lost:
    
        r2 = java.util.Arrays.copyOf(r2, r13 * 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x07e8, code lost:
    
        r2[r13] = r14;
        r10 = r10 + 1;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x080b, code lost:
    
        r3.add(defpackage.WZGFILxZ1.f6rOkeW(UI_r6, r5, r13 - r5, 12));
        r5 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x07f0, code lost:
    
        r8 = UI_r6.f6rOkeW;
        r10 = UI_r6.whjgU + r8;
        r13 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x07f6, code lost:
    
        if (r8 >= r10) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x07f8, code lost:
    
        r14 = r30[r8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x07fb, code lost:
    
        if (r13 != r2.length) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x07fd, code lost:
    
        r2 = java.util.Arrays.copyOf(r2, r13 * 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0803, code lost:
    
        r2[r13] = r14;
        r8 = r8 + 1;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0828, code lost:
    
        return new defpackage.RRqWbSv(new defpackage.oc864eBag(r0, java.util.Arrays.copyOf(r2, r5), r3), r32, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x072d, code lost:
    
        r16 = r0;
        r21 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05bd, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01c2 A[LOOP:2: B:27:0x01bf->B:29:0x01c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ce A[LOOP:1: B:21:0x0180->B:32:0x01ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01d7 A[EDGE_INSN: B:33:0x01d7->B:34:0x01d7 BREAK  A[LOOP:1: B:21:0x0180->B:32:0x01ce], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RRqWbSv nccOKIk2y(oc864eBag oc864ebag, qkDvyY qkdvyy, PhzDg1d4w phzDg1d4w, rQxAQQ rqxaqq, OeH2scV0n oeH2scV0n) {
        int i;
        List list;
        int i2;
        int i3;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        String str;
        int[] iArr;
        int i4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i5;
        int i6;
        DataModel_EyVXRY eyVXRY;
        ArrayList arrayList3;
        Set set;
        ArrayList arrayList4;
        DataModel_EyVXRY eyVXRY2;
        ArrayList arrayList5;
        int[] iArr2;
        vga4y9f vga4y9fVar;
        lPmhInb lpmhinb;
        int i7;
        PhzDg1d4w phzDg1d4w2 = phzDg1d4w;
        rQxAQQ rqxaqq2 = rqxaqq;
        List list2 = oc864ebag.ezDzCv6;
        int[] iArr3 = oc864ebag.whjgU;
        ArrayList arrayList6 = oc864ebag.f6rOkeW;
        qkdvyy.getClass();
        rqxaqq2.getClass();
        oeH2scV0n.getClass();
        int A05T2PMh = A05T2PMh(rqxaqq2);
        float f = qkdvyy.l844Z;
        float[] fArr4 = phzDg1d4w2.f6rOkeW;
        int Ads_i8 = phzDg1d4w2.ezDzCv6;
        int UI_i9 = phzDg1d4w2.whjgU;
        if (Math.abs(f) > Float.MAX_VALUE || TimelineKeyframeEngine.ezDzCv6 > f || f > 8.0f) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (f == TimelineKeyframeEngine.ezDzCv6) {
            list = list2;
            i = 1;
        } else {
            i = 1;
            int ceil = (int) Math.ceil(3.0f * f);
            int i10 = (ceil * 2) + 1;
            float[] fArr5 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                float f2 = i11 - ceil;
                fArr5[i11] = (float) Math.exp(((-f2) * f2) / ((2.0f * f) * f));
            }
            float OOSfM96gc = vgE25n5N.OOSfM96gc(fArr5);
            for (int i12 = 0; i12 < i10; i12++) {
                fArr5[i12] = fArr5[i12] / OOSfM96gc;
            }
            float[] fArr6 = new float[fArr4.length];
            int length = fArr4.length;
            float[] fArr7 = new float[length];
            for (int i13 = 0; i13 < Ads_i8; i13++) {
                oeH2scV0n.f6rOkeW();
                int i14 = 0;
                while (i14 < UI_i9) {
                    List list3 = list2;
                    int i15 = -ceil;
                    if (i15 <= ceil) {
                        while (true) {
                            int i16 = i13 * UI_i9;
                            int i17 = i16 + i14;
                            fArr = fArr6;
                            fArr2 = fArr4;
                            fArr3 = fArr7;
                            fArr[i17] = (fArr2[EffectDef_p54LN8d.Nz1TwXGk(i14 + i15, 0, UI_i9 - 1) + i16] * fArr5[i15 + ceil]) + fArr6[i17];
                            if (i15 != ceil) {
                                i15++;
                                fArr6 = fArr;
                                fArr4 = fArr2;
                                fArr7 = fArr3;
                            }
                        }
                    } else {
                        fArr = fArr6;
                        fArr2 = fArr4;
                        fArr3 = fArr7;
                    }
                    i14++;
                    fArr6 = fArr;
                    list2 = list3;
                    fArr4 = fArr2;
                    fArr7 = fArr3;
                }
            }
            list = list2;
            float[] fArr8 = fArr6;
            float[] fArr9 = fArr7;
            int i18 = 0;
            while (i18 < Ads_i8) {
                oeH2scV0n.f6rOkeW();
                int i19 = 0;
                while (i19 < UI_i9) {
                    int i20 = -ceil;
                    if (i20 <= ceil) {
                        while (true) {
                            int DataModel_i21 = (i18 * UI_i9) + i19;
                            i2 = i18;
                            i3 = i19;
                            fArr9[DataModel_i21] = (fArr8[(EffectDef_p54LN8d.Nz1TwXGk(i18 + i20, 0, Ads_i8 - 1) * UI_i9) + i3] * fArr5[i20 + ceil]) + fArr9[DataModel_i21];
                            if (i20 != ceil) {
                                i20++;
                                i18 = i2;
                                i19 = i3;
                            }
                        }
                    } else {
                        i2 = i18;
                        i3 = i19;
                    }
                    i19 = i3 + 1;
                    i18 = i2;
                }
                i18++;
            }
            float[] fArr10 = new float[length];
            for (int i22 = 0; i22 < length; i22++) {
                fArr10[i22] = EffectDef_p54LN8d.j8bBm6Bc(fArr9[i22], TimelineKeyframeEngine.ezDzCv6, 1.0f);
            }
            phzDg1d4w2 = new PhzDg1d4w(UI_i9, Ads_i8, fArr10);
        }
        Iterator it = list.iterator();
        while (true) {
            String str2 = "Collection contains Ads_no element matching the predicate.";
            if (!it.hasNext()) {
                MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                return null;
            }
            WZGFILxZ1 wZGFILxZ1 = (WZGFILxZ1) it.next();
            if (EffectDef_kpF3wsvz.efpUr(wZGFILxZ1.ezDzCv6, "front")) {
                lPmhInb lpmhinb2 = new lPmhInb(0, (byte) 0);
                lPmhInb lpmhinb3 = new lPmhInb(0, (byte) 0);
                int i23 = wZGFILxZ1.f6rOkeW;
                Aksdoe QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(i23, wZGFILxZ1.whjgU + i23), 3);
                int i24 = QsFrG.ADIKda;
                int i25 = QsFrG.AAWjF6fH;
                int i26 = QsFrG.QVd7WzeM;
                if ((i26 <= 0 || i24 > i25) && (i26 >= 0 || i25 > i24)) {
                    str = "Collection contains Ads_no element matching the predicate.";
                } else {
                    while (true) {
                        str = str2;
                        Iterable yll1s = new yLL1s(0, 2, i);
                        if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                            Iterator it2 = yll1s.iterator();
                            do {
                                vga4y9fVar = (vga4y9f) it2;
                                if (vga4y9fVar.QVd7WzeM) {
                                }
                            } while (((bLo1z0) arrayList6.get(iArr3[vga4y9fVar.nextInt() + i24])).whjgU.ezDzCv6 == 1.0f);
                            lpmhinb = lpmhinb3;
                            for (i7 = 0; i7 < 3; i7++) {
                                lpmhinb.whjgU(iArr3[i24 + i7]);
                            }
                            if (i24 != i25) {
                                break;
                            }
                            i24 += i26;
                            str2 = str;
                            i = 1;
                        }
                        lpmhinb = lpmhinb2;
                        while (i7 < 3) {
                        }
                        if (i24 != i25) {
                        }
                    }
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList7 = new ArrayList();
                int i27 = lpmhinb2.ezDzCv6;
                int[] iArr4 = new int[i27];
                int i28 = 0;
                while (i28 < i27) {
                    Integer valueOf = Integer.valueOf(lpmhinb2.whjgU[i28]);
                    Object obj = hashMap.get(valueOf);
                    if (obj == null) {
                        iArr2 = iArr4;
                        arrayList5 = arrayList6;
                        arrayList7.add(new MU5A3q3((bLo1z0) arrayList6.get(lpmhinb2.whjgU[i28]), false));
                        Integer valueOf2 = Integer.valueOf(arrayList7.size() - 1);
                        hashMap.put(valueOf, valueOf2);
                        obj = valueOf2;
                    } else {
                        arrayList5 = arrayList6;
                        iArr2 = iArr4;
                    }
                    iArr2[i28] = ((Number) obj).intValue();
                    i28++;
                    iArr4 = iArr2;
                    arrayList6 = arrayList5;
                }
                ArrayList arrayList8 = arrayList6;
                int[] iArr5 = iArr4;
                HashMap hashMap2 = new HashMap();
                int i29 = 3;
                int efpUr = EffectDef_P7QN3tBz.efpUr(0, i27 - 1, 3);
                if (efpUr >= 0) {
                    int i30 = 0;
                    while (true) {
                        int i31 = 0;
                        while (i31 < i29) {
                            int i32 = iArr5[i30 + i31];
                            int i33 = i31 + 1;
                            long rDKpR1 = rDKpR1(i32, iArr5[(i33 % 3) + i30]);
                            Long valueOf3 = Long.valueOf(rDKpR1);
                            Integer num = (Integer) hashMap2.get(Long.valueOf(rDKpR1));
                            hashMap2.put(valueOf3, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                            i31 = i33;
                            i29 = 3;
                        }
                        if (i30 == efpUr) {
                            break;
                        }
                        i30 += 3;
                        i29 = 3;
                    }
                }
                DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    if (((Number) entry.getValue()).intValue() == 1) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set f14kZkD = BVWVeKmIb.f14kZkD(linkedHashMap.keySet());
                eyVXRY3.ADIKda = f14kZkD;
                for (Object obj2 : f14kZkD) {
                    obj2.getClass();
                    long longValue = ((Number) obj2).longValue();
                    int i34 = (int) (longValue >> 32);
                    int i35 = (int) longValue;
                    arrayList7.set(i34, MU5A3q3.f6rOkeW((MU5A3q3) arrayList7.get(i34)));
                    arrayList7.set(i35, MU5A3q3.f6rOkeW((MU5A3q3) arrayList7.get(i35)));
                }
                x2H0KUDb1 ABtCvv = EffectDef_IbZHUkiv.ABtCvv(arrayList8);
                float sqrt = (float) Math.sqrt(2.0d);
                H2ruV h2ruV = ABtCvv.whjgU;
                float f3 = h2ruV.f6rOkeW;
                H2ruV h2ruV2 = ABtCvv.f6rOkeW;
                float max = (Math.max(f3 - h2ruV2.f6rOkeW, h2ruV.whjgU - h2ruV2.whjgU) * sqrt) / (A05T2PMh - 1);
                float f4 = max * max;
                int min = Math.min(A05T2PMh * 2 * A05T2PMh, rqxaqq2.whjgU - ((iArr3.length / 3) - (lpmhinb2.ezDzCv6 / 3)));
                rQxAQQ.f6rOkeW(i27 / 3, min, "relief base triangles");
                int[] iArr6 = iArr5;
                int i36 = 0;
                while (true) {
                    if (i36 >= 24) {
                        iArr = iArr3;
                        i4 = A05T2PMh;
                        arrayList = arrayList7;
                        break;
                    }
                    oeH2scV0n.f6rOkeW();
                    HashSet hashSet = new HashSet();
                    float f5 = f4;
                    int efpUr2 = EffectDef_P7QN3tBz.efpUr(0, iArr6.length - 1, 3);
                    if (efpUr2 >= 0) {
                        int i37 = 0;
                        while (true) {
                            if (i37 % 12288 == 0) {
                                oeH2scV0n.f6rOkeW();
                            }
                            iArr = iArr3;
                            int i38 = 0;
                            while (i38 < 3) {
                                int i39 = iArr6[i37 + i38];
                                int i40 = i38 + 1;
                                int i41 = i36;
                                int i42 = iArr6[(i40 % 3) + i37];
                                H2ruV h2ruV3 = ((MU5A3q3) arrayList7.get(i39)).f6rOkeW.f6rOkeW;
                                ArrayList arrayList9 = arrayList7;
                                H2ruV h2ruV4 = ((MU5A3q3) arrayList7.get(i42)).f6rOkeW.f6rOkeW;
                                int i43 = A05T2PMh;
                                float f6 = h2ruV3.f6rOkeW - h2ruV4.f6rOkeW;
                                float UI_f7 = h2ruV3.whjgU - h2ruV4.whjgU;
                                if ((UI_f7 * UI_f7) + (f6 * f6) > f5) {
                                    hashSet.add(Long.valueOf(rDKpR1(i39, i42)));
                                }
                                i38 = i40;
                                arrayList7 = arrayList9;
                                i36 = i41;
                                A05T2PMh = i43;
                            }
                            i4 = A05T2PMh;
                            arrayList2 = arrayList7;
                            i5 = i36;
                            if (i37 == efpUr2) {
                                break;
                            }
                            i37 += 3;
                            arrayList7 = arrayList2;
                            iArr3 = iArr;
                            i36 = i5;
                            A05T2PMh = i4;
                        }
                    } else {
                        iArr = iArr3;
                        i4 = A05T2PMh;
                        arrayList2 = arrayList7;
                        i5 = i36;
                    }
                    if (hashSet.isEmpty()) {
                        arrayList = arrayList2;
                        break;
                    }
                    int i44 = 3;
                    int length2 = iArr6.length / 3;
                    int efpUr3 = EffectDef_P7QN3tBz.efpUr(0, iArr6.length - 1, 3);
                    if (efpUr3 >= 0) {
                        int i45 = 0;
                        while (true) {
                            int i46 = 0;
                            while (i46 < i44) {
                                int i47 = iArr6[i45 + i46];
                                i46++;
                                if (hashSet.contains(Long.valueOf(rDKpR1(i47, iArr6[(i46 % 3) + i45])))) {
                                    length2++;
                                }
                                i44 = 3;
                            }
                            if (i45 == efpUr3) {
                                break;
                            }
                            i45 += 3;
                            i44 = 3;
                        }
                    }
                    if (length2 > min) {
                        break;
                    }
                    if (arrayList8.size() + hashSet.size() + arrayList2.size() > rqxaqq2.ezDzCv6) {
                        break;
                    }
                    HashMap hashMap3 = new HashMap(hashSet.size());
                    Set f14kZkD2 = BVWVeKmIb.f14kZkD((Iterable) eyVXRY3.ADIKda);
                    lPmhInb lpmhinb4 = new lPmhInb(0, (byte) 0);
                    int efpUr4 = EffectDef_P7QN3tBz.efpUr(0, iArr6.length - 1, 3);
                    if (efpUr4 >= 0) {
                        int i48 = 0;
                        while (true) {
                            if (i48 % 12288 == 0) {
                                oeH2scV0n.f6rOkeW();
                            }
                            int[] iArr7 = {iArr6[i48], iArr6[i48 + 1], iArr6[i48 + 2]};
                            int i49 = 3;
                            boolean[] zArr = new boolean[3];
                            HashMap hashMap4 = hashMap3;
                            int i50 = 0;
                            while (i50 < i49) {
                                int DataModel_i51 = i50 + 1;
                                zArr[i50] = hashSet.contains(Long.valueOf(rDKpR1(iArr7[i50], iArr7[DataModel_i51 % 3])));
                                i50 = DataModel_i51;
                                i49 = 3;
                            }
                            int UI_i52 = 0;
                            int i53 = 0;
                            for (int i54 = i49; UI_i52 < i54; i54 = 3) {
                                if (zArr[UI_i52]) {
                                    i53++;
                                }
                                UI_i52++;
                            }
                            if (i53 == 0) {
                                i6 = min;
                                eyVXRY = eyVXRY3;
                                arrayList3 = arrayList2;
                                set = f14kZkD2;
                                wG8XtF(lpmhinb4, iArr7[0], iArr7[1], iArr7[2]);
                            } else if (i53 != 1) {
                                if (i53 != 2) {
                                    int i55 = iArr7[0];
                                    int i56 = iArr7[1];
                                    int i57 = iArr7[2];
                                    arrayList4 = arrayList2;
                                    eyVXRY2 = eyVXRY3;
                                    int efpUr5 = efpUr(hashMap4, arrayList4, eyVXRY2, f14kZkD2, i55, i56);
                                    int efpUr6 = efpUr(hashMap4, arrayList4, eyVXRY2, f14kZkD2, i56, i57);
                                    int efpUr7 = efpUr(hashMap4, arrayList4, eyVXRY2, f14kZkD2, i57, i55);
                                    wG8XtF(lpmhinb4, i55, efpUr5, efpUr7);
                                    wG8XtF(lpmhinb4, efpUr5, i56, efpUr6);
                                    wG8XtF(lpmhinb4, efpUr7, efpUr6, i57);
                                    wG8XtF(lpmhinb4, efpUr5, efpUr6, efpUr7);
                                } else {
                                    arrayList4 = arrayList2;
                                    eyVXRY2 = eyVXRY3;
                                    Iterator it3 = new yLL1s(0, 2, 1).iterator();
                                    while (true) {
                                        vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                                        if (!vga4y9fVar2.QVd7WzeM) {
                                            MLInfer_w0AmcI.rGxYDgGQl(str);
                                            return null;
                                        }
                                        int nextInt = vga4y9fVar2.nextInt();
                                        if (zArr[nextInt]) {
                                            int i58 = (nextInt + 1) % 3;
                                            if (zArr[i58]) {
                                                int i59 = iArr7[nextInt];
                                                int i60 = iArr7[i58];
                                                int i61 = iArr7[(nextInt + 2) % 3];
                                                int efpUr8 = efpUr(hashMap4, arrayList4, eyVXRY2, f14kZkD2, i59, i60);
                                                int efpUr9 = efpUr(hashMap4, arrayList4, eyVXRY2, f14kZkD2, i60, i61);
                                                wG8XtF(lpmhinb4, i60, efpUr9, efpUr8);
                                                wG8XtF(lpmhinb4, i59, efpUr8, i61);
                                                wG8XtF(lpmhinb4, efpUr8, efpUr9, i61);
                                                break;
                                            }
                                        }
                                    }
                                }
                                arrayList3 = arrayList4;
                                eyVXRY = eyVXRY2;
                                set = f14kZkD2;
                                i6 = min;
                            } else {
                                ArrayList arrayList10 = arrayList2;
                                DataModel_EyVXRY eyVXRY4 = eyVXRY3;
                                int Jtx7w0m = vgE25n5N.Jtx7w0m(zArr, true);
                                int i62 = iArr7[Jtx7w0m];
                                int i63 = iArr7[(Jtx7w0m + 1) % 3];
                                int i64 = iArr7[(Jtx7w0m + 2) % 3];
                                int efpUr10 = efpUr(hashMap4, arrayList10, eyVXRY4, f14kZkD2, i62, i63);
                                arrayList3 = arrayList10;
                                eyVXRY = eyVXRY4;
                                set = f14kZkD2;
                                i6 = min;
                                wG8XtF(lpmhinb4, i62, efpUr10, i64);
                                wG8XtF(lpmhinb4, efpUr10, i63, i64);
                            }
                            if (i48 != efpUr4) {
                                i48 += 3;
                                arrayList2 = arrayList3;
                                eyVXRY3 = eyVXRY;
                                f14kZkD2 = set;
                                hashMap3 = hashMap4;
                                min = i6;
                            }
                        }
                    } else {
                        i6 = min;
                        eyVXRY = eyVXRY3;
                        arrayList3 = arrayList2;
                        set = f14kZkD2;
                    }
                    iArr6 = Arrays.copyOf(lpmhinb4.whjgU, lpmhinb4.ezDzCv6);
                    eyVXRY.ADIKda = set;
                    i36 = i5 + 1;
                    rqxaqq2 = rqxaqq;
                    arrayList7 = arrayList3;
                    eyVXRY3 = eyVXRY;
                    min = i6;
                    f4 = f5;
                    iArr3 = iArr;
                    A05T2PMh = i4;
                }
            } else {
                rqxaqq2 = rqxaqq;
            }
        }
    }

    public static final ECyBJ4 nxY6Wnl(ECyBJ4 eCyBJ4) {
        MKA2OqNGg mKA2OqNGg = eCyBJ4.LjzdkTaiR.LjzdkTaiR;
        while (true) {
            MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
            MKA2OqNGg mKA2OqNGg2 = null;
            if ((O6GpiiET != null ? O6GpiiET.wZgCypW : null) == null) {
                ECyBJ4 yAWRFT8N = ((S5IhT) mKA2OqNGg.HyZdy.yzolvGg).yAWRFT8N();
                yAWRFT8N.getClass();
                return yAWRFT8N;
            }
            MKA2OqNGg O6GpiiET2 = mKA2OqNGg.O6GpiiET();
            if (O6GpiiET2 != null) {
                mKA2OqNGg2 = O6GpiiET2.wZgCypW;
            }
            mKA2OqNGg2.getClass();
            MKA2OqNGg O6GpiiET3 = mKA2OqNGg.O6GpiiET();
            O6GpiiET3.getClass();
            mKA2OqNGg = O6GpiiET3.wZgCypW;
            mKA2OqNGg.getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v26, types: [int] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29 */
    public static final void pCMOplmOO(Model3D_eCfmV ecfmv, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Model3D_eCfmV ecfmv2;
        int i2;
        dLG4I dlg4i2;
        int i3;
        Object in05yeQw;
        bcOBOeMNL bcoboemnl;
        clnTCv2M clntcv2m;
        boolean Ads_z;
        ?? r12;
        char c;
        PoseTrack_A9wpCYS a9wpCYS2;
        boolean z2;
        a9wpCYS.tGbU5au(439509034);
        int i4 = (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        int i5 = i4;
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i5 & 1, (i5 & 19) != 18)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            int i6 = i5 & 14;
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(ecfmv, a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) NypfFTf2;
            boolean ADIKda2 = a9wpCYS.ADIKda(umloksz) | a9wpCYS.ADIKda(context) | a9wpCYS.ADIKda(clntcv2m2) | a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf3 == ss1Var) {
                in05yeQw = new Graphics_In05yeQw(umloksz, bcoboemnl2, context, clntcv2m2, nxY6Wnl, nxY6Wnl2, 2);
                bcoboemnl = bcoboemnl2;
                clntcv2m = clntcv2m2;
                a9wpCYS.IlzY9q(in05yeQw);
            } else {
                in05yeQw = NypfFTf3;
                clntcv2m = clntcv2m2;
                bcoboemnl = bcoboemnl2;
            }
            puAd90CU YjE2wtb2 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) in05yeQw, a9wpCYS, 0);
            moqyAYg moqyayg = ecfmv.ul9uLJUM.ETXmI.l844Z;
            Timeline_L4D3H2.lfEweIeJ(clntcv2m.Q2clnpx("environment"), null, a9wpCYS, 0, 2);
            Timeline_L4D3H2.ETXmI(clntcv2m.oMuHQPV4C(), null, a9wpCYS, 0, 2);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(4.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.O6GpiiET, a9wpCYS, 54);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, Ag92vGOx1.f6rOkeW);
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
            if (moqyayg != null) {
                a9wpCYS.rinpGNjq6(609551247);
                Ads_z = false;
                HFMOOd6dn(moqyayg.f6rOkeW, a9wpCYS, 0);
            } else {
                Ads_z = false;
                a9wpCYS.rinpGNjq6(1712851604);
            }
            a9wpCYS.VqSO4Lt(Ads_z);
            String aTUyazfxp = ((Boolean) bcoboemnl.getValue()).booleanValue() ? clntcv2m.aTUyazfxp() : moqyayg == null ? clntcv2m.Q5K9j2MhL() : clntcv2m.fInga0ew();
            boolean ADIKda3 = a9wpCYS.ADIKda(YjE2wtb2);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf4 == ss1Var) {
                NypfFTf4 = new b70gUx(YjE2wtb2, 18, bcoboemnl);
                a9wpCYS.IlzY9q(NypfFTf4);
            }
            Timeline_L4D3H2.f6rOkeW(aTUyazfxp, (OeH2scV0n) NypfFTf4, false, null, false, a9wpCYS, 0, 28);
            PoseTrack_A9wpCYS a9wpCYS3 = a9wpCYS;
            if (moqyayg != null) {
                a9wpCYS3.rinpGNjq6(609561576);
                String Ttgigzj = clntcv2m.Ttgigzj();
                boolean ADIKda4 = a9wpCYS3.ADIKda(ecfmv) | ((i5 & Token.DOT) == 32);
                Object NypfFTf5 = a9wpCYS3.NypfFTf();
                if (ADIKda4 || NypfFTf5 == ss1Var) {
                    z2 = 0;
                    NypfFTf5 = new EuCpmhonq(dlg4i, ecfmv, z2);
                    a9wpCYS3.IlzY9q(NypfFTf5);
                } else {
                    z2 = 0;
                }
                boolean z3 = z2;
                Timeline_L4D3H2.f6rOkeW(Ttgigzj, (OeH2scV0n) NypfFTf5, false, null, false, a9wpCYS, 0, 28);
                PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
                a9wpCYS4.VqSO4Lt(z3);
                c = ' ';
                a9wpCYS2 = a9wpCYS4;
                r12 = z3;
            } else {
                r12 = 0;
                c = ' ';
                a9wpCYS3.rinpGNjq6(1712851604);
                a9wpCYS3.VqSO4Lt(false);
                a9wpCYS2 = a9wpCYS3;
            }
            a9wpCYS2.VqSO4Lt(true);
            if (moqyayg == null) {
                d1j8kzvbl v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new O0Mcg(ecfmv, dlg4i, i, r12);
                    return;
                }
                return;
            }
            boolean Ads_z4 = r12;
            PoseTrack_SOH0xex.whjgU(moqyayg.whjgU ? clntcv2m.tPiw8() : clntcv2m.rRSBiCem(), null, XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            int i7 = i6 | ((i5 << 3) & 896);
            i2 = i;
            Timeline_L4D3H2.v1apS(ecfmv, EffectDef_a21.vm8bbaTX("environment", "intensity"), dlg4i, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i7, 24);
            Timeline_L4D3H2.v1apS(ecfmv, EffectDef_a21.vm8bbaTX("environment", "rotation"), dlg4i, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i7, 24);
            ecfmv2 = ecfmv;
            dlg4i2 = dlg4i;
            String G5Ft1v = clntcv2m.G5Ft1v();
            boolean ADIKda5 = a9wpCYS.ADIKda(ecfmv2) | ((i5 & Token.DOT) == 32 ? true : Ads_z4);
            Object NypfFTf6 = a9wpCYS.NypfFTf();
            if (ADIKda5 || NypfFTf6 == ss1Var) {
                i3 = 1;
                NypfFTf6 = new EuCpmhonq(dlg4i2, ecfmv2, i3);
                a9wpCYS.IlzY9q(NypfFTf6);
            } else {
                i3 = 1;
            }
            Timeline_L4D3H2.f6rOkeW(G5Ft1v, (OeH2scV0n) NypfFTf6, false, null, false, a9wpCYS, 0, 28);
        } else {
            ecfmv2 = ecfmv;
            i2 = i;
            dlg4i2 = dlg4i;
            i3 = 1;
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new O0Mcg(ecfmv2, dlg4i2, i2, i3);
        }
    }

    public static final void qLct9R1Ik(OeH2scV0n oeH2scV0n, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        OeH2scV0n oeH2scV0n2;
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(-2102211681);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            Timeline_lEaEuxc.HFMOOd6dn(oeH2scV0n2, null, EffectDef_ahYTF0COw.ABtCvv(1370916392, new PoseTrack_YdwKNi(i5TUgJER, 5), a9wpCYS), a9wpCYS2, (i2 & 14) | 384, 2);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(oeH2scV0n2, i5TUgJER, i, 15);
        }
    }

    public static long rDKpR1(int i, int i2) {
        return Math.max(i, i2) | (Math.min(i, i2) << 32);
    }

    public static final void rGxYDgGQl(dLG4I dlg4i, dLG4I dlg4i2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        Object gW05vOU;
        boolean Ads_z;
        Avma1e avma1e;
        Object obj;
        bcOBOeMNL bcoboemnl;
        Context context;
        bcOBOeMNL bcoboemnl2;
        clnTCv2M clntcv2m;
        bcOBOeMNL bcoboemnl3;
        Object obj2;
        bcOBOeMNL bcoboemnl4;
        clnTCv2M clntcv2m2;
        bcOBOeMNL bcoboemnl5;
        KeyflawPresetEffectsHelper.registerPresetCallbacks(dlg4i, dlg4i2);
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        dlg4i2.getClass();
        a9wpCYS2.tGbU5au(36790270);
        int i2 = i | (a9wpCYS2.ADIKda(dlg4i) ? 4 : 2) | (a9wpCYS2.ADIKda(dlg4i2) ? 32 : 16) | 384;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m3 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Context context2 = (Context) a9wpCYS2.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            Object obj3 = FIgRr.f6rOkeW;
            if (NypfFTf == obj3) {
                NypfFTf = EffectDef_wMIEmhTEE.bZnQgG(a9wpCYS2);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            umLoksz umloksz = (umLoksz) NypfFTf;
            bcOBOeMNL wZgCypW = EffectDef_lpDEzQ097.wZgCypW(oEHRlpc.ezDzCv6, a9wpCYS2);
            bcOBOeMNL wZgCypW2 = EffectDef_lpDEzQ097.wZgCypW(nz7Qygf.whjgU, a9wpCYS2);
            boolean ADIKda2 = a9wpCYS2.ADIKda(context2);
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            int i3 = 3;
            Skjdi skjdi = null;
            if (ADIKda2 || NypfFTf2 == obj3) {
                NypfFTf2 = new xjVcQuiZZ(context2, skjdi, i3);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf2, RHta768t.f6rOkeW);
            Object NypfFTf3 = a9wpCYS2.NypfFTf();
            if (NypfFTf3 == obj3) {
                NypfFTf3 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) NypfFTf3;
            Object NypfFTf4 = a9wpCYS2.NypfFTf();
            if (NypfFTf4 == obj3) {
                NypfFTf4 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf4);
            }
            bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf4;
            Object NypfFTf5 = a9wpCYS2.NypfFTf();
            if (NypfFTf5 == obj3) {
                NypfFTf5 = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS2.IlzY9q(NypfFTf5);
            }
            bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf5;
            Object NypfFTf6 = a9wpCYS2.NypfFTf();
            if (NypfFTf6 == obj3) {
                NypfFTf6 = new eLrpWci2(22);
                a9wpCYS2.IlzY9q(NypfFTf6);
            }
            puAd90CU YjE2wtb2 = EffectDef_ZbzY8.YjE2wtb2((dLG4I) NypfFTf6, a9wpCYS2, 6);
            sYfYW q6gmn8ll = varqfz4.f6rOkeW() ? new q6GMn8ll(190.0f) : new iB7TqLo(2);
            Avma1e avma1e2 = new Avma1e(16.0f, 4.0f, 16.0f, 32.0f);
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
            sYfYW syfyw = q6gmn8ll;
            xCKivj xckivj2 = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(3, (byte) 0));
            FillElement fillElement = K1RHrz.ezDzCv6;
            boolean ADIKda3 = a9wpCYS2.ADIKda(clntcv2m3) | a9wpCYS2.HFMOOd6dn(wZgCypW) | a9wpCYS2.ADIKda(YjE2wtb2) | a9wpCYS2.HFMOOd6dn(wZgCypW2) | ((i2 & 14) == 4) | ((i2 & Token.DOT) == 32);
            Object NypfFTf7 = a9wpCYS2.NypfFTf();
            if (ADIKda3 || NypfFTf7 == obj3) {
                Ads_z = false;
                avma1e = avma1e2;
                obj = obj3;
                bcoboemnl = bcoboemnl6;
                context = context2;
                gW05vOU = new PoseTrack_GW05vOU(clntcv2m3, YjE2wtb2, wZgCypW, dlg4i, dlg4i2, wZgCypW2, bcoboemnl, bcoboemnl8, bcoboemnl7);
                bcoboemnl2 = bcoboemnl7;
                clntcv2m = clntcv2m3;
                bcoboemnl3 = wZgCypW;
                a9wpCYS2.IlzY9q(gW05vOU);
            } else {
                clntcv2m = clntcv2m3;
                obj = obj3;
                bcoboemnl = bcoboemnl6;
                bcoboemnl2 = bcoboemnl7;
                Ads_z = false;
                context = context2;
                gW05vOU = NypfFTf7;
                avma1e = avma1e2;
                bcoboemnl3 = wZgCypW;
            }
            dLG4I dlg4i3 = (dLG4I) gW05vOU;
            bcOBOeMNL bcoboemnl9 = bcoboemnl;
            Object obj4 = obj;
            clnTCv2M clntcv2m4 = clntcv2m;
            bcOBOeMNL bcoboemnl10 = bcoboemnl3;
            boolean z2 = Ads_z;
            bcOBOeMNL bcoboemnl11 = bcoboemnl2;
            EffectDef_IbZHUkiv.AAWjF6fH(syfyw, fillElement, null, avma1e, xckivj2, xckivj, null, false, null, dlg4i3, a9wpCYS2, 1769472, 916);
            a9wpCYS2 = a9wpCYS2;
            INj0gv iNj0gv = (INj0gv) bcoboemnl9.getValue();
            if (iNj0gv == null) {
                a9wpCYS2.rinpGNjq6(805932362);
                a9wpCYS2.VqSO4Lt(z2);
                clntcv2m2 = clntcv2m4;
                obj2 = obj4;
            } else {
                a9wpCYS2.rinpGNjq6(805932363);
                String str = iNj0gv.whjgU;
                Object NypfFTf8 = a9wpCYS2.NypfFTf();
                obj2 = obj4;
                if (NypfFTf8 == obj2) {
                    bcoboemnl4 = bcoboemnl9;
                    NypfFTf8 = new PnLjT(bcoboemnl4, 15);
                    a9wpCYS2.IlzY9q(NypfFTf8);
                } else {
                    bcoboemnl4 = bcoboemnl9;
                }
                OeH2scV0n oeH2scV0n = (OeH2scV0n) NypfFTf8;
                clntcv2m2 = clntcv2m4;
                boolean ADIKda4 = a9wpCYS2.ADIKda(umloksz) | a9wpCYS2.ADIKda(context) | a9wpCYS2.ADIKda(clntcv2m2) | a9wpCYS2.ADIKda(iNj0gv);
                Object NypfFTf9 = a9wpCYS2.NypfFTf();
                if (ADIKda4 || NypfFTf9 == obj2) {
                    NypfFTf9 = new QdmiphM(umloksz, bcoboemnl4, context, iNj0gv, clntcv2m2, 13);
                    a9wpCYS2.IlzY9q(NypfFTf9);
                }
                rj2oTU(48, a9wpCYS2, oeH2scV0n, (dLG4I) NypfFTf9, str);
                a9wpCYS2.VqSO4Lt(z2);
            }
            INj0gv iNj0gv2 = (INj0gv) bcoboemnl11.getValue();
            if (iNj0gv2 == null) {
                a9wpCYS2.rinpGNjq6(806259350);
            } else {
                a9wpCYS2.rinpGNjq6(806259351);
                String KYmEY = clntcv2m2.KYmEY(iNj0gv2.whjgU);
                String HlWaGV = clntcv2m2.HlWaGV();
                Object NypfFTf10 = a9wpCYS2.NypfFTf();
                if (NypfFTf10 == obj2) {
                    bcoboemnl5 = bcoboemnl11;
                    NypfFTf10 = new PnLjT(bcoboemnl5, 11);
                    a9wpCYS2.IlzY9q(NypfFTf10);
                } else {
                    bcoboemnl5 = bcoboemnl11;
                }
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) NypfFTf10;
                boolean ADIKda5 = a9wpCYS2.ADIKda(umloksz) | a9wpCYS2.ADIKda(context) | a9wpCYS2.ADIKda(clntcv2m2) | a9wpCYS2.ADIKda(iNj0gv2);
                Object NypfFTf11 = a9wpCYS2.NypfFTf();
                if (ADIKda5 || NypfFTf11 == obj2) {
                    NypfFTf11 = new GLRender_S7kOENk(umloksz, bcoboemnl5, context, iNj0gv2, clntcv2m2, 13);
                    a9wpCYS2.IlzY9q(NypfFTf11);
                }
                VqSO4Lt(KYmEY, HlWaGV, oeH2scV0n2, (OeH2scV0n) NypfFTf11, a9wpCYS2, 384);
            }
            a9wpCYS2.VqSO4Lt(z2);
            Set set = (Set) bcoboemnl8.getValue();
            if (set == null) {
                a9wpCYS2.rinpGNjq6(806629304);
            } else {
                a9wpCYS2.rinpGNjq6(806629305);
                List list = (List) bcoboemnl10.getValue();
                Object NypfFTf12 = a9wpCYS2.NypfFTf();
                if (NypfFTf12 == obj2) {
                    NypfFTf12 = new PnLjT(bcoboemnl8, 12);
                    a9wpCYS2.IlzY9q(NypfFTf12);
                }
                EffectDef_t4.ezDzCv6(list, set, (OeH2scV0n) NypfFTf12, a9wpCYS2, 384);
            }
            a9wpCYS2.VqSO4Lt(z2);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS2.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new envckJ(dlg4i, dlg4i2, xxxbs82, i, 1);
        }
    }

    public static final void rj2oTU(int i, PoseTrack_A9wpCYS a9wpCYS, OeH2scV0n oeH2scV0n, dLG4I dlg4i, String str) {
        a9wpCYS.tGbU5au(1505379623);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            qLct9R1Ik(oeH2scV0n, EffectDef_ahYTF0COw.ABtCvv(-1031751283, new Graphics_bERKTYS2P(clntcv2m, oeH2scV0n, dlg4i, (bcOBOeMNL) NypfFTf, 17), a9wpCYS), a9wpCYS, 54);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new RZpGuYuVC(str, oeH2scV0n, dlg4i, i, 1);
        }
    }

    public static final H2ruV u7AVZt5(int i, float[] fArr) {
        return new H2ruV(fArr[i], fArr[i + 1], fArr[i + 2]);
    }

    public static final xxxBs8 udFZ2CUi(xxxBs8 xxxbs8, BjKJWH bjKJWH) {
        xxxbs8.getClass();
        bjKJWH.getClass();
        return PoseTrack_xSvDYbMr.f6rOkeW(PoseTrack_xSvDYbMr.f6rOkeW(xxxbs8, bjKJWH, new PoseTrack_Yzop3(bjKJWH, 0)), bjKJWH, new PoseTrack_Yzop3(bjKJWH, 1));
    }

    public static final void ul9uLJUM(List list, String str, dLG4I dlg4i, dLG4I dlg4i2, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(970985295);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i2) ? 2048 : 1024);
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = 3;
            PoseTrack_PGGFC5a1 f6rOkeW2 = bX7eL.f6rOkeW(0, 3, a9wpCYS);
            boolean ADIKda2 = a9wpCYS.ADIKda(list);
            int i4 = i2 & Token.DOT;
            boolean HFMOOd6dn2 = ADIKda2 | (i4 == 32) | a9wpCYS.HFMOOd6dn(f6rOkeW2);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                NypfFTf = new djZuxwP(list, str, f6rOkeW2, (Skjdi) null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf, str);
            Avma1e ezDzCv62 = MediaCodec_X5PRUel.ezDzCv6(16.0f, 16.0f, TimelineKeyframeEngine.ezDzCv6, 10);
            xxxBs8 udFZ2CUi = udFZ2CUi(MediaCodec_X5PRUel.qLct9R1Ik(K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f), TimelineKeyframeEngine.ezDzCv6, 2.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 5), f6rOkeW2);
            xCKivj xckivj = new xCKivj(8.0f, true, new EffectDef_bnwYWoiN(i3, Ads_b));
            Rn7KVJ rn7KVJ = DepthMeshTextureRenderer.O6GpiiET;
            boolean ADIKda3 = a9wpCYS.ADIKda(list) | (i4 == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf2 == obj) {
                Object vcrhxp = new UI_vCrHxP(list, str, dlg4i, dlg4i2, 19);
                a9wpCYS.IlzY9q(vcrhxp);
                NypfFTf2 = vcrhxp;
            }
            EffectDef_gFtJR2g0.ETXmI(udFZ2CUi, f6rOkeW2, ezDzCv62, xckivj, rn7KVJ, null, false, null, (dLG4I) NypfFTf2, a9wpCYS, 221568, 456);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_bERKTYS2P(list, str, dlg4i, dlg4i2, i, 11);
        }
    }

    public static final void v1apS(String str, dLG4I dlg4i, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-1322459290);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (NypfFTf == obj) {
                NypfFTf = new DhbmbeV();
                a9wpCYS.IlzY9q(NypfFTf);
            }
            DhbmbeV dhbmbeV = (DhbmbeV) NypfFTf;
            U9XepNgT u9XepNgT = (U9XepNgT) a9wpCYS.QVd7WzeM(RyRPy.K9OlLG);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            if (NypfFTf2 == obj) {
                NypfFTf2 = new YI9iFzkso(dhbmbeV, skjdi, i3);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, RHta768t.f6rOkeW);
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(15), null, null, null, null, 0L, 0, 0L, null, 16777212);
            T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
            Mh1YfN8t mh1YfN8t = new Mh1YfN8t(0, 3, Token.CASE);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(u9XepNgT);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf3 == obj) {
                NypfFTf3 = new VSkOxT(u9XepNgT, 2);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            ZQ9rhrD.whjgU(str, dlg4i, androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(K1RHrz.pCMOplmOO(xxxbs8, 40.0f), dhbmbeV), false, k9asaxlaz, mh1YfN8t, new XpHwyHLfo(null, (dLG4I) NypfFTf3, 47), true, 0, 0, null, null, null, t6lqm57d, EffectDef_ahYTF0COw.ABtCvv(1962688969, new EffectDef_yTfyK(str, oeH2scV0n, clntcv2m, 8), a9wpCYS), a9wpCYS, (i2 & Token.DOT) | (i2 & 14) | 102432768, 221184, 15896);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(str, dlg4i, oeH2scV0n, xxxbs8, i);
        }
    }

    public static final xxxBs8 vnhhF08tq(xxxBs8 xxxbs8, i54hsDt i54hsdt) {
        xxxbs8.getClass();
        i54hsdt.getClass();
        return PoseTrack_fr1.yzolvGg(udFZ2CUi(xxxbs8, i54hsdt), i54hsdt, false);
    }

    public static final void w1oFEcp8(P5zpAoD p5zpAoD, String str, List list, dLG4I dlg4i) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
            FwjSc fwjSc = (FwjSc) yluyeVar.ADIKda;
            List list2 = (List) yluyeVar.AAWjF6fH;
            Nz1TwXGk(p5zpAoD, H6OWkXZ5h.rj2oTU("pack:", str, ":", fwjSc.f6rOkeW), new PoseTrack_I5TUgJER(new PoseTrack_PsWgTH0(fwjSc, 0), true, -1627596516));
            j8bBm6Bc(p5zpAoD, H6OWkXZ5h.rj2oTU("plugin:", str, ":", fwjSc.f6rOkeW), list2, dlg4i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x01d3, code lost:
    
        return r26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static keVpa wDcZsq(Gs0LuPN gs0LuPN, ArrayList arrayList) {
        Integer num;
        owCtUf owctuf;
        String pCMOplmOO2;
        arrayList.getClass();
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        owCtUf l844Z2 = gs0LuPN.l844Z("nodes");
        owCtUf l844Z3 = gs0LuPN.l844Z("meshes");
        HashMap hashMap = new HashMap();
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu("animations");
        int size = LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : 0;
        int i = 0;
        while (true) {
            num = null;
            if (i >= size) {
                break;
            }
            LyrUgTu.getClass();
            owCtUf l844Z4 = LyrUgTu.ul9uLJUM(i).l844Z("channels");
            int size2 = l844Z4.f6rOkeW.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Gs0LuPN UgSSdblux2 = l844Z4.ul9uLJUM(i2).UgSSdblux("target");
                if (UgSSdblux2.rj2oTU("path", "").equals("weights") && UgSSdblux2.f6rOkeW.containsKey("node")) {
                    Integer valueOf = Integer.valueOf(EffectDef_Vc02bE4.efpUr(UgSSdblux2, "node", null));
                    Object obj = hashMap.get(valueOf);
                    if (obj == null) {
                        obj = new HashSet();
                        hashMap.put(valueOf, obj);
                    }
                    ((Set) obj).add(Integer.valueOf(i));
                }
            }
            i++;
        }
        int size3 = arrayList.size();
        int i3 = 0;
        loop2: while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            i3++;
            int intValue = ((Number) obj2).intValue();
            Gs0LuPN ul9uLJUM2 = l844Z2.ul9uLJUM(intValue);
            if (ul9uLJUM2.f6rOkeW.containsKey("mesh")) {
                int efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "mesh", num);
                Gs0LuPN ul9uLJUM3 = l844Z3.ul9uLJUM(efpUr);
                owCtUf l844Z5 = ul9uLJUM3.l844Z("primitives");
                keVpa kevpa = num;
                owCtUf LyrUgTu2 = l844Z5.ul9uLJUM(0).LyrUgTu("targets");
                int size4 = LyrUgTu2 != null ? LyrUgTu2.f6rOkeW.size() : 0;
                if (size4 != 0) {
                    int i4 = size3;
                    if (1 > size4 || size4 >= 65) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return kevpa;
                    }
                    int size5 = l844Z5.f6rOkeW.size();
                    owCtUf owctuf2 = l844Z2;
                    int i5 = 0;
                    while (i5 < size5) {
                        int i6 = size5;
                        if (l844Z5.ul9uLJUM(i5).l844Z("targets").f6rOkeW.size() != size4) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return kevpa;
                        }
                        i5++;
                        size5 = i6;
                    }
                    owCtUf LyrUgTu3 = ul9uLJUM2.LyrUgTu("weights");
                    if (LyrUgTu3 == null) {
                        LyrUgTu3 = ul9uLJUM3.LyrUgTu("weights");
                    }
                    if (LyrUgTu3 != null && LyrUgTu3.f6rOkeW.size() != size4) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return kevpa;
                    }
                    Gs0LuPN wZgCypW = ul9uLJUM3.wZgCypW("extras");
                    owCtUf LyrUgTu4 = wZgCypW != null ? wZgCypW.LyrUgTu("targetNames") : kevpa;
                    int i7 = 0;
                    while (true) {
                        int Ads_i8 = i3;
                        if (i7 >= size4) {
                            num = kevpa;
                            size3 = i4;
                            l844Z2 = owctuf2;
                            break;
                        }
                        float whjgU2 = LyrUgTu3 != null ? (float) LyrUgTu3.whjgU(i7) : TimelineKeyframeEngine.ezDzCv6;
                        if (Math.abs(whjgU2) > Float.MAX_VALUE) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return kevpa;
                        }
                        if (intValue < 0 || intValue >= 4096 || i7 < 0 || i7 >= 64) {
                            break loop2;
                        }
                        String str = intValue + ":" + i7;
                        owCtUf owctuf3 = LyrUgTu3;
                        if (LyrUgTu4 == null || i7 >= LyrUgTu4.f6rOkeW.size()) {
                            owctuf = l844Z3;
                            pCMOplmOO2 = lwH0w.pCMOplmOO(i7 + 1, "Target ");
                        } else {
                            owctuf = l844Z3;
                            pCMOplmOO2 = LyrUgTu4.ETXmI(i7, "Target " + (i7 + 1));
                        }
                        String str2 = pCMOplmOO2;
                        String rj2oTU = ul9uLJUM2.rj2oTU("name", "");
                        String rj2oTU2 = ul9uLJUM3.rj2oTU("name", "");
                        Set set = (Set) hashMap.get(Integer.valueOf(intValue));
                        if (set == null) {
                            set = u3kuG.ADIKda;
                        }
                        yzolvGg.add(new OSGXH0Fd6(str, str2, intValue, efpUr, rj2oTU, rj2oTU2, whjgU2, set));
                        i7++;
                        ul9uLJUM3 = ul9uLJUM3;
                        i3 = Ads_i8;
                        LyrUgTu3 = owctuf3;
                        l844Z3 = owctuf;
                    }
                } else {
                    num = kevpa;
                }
            }
        }
        return Timeline_xc1.AAWjF6fH(yzolvGg);
    }

    public static final void wG8XtF(lPmhInb lpmhinb, int i, int i2, int i3) {
        lpmhinb.whjgU(i);
        lpmhinb.whjgU(i2);
        lpmhinb.whjgU(i3);
    }

    public static final void wZgCypW(List list, PoseTrack_A9wpCYS a9wpCYS, int i) {
        list.getClass();
        a9wpCYS.tGbU5au(1678538784);
        int i2 = (a9wpCYS.ADIKda(list) ? 4 : 2) | i;
        byte Ads_b = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(new xCKivj(6.0f, true, new EffectDef_bnwYWoiN(3, Ads_b)), DepthMeshTextureRenderer.rGxYDgGQl, a9wpCYS, 6);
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
            Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS, hnbcH, aeKBw8qF.ul9uLJUM, -2106449942, list);
            while (qLct9R1Ik.hasNext()) {
                PoseTrack_kDhNd.f6rOkeW(Timeline_an1.w1oFEcp8((oppTp4jub) qLct9R1Ik.next()), null, K1RHrz.wZgCypW(ag92vGOx1, 14.0f), XcKdE5p6S.vnhhF08tq, a9wpCYS, 3504, 0);
            }
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_tZXBp(list, i);
        }
    }

    public static final void whjgU(String str, float f, dLG4I dlg4i, ArrayList arrayList, Object obj, dLG4I dlg4i2, final long j, OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, NcFkgVSma ncFkgVSma, PoseTrack_A9wpCYS a9wpCYS, int i) {
        dlg4i.getClass();
        dlg4i2.getClass();
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(-71948206);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(arrayList) ? 2048 : 1024) | (a9wpCYS.ADIKda(obj) ? 16384 : 8192) | (a9wpCYS.UgSSdblux(j) ? 1048576 : 524288) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 536870912 : 268435456);
        boolean Ads_z = false;
        if (a9wpCYS.EdgpIq(i2 & 1, ((306783379 & i2) == 306783378 && ((a9wpCYS.ADIKda(ncFkgVSma) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            float tan = (float) (12.0d / Math.tan(Math.toRadians(((float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(f, 0.05f, 20.0f))) * 2.0d)) / 2.0d)));
            boolean z2 = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = null;
            if (z2 || NypfFTf == FIgRr.f6rOkeW) {
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 != null && S6reUTiS.f6rOkeW.contains(str2)) {
                    Ads_z = true;
                }
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.valueOf(Ads_z));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            Iterator it = ((!((Boolean) bcoboemnl.getValue()).booleanValue() || ncFkgVSma == null) ? arrayList : (List) ncFkgVSma.HFMOOd6dn).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((DzgBfVgY) next).getKey(), obj)) {
                    obj2 = next;
                    break;
                }
            }
            final DzgBfVgY dzgBfVgY = (DzgBfVgY) obj2;
            Timeline_UIHeku9.whjgU(oeH2scV0n, xxxbs8, null, EffectDef_ahYTF0COw.ABtCvv(797640890, new GDlMcAC() { // from class: IiKhkyxZ
                @Override // defpackage.GDlMcAC
                public final Object whjgU(Object obj3, Object obj4, Object obj5) {
                    PoseTrack_jmuqr jmuqrVar = (PoseTrack_jmuqr) obj3;
                    PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    jmuqrVar.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= a9wpCYS2.HFMOOd6dn(jmuqrVar) ? 4 : 2;
                    }
                    if (a9wpCYS2.EdgpIq(intValue & 1, (intValue & 19) != 18)) {
                        EffectDef_rFNUJbAal.l844Z(jmuqrVar, DzgBfVgY.this, j, 1L, null, null, null, null, a9wpCYS2, intValue & 14, 120);
                    } else {
                        a9wpCYS2.VIhQS3();
                    }
                    return RHta768t.f6rOkeW;
                }
            }, a9wpCYS), null, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-108851009, new PoseTrack_MDu537(ncFkgVSma, clntcv2m, bcoboemnl, arrayList, dlg4i2, obj, j, tan, dlg4i), a9wpCYS), a9wpCYS, 100666374 | ((i2 >> 24) & Token.DOT), 244);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new NvFI6C9l(str, f, dlg4i, arrayList, obj, dlg4i2, j, oeH2scV0n, xxxbs8, ncFkgVSma, i);
        }
    }

    public static final void yzolvGg(String str, long j, OeH2scV0n oeH2scV0n, PoseTrack_A9wpCYS a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-1063780137);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.ADIKda(oeH2scV0n) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            bXf5na.whjgU(EffectDef_ahYTF0COw.ABtCvv(-2056328025, new KWy4L(j, str), a9wpCYS), oeH2scV0n, null, null, null, false, null, null, a9wpCYS, ((i2 >> 3) & Token.DOT) | 6, 508);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new vvZbUG(str, j, oeH2scV0n, i, 1);
        }
    }
}
