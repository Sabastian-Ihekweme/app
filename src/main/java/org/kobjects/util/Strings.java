package org.kobjects.util;

import org.kxml2.wap.Wbxml;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Strings {
    public static String replace(String src, String what, String by) {
        int i0 = src.indexOf(what);
        if (i0 != -1) {
            StringBuffer buf = new StringBuffer(src.substring(0, i0));
            while (true) {
                buf.append(by);
                int i02 = i0 + what.length();
                int i1 = src.indexOf(what, i02);
                if (i1 != -1) {
                    buf.append(src.substring(i02, i1));
                    i0 = i1;
                } else {
                    buf.append(src.substring(i02));
                    return buf.toString();
                }
            }
        } else {
            return src;
        }
    }

    public static String toAscii(String src) {
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < src.length(); i++) {
            char c = src.charAt(i);
            if (c <= ' ') {
                buf.append(' ');
            } else if (c >= 127) {
                switch (c) {
                    case Wbxml.LITERAL_AC /* 196 */:
                        buf.append("Ae");
                        break;
                    case 214:
                        buf.append("Oe");
                        break;
                    case 220:
                        buf.append("Ue");
                        break;
                    case 223:
                        buf.append("ss");
                        break;
                    case 228:
                        buf.append("ae");
                        break;
                    case 246:
                        buf.append("oe");
                        break;
                    case 252:
                        buf.append("ue");
                        break;
                    default:
                        buf.append('?');
                        break;
                }
            } else {
                buf.append(c);
            }
        }
        return buf.toString();
    }

    public static String fill(String s, int len, char c) {
        boolean left = len < 0;
        int len2 = Math.abs(len);
        if (s.length() < len2) {
            StringBuffer buf = new StringBuffer();
            for (int len3 = len2 - s.length(); len3 > 0; len3--) {
                buf.append(c);
            }
            if (left) {
                buf.append(s);
                return buf.toString();
            }
            return s + buf.toString();
        }
        return s;
    }

    public static String beautify(String s) {
        StringBuffer buf = new StringBuffer();
        if (s.length() > 0) {
            buf.append(Character.toUpperCase(s.charAt(0)));
            for (int i = 1; i < s.length() - 1; i++) {
                char c = s.charAt(i);
                if (Character.isUpperCase(c) && Character.isLowerCase(s.charAt(i - 1)) && Character.isLowerCase(s.charAt(i + 1))) {
                    buf.append(" ");
                }
                buf.append(c);
            }
            if (s.length() > 1) {
                buf.append(s.charAt(s.length() - 1));
            }
        }
        return buf.toString();
    }

    public static String lTrim(String s, String chars) {
        int i = 0;
        int len = s.length();
        while (i < len) {
            if (chars == null) {
                if (s.charAt(i) > ' ') {
                    break;
                }
                i++;
            } else {
                if (chars.indexOf(s.charAt(i)) == -1) {
                    break;
                }
                i++;
            }
        }
        return i == 0 ? s : s.substring(i);
    }

    public static String rTrim(String s, String chars) {
        int i = s.length() - 1;
        while (i >= 0) {
            if (chars == null) {
                if (s.charAt(i) > ' ') {
                    break;
                }
                i--;
            } else {
                if (chars.indexOf(s.charAt(i)) == -1) {
                    break;
                }
                i--;
            }
        }
        return i == s.length() + (-1) ? s : s.substring(0, i + 1);
    }
}
