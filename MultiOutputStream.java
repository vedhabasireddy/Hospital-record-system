package com.hmss;

import java.io.IOException;
import java.io.OutputStream;

public class MultiOutputStream extends OutputStream {

    private final OutputStream[] outputs;

    public MultiOutputStream(OutputStream... outputs) {
        this.outputs = outputs;
    }

    @Override
    public void write(int b) throws IOException {
        for (OutputStream os : outputs) {
            os.write(b);
        }
    }

    @Override
    public void flush() throws IOException {
        for (OutputStream os : outputs) {
            os.flush();
        }
    }

    @Override
    public void close() throws IOException {
        for (OutputStream os : outputs) {
            os.close();
        }
    }
}
