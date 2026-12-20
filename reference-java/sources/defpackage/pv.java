package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Base64OutputStream;
import android.util.JsonWriter;
import android.util.Xml;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import org.mozilla.javascript.Token;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public final /* synthetic */ class pv implements hNSQ3YVwM, aPoUV194k, y71, zMWLs, yt1 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object QVd7WzeM;

    public pv(int i, int i2) {
        this.ADIKda = i2;
        switch (i2) {
            case 8:
                this.QVd7WzeM = new k9(3);
                this.AAWjF6fH = i;
                break;
            default:
                this.AAWjF6fH = i;
                this.QVd7WzeM = new LinkedHashMap();
                break;
        }
    }

    private final void ETXmI(Throwable th) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e2, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r2.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static pv f6rOkeW(Resources resources, int i, Resources.Theme theme) {
        int next;
        int i2;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        Object radialGradient;
        int i6;
        TypedArray obtainStyledAttributes;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            i2 = 1;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        Object obj = null;
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                return new pv(obj, kJmvDcAZS.whjgU(resources, xml, asAttributeSet, theme).getDefaultColor(), i2);
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        int[] iArr = BzknUw7s.ul9uLJUM;
        TypedArray obtainAttributes = theme == null ? resources.obtainAttributes(asAttributeSet, iArr) : theme.obtainStyledAttributes(asAttributeSet, iArr, 0, 0);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? obtainAttributes.getFloat(8, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? obtainAttributes.getFloat(9, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? obtainAttributes.getFloat(10, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? obtainAttributes.getFloat(11, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        float UI_f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? obtainAttributes.getFloat(3, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? obtainAttributes.getFloat(4, TimelineKeyframeEngine.ezDzCv6) : 0.0f;
        int i7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? obtainAttributes.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? obtainAttributes.getColor(0, 0) : 0;
        boolean Ads_z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? obtainAttributes.getColor(7, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null) {
            i3 = 0;
            i4 = obtainAttributes.getColor(1, 0);
        } else {
            i3 = 0;
            i4 = 0;
        }
        int Ads_i8 = 1;
        int UI_i9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? obtainAttributes.getInt(6, i3) : 0;
        float Ads_f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? obtainAttributes.getFloat(5, TimelineKeyframeEngine.ezDzCv6) : TimelineKeyframeEngine.ezDzCv6;
        obtainAttributes.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = Ads_f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f3;
            if (next2 == Ads_i8) {
                f2 = f4;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f4;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                int[] iArr2 = BzknUw7s.l844Z;
                if (theme == null) {
                    obtainStyledAttributes = resources.obtainAttributes(asAttributeSet, iArr2);
                    i6 = 0;
                } else {
                    i6 = 0;
                    obtainStyledAttributes = theme.obtainStyledAttributes(asAttributeSet, iArr2, 0, 0);
                }
                boolean hasValue = obtainStyledAttributes.hasValue(i6);
                boolean hasValue2 = obtainStyledAttributes.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color3 = obtainStyledAttributes.getColor(0, 0);
                float f11 = obtainStyledAttributes.getFloat(1, TimelineKeyframeEngine.ezDzCv6);
                obtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color3));
                arrayList.add(Float.valueOf(f11));
            }
            f3 = f;
            f4 = f2;
            Ads_i8 = 1;
        }
        WorkMgr_UtE8I3HR0 utE8I3HR0 = arrayList2.size() > 0 ? new WorkMgr_UtE8I3HR0(arrayList2, arrayList) : null;
        if (utE8I3HR0 == null) {
            utE8I3HR0 = Ads_z ? new WorkMgr_UtE8I3HR0(color, color2, i4) : new WorkMgr_UtE8I3HR0(color, i4);
        }
        if (i7 != 1) {
            if (i7 != 2) {
                radialGradient = new LinearGradient(f, f2, f5, f6, (int[]) utE8I3HR0.AAWjF6fH, (float[]) utE8I3HR0.QVd7WzeM, UI_i9 != 1 ? UI_i9 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
            } else {
                radialGradient = new SweepGradient(UI_f7, f8, (int[]) utE8I3HR0.AAWjF6fH, (float[]) utE8I3HR0.QVd7WzeM);
            }
            i5 = 1;
        } else {
            if (f10 <= TimelineKeyframeEngine.ezDzCv6) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            i5 = 1;
            radialGradient = new RadialGradient(UI_f7, f8, f10, (int[]) utE8I3HR0.AAWjF6fH, (float[]) utE8I3HR0.QVd7WzeM, UI_i9 != 1 ? UI_i9 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR : Shader.TileMode.REPEAT);
        }
        return new pv(radialGradient, 0, i5);
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public String AAWjF6fH(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        ?? r3 = 0;
        for (int i = 0; i < size; i++) {
            sb.append(((String) arrayList.get(i)).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] split = sb.toString().split("\n");
        if (split.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        int i2 = this.AAWjF6fH;
        PriorityQueue priorityQueue = new PriorityQueue(i2, new fLotV250(17));
        int i3 = 0;
        while (i3 < split.length) {
            String[] udFZ2CUi = EffectDef_BglaSBzKQ.udFZ2CUi(split[i3], r3);
            if (udFZ2CUi.length != 0) {
                int length = udFZ2CUi.length;
                if (length < 6) {
                    PoseTrack_Ws70Ncn.lfEweIeJ(i2, PoseTrack_Ws70Ncn.HyZdy(udFZ2CUi, length), PoseTrack_Ws70Ncn.IexGxNR(udFZ2CUi, r3, length), length, priorityQueue);
                } else {
                    long HyZdy = PoseTrack_Ws70Ncn.HyZdy(udFZ2CUi, 6);
                    PoseTrack_Ws70Ncn.lfEweIeJ(i2, HyZdy, PoseTrack_Ws70Ncn.IexGxNR(udFZ2CUi, r3, 6), 6, priorityQueue);
                    int i4 = 1;
                    while (true) {
                        int length2 = udFZ2CUi.length;
                        if (i4 < length2 - 5) {
                            int jFnKp = EffectDef_BglaSBzKQ.jFnKp(udFZ2CUi[i4 - 1]);
                            int jFnKp2 = EffectDef_BglaSBzKQ.jFnKp(udFZ2CUi[i4 + 5]);
                            int i5 = i4;
                            String[] strArr = split;
                            String IexGxNR = PoseTrack_Ws70Ncn.IexGxNR(udFZ2CUi, i5, 6);
                            HyZdy = (((jFnKp2 + 2147483647L) % 1073807359) + (((((HyZdy + 1073807359) - ((((jFnKp + 2147483647L) % 1073807359) * PoseTrack_Ws70Ncn.BeCsUfuE(5, 16785407L)) % 1073807359)) % 1073807359) * 16785407) % 1073807359)) % 1073807359;
                            PoseTrack_Ws70Ncn.lfEweIeJ(i2, HyZdy, IexGxNR, length2, priorityQueue);
                            i4 = i5 + 1;
                            split = strArr;
                            byteArrayOutputStream = byteArrayOutputStream;
                        }
                    }
                }
            }
            i3++;
            split = split;
            byteArrayOutputStream = byteArrayOutputStream;
            r3 = 0;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((k9) this.QVd7WzeM).VqSO4Lt(((l9) it.next()).whjgU));
            } catch (IOException unused) {
                int i6 = s90.whjgU;
                s90.l844Z();
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException unused2) {
            int i7 = s90.whjgU;
            s90.l844Z();
        }
        try {
            byteArrayOutputStream2.close();
            return byteArrayOutputStream2.toString();
        } catch (IOException unused3) {
            int Ads_i8 = s90.whjgU;
            s90.l844Z();
            return "";
        }
    }

    public void ADIKda(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        whjgU(this.AAWjF6fH, length);
        str.getChars(0, str.length(), (char[]) this.QVd7WzeM, this.AAWjF6fH);
        this.AAWjF6fH += length;
    }

    @Override // defpackage.zMWLs
    public Object HFMOOd6dn(w42 w42Var) {
        if (!w42Var.AAWjF6fH()) {
            return Boolean.FALSE;
        }
        int i = this.AAWjF6fH;
        c3 c3Var = (c3) this.QVd7WzeM;
        mu0 mu0Var = (mu0) w42Var.pCMOplmOO();
        byte[] whjgU = ((f3) c3Var.ezDzCv6()).whjgU();
        mu0Var.getClass();
        try {
            if (mu0Var.whjgU) {
                ou0 ou0Var = mu0Var.f6rOkeW;
                ou0Var.ISKYepzJ(whjgU);
                ou0Var.YjE2wtb2(0);
                ou0Var.Je7HgT(i);
                ou0Var.vMWSEP5G();
                ou0Var.whjgU();
            }
        } catch (RemoteException unused) {
        }
        return Boolean.TRUE;
    }

    public String QVd7WzeM(mz1 mz1Var) {
        wz wzVar = (wz) this.QVd7WzeM;
        int i = this.AAWjF6fH;
        try {
            if (wzVar.j8bBm6Bc == null) {
                throw null;
            }
            e5 e5Var = wzVar.j8bBm6Bc;
            String packageName = wzVar.rDKpR1.getPackageName();
            String str = i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION" : "IS_FEATURE_SUPPORTED" : "CONSUME_ASYNC" : "ACKNOWLEDGE_PURCHASE" : "LAUNCH_BILLING_FLOW";
            hy hyVar = new hy(mz1Var);
            i3 i3Var = (i3) e5Var;
            Parcel VyNX2 = i3Var.VyNX2();
            VyNX2.writeString(packageName);
            VyNX2.writeString(str);
            int i2 = r1.f6rOkeW;
            VyNX2.writeStrongBinder(hyVar);
            try {
                i3Var.AAWjF6fH.transact(1, VyNX2, null, 1);
                VyNX2.recycle();
                return "billingOverrideService.getBillingOverride";
            } catch (Throwable th) {
                VyNX2.recycle();
                throw th;
            }
        } catch (Exception unused) {
            wzVar.BeCsUfuE(95, 28, Billing_l20.rj2oTU);
            Billing_xl.pCMOplmOO("BillingClientTesting");
            mz1Var.f6rOkeW(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public void UgSSdblux(Object obj, Object obj2) {
        obj2.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.QVd7WzeM;
        linkedHashMap.remove(obj);
        linkedHashMap.put(obj, obj2);
        if (linkedHashMap.size() > this.AAWjF6fH) {
            Iterator it = linkedHashMap.keySet().iterator();
            it.next();
            it.remove();
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        switch (this.ADIKda) {
            case 9:
                break;
            default:
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("BufferingUrlPinger.attributionReportingManager", th);
                break;
        }
    }

    @Override // defpackage.hNSQ3YVwM
    public Object ezDzCv6() {
        nhEnV nhenv = (nhEnV) this.QVd7WzeM;
        int i = this.AAWjF6fH;
        AydeUOdMD f6rOkeW = nhenv.f6rOkeW(i);
        l9r0jK l9r0jk = nhenv.f6rOkeW;
        int i2 = f6rOkeW.whjgU;
        pfhQSRUnJ pfhqsrunj = f6rOkeW.ezDzCv6;
        int i3 = pfhqsrunj.ezDzCv6;
        long j = pfhqsrunj.f6rOkeW;
        String str = (String) pfhqsrunj.ul9uLJUM;
        if (i3 != 5 && i3 != 6 && i3 != 4) {
            throw new iBvBx(String.format("Could not safely delete session %d because it Net_is not in a terminal state.", Integer.valueOf(i)), i);
        }
        if (l9r0jk.ezDzCv6(i2, j, str).exists()) {
            l9r0jK.pCMOplmOO(l9r0jk.ezDzCv6(i2, j, str));
        }
        int i4 = pfhqsrunj.ezDzCv6;
        if ((i4 != 5 && i4 != 6) || !l9r0jk.QVd7WzeM(i2, j, str).exists()) {
            return null;
        }
        l9r0jK.pCMOplmOO(l9r0jk.QVd7WzeM(i2, j, str));
        return null;
    }

    public void l844Z() {
        LEitc lEitc = LEitc.ezDzCv6;
        char[] cArr = (char[]) this.QVd7WzeM;
        lEitc.getClass();
        cArr.getClass();
        synchronized (lEitc) {
            int i = lEitc.whjgU;
            if (cArr.length + i < NmSQC.f6rOkeW) {
                lEitc.whjgU = i + cArr.length;
                lEitc.f6rOkeW.addLast(cArr);
            }
        }
    }

    @Override // defpackage.yt1
    public /* synthetic */ void pCMOplmOO(JsonWriter jsonWriter) {
        int i = this.AAWjF6fH;
        Map map = (Map) this.QVd7WzeM;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i);
        jsonWriter.endObject();
        Net_jv1.ul9uLJUM(jsonWriter, map);
        jsonWriter.endObject();
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        switch (this.ADIKda) {
            case 9:
                String l844Z = cJndfciT.l844Z(this.AAWjF6fH);
                h32.YjE2wtb2.QVd7WzeM.getClass();
                ((ba0) ((Graphics_hp) this.QVd7WzeM).yzolvGg).ezDzCv6(System.currentTimeMillis(), l844Z);
                break;
            default:
                pn0 pn0Var = (pn0) this.QVd7WzeM;
                String str = (String) obj;
                int i = this.AAWjF6fH;
                zm0 zm0Var = pn0Var.f6rOkeW;
                if (!zm0Var.nATouEU) {
                    pn0Var.ezDzCv6.whjgU(str, zm0Var.qKXwb9, pn0Var.l844Z, null);
                    break;
                } else {
                    pq0 pq0Var = pn0Var.ul9uLJUM;
                    String str2 = pn0Var.whjgU.whjgU;
                    pq0Var.getClass();
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    HRz2F9a hRz2F9a = new HRz2F9a(i, System.currentTimeMillis(), str2, str);
                    be0 be0Var = pq0Var.f6rOkeW;
                    be0Var.getClass();
                    be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
                    break;
                }
        }
    }

    public String toString() {
        switch (this.ADIKda) {
            case 2:
                return new String((char[]) this.QVd7WzeM, 0, this.AAWjF6fH);
            case 7:
                DataModel_m61 m61Var = (DataModel_m61) this.QVd7WzeM;
                ArrayList arrayList = new ArrayList(m61Var.AAWjF6fH);
                for (int i = 0; i < m61Var.AAWjF6fH; i++) {
                    arrayList.add(to0.f6rOkeW(m61Var.f6rOkeW(i)));
                }
                String f6rOkeW = to0.f6rOkeW(this.AAWjF6fH);
                String obj = arrayList.toString();
                StringBuilder sb = new StringBuilder(cJndfciT.efpUr(f6rOkeW.length() + 37, 1, obj));
                sb.append("UnsupportedBrands{major=");
                sb.append(f6rOkeW);
                sb.append(", compatible=");
                sb.append(obj);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public Object ul9uLJUM(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.QVd7WzeM;
        Object remove = linkedHashMap.remove(obj);
        if (remove == null) {
            return null;
        }
        linkedHashMap.put(obj, remove);
        return remove;
    }

    public void whjgU(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.QVd7WzeM;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.QVd7WzeM = Arrays.copyOf(cArr, i3);
        }
    }

    public long yzolvGg(CRHHlzuh cRHHlzuh) {
        int i;
        xi0 xi0Var = (xi0) this.QVd7WzeM;
        int i2 = 0;
        cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 1, false);
        int i3 = xi0Var.f6rOkeW[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = Token.CATCH;
        int i5 = 0;
        while (true) {
            i = i5 + 1;
            if ((i3 & i4) != 0) {
                break;
            }
            i4 >>= 1;
            i5 = i;
        }
        int i6 = i3 & (~i4);
        cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (xi0Var.f6rOkeW[i2] & 255) + (i6 << 8);
        }
        this.AAWjF6fH += i;
        return i6;
    }

    public /* synthetic */ pv(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
    }

    public pv(int i, byte Ads_b) {
        this.ADIKda = i;
        switch (i) {
            case 6:
                this.QVd7WzeM = new xi0(8);
                break;
        }
    }

    public pv(int i, int[] iArr) {
        DataModel_m61 m61Var;
        this.ADIKda = 7;
        this.AAWjF6fH = i;
        if (iArr != null) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            m61Var = new DataModel_m61(copyOf.length, copyOf);
        } else {
            m61Var = DataModel_m61.QVd7WzeM;
        }
        this.QVd7WzeM = m61Var;
    }

    public /* synthetic */ pv(int i, Map map) {
        this.ADIKda = 13;
        this.AAWjF6fH = i;
        this.QVd7WzeM = map;
    }
}
