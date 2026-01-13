package org.kobjects.io;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: C:\Users\MUHD BABA ALIYU\OneDrive\Documents\School\400 lvl 1sm\sen404 reverse engineering\Project APKs\Project APKs\net.mandaria.tippytipper.apk\classes.dex */
public class BoundInputStream extends InputStream {
    InputStream is;
    int remaining;

    public BoundInputStream(InputStream is, int length) {
        this.is = is;
        this.remaining = length;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        int avail = this.is.available();
        return avail < this.remaining ? avail : this.remaining;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.remaining <= 0) {
            return -1;
        }
        this.remaining--;
        return this.is.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] data, int start, int max) throws IOException {
        if (max > this.remaining) {
            max = this.remaining;
        }
        int actual = this.is.read(data, start, max);
        if (actual > 0) {
            this.remaining -= actual;
        }
        return actual;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.is.close();
        } catch (IOException e) {
        }
    }
}
