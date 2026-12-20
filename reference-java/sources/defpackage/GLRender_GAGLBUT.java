package defpackage;

import android.opengl.GLES20;
import android.opengl.GLES30;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_GAGLBUT {
    public edw6U7 AAWjF6fH;
    public final HashMap ADIKda;
    public int HFMOOd6dn;
    public int UgSSdblux;
    public boolean ezDzCv6;
    public final GLRender_NOXDWhz f6rOkeW;
    public int l844Z;
    public int pCMOplmOO;
    public int ul9uLJUM;
    public boolean whjgU;

    public GLRender_GAGLBUT(GLRender_NOXDWhz nOXDWhz, boolean Ads_z) {
        this.f6rOkeW = nOXDWhz;
        boolean z2 = !Ads_z;
        this.whjgU = z2;
        this.ezDzCv6 = z2;
        this.ADIKda = new HashMap();
    }

    public static edw6U7 HFMOOd6dn(String str, String str2, ArrayList arrayList, boolean Ads_z) {
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        int glCreateProgram = GLES20.glCreateProgram();
        try {
            Iterator it = oq9Xze3p.w1oFEcp8(new DataModel_yluye(Integer.valueOf(glCreateShader), str), new DataModel_yluye(Integer.valueOf(glCreateShader2), str2)).iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    ArrayList UwABhz = BVWVeKmIb.UwABhz(Ads_z ? oq9Xze3p.w1oFEcp8("aJoints", "aWeights") : iSrlW8ZYG.ADIKda, oq9Xze3p.w1oFEcp8("aPosition", "aColor", "aUv", "aNormal", "aTangent"));
                    int size = UwABhz.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = UwABhz.get(i3);
                        i3++;
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        GLES20.glBindAttribLocation(glCreateProgram, i2, (String) obj);
                        i2 = i4;
                    }
                    GLES20.glLinkProgram(glCreateProgram);
                    int[] iArr = new int[1];
                    GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
                    if (iArr[0] == 0) {
                        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
                        glGetProgramInfoLog.getClass();
                        throw new IllegalStateException(glGetProgramInfoLog.toString());
                    }
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        linkedHashMap.put(obj2, Integer.valueOf(GLES20.glGetUniformLocation(glCreateProgram, (String) obj2)));
                    }
                    return new edw6U7(glCreateProgram, linkedHashMap);
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) it.next();
                int intValue = ((Number) yluyeVar.ADIKda).intValue();
                GLES20.glShaderSource(intValue, (String) yluyeVar.AAWjF6fH);
                GLES20.glCompileShader(intValue);
                int[] iArr2 = new int[1];
                GLES20.glGetShaderiv(intValue, 35713, iArr2, 0);
                if (iArr2[0] == 0) {
                    String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
                    glGetShaderInfoLog.getClass();
                    throw new IllegalStateException(glGetShaderInfoLog.toString());
                }
                GLES20.glAttachShader(glCreateProgram, intValue);
            }
        } catch (Throwable th) {
            try {
                GLES20.glDeleteProgram(glCreateProgram);
                throw th;
            } finally {
                GLES20.glDeleteShader(glCreateShader);
                GLES20.glDeleteShader(glCreateShader2);
            }
        }
    }

    public final void UgSSdblux() {
        if (this.ezDzCv6) {
            return;
        }
        this.ezDzCv6 = true;
        try {
            l844Z(4);
        } catch (Exception unused) {
            whjgU();
            this.whjgU = true;
            for (int i = 0; i < 16; i++) {
                GLES20.glGetError();
            }
        }
        whjgU();
    }

    public final edw6U7 ezDzCv6(boolean Ads_z) {
        Boolean valueOf = Boolean.valueOf(Ads_z);
        HashMap hashMap = this.ADIKda;
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            String ezDzCv6 = ZPrliLyIL.ezDzCv6(new sMwJ4Pnp("unlit", false, Ads_z, false, false, 120));
            List list = Gz2WjOltY.f6rOkeW;
            obj = HFMOOd6dn(ezDzCv6, Gz2WjOltY.whjgU(this.whjgU), BVWVeKmIb.UwABhz(Ads_z ? ZPrliLyIL.ezDzCv6 : iSrlW8ZYG.ADIKda, BVWVeKmIb.UwABhz(ZPrliLyIL.whjgU, BVWVeKmIb.UwABhz(ZPrliLyIL.ul9uLJUM, ZPrliLyIL.f6rOkeW))), Ads_z);
            hashMap.put(valueOf, obj);
        }
        return (edw6U7) obj;
    }

    public final void f6rOkeW() {
        whjgU();
        HashMap hashMap = this.ADIKda;
        Collection values = hashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((edw6U7) it.next()).f6rOkeW);
        }
        hashMap.clear();
        edw6U7 edw6u7 = this.AAWjF6fH;
        if (edw6u7 != null) {
            GLES20.glDeleteProgram(edw6u7.f6rOkeW);
        }
        this.AAWjF6fH = null;
        int i = this.pCMOplmOO;
        if (i != 0) {
            GLES20.glDeleteBuffers(1, new int[]{i}, 0);
        }
        this.pCMOplmOO = 0;
    }

    public final void l844Z(int i) {
        if (this.HFMOOd6dn == i) {
            return;
        }
        whjgU();
        try {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.ul9uLJUM = iArr[0];
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            this.l844Z = iArr2[0];
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.l844Z);
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(10241, 9728), new DataModel_yluye(10240, 9728), new DataModel_yluye(10242, 33071), new DataModel_yluye(10243, 33071))) {
                GLES20.glTexParameteri(3553, ((Number) yluyeVar.ADIKda).intValue(), ((Number) yluyeVar.AAWjF6fH).intValue());
            }
            boolean Ads_z = this.whjgU;
            GLES20.glTexImage2D(3553, 0, Ads_z ? 6408 : 33189, i, i, 0, Ads_z ? 6408 : 6402, Ads_z ? 5121 : 5123, null);
            GLES20.glBindFramebuffer(36160, this.ul9uLJUM);
            GLES20.glFramebufferTexture2D(36160, this.whjgU ? 36064 : 36096, 3553, this.l844Z, 0);
            if (this.whjgU) {
                int[] iArr3 = new int[1];
                GLES20.glGenRenderbuffers(1, iArr3, 0);
                int i2 = iArr3[0];
                this.UgSSdblux = i2;
                GLES20.glBindRenderbuffer(36161, i2);
                GLES20.glRenderbufferStorage(36161, 33189, i, i);
                GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.UgSSdblux);
            } else {
                GLES30.glDrawBuffers(1, new int[]{0}, 0);
                GLES30.glReadBuffer(0);
            }
            if (GLES20.glCheckFramebufferStatus(36160) != 36053 || GLES20.glGetError() != 0) {
                throw new IllegalStateException("Model shadow target unavailable");
            }
            this.HFMOOd6dn = i;
        } catch (Throwable th) {
            whjgU();
            throw th;
        }
    }

    public final void ul9uLJUM(ArrayList arrayList, x2H0KUDb1 x2h0kudb1, float[] fArr, float[] fArr2, A9fVfH659 a9fVfH659) {
        x2h0kudb1.getClass();
        a9fVfH659.getClass();
        edw6U7 edw6u7 = this.AAWjF6fH;
        if (edw6u7 == null) {
            edw6u7 = HFMOOd6dn(Gz2WjOltY.ezDzCv6, Gz2WjOltY.ul9uLJUM, BVWVeKmIb.UwABhz(Gz2WjOltY.f6rOkeW, oq9Xze3p.w1oFEcp8("uMvp", "uModelView", "uFacing")), false);
            this.AAWjF6fH = edw6u7;
        }
        if (this.pCMOplmOO == 0) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            this.pCMOplmOO = iArr[0];
        }
        int i = this.pCMOplmOO;
        x2H0KUDb1 QVd7WzeM = Timeline_xc1.QVd7WzeM(x2h0kudb1, a9fVfH659.l844Z.l844Z);
        H2ruV h2ruV = QVd7WzeM.f6rOkeW;
        H2ruV h2ruV2 = QVd7WzeM.whjgU;
        GLRender_NOXDWhz nOXDWhz = this.f6rOkeW;
        Net_bTOPMZH btopmzh = new Net_bTOPMZH(nOXDWhz);
        btopmzh.AAWjF6fH(edw6u7.f6rOkeW, "useProgram");
        LinkedHashMap linkedHashMap = edw6u7.whjgU;
        btopmzh.ETXmI(((Number) P70L5.EdgpIq("uMvp", linkedHashMap)).intValue(), fArr);
        btopmzh.ETXmI(((Number) P70L5.EdgpIq("uModelView", linkedHashMap)).intValue(), fArr2);
        Gz2WjOltY.f6rOkeW(nOXDWhz, linkedHashMap, a9fVfH659);
        btopmzh.AAWjF6fH(2884, "disable");
        btopmzh.AAWjF6fH(2929, "enable");
        btopmzh.AAWjF6fH(513, "depthFunction");
        btopmzh.AAWjF6fH(0, "depthMask");
        btopmzh.AAWjF6fH(3042, "enable");
        rE0U8N.UgSSdblux(nOXDWhz, "blendFunction", new int[]{1, 771, 1, 771}, null, 4);
        rE0U8N.UgSSdblux(nOXDWhz, "blendEquation", new int[]{32774, 32774}, null, 4);
        btopmzh.QVd7WzeM(34962, i, "bindBuffer");
        float f = h2ruV.f6rOkeW;
        float f2 = h2ruV.whjgU;
        float f3 = h2ruV.ezDzCv6;
        float f4 = h2ruV2.f6rOkeW;
        float f5 = h2ruV2.ezDzCv6;
        rE0U8N.UgSSdblux(nOXDWhz, "uploadVertices", null, new float[]{f, f2, f3, f4, f2, f3, f, f2, f5, f4, f2, f5}, 2);
        btopmzh.yzolvGg(0, 3, 12, 0);
        btopmzh.AAWjF6fH(0, "enableAttribute");
        for (int i2 = 1; i2 < 5; i2++) {
            btopmzh.AAWjF6fH(i2, "disableAttribute");
        }
        btopmzh.AAWjF6fH(4, "drawStrip");
    }

    public final void whjgU() {
        int i = this.ul9uLJUM;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
        }
        int i2 = this.l844Z;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        }
        int i3 = this.UgSSdblux;
        if (i3 != 0) {
            GLES20.glDeleteRenderbuffers(1, new int[]{i3}, 0);
        }
        this.ul9uLJUM = 0;
        this.l844Z = 0;
        this.UgSSdblux = 0;
        this.HFMOOd6dn = 0;
    }
}
