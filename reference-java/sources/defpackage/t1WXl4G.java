package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t1WXl4G {
    public static final t1WXl4G whjgU = new t1WXl4G();
    public final /* synthetic */ Timeline_EckHGY f6rOkeW = Timeline_EckHGY.f6rOkeW;

    public final JFQRMx HFMOOd6dn() {
        this.f6rOkeW.getClass();
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            Timeline_EckHGY.HFMOOd6dn++;
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            Collection<e1XgQsvpp> values = Timeline_EckHGY.l844Z.values();
            values.getClass();
            for (e1XgQsvpp e1xgqsvpp : values) {
                ArrayList arrayList = e1xgqsvpp.whjgU;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hashMap2.put(((ObpsH) obj).f6rOkeW, e1xgqsvpp.f6rOkeW.pCMOplmOO);
                }
                if (e1xgqsvpp.f6rOkeW()) {
                    hashMap.putAll(e1xgqsvpp.ul9uLJUM);
                }
            }
            JFQRMx jFQRMx = new JFQRMx(hashMap, hashMap2, 3);
            gugbw1my.A05T2PMh();
            return jFQRMx;
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public final void UgSSdblux(JFQRMx jFQRMx) {
        this.f6rOkeW.getClass();
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            if (jFQRMx.AAWjF6fH) {
                return;
            }
            jFQRMx.AAWjF6fH = true;
            int i = Timeline_EckHGY.HFMOOd6dn - 1;
            Timeline_EckHGY.HFMOOd6dn = i;
            if (i <= 0) {
                Timeline_EckHGY.HFMOOd6dn = 0;
                while (true) {
                    JAvXTOIr7 jAvXTOIr7 = Timeline_EckHGY.pCMOplmOO;
                    if (jAvXTOIr7.isEmpty()) {
                        break;
                    } else {
                        ((OeH2scV0n) jAvXTOIr7.removeFirst()).f6rOkeW();
                    }
                }
            }
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public final boolean ezDzCv6(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        return str.startsWith("plg:");
    }

    public final ArrayList f6rOkeW() {
        this.f6rOkeW.getClass();
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            Collection values = Timeline_EckHGY.l844Z.values();
            values.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : values) {
                if (((e1XgQsvpp) obj).f6rOkeW()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                kD6XDyk.rinpGNjq6(((e1XgQsvpp) obj2).whjgU, arrayList2);
            }
            gugbw1my.A05T2PMh();
            return arrayList2;
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    public final FwjSc l844Z(String str) {
        str.getClass();
        this.f6rOkeW.getClass();
        DataModel_yluye UgSSdblux = Timeline_EckHGY.UgSSdblux(str);
        if (UgSSdblux == null) {
            return null;
        }
        String str2 = (String) UgSSdblux.AAWjF6fH;
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            e1XgQsvpp e1xgqsvpp = (e1XgQsvpp) Timeline_EckHGY.l844Z.get(str2);
            return e1xgqsvpp != null ? e1xgqsvpp.f6rOkeW : null;
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public final ObpsH pCMOplmOO(String str) {
        DataModel_yluye UgSSdblux;
        str.getClass();
        this.f6rOkeW.getClass();
        ObpsH obpsH = null;
        if (!str.startsWith("plg:") || (UgSSdblux = Timeline_EckHGY.UgSSdblux(str)) == null) {
            return null;
        }
        String str2 = (String) UgSSdblux.AAWjF6fH;
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            e1XgQsvpp e1xgqsvpp = (e1XgQsvpp) Timeline_EckHGY.l844Z.get(str2);
            if (e1xgqsvpp == null) {
                return null;
            }
            if (e1xgqsvpp.f6rOkeW()) {
                obpsH = (ObpsH) e1xgqsvpp.ul9uLJUM.get(str);
            }
            return obpsH;
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public final void ul9uLJUM(Context context) {
        context.getClass();
        this.f6rOkeW.getClass();
        String absolutePath = new File(context.getFilesDir(), "plugins").getAbsolutePath();
        if (absolutePath == null) {
            return;
        }
        Timeline_EckHGY.whjgU(new cRxkcb(absolutePath, 0));
    }

    public final hzRRQgXEW whjgU(Context context, byte[] bArr) {
        String str;
        context.getClass();
        this.f6rOkeW.getClass();
        UI_ktUO5n5xH f6rOkeW = Timeline_EckHGY.f6rOkeW(context, bArr);
        List<GSvX4M34i> list = (List) f6rOkeW.QVd7WzeM;
        V1flrAY6 v1flrAY6 = (V1flrAY6) f6rOkeW.ETXmI;
        MMkv7 mMkv7 = (MMkv7) f6rOkeW.AAWjF6fH;
        ArrayList arrayList = mMkv7.whjgU;
        FwjSc fwjSc = mMkv7.f6rOkeW;
        if (fwjSc == null || !arrayList.isEmpty() || fwjSc == null || v1flrAY6 == null) {
            return new zqVweP(arrayList);
        }
        gUgBW1mY gugbw1my = Timeline_EckHGY.whjgU;
        gugbw1my.DeqBrqJkz();
        try {
            String str2 = Timeline_EckHGY.UgSSdblux;
            gugbw1my.A05T2PMh();
            if (str2 == null) {
                return new zqVweP(Timeline_xc1.LjzdkTaiR(new rZajfrK("install.unsupported", "plugins are not supported on this platform", 12, (String) null)));
            }
            String str3 = v1flrAY6.ezDzCv6;
            String str4 = str2 + "/.staging/" + str3;
            Timeline_t78RT.K9OlLG(str4);
            for (GSvX4M34i gSvX4M34i : list) {
                if (!Timeline_t78RT.M2b6zB(v9PYFr2V.ETXmI(str4, "/pack/", gSvX4M34i.f6rOkeW), gSvX4M34i.whjgU)) {
                    Timeline_t78RT.K9OlLG(str4);
                    return new zqVweP(Timeline_xc1.LjzdkTaiR(new rZajfrK("install.write", lwH0w.ETXmI("could not write ", gSvX4M34i.f6rOkeW), 12, (String) null)));
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            Timeline_t78RT.M2b6zB(str4.concat("/.meta"), T2AXuk0.IexGxNR("{\"installedAtMs\": " + currentTimeMillis + "}"));
            if (!fwjSc.QVd7WzeM) {
                Timeline_t78RT.M2b6zB(str4.concat("/.disabled"), new byte[0]);
            }
            GLRender_lv1 lv1Var = (GLRender_lv1) f6rOkeW.yzolvGg;
            Timeline_EckHGY.whjgU(new NndLk2(str2, str3, str4, (lv1Var != null ? (ARK7g) lv1Var.AAWjF6fH : null) == ARK7g.ADIKda, 7));
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            String LyrUgTu = lwH0w.LyrUgTu("/", str3, "/pack/icon.png", sb);
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (EffectDef_kpF3wsvz.efpUr(((GSvX4M34i) it.next()).f6rOkeW, "icon.png")) {
                        str = LyrUgTu;
                        break;
                    }
                }
            }
            str = null;
            return new RrV2oAJL(FwjSc.f6rOkeW(fwjSc, false, currentTimeMillis, str, 2047), mMkv7.ezDzCv6);
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }
}
