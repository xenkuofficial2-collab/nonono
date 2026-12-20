package defpackage;

import android.app.Application;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Net_bTOPMZH implements nz, n71, m32 {
    public static final int[] VqSO4Lt = {2, 4, 8, 16, 32, 64, Token.CATCH, 256};
    public final Object AAWjF6fH;
    public final Object ADIKda;
    public final Object ETXmI;
    public Object K9OlLG;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object wZgCypW;
    public final Object yzolvGg;

    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0371 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Net_bTOPMZH(Gs0LuPN gs0LuPN, Graphics_YAHK1u yAHK1u, OeH2scV0n oeH2scV0n, PoseTrack_p9iBoa4Xc p9iboa4xc) {
        String str;
        float f;
        HashSet hashSet;
        owCtUf owctuf;
        int i;
        int i2;
        String str2;
        owCtUf owctuf2;
        int i3;
        int efpUr;
        String str3;
        int nextInt;
        Integer num;
        int efpUr2;
        Gs0LuPN gs0LuPN2 = gs0LuPN;
        oeH2scV0n.getClass();
        this.ADIKda = gs0LuPN2;
        this.AAWjF6fH = yAHK1u;
        OeH2scV0n oeH2scV0n2 = oeH2scV0n;
        this.QVd7WzeM = oeH2scV0n2;
        this.ETXmI = new PoseTrack_p9iBoa4Xc();
        owCtUf l844Z = gs0LuPN2.l844Z("nodes");
        this.yzolvGg = l844Z;
        this.LyrUgTu = new HashMap();
        this.wZgCypW = new HashMap();
        this.K9OlLG = new ArrayList();
        String str4 = "Failed requirement.";
        if (p9iboa4xc == null || p9iboa4xc.f6rOkeW != null) {
            owCtUf LyrUgTu = gs0LuPN2.LyrUgTu("animations");
            if (LyrUgTu != null) {
                ArrayList arrayList = LyrUgTu.f6rOkeW;
                if (arrayList.size() != 0) {
                    int intValue = (p9iboa4xc == null || (num = p9iboa4xc.f6rOkeW) == null) ? 0 : num.intValue();
                    if (intValue < 0 || intValue >= arrayList.size()) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        throw null;
                    }
                    this.ETXmI = new PoseTrack_p9iBoa4Xc(Integer.valueOf(intValue), p9iboa4xc != null ? p9iboa4xc.whjgU : TimelineKeyframeEngine.ezDzCv6);
                    Gs0LuPN ul9uLJUM = LyrUgTu.ul9uLJUM(intValue);
                    owCtUf LyrUgTu2 = ul9uLJUM.LyrUgTu("channels");
                    if (LyrUgTu2 != null) {
                        owCtUf l844Z2 = ul9uLJUM.l844Z("samplers");
                        ArrayList arrayList2 = l844Z2.f6rOkeW;
                        HashMap hashMap = new HashMap();
                        int size = arrayList2.size();
                        int i4 = 0;
                        int i5 = 0;
                        loop1: while (true) {
                            String str5 = "SCALAR";
                            if (i4 < size) {
                                oeH2scV0n2.f6rOkeW();
                                str3 = str4;
                                int efpUr3 = EffectDef_Vc02bE4.efpUr(l844Z2.ul9uLJUM(i4), "input", null);
                                int i6 = intValue;
                                if (EffectDef_Vc02bE4.efpUr(((Graphics_YAHK1u) this.AAWjF6fH).VqSO4Lt(efpUr3), "componentType", null) != 5126) {
                                    Analytics_hLre3N.wZgCypW(str3);
                                    throw null;
                                }
                                Integer valueOf = Integer.valueOf(i4);
                                ArrayList arrayList3 = arrayList2;
                                ArrayList LjzdkTaiR = Graphics_YAHK1u.LjzdkTaiR((Graphics_YAHK1u) this.AAWjF6fH, efpUr3, "SCALAR", 1, 24);
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(LjzdkTaiR, 10));
                                int size2 = LjzdkTaiR.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj = LjzdkTaiR.get(i7);
                                    i7++;
                                    arrayList4.add(Float.valueOf(((float[]) obj)[0]));
                                }
                                float[] yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList4);
                                if (yAWRFT8N[0] < TimelineKeyframeEngine.ezDzCv6) {
                                    break;
                                }
                                Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(1, yAWRFT8N.length);
                                if (!(rinpGNjq6 instanceof Collection) || !((Collection) rinpGNjq6).isEmpty()) {
                                    Iterator it = rinpGNjq6.iterator();
                                    do {
                                        vga4y9f vga4y9fVar = (vga4y9f) it;
                                        if (vga4y9fVar.QVd7WzeM) {
                                            nextInt = vga4y9fVar.nextInt();
                                        }
                                    } while (yAWRFT8N[nextInt] > yAWRFT8N[nextInt - 1]);
                                }
                                hashMap.put(valueOf, yAWRFT8N);
                                i4++;
                                oeH2scV0n2 = oeH2scV0n;
                                str4 = str3;
                                intValue = i6;
                                arrayList2 = arrayList3;
                            } else {
                                str = str4;
                                int Ads_i8 = intValue;
                                ArrayList arrayList5 = arrayList2;
                                if (hashMap.isEmpty()) {
                                    Analytics_hLre3N.wZgCypW(str);
                                    throw null;
                                }
                                if (p9iboa4xc != null) {
                                    f = p9iboa4xc.whjgU;
                                } else {
                                    Collection values = hashMap.values();
                                    values.getClass();
                                    Iterator it2 = values.iterator();
                                    if (!it2.hasNext()) {
                                        Analytics_hLre3N.yzolvGg();
                                        throw null;
                                    }
                                    float f2 = ((float[]) it2.next())[0];
                                    while (it2.hasNext()) {
                                        f2 = Math.min(f2, ((float[]) it2.next())[0]);
                                    }
                                    f = f2;
                                }
                                this.ETXmI = new PoseTrack_p9iBoa4Xc(Integer.valueOf(Ads_i8), f);
                                HashSet hashSet2 = new HashSet();
                                int size3 = LyrUgTu2.f6rOkeW.size();
                                int UI_i9 = 0;
                                while (UI_i9 < size3) {
                                    oeH2scV0n.f6rOkeW();
                                    Gs0LuPN ul9uLJUM2 = LyrUgTu2.ul9uLJUM(UI_i9);
                                    Gs0LuPN UgSSdblux = ul9uLJUM2.UgSSdblux("target");
                                    if (UgSSdblux.f6rOkeW.containsKey("node")) {
                                        int efpUr4 = EffectDef_Vc02bE4.efpUr(UgSSdblux, "node", null);
                                        if (efpUr4 < 0 || efpUr4 >= l844Z.f6rOkeW.size()) {
                                            Analytics_hLre3N.wZgCypW(str);
                                            throw null;
                                        }
                                        String pCMOplmOO = UgSSdblux.pCMOplmOO("path");
                                        i = size3;
                                        if (!hashSet2.add(new DataModel_yluye(Integer.valueOf(efpUr4), pCMOplmOO))) {
                                            Analytics_hLre3N.wZgCypW(str);
                                            throw null;
                                        }
                                        if (pCMOplmOO.equals("weights")) {
                                            hashSet = hashSet2;
                                        } else {
                                            hashSet = hashSet2;
                                            if (l844Z.ul9uLJUM(efpUr4).f6rOkeW.containsKey("matrix")) {
                                                EffectDef_mkhcLAB.Je7HgT("animated node matrix");
                                                throw null;
                                            }
                                        }
                                        switch (pCMOplmOO.hashCode()) {
                                            case -1840647503:
                                                owctuf = l844Z;
                                                i2 = UI_i9;
                                                if (!pCMOplmOO.equals("translation")) {
                                                    EffectDef_mkhcLAB.Je7HgT("animation path ".concat(EffectDef_mkhcLAB.VIhQS3(pCMOplmOO)));
                                                    throw null;
                                                }
                                                i3 = 3;
                                                efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "sampler", null);
                                                if (efpUr >= 0 || efpUr >= arrayList5.size()) {
                                                    Analytics_hLre3N.wZgCypW(str);
                                                    throw null;
                                                }
                                                Gs0LuPN ul9uLJUM3 = l844Z2.ul9uLJUM(efpUr);
                                                String rj2oTU = ul9uLJUM3.rj2oTU("interpolation", "LINEAR");
                                                str2 = str5;
                                                if (!oq9Xze3p.w1oFEcp8("STEP", "LINEAR", "CUBICSPLINE").contains(rj2oTU)) {
                                                    EffectDef_mkhcLAB.Je7HgT("interpolation ".concat(EffectDef_mkhcLAB.VIhQS3(rj2oTU)));
                                                    throw null;
                                                }
                                                owctuf2 = l844Z2;
                                                ArrayList LjzdkTaiR2 = Graphics_YAHK1u.LjzdkTaiR((Graphics_YAHK1u) this.AAWjF6fH, EffectDef_Vc02bE4.efpUr(ul9uLJUM3, "output", null), pCMOplmOO.equals("weights") ? str2 : lwH0w.pCMOplmOO(i3, "VEC"), pCMOplmOO.equals("weights") ? 1 : i3, 24);
                                                if (pCMOplmOO.equals("weights")) {
                                                    if (LjzdkTaiR2.size() % i3 != 0) {
                                                        Analytics_hLre3N.wZgCypW(str);
                                                        throw null;
                                                    }
                                                    int size4 = LjzdkTaiR2.size() / i3;
                                                    ArrayList arrayList6 = new ArrayList(size4);
                                                    for (int i10 = 0; i10 < size4; i10++) {
                                                        float[] fArr = new float[i3];
                                                        int i11 = 0;
                                                        while (i11 < i3) {
                                                            fArr[i11] = ((float[]) LjzdkTaiR2.get((i10 * i3) + i11))[0];
                                                            i11++;
                                                            i3 = i3;
                                                        }
                                                        arrayList6.add(fArr);
                                                    }
                                                    LjzdkTaiR2 = arrayList6;
                                                }
                                                HashMap hashMap2 = (HashMap) this.LyrUgTu;
                                                Integer valueOf2 = Integer.valueOf(efpUr4);
                                                Object obj2 = hashMap2.get(valueOf2);
                                                if (obj2 == null) {
                                                    obj2 = new HashMap();
                                                    hashMap2.put(valueOf2, obj2);
                                                }
                                                ((Map) obj2).put(pCMOplmOO, DepthMeshTextureRenderer.udFZ2CUi((float[]) P70L5.EdgpIq(Integer.valueOf(efpUr), hashMap), LjzdkTaiR2, rj2oTU, f, pCMOplmOO.equals("rotation")));
                                                break;
                                            case -40300674:
                                                owctuf = l844Z;
                                                i2 = UI_i9;
                                                if (!pCMOplmOO.equals("rotation")) {
                                                    EffectDef_mkhcLAB.Je7HgT("animation path ".concat(EffectDef_mkhcLAB.VIhQS3(pCMOplmOO)));
                                                    throw null;
                                                }
                                                i3 = 4;
                                                efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "sampler", null);
                                                if (efpUr >= 0) {
                                                    break;
                                                }
                                                Analytics_hLre3N.wZgCypW(str);
                                                throw null;
                                            case 109250890:
                                                owctuf = l844Z;
                                                i2 = UI_i9;
                                                if (!pCMOplmOO.equals("scale")) {
                                                    EffectDef_mkhcLAB.Je7HgT("animation path ".concat(EffectDef_mkhcLAB.VIhQS3(pCMOplmOO)));
                                                    throw null;
                                                }
                                                i3 = 3;
                                                efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "sampler", null);
                                                if (efpUr >= 0) {
                                                }
                                                Analytics_hLre3N.wZgCypW(str);
                                                throw null;
                                            case 1230441723:
                                                if (!pCMOplmOO.equals("weights")) {
                                                    EffectDef_mkhcLAB.Je7HgT("animation path ".concat(EffectDef_mkhcLAB.VIhQS3(pCMOplmOO)));
                                                    throw null;
                                                }
                                                owctuf = l844Z;
                                                i2 = UI_i9;
                                                i3 = gs0LuPN2.l844Z("meshes").ul9uLJUM(EffectDef_Vc02bE4.efpUr(l844Z.ul9uLJUM(efpUr4), "mesh", null)).l844Z("primitives").ul9uLJUM(i5).l844Z("targets").f6rOkeW.size();
                                                if (1 > i3 || i3 >= 65) {
                                                    Analytics_hLre3N.wZgCypW(str);
                                                    throw null;
                                                }
                                                efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "sampler", null);
                                                if (efpUr >= 0) {
                                                }
                                                Analytics_hLre3N.wZgCypW(str);
                                                throw null;
                                            default:
                                                EffectDef_mkhcLAB.Je7HgT("animation path ".concat(EffectDef_mkhcLAB.VIhQS3(pCMOplmOO)));
                                                throw null;
                                        }
                                    } else {
                                        hashSet = hashSet2;
                                        owctuf = l844Z;
                                        i = size3;
                                        i2 = UI_i9;
                                        str2 = str5;
                                        owctuf2 = l844Z2;
                                    }
                                    UI_i9 = i2 + 1;
                                    gs0LuPN2 = gs0LuPN;
                                    size3 = i;
                                    hashSet2 = hashSet;
                                    l844Z2 = owctuf2;
                                    l844Z = owctuf;
                                    str5 = str2;
                                    i5 = 0;
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW(str3);
                        throw null;
                    }
                }
            }
            str = "Failed requirement.";
            if ((p9iboa4xc != null ? p9iboa4xc.f6rOkeW : null) != null) {
                Analytics_hLre3N.wZgCypW("Requested animation Net_is missing");
                throw null;
            }
            owCtUf l844Z3 = ((Gs0LuPN) this.ADIKda).l844Z("scenes");
            efpUr2 = EffectDef_Vc02bE4.efpUr((Gs0LuPN) this.ADIKda, "scene", 0);
            if (efpUr2 >= 0 || efpUr2 >= l844Z3.f6rOkeW.size()) {
                Analytics_hLre3N.wZgCypW(str);
                throw null;
            }
            HashSet hashSet3 = new HashSet();
            owCtUf l844Z4 = l844Z3.ul9uLJUM(efpUr2).l844Z("nodes");
            int size5 = l844Z4.f6rOkeW.size();
            for (int i12 = 0; i12 < size5; i12++) {
                ezDzCv6(this, hashSet3, l844Z4.ezDzCv6(i12), new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f}, 0);
            }
            return;
        }
        str = "Failed requirement.";
        owCtUf l844Z32 = ((Gs0LuPN) this.ADIKda).l844Z("scenes");
        efpUr2 = EffectDef_Vc02bE4.efpUr((Gs0LuPN) this.ADIKda, "scene", 0);
        if (efpUr2 >= 0) {
        }
        Analytics_hLre3N.wZgCypW(str);
        throw null;
    }

    public static final void ezDzCv6(Net_bTOPMZH btopmzh, HashSet hashSet, int i, float[] fArr, int i2) {
        OeH2scV0n oeH2scV0n = (OeH2scV0n) btopmzh.QVd7WzeM;
        HashMap hashMap = (HashMap) btopmzh.wZgCypW;
        owCtUf owctuf = (owCtUf) btopmzh.yzolvGg;
        oeH2scV0n.f6rOkeW();
        if (i < 0 || i >= owctuf.f6rOkeW.size() || i2 > 64 || !hashSet.add(Integer.valueOf(i)) || hashMap.containsKey(Integer.valueOf(i))) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return;
        }
        Gs0LuPN ul9uLJUM = owctuf.ul9uLJUM(i);
        Map map = (Map) ((HashMap) btopmzh.LyrUgTu).get(Integer.valueOf(i));
        if (map == null) {
            map = LQieKsISC.ADIKda;
        }
        float[] BeCsUfuE = DepthMeshTextureRenderer.BeCsUfuE(fArr, Timeline_t78RT.vnhhF08tq(ul9uLJUM, map));
        hashMap.put(Integer.valueOf(i), BeCsUfuE);
        ((ArrayList) btopmzh.K9OlLG).add(Integer.valueOf(i));
        owCtUf LyrUgTu = owctuf.ul9uLJUM(i).LyrUgTu("children");
        int size = LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : 0;
        for (int i3 = 0; i3 < size; i3++) {
            LyrUgTu.getClass();
            ezDzCv6(btopmzh, hashSet, LyrUgTu.ezDzCv6(i3), BeCsUfuE, i2 + 1);
        }
        hashSet.remove(Integer.valueOf(i));
    }

    public void AAWjF6fH(int i, String str) {
        int[] iArr = (int[]) this.QVd7WzeM;
        iArr[0] = i;
        ((rE0U8N) this.ADIKda).ul9uLJUM(str, iArr, (float[]) this.AAWjF6fH);
    }

    public List ADIKda() {
        return oq9Xze3p.w1oFEcp8((ixQaRVkBD) this.ADIKda, (ixQaRVkBD) this.AAWjF6fH, (ixQaRVkBD) this.QVd7WzeM, (ixQaRVkBD) this.ETXmI, (ixQaRVkBD) this.yzolvGg, (ixQaRVkBD) this.LyrUgTu, (ixQaRVkBD) this.wZgCypW, (ixQaRVkBD) this.K9OlLG);
    }

    public void ETXmI(int i, float[] fArr) {
        fArr.getClass();
        int[] iArr = (int[]) this.QVd7WzeM;
        iArr[0] = i;
        ((rE0U8N) this.ADIKda).ul9uLJUM("matrix", iArr, fArr);
    }

    public w42 HFMOOd6dn(w42 w42Var, long j, final HashMap hashMap) {
        w42 UgSSdblux;
        Executor executor = (Executor) this.QVd7WzeM;
        oPISZ opisz = (oPISZ) this.ADIKda;
        bCaxHSD bcaxhsd = (bCaxHSD) this.wZgCypW;
        final Date date = new Date(System.currentTimeMillis());
        int i = 2;
        if (w42Var.AAWjF6fH()) {
            Date date2 = new Date(bcaxhsd.f6rOkeW.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(bCaxHSD.l844Z) ? false : date.before(new Date(TimeUnit.SECONDS.toMillis(j) + date2.getTime()))) {
                return PoseTrack_RG1xsfDXV.wZgCypW(new YziMe(2, null, null));
            }
        }
        Date date3 = bcaxhsd.f6rOkeW().whjgU;
        Date date4 = date.before(date3) ? date3 : null;
        if (date4 != null) {
            String str = "Fetch Net_is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime((date4.getTime() - date.getTime()) / 1000);
            date4.getTime();
            UgSSdblux = PoseTrack_RG1xsfDXV.LyrUgTu(new v35M3Cb3(str));
        } else {
            Net_H9416mMY h9416mMY = (Net_H9416mMY) opisz;
            final w42 ezDzCv6 = h9416mMY.ezDzCv6();
            final w42 ul9uLJUM = h9416mMY.ul9uLJUM();
            UgSSdblux = PoseTrack_RG1xsfDXV.v1apS(ezDzCv6, ul9uLJUM).UgSSdblux(executor, new zMWLs() { // from class: eUHLFLl
                @Override // defpackage.zMWLs
                public final Object HFMOOd6dn(w42 w42Var2) {
                    Net_bTOPMZH btopmzh = Net_bTOPMZH.this;
                    Date date5 = date;
                    HashMap hashMap2 = hashMap;
                    w42 w42Var3 = ezDzCv6;
                    if (!w42Var3.AAWjF6fH()) {
                        return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var3.HFMOOd6dn(), "Firebase Installations failed to get installation ID for fetch."));
                    }
                    w42 w42Var4 = ul9uLJUM;
                    if (!w42Var4.AAWjF6fH()) {
                        return PoseTrack_RG1xsfDXV.LyrUgTu(new NuDET4P(w42Var4.HFMOOd6dn(), "Firebase Installations failed to get installation auth token for fetch."));
                    }
                    try {
                        YziMe UgSSdblux2 = btopmzh.UgSSdblux((String) w42Var3.pCMOplmOO(), ((UHTL4) w42Var4.pCMOplmOO()).f6rOkeW, date5, hashMap2);
                        return UgSSdblux2.f6rOkeW != 0 ? PoseTrack_RG1xsfDXV.wZgCypW(UgSSdblux2) : ((Ynvd67L) btopmzh.yzolvGg).ul9uLJUM(UgSSdblux2.whjgU).QVd7WzeM((Executor) btopmzh.QVd7WzeM, new Net_UkNN4wF(2, UgSSdblux2));
                    } catch (B0iq3dAE e) {
                        return PoseTrack_RG1xsfDXV.LyrUgTu(e);
                    }
                }
            });
        }
        return UgSSdblux.UgSSdblux(executor, new MLInfer_ZNhSUO(this, i, date));
    }

    public void K9OlLG(float f, float f2, float f3, float f4, int i) {
        float[] fArr = (float[]) this.K9OlLG;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        VqSO4Lt(i, fArr);
    }

    public void LyrUgTu(double d, double d2, double d3, double d4, dLG4I dlg4i) {
        List list = (List) this.wZgCypW;
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = (i + size) / 2;
            if (((double[]) this.K9OlLG)[i2] < d) {
                i = i2 + 1;
            } else {
                size = i2;
            }
        }
        while (i < list.size()) {
            int i3 = i + 1;
            int intValue = ((Number) list.get(i)).intValue();
            if (((double[]) this.QVd7WzeM)[intValue] > d3) {
                return;
            }
            if (((double[]) this.yzolvGg)[intValue] >= d && ((double[]) this.LyrUgTu)[intValue] >= d2 && ((double[]) this.ETXmI)[intValue] <= d4) {
                dlg4i.invoke(Integer.valueOf(intValue));
            }
            i = i3;
        }
    }

    public void QVd7WzeM(int i, int i2, String str) {
        int[] iArr = (int[]) this.ETXmI;
        iArr[0] = i;
        iArr[1] = i2;
        ((rE0U8N) this.ADIKda).ul9uLJUM(str, iArr, (float[]) this.AAWjF6fH);
    }

    public YziMe UgSSdblux(String str, String str2, Date date, HashMap hashMap) {
        Date date2;
        String str3;
        try {
            HttpURLConnection whjgU = ((ConfigFetchHttpClient) this.LyrUgTu).whjgU();
            ConfigFetchHttpClient configFetchHttpClient = (ConfigFetchHttpClient) this.LyrUgTu;
            HashMap hashMap2 = new HashMap();
            try {
                if (((LBGuNyY) this.AAWjF6fH).get() != null) {
                    throw new ClassCastException();
                }
                String string = ((bCaxHSD) this.wZgCypW).f6rOkeW.getString("last_fetch_etag", null);
                if (((LBGuNyY) this.AAWjF6fH).get() != null) {
                    throw new ClassCastException();
                }
                date2 = date;
                YziMe fetch = configFetchHttpClient.fetch(whjgU, str, str2, hashMap2, string, hashMap, null, date2, ((bCaxHSD) this.wZgCypW).whjgU());
                ilvUW61U ilvuw61u = fetch.whjgU;
                if (ilvuw61u != null) {
                    bCaxHSD bcaxhsd = (bCaxHSD) this.wZgCypW;
                    long j = ilvuw61u.UgSSdblux;
                    synchronized (bcaxhsd.whjgU) {
                        bcaxhsd.f6rOkeW.edit().putLong("last_template_version", j).apply();
                    }
                }
                String str4 = fetch.ezDzCv6;
                if (str4 != null) {
                    bCaxHSD bcaxhsd2 = (bCaxHSD) this.wZgCypW;
                    synchronized (bcaxhsd2.whjgU) {
                        bcaxhsd2.f6rOkeW.edit().putString("last_fetch_etag", str4).apply();
                    }
                }
                ((bCaxHSD) this.wZgCypW).ul9uLJUM(0, bCaxHSD.UgSSdblux);
                return fetch;
            } catch (qWG4ljV e) {
                e = e;
                qWG4ljV qwg4ljv = e;
                int i = qwg4ljv.AAWjF6fH;
                bCaxHSD bcaxhsd3 = (bCaxHSD) this.wZgCypW;
                if (i == 429 || i == 502 || i == 503 || i == 504) {
                    bcaxhsd3.ul9uLJUM(bcaxhsd3.f6rOkeW().f6rOkeW + 1, new Date(date2.getTime() + (TimeUnit.MINUTES.toMillis(VqSO4Lt[Math.min(r13, 8) - 1]) / 2) + ((Random) this.ETXmI).nextInt((int) r1)));
                }
                xSxnOPZ f6rOkeW = bcaxhsd3.f6rOkeW();
                int i2 = qwg4ljv.AAWjF6fH;
                if (f6rOkeW.f6rOkeW > 1 || i2 == 429) {
                    f6rOkeW.whjgU.getTime();
                    throw new v35M3Cb3("Fetch was throttled.");
                }
                if (i2 == 401) {
                    str3 = "The request did not have the required credentials. Please make sure your google-services.json Net_is valid.";
                } else if (i2 == 403) {
                    str3 = "The user Net_is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
                } else {
                    if (i2 == 429) {
                        throw new NuDET4P("The throttled response from the server was not handled correctly by the FRC SDK.");
                    }
                    if (i2 != 500) {
                        switch (i2) {
                            case 502:
                            case 503:
                            case 504:
                                str3 = "The server Net_is unavailable. Please try again later.";
                                break;
                            default:
                                str3 = "The server returned an unexpected error.";
                                break;
                        }
                    } else {
                        str3 = "There was an internal server error.";
                    }
                }
                throw new qWG4ljV(qwg4ljv.AAWjF6fH, "Fetch failed: ".concat(str3), qwg4ljv);
            }
        } catch (qWG4ljV e2) {
            e = e2;
            date2 = date;
        }
    }

    public void VqSO4Lt(int i, float[] fArr) {
        fArr.getClass();
        int[] iArr = (int[]) this.QVd7WzeM;
        iArr[0] = i;
        ((rE0U8N) this.ADIKda).ul9uLJUM("vector4", iArr, fArr);
    }

    @Override // defpackage.n71
    public h2YQEP f6rOkeW() {
        un unVar = h32.YjE2wtb2.ul9uLJUM;
        Context context = (Context) this.ADIKda;
        C9ZOf8Kr8 c9ZOf8Kr8 = new C9ZOf8Kr8(0, 0, 0);
        MediaCodec_y40 y40Var = (MediaCodec_y40) this.ETXmI;
        ja jaVar = new ja();
        Graphics_he0 he0Var = (Graphics_he0) this.yzolvGg;
        UI_nn0 nn0Var = (UI_nn0) this.LyrUgTu;
        da0 da0Var = (da0) this.wZgCypW;
        UI_zs pCMOplmOO = un.pCMOplmOO(context, c9ZOf8Kr8, "", false, false, (UI_c6) this.AAWjF6fH, null, (vQk05GH) this.QVd7WzeM, null, y40Var, jaVar, null, null, he0Var, nn0Var, da0Var);
        fa faVar = new fa(pCMOplmOO);
        pCMOplmOO.WfEYtijf().wZgCypW = new g6(27, faVar);
        pCMOplmOO.loadUrl((String) this.K9OlLG);
        return faVar;
    }

    public void l844Z(boolean Ads_z) {
        int[] iArr = (int[]) this.yzolvGg;
        Arrays.fill(iArr, 0, iArr.length, Ads_z ? 1 : 0);
        ((rE0U8N) this.ADIKda).ul9uLJUM("colorMask", iArr, (float[]) this.AAWjF6fH);
    }

    public w42 pCMOplmOO(int i) {
        HashMap hashMap = new HashMap((Map) this.K9OlLG);
        hashMap.put("X-Firebase-RC-Fetch-Type", "REALTIME/" + i);
        return ((Ynvd67L) this.yzolvGg).whjgU().UgSSdblux((Executor) this.QVd7WzeM, new MLInfer_ZNhSUO(this, 3, hashMap));
    }

    public float[] qLct9R1Ik(int i, Gs0LuPN gs0LuPN, int i2) {
        Map map = (Map) ((HashMap) this.LyrUgTu).get(Integer.valueOf(i));
        float[] fArr = map != null ? (float[]) map.get("weights") : null;
        if (fArr != null) {
            if (fArr.length == i2) {
                return fArr;
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        owCtUf LyrUgTu = ((owCtUf) this.yzolvGg).ul9uLJUM(i).LyrUgTu("weights");
        if (LyrUgTu == null) {
            LyrUgTu = gs0LuPN.LyrUgTu("weights");
        }
        if (LyrUgTu != null && LyrUgTu.f6rOkeW.size() != i2) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] fArr2 = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr2[i3] = LyrUgTu != null ? (float) LyrUgTu.whjgU(i3) : TimelineKeyframeEngine.ezDzCv6;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            if (Math.abs(fArr2[i4]) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
        }
        return fArr2;
    }

    public void rGxYDgGQl(String str) {
        "Receive consent action: ".concat(String.valueOf(str));
        Uri parse = Uri.parse(str);
        String queryParameter = parse.getQueryParameter("action");
        String queryParameter2 = parse.getQueryParameter("args");
        nz[] nzVarArr = {this, (PoseTrack_BwRocq) this.LyrUgTu};
        m90 m90Var = (m90) this.yzolvGg;
        m90Var.getClass();
        m90Var.f6rOkeW.execute(new WorkMgr_Kbtp3P(11, queryParameter, queryParameter2, nzVarArr));
    }

    @Override // defpackage.o32
    /* renamed from: rj2oTU, reason: merged with bridge method [inline-methods] */
    public MLInfer_uJAF4F ul9uLJUM() {
        Application application = (Application) ((MediaCodec_q20) this.ADIKda).AAWjF6fH;
        Handler handler = yy.f6rOkeW;
        PoseTrack_WFQv2VwP.wG8XtF(handler);
        oTeQW oteqw = yy.whjgU;
        PoseTrack_WFQv2VwP.wG8XtF(oteqw);
        return new MLInfer_uJAF4F(application, handler, oteqw, (ce280h) ((l32) this.QVd7WzeM).ul9uLJUM(), (sg) ((l32) this.ETXmI).ul9uLJUM(), ((qw1) this.yzolvGg).f6rOkeW(), ((Graphics_hp) this.LyrUgTu).ul9uLJUM(), (m90) ((l32) this.wZgCypW).ul9uLJUM(), (Ads_nv) ((l32) this.K9OlLG).ul9uLJUM(), 13);
    }

    public void wZgCypW(float f, int i) {
        int[] iArr = (int[]) this.QVd7WzeM;
        iArr[0] = i;
        float[] fArr = (float[]) this.wZgCypW;
        fArr[0] = f;
        ((rE0U8N) this.ADIKda).ul9uLJUM("scalar", iArr, fArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
    
        if (r5.equals("non_personalized") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        r5 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0048, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_SUFFICIENT") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0051, code lost:
    
        if (r5.equals("personalized") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    @Override // defpackage.nz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean whjgU(String str, JSONObject jSONObject) {
        Dialog dialog;
        w5 w5Var;
        dnhQuq5 dnhquq5;
        p7 p7Var = (p7) this.wZgCypW;
        int i = 1;
        switch (str.hashCode()) {
            case -1370505102:
                if (!str.equals("load_complete")) {
                    return false;
                }
                m6 m6Var = (m6) p7Var.AAWjF6fH.getAndSet(null);
                if (m6Var != null) {
                    if (!p7Var.yzolvGg && !p7Var.LyrUgTu) {
                        Ads_nv nvVar = p7Var.UgSSdblux;
                        nvVar.f6rOkeW((Queue) nvVar.HFMOOd6dn.get(), 4, 5, null);
                    }
                    m6Var.HFMOOd6dn(p7Var);
                    return true;
                }
                return true;
            case -278739366:
                if (!str.equals("configure_app_assets")) {
                    return false;
                }
                ((Executor) this.QVd7WzeM).execute(new Graphics_ni(this, i));
                return true;
            case 150940456:
                if (!str.equals("browser")) {
                    return false;
                }
                String optString = jSONObject.optString("url");
                TextUtils.isEmpty(optString);
                Uri parse = Uri.parse(optString);
                if (parse.getScheme() == null) {
                    "Action[browser]: empty scheme: ".concat(String.valueOf(optString));
                }
                try {
                    ((gl) this.AAWjF6fH).startActivity(new Intent("android.intent.action.VIEW", parse));
                    return true;
                } catch (ActivityNotFoundException unused) {
                    "Action[browser]: can not open url: ".concat(String.valueOf(optString));
                    return true;
                }
            case 1671672458:
                if (!str.equals("dismiss")) {
                    return false;
                }
                String optString2 = jSONObject.optString("status");
                switch (optString2.hashCode()) {
                    case -954325659:
                        break;
                    case -258041904:
                        break;
                    case 429411856:
                        break;
                    case 467888915:
                        break;
                    case 1666911234:
                        break;
                    case 1725474845:
                        if (optString2.equals("CONSENT_SIGNAL_NOT_REQUIRED")) {
                            int i2 = 1;
                            Dialog dialog2 = p7Var.HFMOOd6dn;
                            if (dialog2 != null) {
                                dialog2.dismiss();
                                p7Var.HFMOOd6dn = null;
                            }
                            p7Var.whjgU.f6rOkeW = null;
                            w5 w5Var2 = (w5) p7Var.ETXmI.getAndSet(null);
                            if (w5Var2 != null) {
                                w5Var2.AAWjF6fH.f6rOkeW.unregisterActivityLifecycleCallbacks(w5Var2);
                            }
                            dnhQuq5 dnhquq52 = (dnhQuq5) p7Var.QVd7WzeM.getAndSet(null);
                            if (dnhquq52 != null) {
                                p7Var.ezDzCv6.whjgU.edit().putInt("consent_status", i2).commit();
                                dnhquq52.f6rOkeW();
                                break;
                            }
                        }
                        ft0 ft0Var = new ft0(1, "We are getting something wrong with the webview.");
                        dialog = p7Var.HFMOOd6dn;
                        if (dialog != null) {
                            dialog.dismiss();
                            p7Var.HFMOOd6dn = null;
                        }
                        p7Var.whjgU.f6rOkeW = null;
                        w5Var = (w5) p7Var.ETXmI.getAndSet(null);
                        if (w5Var != null) {
                            w5Var.AAWjF6fH.f6rOkeW.unregisterActivityLifecycleCallbacks(w5Var);
                        }
                        dnhquq5 = (dnhQuq5) p7Var.QVd7WzeM.getAndSet(null);
                        if (dnhquq5 != null) {
                            p7Var.ul9uLJUM(ft0Var);
                            ft0Var.f6rOkeW();
                            dnhquq5.f6rOkeW();
                            break;
                        }
                        break;
                    default:
                        ft0 ft0Var2 = new ft0(1, "We are getting something wrong with the webview.");
                        dialog = p7Var.HFMOOd6dn;
                        if (dialog != null) {
                        }
                        p7Var.whjgU.f6rOkeW = null;
                        w5Var = (w5) p7Var.ETXmI.getAndSet(null);
                        if (w5Var != null) {
                        }
                        dnhquq5 = (dnhQuq5) p7Var.QVd7WzeM.getAndSet(null);
                        if (dnhquq5 != null) {
                        }
                        break;
                }
                return true;
            default:
                return false;
        }
    }

    public void yzolvGg(int i, int i2, int i3, int i4) {
        int[] iArr = (int[]) this.LyrUgTu;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = 5126;
        iArr[3] = 0;
        iArr[4] = i3;
        iArr[5] = i4;
        ((rE0U8N) this.ADIKda).ul9uLJUM("attributePointer", iArr, (float[]) this.AAWjF6fH);
    }

    @Override // defpackage.nz
    /* renamed from: f6rOkeW, reason: collision with other method in class */
    public Executor mo9f6rOkeW() {
        Handler handler = (Handler) this.ETXmI;
        Objects.requireNonNull(handler);
        return new wQbYB0Rfh(handler, 4);
    }

    public /* synthetic */ Net_bTOPMZH(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
        this.LyrUgTu = obj6;
        this.wZgCypW = obj7;
        this.K9OlLG = obj8;
    }

    public Net_bTOPMZH(oc864eBag oc864ebag, Yuw8yeiD yuw8yeiD) {
        oc864ebag.getClass();
        this.ADIKda = oc864ebag;
        int[] iArr = new UI_pgcbZE(oc864ebag, yuw8yeiD).f6rOkeW;
        this.AAWjF6fH = iArr;
        this.QVd7WzeM = new int[iArr.length + 1];
        this.yzolvGg = new int[iArr.length + 1];
        this.LyrUgTu = new int[iArr.length];
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i = 0; i < length; i++) {
            iArr2[i] = -1;
        }
        this.wZgCypW = iArr2;
        this.K9OlLG = new ArrayList();
        int efpUr = EffectDef_P7QN3tBz.efpUr(0, ((oc864eBag) this.ADIKda).whjgU.length - 1, 3);
        if (efpUr >= 0) {
            int i2 = 0;
            while (true) {
                if (i2 % 12288 == 0) {
                    yuw8yeiD.f6rOkeW();
                }
                for (int i3 = 0; i3 < 3; i3++) {
                    int[] iArr3 = (int[]) this.QVd7WzeM;
                    int i4 = ((int[]) this.AAWjF6fH)[((oc864eBag) this.ADIKda).whjgU[i2 + i3]] + 1;
                    iArr3[i4] = iArr3[i4] + 2;
                }
                if (i2 == efpUr) {
                    break;
                } else {
                    i2 += 3;
                }
            }
        }
        int length2 = ((int[]) this.AAWjF6fH).length;
        int i5 = 0;
        while (i5 < length2) {
            int[] iArr4 = (int[]) this.QVd7WzeM;
            int i6 = i5 + 1;
            iArr4[i6] = iArr4[i6] + iArr4[i5];
            int[] iArr5 = (int[]) this.yzolvGg;
            int i7 = ((int[]) this.AAWjF6fH)[i5] + 1;
            iArr5[i7] = iArr5[i7] + 1;
            i5 = i6;
        }
        int length3 = ((int[]) this.AAWjF6fH).length;
        int Ads_i8 = 0;
        while (Ads_i8 < length3) {
            int[] iArr6 = (int[]) this.yzolvGg;
            int UI_i9 = Ads_i8 + 1;
            iArr6[UI_i9] = iArr6[UI_i9] + iArr6[Ads_i8];
            Ads_i8 = UI_i9;
        }
        this.ETXmI = new int[vgE25n5N.RB9Whqf((int[]) this.QVd7WzeM)];
        int[] iArr7 = (int[]) this.QVd7WzeM;
        int[] copyOf = Arrays.copyOf(iArr7, iArr7.length);
        int[] iArr8 = (int[]) this.yzolvGg;
        int[] copyOf2 = Arrays.copyOf(iArr8, iArr8.length);
        int length4 = ((int[]) this.AAWjF6fH).length;
        for (int i10 = 0; i10 < length4; i10++) {
            int[] iArr9 = (int[]) this.LyrUgTu;
            int i11 = ((int[]) this.AAWjF6fH)[i10];
            int i12 = copyOf2[i11];
            copyOf2[i11] = i12 + 1;
            iArr9[i12] = i10;
        }
        int efpUr2 = EffectDef_P7QN3tBz.efpUr(0, ((oc864eBag) this.ADIKda).whjgU.length - 1, 3);
        if (efpUr2 >= 0) {
            int i13 = 0;
            while (true) {
                if (i13 % 12288 == 0) {
                    yuw8yeiD.f6rOkeW();
                }
                int[] iArr10 = (int[]) this.AAWjF6fH;
                int[] iArr11 = ((oc864eBag) this.ADIKda).whjgU;
                int i14 = iArr10[iArr11[i13]];
                int i15 = iArr10[iArr11[i13 + 1]];
                int i16 = iArr10[iArr11[i13 + 2]];
                int[] iArr12 = (int[]) this.ETXmI;
                int i17 = copyOf[i14];
                copyOf[i14] = i17 + 1;
                iArr12[i17] = i15;
                int i18 = copyOf[i14];
                copyOf[i14] = i18 + 1;
                iArr12[i18] = i16;
                int i19 = copyOf[i15];
                copyOf[i15] = i19 + 1;
                iArr12[i19] = i14;
                int i20 = copyOf[i15];
                copyOf[i15] = i20 + 1;
                iArr12[i20] = i16;
                int DataModel_i21 = copyOf[i16];
                copyOf[i16] = DataModel_i21 + 1;
                iArr12[DataModel_i21] = i14;
                int i22 = copyOf[i16];
                copyOf[i16] = i22 + 1;
                iArr12[i22] = i15;
                if (i13 == efpUr2) {
                    break;
                } else {
                    i13 += 3;
                }
            }
        }
        int[] iArr13 = (int[]) this.AAWjF6fH;
        int[] iArr14 = new int[iArr13.length];
        int length5 = iArr13.length;
        for (int i23 = 0; i23 < length5; i23++) {
            if (i23 % 4096 == 0) {
                yuw8yeiD.f6rOkeW();
            }
            if (((int[]) this.AAWjF6fH)[i23] == i23 && ((int[]) this.wZgCypW)[i23] < 0) {
                int size = ((ArrayList) this.K9OlLG).size();
                iArr14[0] = i23;
                ((int[]) this.wZgCypW)[i23] = size;
                int i24 = 1;
                int i25 = 0;
                int i26 = 0;
                while (i25 < i24) {
                    if (i25 % 4096 == 0) {
                        yuw8yeiD.f6rOkeW();
                    }
                    int i27 = i25 + 1;
                    int i28 = iArr14[i25];
                    int[] iArr15 = (int[]) this.yzolvGg;
                    int i29 = i28 + 1;
                    i26 += iArr15[i29] - iArr15[i28];
                    int[] iArr16 = (int[]) this.QVd7WzeM;
                    int i30 = iArr16[i29];
                    for (int i31 = iArr16[i28]; i31 < i30; i31++) {
                        int i32 = ((int[]) this.ETXmI)[i31];
                        int[] iArr17 = (int[]) this.wZgCypW;
                        if (iArr17[i32] < 0) {
                            iArr17[i32] = size;
                            iArr14[i24] = i32;
                            i24++;
                        }
                    }
                    i25 = i27;
                }
                ((ArrayList) this.K9OlLG).add(Integer.valueOf(i26));
            }
        }
    }

    public Net_bTOPMZH(Application application, gl glVar, Handler handler, Executor executor, m90 m90Var, PoseTrack_BwRocq bwRocq, p7 p7Var, ce280h ce280hVar) {
        this.ADIKda = application;
        this.AAWjF6fH = glVar;
        this.ETXmI = handler;
        this.QVd7WzeM = executor;
        this.yzolvGg = m90Var;
        this.LyrUgTu = bwRocq;
        this.wZgCypW = p7Var;
        this.K9OlLG = ce280hVar;
    }

    public Net_bTOPMZH(rE0U8N re0u8n) {
        re0u8n.getClass();
        this.ADIKda = re0u8n;
        this.AAWjF6fH = new float[0];
        this.QVd7WzeM = new int[1];
        this.ETXmI = new int[2];
        this.yzolvGg = new int[4];
        this.LyrUgTu = new int[6];
        this.wZgCypW = new float[1];
        this.K9OlLG = new float[4];
    }

    public Net_bTOPMZH(ixQaRVkBD ixqarvkbd, ixQaRVkBD ixqarvkbd2, ixQaRVkBD ixqarvkbd3, ixQaRVkBD ixqarvkbd4, ixQaRVkBD ixqarvkbd5, ixQaRVkBD ixqarvkbd6, ixQaRVkBD ixqarvkbd7, ixQaRVkBD ixqarvkbd8) {
        ixqarvkbd.getClass();
        ixqarvkbd2.getClass();
        ixqarvkbd3.getClass();
        ixqarvkbd4.getClass();
        ixqarvkbd5.getClass();
        ixqarvkbd6.getClass();
        ixqarvkbd7.getClass();
        ixqarvkbd8.getClass();
        this.ADIKda = ixqarvkbd;
        this.AAWjF6fH = ixqarvkbd2;
        this.QVd7WzeM = ixqarvkbd3;
        this.ETXmI = ixqarvkbd4;
        this.yzolvGg = ixqarvkbd5;
        this.LyrUgTu = ixqarvkbd6;
        this.wZgCypW = ixqarvkbd7;
        this.K9OlLG = ixqarvkbd8;
    }

    public Net_bTOPMZH(rENLZK renlzk, double[] dArr) {
        List<int[]> list = renlzk.whjgU;
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            i2 += ((int[]) it.next()).length;
        }
        this.ADIKda = new int[i2];
        this.AAWjF6fH = new int[i2];
        this.QVd7WzeM = new double[i2];
        this.ETXmI = new double[i2];
        this.yzolvGg = new double[i2];
        this.LyrUgTu = new double[i2];
        int i3 = 0;
        for (int[] iArr : list) {
            int length = iArr.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = iArr[i4];
                i4++;
                int i6 = iArr[i4 % iArr.length];
                ((int[]) this.ADIKda)[i3] = i5;
                ((int[]) this.AAWjF6fH)[i3] = i6;
                int i7 = i5 * 2;
                int Ads_i8 = i6 * 2;
                ((double[]) this.QVd7WzeM)[i3] = Math.min(dArr[i7], dArr[Ads_i8]);
                ((double[]) this.yzolvGg)[i3] = Math.max(dArr[i7], dArr[Ads_i8]);
                int UI_i9 = i7 + 1;
                int i10 = Ads_i8 + 1;
                ((double[]) this.ETXmI)[i3] = Math.min(dArr[UI_i9], dArr[i10]);
                ((double[]) this.LyrUgTu)[i3] = Math.max(dArr[UI_i9], dArr[i10]);
                i3++;
            }
        }
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(vgE25n5N.tbvUv((int[]) this.ADIKda), new pLeqNID(10, new pLeqNID(9, this)));
        this.wZgCypW = pKfbhz1;
        this.K9OlLG = new double[((int[]) this.ADIKda).length];
        int size = pKfbhz1.size();
        while (i < size) {
            double[] dArr2 = (double[]) this.K9OlLG;
            dArr2[i] = Math.max(i == 0 ? Double.NEGATIVE_INFINITY : dArr2[i - 1], ((double[]) this.yzolvGg)[((Number) ((List) this.wZgCypW).get(i)).intValue()]);
            i++;
        }
    }

    public Net_bTOPMZH(Context context, NUGcc17J nUGcc17J, OfzvRP ofzvRP, WorkMgr_QuMH90fp quMH90fp, WorkDatabase workDatabase, WorkMgr_JfxwV jfxwV, ArrayList arrayList) {
        this.K9OlLG = new UI_un0(26);
        this.ADIKda = context.getApplicationContext();
        this.QVd7WzeM = ofzvRP;
        this.AAWjF6fH = quMH90fp;
        this.ETXmI = nUGcc17J;
        this.yzolvGg = workDatabase;
        this.LyrUgTu = jfxwV;
        this.wZgCypW = arrayList;
    }

    public Net_bTOPMZH(inNtt inntt) {
        this.ADIKda = BVWVeKmIb.pKfbhz1(inntt.f6rOkeW, new H6eEapd(12));
        this.AAWjF6fH = BVWVeKmIb.pKfbhz1(inntt.whjgU, new H6eEapd(13));
        this.QVd7WzeM = BVWVeKmIb.pKfbhz1(inntt.ezDzCv6, new H6eEapd(14));
        this.ETXmI = BVWVeKmIb.pKfbhz1(inntt.ul9uLJUM, new H6eEapd(15));
        this.yzolvGg = BVWVeKmIb.pKfbhz1(inntt.l844Z, new H6eEapd(16));
        this.LyrUgTu = BVWVeKmIb.pKfbhz1(inntt.UgSSdblux, new H6eEapd(17));
        this.wZgCypW = BVWVeKmIb.pKfbhz1(inntt.ADIKda, new H6eEapd(18));
        this.K9OlLG = BVWVeKmIb.pKfbhz1(inntt.AAWjF6fH, new H6eEapd(19));
    }
}
