package defpackage;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class GLRender_QgPGI {
    public static boolean ul9uLJUM;
    public static final ExecutorService f6rOkeW = Executors.newSingleThreadExecutor(new sQ0XsBTfx(7));
    public static final Handler whjgU = new Handler(Looper.getMainLooper());
    public static final HashMap ezDzCv6 = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r56v1 */
    public static LinkedHashMap f6rOkeW() {
        EGLSurface eGLSurface;
        ?? r3 = 0;
        GLRender_lv1 lv1Var = new GLRender_lv1(false);
        int i = 2;
        int[] iArr = new int[2];
        int[] iArr2 = new int[3];
        HashMap hashMap = new HashMap();
        try {
            EGLSurface yzolvGg = lv1Var.yzolvGg(Token.CATCH, Token.CATCH);
            try {
                lv1Var.u7AVZt5(yzolvGg);
                GLES20.glGenBuffers(2, iArr, 0);
                GLES20.glGenFramebuffers(1, iArr2, 0);
                GLES20.glGenTextures(1, iArr2, 1);
                GLES20.glGenRenderbuffers(1, iArr2, 2);
                oc864eBag kYyJL6z = EffectDef_kg2B870dM.kYyJL6z();
                int[] iArr3 = kYyJL6z.whjgU;
                float[] vnhhF08tq = EffectDef_kg2B870dM.vnhhF08tq(kYyJL6z);
                FloatBuffer put = ByteBuffer.allocateDirect(vnhhF08tq.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(vnhhF08tq);
                put.position(0);
                GLES20.glBindBuffer(34962, iArr[0]);
                GLES20.glBufferData(34962, vnhhF08tq.length * 4, put, 35044);
                ShortBuffer asShortBuffer = ByteBuffer.allocateDirect(iArr3.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
                int length = iArr3.length;
                int i2 = 0;
                while (i2 < length) {
                    asShortBuffer.put((short) iArr3[i2]);
                    i2++;
                    i = i;
                }
                int i3 = i;
                asShortBuffer.position(0);
                GLES20.glBindBuffer(34963, iArr[1]);
                GLES20.glBufferData(34963, iArr3.length * 2, asShortBuffer, 35044);
                GLES20.glBindTexture(3553, iArr2[1]);
                GLES20.glTexImage2D(3553, 0, 6408, Token.CATCH, Token.CATCH, 0, 6408, 5121, null);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glTexParameteri(3553, 10240, 9729);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glBindFramebuffer(36160, iArr2[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, iArr2[1], 0);
                GLES20.glBindRenderbuffer(36161, iArr2[i3]);
                GLES20.glRenderbufferStorage(36161, 33189, Token.CATCH, Token.CATCH);
                GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, iArr2[i3]);
                if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
                    throw new IllegalStateException("Check failed.");
                }
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(3, 4, 4, 3, 4);
                int i4 = 128;
                List w1oFEcp82 = oq9Xze3p.w1oFEcp8(0, 12, 28, 44, 56);
                yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(w1oFEcp8);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                Iterator it = udFZ2CUi.iterator();
                while (((vga4y9f) it).QVd7WzeM) {
                    int nextInt = ((vga4y9f) it).nextInt();
                    arrayList.add(new tSE6O(nextInt, iArr[0], ((Number) w1oFEcp8.get(nextInt)).intValue(), 5126, false, 72, ((Number) w1oFEcp82.get(nextInt)).intValue(), null));
                }
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    tSE6O tse6o = (tSE6O) obj;
                    GLES20.glVertexAttribPointer(tse6o.f6rOkeW, tse6o.ezDzCv6, 5126, false, tse6o.UgSSdblux, tse6o.HFMOOd6dn);
                    GLES20.glDisableVertexAttribArray(tse6o.f6rOkeW);
                }
                GLRender_NOXDWhz nOXDWhz = new GLRender_NOXDWhz(0);
                List list = Model3D_ICgZbCiN2.f6rOkeW;
                int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
                char c = 16;
                if (ABtCvv < 16) {
                    ABtCvv = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    try {
                        Object next = it2.next();
                        kwxop whjgU2 = Model3D_ICgZbCiN2.whjgU((String) next);
                        List list2 = Model3D_skFP3.f6rOkeW;
                        int i6 = i4;
                        char c2 = c;
                        int i7 = r3;
                        Iterator it3 = it2;
                        GLRender_NOXDWhz nOXDWhz2 = nOXDWhz;
                        ArrayList arrayList2 = arrayList;
                        Model3D_skFP3.f6rOkeW(nOXDWhz2, arrayList2, new eCWVYlLI(iArr2[r3], iArr2[1], iArr2[i3], i6, i6), DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.wZgCypW(160.0f, 160.0f, null, 12), EffectDef_kg2B870dM.rj2oTU()), EffectDef_a21.CaRhJh1(EffectDef_kg2B870dM.rj2oTU(), ixiNe.ADIKda, 160.0f, new AT7YH2do((String) null, TimelineKeyframeEngine.ezDzCv6, 0, (H2ruV) null, (moqyAYg) null, (List) null, (w3fDSVV) null, false, (LP8aN) null, 1023), null), Timeline_xc1.LjzdkTaiR(new tCjCjJDw9(iArr[i7], iArr[1], iArr3.length, whjgU2, 0, 0, LQieKsISC.ADIKda, 0, -1, null)), false, new GLRender_D8woYK(hashMap, 3), new qvLrDS(28), null, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, false, TimelineKeyframeEngine.ezDzCv6, null, new GLRender_PvFTkx0(26), 134216704);
                        GLES20.glBindFramebuffer(36160, iArr2[i7]);
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(Parser.ARGC_LIMIT);
                        GLES20.glReadPixels(0, 0, i6, i6, 6408, 5121, allocateDirect);
                        int Ads_i8 = i6;
                        ByteBuffer byteBuffer = allocateDirect;
                        if (GLES20.glGetError() != 0) {
                            throw new IllegalStateException("Sphere readback failed");
                        }
                        int[] iArr4 = new int[16384];
                        int UI_i9 = i7;
                        while (UI_i9 < Ads_i8) {
                            int i10 = i7;
                            while (i10 < Ads_i8) {
                                int i11 = (((127 - UI_i9) * Ads_i8) + i10) * 4;
                                int i12 = byteBuffer.get(i11) & 255;
                                iArr4[(UI_i9 * Token.CATCH) + i10] = ((byteBuffer.get(i11 + 1) & 255) << 8) | ((byteBuffer.get(i11 + 3) & 255) << 24) | (i12 << 16) | (byteBuffer.get(i11 + 2) & 255);
                                i10++;
                                byteBuffer = byteBuffer;
                                Ads_i8 = Token.CATCH;
                            }
                            UI_i9++;
                            Ads_i8 = Token.CATCH;
                        }
                        linkedHashMap.put(next, Bitmap.createBitmap(iArr4, Token.CATCH, Token.CATCH, Bitmap.Config.ARGB_8888));
                        i4 = 128;
                        nOXDWhz = nOXDWhz2;
                        arrayList = arrayList2;
                        c = c2;
                        r3 = i7;
                        it2 = it3;
                    } catch (Throwable th) {
                        th = th;
                        eGLSurface = yzolvGg;
                        Collection values = hashMap.values();
                        values.getClass();
                        Iterator it4 = values.iterator();
                        while (it4.hasNext()) {
                            GLES20.glDeleteProgram(((edw6U7) it4.next()).f6rOkeW);
                        }
                        GLES20.glDeleteBuffers(2, iArr, 0);
                        GLES20.glDeleteFramebuffers(1, iArr2, 0);
                        GLES20.glDeleteTextures(1, iArr2, 1);
                        GLES20.glDeleteRenderbuffers(1, iArr2, 2);
                        if (eGLSurface != null) {
                            EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, eGLSurface);
                        }
                        lv1Var.rDKpR1(false);
                        throw th;
                    }
                }
                boolean Ads_z = r3;
                Collection values2 = hashMap.values();
                values2.getClass();
                Iterator it5 = values2.iterator();
                while (it5.hasNext()) {
                    GLES20.glDeleteProgram(((edw6U7) it5.next()).f6rOkeW);
                }
                GLES20.glDeleteBuffers(i3, iArr, Ads_z ? 1 : 0);
                GLES20.glDeleteFramebuffers(1, iArr2, Ads_z ? 1 : 0);
                GLES20.glDeleteTextures(1, iArr2, 1);
                GLES20.glDeleteRenderbuffers(1, iArr2, i3);
                EGL14.eglDestroySurface((EGLDisplay) lv1Var.AAWjF6fH, yzolvGg);
                lv1Var.rDKpR1(Ads_z);
                return linkedHashMap;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            eGLSurface = null;
        }
    }
}
