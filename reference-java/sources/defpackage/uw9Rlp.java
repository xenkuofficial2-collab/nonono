package defpackage;

import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class uw9Rlp extends b8G2emmL {
    private static final uw9Rlp DEFAULT_INSTANCE;
    private static volatile T1HHNjn PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private rnbX1nxIf preferences_ = rnbX1nxIf.AAWjF6fH;

    static {
        uw9Rlp uw9rlp = new uw9Rlp();
        DEFAULT_INSTANCE = uw9rlp;
        b8G2emmL.AAWjF6fH(uw9Rlp.class, uw9rlp);
    }

    public static rnbX1nxIf ETXmI(uw9Rlp uw9rlp) {
        rnbX1nxIf rnbx1nxif = uw9rlp.preferences_;
        if (!rnbx1nxif.ADIKda) {
            uw9rlp.preferences_ = rnbx1nxif.whjgU();
        }
        return uw9rlp.preferences_;
    }

    public static AY3s0A4y LyrUgTu() {
        return (AY3s0A4y) ((hfPVcJ) DEFAULT_INSTANCE.ezDzCv6(5));
    }

    public static uw9Rlp wZgCypW(FileInputStream fileInputStream) {
        uw9Rlp uw9rlp = DEFAULT_INSTANCE;
        KwDtno kwDtno = new KwDtno(fileInputStream);
        fYN1hXXHC f6rOkeW = fYN1hXXHC.f6rOkeW();
        b8G2emmL ADIKda = uw9rlp.ADIKda();
        try {
            wBmN8tg1 wbmn8tg1 = wBmN8tg1.ezDzCv6;
            wbmn8tg1.getClass();
            XLjnt f6rOkeW2 = wbmn8tg1.f6rOkeW(ADIKda.getClass());
            ZsGXTw2sM zsGXTw2sM = (ZsGXTw2sM) kwDtno.AAWjF6fH;
            if (zsGXTw2sM == null) {
                zsGXTw2sM = new ZsGXTw2sM(kwDtno);
            }
            f6rOkeW2.l844Z(ADIKda, zsGXTw2sM, f6rOkeW);
            f6rOkeW2.whjgU(ADIKda);
            if (b8G2emmL.UgSSdblux(ADIKda, true)) {
                return (uw9Rlp) ADIKda;
            }
            throw new aQyFXlK(new SK7QZujwG().getMessage());
        } catch (SK7QZujwG e) {
            throw new aQyFXlK(e.getMessage());
        } catch (aQyFXlK e2) {
            if (e2.ADIKda) {
                throw new aQyFXlK(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof aQyFXlK) {
                throw ((aQyFXlK) e3.getCause());
            }
            throw new aQyFXlK(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof aQyFXlK) {
                throw ((aQyFXlK) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // defpackage.b8G2emmL
    public final Object ezDzCv6(int i) {
        T1HHNjn t1HHNjn;
        switch (v9PYFr2V.YjE2wtb2(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new bjlCyw9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", tu3ySc8.f6rOkeW});
            case 3:
                return new uw9Rlp();
            case 4:
                return new AY3s0A4y(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T1HHNjn t1HHNjn2 = PARSER;
                if (t1HHNjn2 != null) {
                    return t1HHNjn2;
                }
                synchronized (uw9Rlp.class) {
                    try {
                        t1HHNjn = PARSER;
                        if (t1HHNjn == null) {
                            t1HHNjn = new gxC7vfoS();
                            PARSER = t1HHNjn;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return t1HHNjn;
            default:
                Analytics_xd5R7wH.whjgU();
                return null;
        }
    }

    public final Map yzolvGg() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
