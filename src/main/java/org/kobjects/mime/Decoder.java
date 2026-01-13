package org.kobjects.mime;

import android.support.v4.view.accessibility.AccessibilityEventCompat;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import org.kobjects.base64.Base64;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class Decoder {
    String boundary;
    char[] buf;
    String characterEncoding;
    boolean consumed;
    boolean eof;
    Hashtable header;
    InputStream is;

    private final String readLine() throws IOException {
        int cnt = 0;
        while (true) {
            int i = this.is.read();
            if (i == -1 && cnt == 0) {
                return null;
            }
            if (i == -1 || i == 10) {
                break;
            }
            if (i != 13) {
                if (cnt >= this.buf.length) {
                    char[] tmp = new char[(this.buf.length * 3) / 2];
                    System.arraycopy(this.buf, 0, tmp, 0, this.buf.length);
                    this.buf = tmp;
                }
                this.buf[cnt] = (char) i;
                cnt++;
            }
        }
        return new String(this.buf, 0, cnt);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0020 A[EDGE_INSN: B:36:0x0020->B:8:0x0020 BREAK  A[LOOP:0: B:3:0x0011->B:37:0x0011], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Hashtable getHeaderElements(java.lang.String r10) {
        /*
            r9 = 59
            r8 = 34
            r7 = -1
            java.lang.String r1 = ""
            r3 = 0
            java.util.Hashtable r4 = new java.util.Hashtable
            r4.<init>()
            int r2 = r10.length()
        L11:
            if (r3 >= r2) goto L1e
            char r5 = r10.charAt(r3)
            r6 = 32
            if (r5 > r6) goto L1e
            int r3 = r3 + 1
            goto L11
        L1e:
            if (r3 < r2) goto L21
        L20:
            return r4
        L21:
            char r5 = r10.charAt(r3)
            if (r5 != r8) goto L74
            int r3 = r3 + 1
            int r0 = r10.indexOf(r8, r3)
            if (r0 != r7) goto L48
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "End quote expected in "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r10)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L48:
            java.lang.String r5 = r10.substring(r3, r0)
            r4.put(r1, r5)
            int r3 = r0 + 2
            if (r3 >= r2) goto L20
            int r5 = r3 + (-1)
            char r5 = r10.charAt(r5)
            if (r5 == r9) goto L8b
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "; expected in "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r10)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L74:
            int r0 = r10.indexOf(r9, r3)
            if (r0 != r7) goto L82
            java.lang.String r5 = r10.substring(r3)
            r4.put(r1, r5)
            goto L20
        L82:
            java.lang.String r5 = r10.substring(r3, r0)
            r4.put(r1, r5)
            int r3 = r0 + 1
        L8b:
            r5 = 61
            int r0 = r10.indexOf(r5, r3)
            if (r0 == r7) goto L20
            java.lang.String r5 = r10.substring(r3, r0)
            java.lang.String r5 = r5.toLowerCase()
            java.lang.String r1 = r5.trim()
            int r3 = r0 + 1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.kobjects.mime.Decoder.getHeaderElements(java.lang.String):java.util.Hashtable");
    }

    public Decoder(InputStream is, String _bound) throws IOException {
        this(is, _bound, null);
    }

    public Decoder(InputStream is, String _bound, String characterEncoding) throws IOException {
        String line;
        this.buf = new char[AccessibilityEventCompat.TYPE_VIEW_HOVER_EXIT];
        this.characterEncoding = characterEncoding;
        this.is = is;
        this.boundary = "--" + _bound;
        do {
            line = readLine();
            if (line == null) {
                throw new IOException("Unexpected EOF");
            }
        } while (!line.startsWith(this.boundary));
        if (line.endsWith("--")) {
            this.eof = true;
            is.close();
        }
        this.consumed = true;
    }

    public Enumeration getHeaderNames() {
        return this.header.keys();
    }

    public String getHeader(String key) {
        return (String) this.header.get(key.toLowerCase());
    }

    public String readContent() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        readContent(bos);
        String result = this.characterEncoding == null ? new String(bos.toByteArray()) : new String(bos.toByteArray(), this.characterEncoding);
        System.out.println("Field content: '" + result + "'");
        return result;
    }

    public void readContent(OutputStream os) throws IOException {
        String line;
        if (this.consumed) {
            throw new RuntimeException("Content already consumed!");
        }
        getHeader("Content-Type");
        if ("base64".equals(getHeader("Content-Transfer-Encoding"))) {
            new ByteArrayOutputStream();
            while (true) {
                line = readLine();
                if (line == null) {
                    throw new IOException("Unexpected EOF");
                }
                if (line.startsWith(this.boundary)) {
                    break;
                } else {
                    Base64.decode(line, os);
                }
            }
        } else {
            String deli = "\r\n" + this.boundary;
            int match = 0;
            while (true) {
                int i = this.is.read();
                if (i == -1) {
                    throw new RuntimeException("Unexpected EOF");
                }
                if (((char) i) == deli.charAt(match)) {
                    match++;
                    if (match == deli.length()) {
                        line = readLine();
                        break;
                    }
                } else {
                    if (match > 0) {
                        for (int j = 0; j < match; j++) {
                            os.write((byte) deli.charAt(j));
                        }
                        match = ((char) i) == deli.charAt(0) ? 1 : 0;
                    }
                    if (match == 0) {
                        os.write((byte) i);
                    }
                }
            }
        }
        if (line.endsWith("--")) {
            this.eof = true;
        }
        this.consumed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r6.consumed = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean next() throws java.io.IOException {
        /*
            r6 = this;
            r2 = 0
            boolean r3 = r6.consumed
            if (r3 != 0) goto L9
            r3 = 0
            r6.readContent(r3)
        L9:
            boolean r3 = r6.eof
            if (r3 == 0) goto Le
        Ld:
            return r2
        Le:
            java.util.Hashtable r3 = new java.util.Hashtable
            r3.<init>()
            r6.header = r3
        L15:
            java.lang.String r1 = r6.readLine()
            if (r1 == 0) goto L23
            java.lang.String r3 = ""
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L27
        L23:
            r6.consumed = r2
            r2 = 1
            goto Ld
        L27:
            r3 = 58
            int r0 = r1.indexOf(r3)
            r3 = -1
            if (r0 != r3) goto L49
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "colon missing in multipart header line: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L49:
            java.util.Hashtable r3 = r6.header
            java.lang.String r4 = r1.substring(r2, r0)
            java.lang.String r4 = r4.trim()
            java.lang.String r4 = r4.toLowerCase()
            int r5 = r0 + 1
            java.lang.String r5 = r1.substring(r5)
            java.lang.String r5 = r5.trim()
            r3.put(r4, r5)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: org.kobjects.mime.Decoder.next():boolean");
    }
}
