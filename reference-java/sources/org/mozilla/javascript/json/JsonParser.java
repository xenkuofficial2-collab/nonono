package org.mozilla.javascript.json;

import defpackage.x81uH1X;
import java.util.ArrayList;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class JsonParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Context cx;
    private int length;
    private int pos;
    private Scriptable scope;
    private String src;

    public JsonParser(Context context, Scriptable scriptable) {
        this.cx = context;
        this.scope = scriptable;
    }

    private void consume(char c) {
        consumeWhitespace();
        int i = this.pos;
        if (i >= this.length) {
            throw new ParseException("Expected " + c + " but reached end of stream");
        }
        String str = this.src;
        this.pos = i + 1;
        char charAt = str.charAt(i);
        if (charAt == c) {
            return;
        }
        throw new ParseException("Expected " + c + " found " + charAt);
    }

    private void consumeWhitespace() {
        while (true) {
            int i = this.pos;
            if (i >= this.length) {
                return;
            }
            char charAt = this.src.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                return;
            } else {
                this.pos++;
            }
        }
    }

    private static int fromHex(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c < 'a' || c > 'f') {
            return -1;
        }
        return c - 'W';
    }

    private char nextOrNumberError(int i) {
        int i2 = this.pos;
        int i3 = this.length;
        if (i2 >= i3) {
            throw numberError(i, i3);
        }
        String str = this.src;
        this.pos = i2 + 1;
        return str.charAt(i2);
    }

    private ParseException numberError(int i, int i2) {
        return new ParseException("Unsupported number format: ".concat(this.src.substring(i, i2)));
    }

    private Object readArray() {
        consumeWhitespace();
        int i = this.pos;
        if (i < this.length && this.src.charAt(i) == ']') {
            this.pos++;
            return this.cx.newArray(this.scope, 0);
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (true) {
            int i2 = this.pos;
            if (i2 >= this.length) {
                throw new ParseException("Unterminated array literal");
            }
            char charAt = this.src.charAt(i2);
            if (charAt != ',') {
                if (charAt == ']') {
                    if (!z) {
                        throw new ParseException("Unexpected comma in array literal");
                    }
                    this.pos++;
                    return this.cx.newArray(this.scope, arrayList.toArray());
                }
                if (z) {
                    throw new ParseException("Missing comma in array literal");
                }
                arrayList.add(readValue());
                z = true;
            } else {
                if (!z) {
                    throw new ParseException("Unexpected comma in array literal");
                }
                this.pos++;
                z = false;
            }
            consumeWhitespace();
        }
    }

    private void readDigits() {
        char charAt;
        while (true) {
            int i = this.pos;
            if (i >= this.length || (charAt = this.src.charAt(i)) < '0' || charAt > '9') {
                return;
            } else {
                this.pos++;
            }
        }
    }

    private Boolean readFalse() {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 4 || this.src.charAt(i2) != 'a' || this.src.charAt(this.pos + 1) != 'l' || this.src.charAt(this.pos + 2) != 's' || this.src.charAt(this.pos + 3) != 'e') {
            throw new ParseException("Unexpected token: f");
        }
        this.pos += 4;
        return Boolean.FALSE;
    }

    private Object readNull() {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 3 || this.src.charAt(i2) != 'u' || this.src.charAt(this.pos + 1) != 'l' || this.src.charAt(this.pos + 2) != 'l') {
            throw new ParseException("Unexpected token: n");
        }
        this.pos += 3;
        return null;
    }

    private Number readNumber(char c) {
        char charAt;
        int i = this.pos - 1;
        if (c == '-' && ((c = nextOrNumberError(i)) < '0' || c > '9')) {
            throw numberError(i, this.pos);
        }
        if (c != '0') {
            readDigits();
        }
        int i2 = this.pos;
        if (i2 < this.length && this.src.charAt(i2) == '.') {
            this.pos++;
            char nextOrNumberError = nextOrNumberError(i);
            if (nextOrNumberError < '0' || nextOrNumberError > '9') {
                throw numberError(i, this.pos);
            }
            readDigits();
        }
        int i3 = this.pos;
        if (i3 < this.length && ((charAt = this.src.charAt(i3)) == 'e' || charAt == 'E')) {
            this.pos++;
            char nextOrNumberError2 = nextOrNumberError(i);
            if (nextOrNumberError2 == '-' || nextOrNumberError2 == '+') {
                nextOrNumberError2 = nextOrNumberError(i);
            }
            if (nextOrNumberError2 < '0' || nextOrNumberError2 > '9') {
                throw numberError(i, this.pos);
            }
            readDigits();
        }
        double parseDouble = Double.parseDouble(this.src.substring(i, this.pos));
        int i4 = (int) parseDouble;
        return ((double) i4) == parseDouble ? Integer.valueOf(i4) : Double.valueOf(parseDouble);
    }

    private Object readObject() {
        consumeWhitespace();
        Scriptable newObject = this.cx.newObject(this.scope);
        int i = this.pos;
        if (i < this.length && this.src.charAt(i) == '}') {
            this.pos++;
            return newObject;
        }
        boolean z = false;
        while (true) {
            int i2 = this.pos;
            if (i2 >= this.length) {
                throw new ParseException("Unterminated object literal");
            }
            String str = this.src;
            this.pos = i2 + 1;
            char charAt = str.charAt(i2);
            if (charAt != '\"') {
                if (charAt != ',') {
                    if (charAt != '}') {
                        throw new ParseException("Unexpected token in object literal");
                    }
                    if (z) {
                        return newObject;
                    }
                    throw new ParseException("Unexpected comma in object literal");
                }
                if (!z) {
                    throw new ParseException("Unexpected comma in object literal");
                }
                z = false;
            } else {
                if (z) {
                    throw new ParseException("Missing comma in object literal");
                }
                String readString = readString();
                consume(':');
                Object readValue = readValue();
                ScriptRuntime.StringIdOrIndex stringIdOrIndex = ScriptRuntime.toStringIdOrIndex(readString);
                if (stringIdOrIndex.getStringId() == null) {
                    newObject.put(stringIdOrIndex.getIndex(), newObject, readValue);
                } else {
                    newObject.put(stringIdOrIndex.getStringId(), newObject, readValue);
                }
                z = true;
            }
            consumeWhitespace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0037, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String readString() {
        char charAt;
        char charAt2;
        int i = this.pos;
        do {
            int i2 = this.pos;
            if (i2 < this.length) {
                String str = this.src;
                this.pos = i2 + 1;
                charAt2 = str.charAt(i2);
                if (charAt2 <= 31) {
                    throw new ParseException("String contains control character");
                }
                if (charAt2 == '\\') {
                }
            }
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i3 = this.pos;
                if (i3 >= this.length) {
                    throw new ParseException("Unterminated string literal");
                }
                sb.append((CharSequence) this.src, i, i3 - 1);
                int i4 = this.pos;
                if (i4 >= this.length) {
                    throw new ParseException("Unterminated string");
                }
                String str2 = this.src;
                this.pos = i4 + 1;
                char charAt3 = str2.charAt(i4);
                if (charAt3 == '\"') {
                    sb.append('\"');
                } else if (charAt3 == '/') {
                    sb.append('/');
                } else if (charAt3 == '\\') {
                    sb.append('\\');
                } else if (charAt3 == 'b') {
                    sb.append('\b');
                } else if (charAt3 == 'f') {
                    sb.append('\f');
                } else if (charAt3 == 'n') {
                    sb.append('\n');
                } else if (charAt3 == 'r') {
                    sb.append('\r');
                } else if (charAt3 == 't') {
                    sb.append('\t');
                } else {
                    if (charAt3 != 'u') {
                        throw new ParseException("Unexpected character in string: '\\" + charAt3 + "'");
                    }
                    int i5 = this.length;
                    int i6 = this.pos;
                    if (i5 - i6 < 5) {
                        throw new ParseException("Invalid character code: \\u".concat(this.src.substring(this.pos)));
                    }
                    int fromHex = (fromHex(this.src.charAt(i6)) << 12) | (fromHex(this.src.charAt(this.pos + 1)) << 8) | (fromHex(this.src.charAt(this.pos + 2)) << 4) | fromHex(this.src.charAt(this.pos + 3));
                    if (fromHex < 0) {
                        String str3 = this.src;
                        int i7 = this.pos;
                        throw new ParseException("Invalid character code: ".concat(str3.substring(i7, i7 + 4)));
                    }
                    this.pos += 4;
                    sb.append((char) fromHex);
                }
                i = this.pos;
                do {
                    int i8 = this.pos;
                    if (i8 < this.length) {
                        String str4 = this.src;
                        this.pos = i8 + 1;
                        charAt = str4.charAt(i8);
                        if (charAt <= 31) {
                            throw new ParseException("String contains control character");
                        }
                        if (charAt == '\\') {
                            break;
                        }
                    }
                } while (charAt != '\"');
                sb.append((CharSequence) this.src, i, this.pos - 1);
                return sb.toString();
            }
        } while (charAt2 != '\"');
        return this.src.substring(i, this.pos - 1);
    }

    private Boolean readTrue() {
        int i = this.length;
        int i2 = this.pos;
        if (i - i2 < 3 || this.src.charAt(i2) != 'r' || this.src.charAt(this.pos + 1) != 'u' || this.src.charAt(this.pos + 2) != 'e') {
            throw new ParseException("Unexpected token: t");
        }
        this.pos += 3;
        return Boolean.TRUE;
    }

    private Object readValue() {
        consumeWhitespace();
        int i = this.pos;
        if (i >= this.length) {
            throw new ParseException("Empty JSON string");
        }
        String str = this.src;
        this.pos = i + 1;
        char charAt = str.charAt(i);
        if (charAt == '\"') {
            return readString();
        }
        if (charAt != '-') {
            if (charAt == '[') {
                return readArray();
            }
            if (charAt == 'f') {
                return readFalse();
            }
            if (charAt == 'n') {
                return readNull();
            }
            if (charAt == 't') {
                return readTrue();
            }
            if (charAt == '{') {
                return readObject();
            }
            switch (charAt) {
                case Token.REGEXP /* 48 */:
                case Token.BINDNAME /* 49 */:
                case Token.THROW /* 50 */:
                case Token.RETHROW /* 51 */:
                case Token.IN /* 52 */:
                case Token.INSTANCEOF /* 53 */:
                case Token.LOCAL_LOAD /* 54 */:
                case Token.GETVAR /* 55 */:
                case Token.SETVAR /* 56 */:
                case Token.CATCH_SCOPE /* 57 */:
                    break;
                default:
                    throw new ParseException(x81uH1X.AAWjF6fH("Unexpected token: ", charAt));
            }
        }
        return readNumber(charAt);
    }

    public synchronized Object parseValue(String str) {
        Object readValue;
        try {
            if (str == null) {
                throw new ParseException("Input string may not be null");
            }
            this.pos = 0;
            this.length = str.length();
            this.src = str;
            readValue = readValue();
            consumeWhitespace();
            if (this.pos < this.length) {
                throw new ParseException("Expected end of stream at char " + this.pos);
            }
        } catch (Throwable th) {
            throw th;
        }
        return readValue;
    }

    public static class ParseException extends Exception {
        private static final long serialVersionUID = 4804542791749920772L;

        public ParseException(String str) {
            super(str);
        }

        public ParseException(Exception exc) {
            super(exc);
        }
    }
}
