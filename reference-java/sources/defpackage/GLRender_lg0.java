package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class GLRender_lg0 implements rE0U8N {
    public static GLRender_lg0 LyrUgTu;
    public int AAWjF6fH;
    public boolean ADIKda;
    public final Object ETXmI;
    public final Object QVd7WzeM;
    public final Object yzolvGg;

    public GLRender_lg0(Context context) {
        Executor rinpGNjq6 = EffectDef_r20.rinpGNjq6();
        this.QVd7WzeM = rinpGNjq6;
        this.ETXmI = new CopyOnWriteArrayList();
        this.yzolvGg = new Object();
        this.AAWjF6fH = 0;
        rinpGNjq6.execute(new UI_ut(this, 16, context));
    }

    public static final List ETXmI(int i) {
        int[] iArr = new int[1];
        GLES30.glGetInternalformativ(36161, i, 37760, 1, iArr, 0);
        int i2 = iArr[0];
        if (1 > i2 || i2 >= 33) {
            return iSrlW8ZYG.ADIKda;
        }
        int[] iArr2 = new int[i2];
        GLES30.glGetInternalformativ(36161, i, 32937, i2, iArr2, 0);
        return vgE25n5N.jaf6vzc1U(iArr2);
    }

    public static synchronized GLRender_lg0 yzolvGg(Context context) {
        GLRender_lg0 lg0Var;
        synchronized (GLRender_lg0.class) {
            try {
                if (LyrUgTu == null) {
                    LyrUgTu = new GLRender_lg0(context);
                }
                lg0Var = LyrUgTu;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lg0Var;
    }

    public int AAWjF6fH(String str) {
        HashMap hashMap = (HashMap) this.ETXmI;
        Object obj = hashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(GLES20.glGetUniformLocation(QVd7WzeM(), str));
            hashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }

    @Override // defpackage.rE0U8N
    public Integer ADIKda() {
        return ((GLRender_NOXDWhz) this.QVd7WzeM).ADIKda();
    }

    @Override // defpackage.rE0U8N
    public boolean HFMOOd6dn(int i) {
        return GLES20.glIsEnabled(i);
    }

    public int LyrUgTu() {
        int i;
        synchronized (this.yzolvGg) {
            i = this.AAWjF6fH;
        }
        return i;
    }

    public int QVd7WzeM() {
        int i = this.AAWjF6fH;
        if (i != 0) {
            return i;
        }
        int[] iArr = {GLES20.glCreateShader(35633), GLES20.glCreateShader(35632)};
        int glCreateProgram = GLES20.glCreateProgram();
        int i2 = 0;
        try {
            ArrayList f8UnRI8 = vgE25n5N.f8UnRI8(iArr, oq9Xze3p.w1oFEcp8("attribute vec2 aPosition;\nvarying vec2 vUv;\nvoid main() {\n    gl_Position = vec4(aPosition, 0.0, 1.0);\n    vUv = aPosition * 0.5 + 0.5;\n}", "precision highp float;\nuniform sampler2D uTexture;\nuniform vec4 uTexel;\nvarying vec2 vUv;\nfloat contrast(vec4 c) { return dot(c.rgb, vec3(0.299, 0.587, 0.114)) + c.a; }\nvoid main() {\n    vec4 c = texture2D(uTexture, vUv);\n    float nw = contrast(texture2D(uTexture, vUv + vec2(-1.0, -1.0) * uTexel.xy));\n    float ne = contrast(texture2D(uTexture, vUv + vec2(1.0, -1.0) * uTexel.xy));\n    float sw = contrast(texture2D(uTexture, vUv + vec2(-1.0, 1.0) * uTexel.xy));\n    float se = contrast(texture2D(uTexture, vUv + vec2(1.0, 1.0) * uTexel.xy));\n    float m = contrast(c);\n    float Ads_lo = min(m, min(min(nw, ne), min(sw, se)));\n    float Ads_hi = max(m, max(max(nw, ne), max(sw, se)));\n    if (Ads_hi - Ads_lo < max(0.03125, Ads_hi * 0.125)) { gl_FragColor = c; return; }\n    vec2 dir = vec2(-((nw + ne) - (sw + se)), (nw + sw) - (ne + se));\n    float reduce = max((nw + ne + sw + se) * 0.03125, 0.0078125);\n    dir = clamp(dir / (min(abs(dir.x), abs(dir.y)) + reduce), vec2(-4.0), vec2(4.0)) * uTexel.xy;\n    vec4 a = 0.5 * (texture2D(uTexture, vUv - dir / 6.0) + texture2D(uTexture, vUv + dir / 6.0));\n    vec4 Ads_b = a * 0.5 + 0.25 * (texture2D(uTexture, vUv - dir * 0.5) + texture2D(uTexture, vUv + dir * 0.5));\n    float lb = contrast(Ads_b);\n    gl_FragColor = (lb < Ads_lo || lb > Ads_hi) ? a : Ads_b;\n}"));
            int size = f8UnRI8.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = f8UnRI8.get(i3);
                i3++;
                DataModel_yluye yluyeVar = (DataModel_yluye) obj;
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
            GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
            GLES20.glLinkProgram(glCreateProgram);
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr3, 0);
            if (iArr3[0] != 0) {
                this.AAWjF6fH = glCreateProgram;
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
                while (i2 < 2) {
                    GLES20.glDeleteShader(iArr[i2]);
                    i2++;
                }
            }
        }
    }

    @Override // defpackage.rE0U8N
    public float[] ezDzCv6(int i, int i2) {
        return ((GLRender_NOXDWhz) this.QVd7WzeM).ezDzCv6(i, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int f6rOkeW(String str) {
        int i;
        int[] iArr = new int[1];
        switch (str.hashCode()) {
            case -1417816805:
                if (str.equals("texture")) {
                    GLES20.glGenTextures(1, iArr, 0);
                    i = iArr[0];
                    if (i == 0) {
                        return i;
                    }
                    Analytics_xd5R7wH.UgSSdblux("Model AA resource allocation failed");
                    return 0;
                }
                throw new IllegalStateException("Unknown AA resource ".concat(str).toString());
            case -1378118592:
                if (str.equals("buffer")) {
                    GLES20.glGenBuffers(1, iArr, 0);
                    i = iArr[0];
                    if (i == 0) {
                    }
                }
                throw new IllegalStateException("Unknown AA resource ".concat(str).toString());
            case 290633709:
                if (str.equals("framebuffer")) {
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    i = iArr[0];
                    if (i == 0) {
                    }
                }
                throw new IllegalStateException("Unknown AA resource ".concat(str).toString());
            case 1171836246:
                if (str.equals("renderbuffer")) {
                    GLES20.glGenRenderbuffers(1, iArr, 0);
                    i = iArr[0];
                    if (i == 0) {
                    }
                }
                throw new IllegalStateException("Unknown AA resource ".concat(str).toString());
            default:
                throw new IllegalStateException("Unknown AA resource ".concat(str).toString());
        }
    }

    @Override // defpackage.rE0U8N
    public int[] l844Z(int i, int i2) {
        return ((GLRender_NOXDWhz) this.QVd7WzeM).l844Z(i, i2);
    }

    @Override // defpackage.rE0U8N
    public boolean pCMOplmOO(int i) {
        return ((GLRender_NOXDWhz) this.QVd7WzeM).pCMOplmOO(i);
    }

    @Override // defpackage.rE0U8N
    public void ul9uLJUM(String str, int[] iArr, float[] fArr) {
        boolean Ads_z = this.ADIKda;
        iArr.getClass();
        fArr.getClass();
        int hashCode = str.hashCode();
        if (hashCode != 786508204) {
            if (hashCode != 2099833403) {
                if (hashCode == 2131180510 && str.equals("aaAttachColor")) {
                    GLES20.glFramebufferRenderbuffer(36160, 36064, 36161, iArr[0]);
                    return;
                }
            } else if (str.equals("aaStorage")) {
                if (!Ads_z) {
                    Analytics_xd5R7wH.UgSSdblux("Check failed.");
                    return;
                }
                GLES30.glRenderbufferStorageMultisample(36161, iArr[0], iArr[1], iArr[2], iArr[3]);
                int[] iArr2 = new int[1];
                GLES20.glGetRenderbufferParameteriv(36161, 36011, iArr2, 0);
                if (iArr2[0] == iArr[0]) {
                    return;
                }
                Analytics_xd5R7wH.UgSSdblux("Model AA driver rounded sample storage beyond budget");
                return;
            }
        } else if (str.equals("aaResolve")) {
            if (!Ads_z) {
                Analytics_xd5R7wH.UgSSdblux("Check failed.");
                return;
            }
            GLES20.glBindFramebuffer(36008, iArr[0]);
            GLES20.glBindFramebuffer(36009, iArr[1]);
            int i = iArr[2];
            int i2 = iArr[3];
            GLES30.glBlitFramebuffer(0, 0, i, i2, 0, 0, i, i2, 16384, 9728);
            GLES30.glInvalidateFramebuffer(36008, 2, new int[]{36064, 36096}, 0);
            return;
        }
        ((GLRender_NOXDWhz) this.QVd7WzeM).ul9uLJUM(str, iArr, fArr);
    }

    public void wZgCypW(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.ETXmI;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cf0 cf0Var = (cf0) it.next();
            if (cf0Var.f6rOkeW.get() == null) {
                copyOnWriteArrayList.remove(cf0Var);
            }
        }
        synchronized (this.yzolvGg) {
            try {
                if (this.ADIKda && this.AAWjF6fH == i) {
                    return;
                }
                this.ADIKda = true;
                this.AAWjF6fH = i;
                Iterator it2 = ((CopyOnWriteArrayList) this.ETXmI).iterator();
                while (it2.hasNext()) {
                    cf0 cf0Var2 = (cf0) it2.next();
                    cf0Var2.getClass();
                    cf0Var2.whjgU.execute(new UI_n50(11, cf0Var2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void whjgU(int i, String str) {
        str.getClass();
        int[] iArr = {i};
        switch (str.hashCode()) {
            case -1417816805:
                if (str.equals("texture")) {
                    GLES20.glDeleteTextures(1, iArr, 0);
                    break;
                }
                break;
            case -1378118592:
                if (str.equals("buffer")) {
                    GLES20.glDeleteBuffers(1, iArr, 0);
                    break;
                }
                break;
            case 290633709:
                if (str.equals("framebuffer")) {
                    GLES20.glDeleteFramebuffers(1, iArr, 0);
                    break;
                }
                break;
            case 1171836246:
                if (str.equals("renderbuffer")) {
                    GLES20.glDeleteRenderbuffers(1, iArr, 0);
                    break;
                }
                break;
        }
    }

    public GLRender_lg0(GLRender_NOXDWhz nOXDWhz, boolean Ads_z) {
        this.QVd7WzeM = nOXDWhz;
        this.ADIKda = Ads_z;
        this.ETXmI = new HashMap();
        this.yzolvGg = new xTCUf4aI(new GLRender_Bf9bOH(0, this));
    }
}
