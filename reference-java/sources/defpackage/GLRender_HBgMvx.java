package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class GLRender_HBgMvx {
    public GWVbJ AAWjF6fH;
    public GLRender_BgcmFTZeR ADIKda;
    public int UgSSdblux;
    public Xj59WMR ezDzCv6;
    public final GLRender_lg0 f6rOkeW;
    public Xj59WMR ul9uLJUM;
    public Xj59WMR whjgU;
    public final HashMap l844Z = new HashMap();
    public final WorkMgr_w0 HFMOOd6dn = new WorkMgr_w0(new zlCKpv(14), 3);
    public final WorkMgr_w0 pCMOplmOO = new WorkMgr_w0(new zlCKpv(15), 3);

    public GLRender_HBgMvx(GLRender_lg0 lg0Var) {
        this.f6rOkeW = lg0Var;
    }

    public static int UgSSdblux(String str, String str2, List list) {
        int glCreateShader = GLES20.glCreateShader(35633);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        int glCreateProgram = GLES20.glCreateProgram();
        try {
            for (DataModel_yluye yluyeVar : oq9Xze3p.w1oFEcp8(new DataModel_yluye(Integer.valueOf(glCreateShader), str), new DataModel_yluye(Integer.valueOf(glCreateShader2), str2))) {
                int intValue = ((Number) yluyeVar.ADIKda).intValue();
                GLES20.glShaderSource(intValue, (String) yluyeVar.AAWjF6fH);
                GLES20.glCompileShader(intValue);
                int[] iArr = new int[1];
                GLES20.glGetShaderiv(intValue, 35713, iArr, 0);
                if (iArr[0] == 0) {
                    String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(intValue);
                    glGetShaderInfoLog.getClass();
                    throw new IllegalStateException(glGetShaderInfoLog.toString());
                }
                GLES20.glAttachShader(glCreateProgram, intValue);
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                GLES20.glBindAttribLocation(glCreateProgram, i, (String) obj);
                i = i2;
            }
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr2, 0);
            if (iArr2[0] != 0) {
                return glCreateProgram;
            }
            String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
            glGetProgramInfoLog.getClass();
            throw new IllegalStateException(glGetProgramInfoLog.toString());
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

    public static Xj59WMR pCMOplmOO(String str, String str2, List list) {
        int UgSSdblux = UgSSdblux(str, str2, Timeline_xc1.LjzdkTaiR("aPosition"));
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(obj, Integer.valueOf(GLES20.glGetUniformLocation(UgSSdblux, (String) obj)));
        }
        return new Xj59WMR(UgSSdblux, linkedHashMap);
    }

    public final edw6U7 HFMOOd6dn(boolean Ads_z, boolean z2) {
        String str = mryGUuGQK.f6rOkeW;
        sMwJ4Pnp smwj4pnp = new sMwJ4Pnp("unlit", false, Ads_z, false, z2, Token.ASSIGN_MOD);
        HashMap hashMap = this.l844Z;
        Object obj = hashMap.get(smwj4pnp);
        if (obj == null) {
            ArrayList UwABhz = BVWVeKmIb.UwABhz(ZPrliLyIL.whjgU, BVWVeKmIb.UwABhz(ZPrliLyIL.ul9uLJUM, ZPrliLyIL.f6rOkeW));
            boolean z3 = smwj4pnp.ezDzCv6;
            List list = iSrlW8ZYG.ADIKda;
            ArrayList UwABhz2 = BVWVeKmIb.UwABhz(z3 ? ZPrliLyIL.ezDzCv6 : list, UwABhz);
            if (smwj4pnp.l844Z) {
                list = r99vT6sc.f6rOkeW;
            }
            ArrayList UwABhz3 = BVWVeKmIb.UwABhz(mryGUuGQK.HFMOOd6dn, BVWVeKmIb.UwABhz(list, UwABhz2));
            String ezDzCv6 = ZPrliLyIL.ezDzCv6(smwj4pnp);
            String f6rOkeW = ZPrliLyIL.f6rOkeW(new sMwJ4Pnp("unlit", false, false, false, false, Token.BREAK));
            if (FrFCZD.K54fJgGL(f6rOkeW, new String[]{"void main() {"}).size() == 2) {
                int i = 0;
                if (FrFCZD.UhKhm3qDn(f6rOkeW, "gl_FragColor = vec4(clamp(displayColor(color), 0.0, 1.0) * base.a, base.a);", false)) {
                    int UgSSdblux = UgSSdblux(ezDzCv6, T2AXuk0.udFZ2CUi(T2AXuk0.udFZ2CUi(f6rOkeW, "void main() {", "uniform vec4 uSceneDepth; // near, 1 / (far - near), unused, unused\nvec4 sceneDepthColor(vec3 position) {\n    float t = clamp((-position.Ads_z - uSceneDepth.x) * uSceneDepth.y, 0.0, 0.99998);\n    vec2 UI_rg = fract(t * vec2(1.0, 255.0));\n    UI_rg.x -= UI_rg.y / 255.0;\n    return vec4(UI_rg, 0.0, 1.0);\n}\nvoid main() {"), "gl_FragColor = vec4(clamp(displayColor(color), 0.0, 1.0) * base.a, base.a);", "if (base.a < 0.5) discard;\ngl_FragColor = sceneDepthColor(vPosition);"), oq9Xze3p.w1oFEcp8("aPosition", "aColor", "aUv", "aNormal", "aTangent", "aJoints", "aWeights", "aMorphRow"));
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(UwABhz3, 10));
                    if (ABtCvv < 16) {
                        ABtCvv = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                    int size = UwABhz3.size();
                    while (i < size) {
                        Object obj2 = UwABhz3.get(i);
                        i++;
                        linkedHashMap.put(obj2, Integer.valueOf(GLES20.glGetUniformLocation(UgSSdblux, (String) obj2)));
                    }
                    obj = new edw6U7(UgSSdblux, linkedHashMap);
                    hashMap.put(smwj4pnp, obj);
                }
            }
            Analytics_hLre3N.wZgCypW("Surface fragment anchors changed");
            return null;
        }
        return (edw6U7) obj;
    }

    public final eCWVYlLI ezDzCv6() {
        GLRender_BgcmFTZeR bgcmFTZeR = this.ADIKda;
        if (bgcmFTZeR != null) {
            return new eCWVYlLI(bgcmFTZeR.l844Z, bgcmFTZeR.ul9uLJUM, 0, bgcmFTZeR.f6rOkeW, bgcmFTZeR.whjgU);
        }
        Analytics_xd5R7wH.UgSSdblux("Scene reflection not ensured");
        return null;
    }

    public final Xj59WMR f6rOkeW() {
        Xj59WMR xj59WMR = this.ul9uLJUM;
        if (xj59WMR != null) {
            return xj59WMR;
        }
        String str = mryGUuGQK.f6rOkeW;
        Xj59WMR pCMOplmOO = pCMOplmOO(bL9hEy.whjgU, mryGUuGQK.ezDzCv6, mryGUuGQK.UgSSdblux);
        this.ul9uLJUM = pCMOplmOO;
        return pCMOplmOO;
    }

    public final int l844Z() {
        if (this.UgSSdblux == 0) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            this.UgSSdblux = iArr[0];
        }
        return this.UgSSdblux;
    }

    public final int ul9uLJUM() {
        GLRender_BgcmFTZeR bgcmFTZeR = this.ADIKda;
        if (bgcmFTZeR != null) {
            return bgcmFTZeR.ul9uLJUM;
        }
        return 0;
    }

    public final void whjgU(int i, int i2) {
        this.AAWjF6fH = null;
        Object K9OlLG = this.pCMOplmOO.K9OlLG(new DataModel_yluye(Integer.valueOf(i), Integer.valueOf(i2)), new GLRender_RxJ4ETs(this, i, i2, 0));
        if (K9OlLG == null) {
            Analytics_xd5R7wH.UgSSdblux("Required value was null.");
            return;
        }
        GWVbJ gWVbJ = (GWVbJ) K9OlLG;
        this.AAWjF6fH = gWVbJ;
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, gWVbJ.UgSSdblux());
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, 10240, 9728);
    }
}
