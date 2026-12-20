package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class SPynTFN {
    public int ezDzCv6 = 1;
    public String f6rOkeW;
    public int whjgU;

    public SPynTFN(String str) {
        this.f6rOkeW = str;
    }

    public void ezDzCv6() {
        String str = this.f6rOkeW;
        while (this.whjgU < str.length()) {
            char charAt = str.charAt(this.whjgU);
            if (charAt != '\t') {
                if (charAt == '\n') {
                    this.whjgU++;
                    this.ezDzCv6++;
                } else if (charAt != '\r' && charAt != ' ') {
                    return;
                }
            }
            this.whjgU++;
        }
    }

    public BemFWjc f6rOkeW() {
        BemFWjc bemFWjc = new BemFWjc();
        bemFWjc.f6rOkeW = this.whjgU;
        bemFWjc.whjgU = this.ezDzCv6;
        bemFWjc.ezDzCv6 = this.f6rOkeW;
        return bemFWjc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        throw new defpackage.MBGlX(defpackage.H6OWkXZ5h.VqSO4Lt("expected ':' after key \"", r2, "\""), r10.ezDzCv6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0103, code lost:
    
        throw new defpackage.MBGlX("expected a quoted object key", r10.ezDzCv6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l844Z(int i) {
        char charAt;
        char charAt2;
        char charAt3;
        char charAt4;
        char charAt5;
        String str = this.f6rOkeW;
        if (i > 32) {
            throw new MBGlX("nesting deeper than 32", this.ezDzCv6);
        }
        if (this.whjgU >= str.length()) {
            throw new MBGlX("unexpected end Ads_of input", this.ezDzCv6);
        }
        char charAt6 = str.charAt(this.whjgU);
        if (charAt6 != '{') {
            if (charAt6 == '[') {
                this.whjgU++;
                ArrayList arrayList = new ArrayList();
                ezDzCv6();
                int i2 = this.whjgU;
                String str2 = this.f6rOkeW;
                if (i2 >= str2.length() || str2.charAt(this.whjgU) != ']') {
                    while (true) {
                        ezDzCv6();
                        arrayList.add(l844Z(i + 1));
                        ezDzCv6();
                        if (this.whjgU >= str2.length()) {
                            throw new MBGlX("unterminated array", this.ezDzCv6);
                        }
                        char charAt7 = str2.charAt(this.whjgU);
                        if (charAt7 == ',') {
                            this.whjgU++;
                            ezDzCv6();
                            if (this.whjgU < str2.length() && str2.charAt(this.whjgU) == ']') {
                                throw new MBGlX("trailing comma in array", this.ezDzCv6);
                            }
                        } else {
                            if (charAt7 != ']') {
                                throw new MBGlX("expected ',' or ']' in array", this.ezDzCv6);
                            }
                            this.whjgU++;
                        }
                    }
                } else {
                    this.whjgU++;
                }
                return arrayList;
            }
            if (charAt6 == '\"') {
                return ul9uLJUM();
            }
            if (charAt6 == 't') {
                Boolean bool = Boolean.TRUE;
                whjgU("true", bool);
                return bool;
            }
            if (charAt6 == 'f') {
                Boolean bool2 = Boolean.FALSE;
                whjgU("false", bool2);
                return bool2;
            }
            if (charAt6 == 'n') {
                whjgU("null", null);
                return null;
            }
            if (charAt6 != '-' && ('0' > charAt6 || charAt6 >= ':')) {
                if (charAt6 == '/' || charAt6 == '#') {
                    throw new MBGlX("comments are not allowed", this.ezDzCv6);
                }
                if (charAt6 == '\'') {
                    throw new MBGlX("single-quoted strings are not allowed", this.ezDzCv6);
                }
                throw new MBGlX("unexpected character '" + charAt6 + "'", this.ezDzCv6);
            }
            int i3 = this.whjgU;
            if (str.charAt(i3) == '-') {
                this.whjgU++;
            }
            if (this.whjgU >= str.length()) {
                throw new MBGlX("bad number", this.ezDzCv6);
            }
            char charAt8 = str.charAt(this.whjgU);
            int i4 = this.whjgU;
            if (charAt8 == '0') {
                this.whjgU = i4 + 1;
            } else {
                char charAt9 = str.charAt(i4);
                if ('1' > charAt9 || charAt9 >= ':') {
                    throw new MBGlX("bad number", this.ezDzCv6);
                }
                while (this.whjgU < str.length() && '0' <= (charAt = str.charAt(this.whjgU)) && charAt < ':') {
                    this.whjgU++;
                }
            }
            if (this.whjgU < str.length() && str.charAt(this.whjgU) == '.') {
                int i5 = this.whjgU + 1;
                this.whjgU = i5;
                if (i5 >= str.length() || '0' > (charAt4 = str.charAt(this.whjgU)) || charAt4 >= ':') {
                    throw new MBGlX("bad number: digits expected after '.'", this.ezDzCv6);
                }
                while (this.whjgU < str.length() && '0' <= (charAt5 = str.charAt(this.whjgU)) && charAt5 < ':') {
                    this.whjgU++;
                }
            }
            if (this.whjgU < str.length() && (str.charAt(this.whjgU) == 'e' || str.charAt(this.whjgU) == 'E')) {
                int i6 = this.whjgU + 1;
                this.whjgU = i6;
                if (i6 < str.length() && (str.charAt(this.whjgU) == '+' || str.charAt(this.whjgU) == '-')) {
                    this.whjgU++;
                }
                if (this.whjgU >= str.length() || '0' > (charAt2 = str.charAt(this.whjgU)) || charAt2 >= ':') {
                    throw new MBGlX("bad number: exponent digits expected", this.ezDzCv6);
                }
                while (this.whjgU < str.length() && '0' <= (charAt3 = str.charAt(this.whjgU)) && charAt3 < ':') {
                    this.whjgU++;
                }
            }
            String substring = str.substring(i3, this.whjgU);
            Double wG8XtF = HmzFimK.wG8XtF(substring);
            if (wG8XtF == null) {
                throw new MBGlX(H6OWkXZ5h.VqSO4Lt("bad number '", substring, "'"), this.ezDzCv6);
            }
            double doubleValue = wG8XtF.doubleValue();
            if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                throw new MBGlX(H6OWkXZ5h.VqSO4Lt("number out Ads_of range '", substring, "'"), this.ezDzCv6);
            }
            return wG8XtF;
        }
        this.whjgU++;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ezDzCv6();
        if (this.whjgU < str.length() && str.charAt(this.whjgU) == '}') {
            this.whjgU++;
            return linkedHashMap;
        }
        while (true) {
            ezDzCv6();
            if (this.whjgU >= str.length() || str.charAt(this.whjgU) != '\"') {
                break;
            }
            String ul9uLJUM = ul9uLJUM();
            if (linkedHashMap.containsKey(ul9uLJUM)) {
                throw new MBGlX(H6OWkXZ5h.VqSO4Lt("duplicate key \"", ul9uLJUM, "\""), this.ezDzCv6);
            }
            ezDzCv6();
            if (this.whjgU >= str.length() || str.charAt(this.whjgU) != ':') {
                break;
            }
            this.whjgU++;
            ezDzCv6();
            linkedHashMap.put(ul9uLJUM, l844Z(i + 1));
            ezDzCv6();
            if (this.whjgU >= str.length()) {
                throw new MBGlX("unterminated object", this.ezDzCv6);
            }
            char charAt10 = str.charAt(this.whjgU);
            if (charAt10 != ',') {
                if (charAt10 != '}') {
                    throw new MBGlX("expected ',' or '}' in object", this.ezDzCv6);
                }
                this.whjgU++;
                return linkedHashMap;
            }
            this.whjgU++;
            ezDzCv6();
            if (this.whjgU < str.length() && str.charAt(this.whjgU) == '}') {
                throw new MBGlX("trailing comma in object", this.ezDzCv6);
            }
        }
    }

    public String ul9uLJUM() {
        String str = this.f6rOkeW;
        this.whjgU++;
        StringBuilder sb = new StringBuilder();
        while (this.whjgU < str.length()) {
            int i = this.whjgU;
            this.whjgU = i + 1;
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                return sb.toString();
            }
            if (charAt == '\\') {
                if (this.whjgU >= str.length()) {
                    throw new MBGlX("unterminated escape", this.ezDzCv6);
                }
                int i2 = this.whjgU;
                this.whjgU = i2 + 1;
                char charAt2 = str.charAt(i2);
                if (charAt2 == '\"') {
                    sb.append('\"');
                } else if (charAt2 == '/') {
                    sb.append('/');
                } else if (charAt2 == '\\') {
                    sb.append('\\');
                } else if (charAt2 == 'Ads_b') {
                    sb.append('\Ads_b');
                } else if (charAt2 == 'f') {
                    sb.append('\f');
                } else if (charAt2 == 'n') {
                    sb.append('\n');
                } else if (charAt2 == 'r') {
                    sb.append('\r');
                } else if (charAt2 == 't') {
                    sb.append('\t');
                } else {
                    if (charAt2 != 'u') {
                        throw new MBGlX("bad escape '\\" + charAt2 + "'", this.ezDzCv6);
                    }
                    if (this.whjgU + 4 > str.length()) {
                        throw new MBGlX("short \\u escape", this.ezDzCv6);
                    }
                    int i3 = this.whjgU;
                    Integer wDcZsq = IfHYK.wDcZsq(16, str.substring(i3, i3 + 4));
                    if (wDcZsq == null) {
                        throw new MBGlX("bad \\u escape", this.ezDzCv6);
                    }
                    sb.append((char) wDcZsq.intValue());
                    this.whjgU += 4;
                }
            } else {
                if (EffectDef_kpF3wsvz.rDKpR1(charAt, 32) < 0) {
                    throw new MBGlX("control character in string", this.ezDzCv6);
                }
                sb.append(charAt);
            }
        }
        throw new MBGlX("unterminated string", this.ezDzCv6);
    }

    public void whjgU(String str, Boolean bool) {
        if (!this.f6rOkeW.startsWith(str, this.whjgU)) {
            throw new MBGlX("unexpected token", this.ezDzCv6);
        }
        this.whjgU = str.length() + this.whjgU;
    }
}
