package com.budiyev.android.codescanner;

import android.os.Process;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class Decoder {
    private volatile DecodeCallback mCallback;
    private final DecoderThread mDecoderThread;
    private final Map<DecodeHintType, Object> mHints;
    private final MultiFormatReader mReader;
    private volatile State mState;
    private final StateListener mStateListener;
    private volatile DecodeTask mTask;
    private final Object mTaskLock = new Object();

    public enum State {
        INITIALIZED,
        IDLE,
        DECODING,
        DECODED,
        STOPPED
    }

    public interface StateListener {
        boolean onStateChanged(State state);
    }

    public Decoder(StateListener stateListener, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, List<BarcodeFormat> list, DecodeCallback decodeCallback) {
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        this.mReader = multiFormatReader;
        DecoderThread decoderThread = new DecoderThread();
        this.mDecoderThread = decoderThread;
        decoderThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        this.mHints = enumMap;
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, list);
        multiFormatReader.setHints(enumMap);
        this.mCallback = decodeCallback;
        this.mStateListener = stateListener;
        this.mState = State.INITIALIZED;
    }

    public void setFormats(List<BarcodeFormat> list) {
        this.mHints.put(DecodeHintType.POSSIBLE_FORMATS, list);
        this.mReader.setHints(this.mHints);
    }

    public void setCallback(DecodeCallback decodeCallback) {
        this.mCallback = decodeCallback;
    }

    public void decode(DecodeTask decodeTask) {
        synchronized (this.mTaskLock) {
            if (this.mState != State.STOPPED) {
                this.mTask = decodeTask;
                this.mTaskLock.notify();
            }
        }
    }

    public void start() {
        if (this.mState != State.INITIALIZED) {
            throw new IllegalStateException("Illegal decoder state");
        }
        this.mDecoderThread.start();
    }

    public void shutdown() {
        this.mDecoderThread.interrupt();
        this.mTask = null;
    }

    public State getState() {
        return this.mState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setState(State state) {
        this.mState = state;
        return this.mStateListener.onStateChanged(state);
    }

    private final class DecoderThread extends Thread {
        public DecoderThread() {
            super("cs-decoder");
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0035 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x0005 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            DecodeTask decodeTask;
            Result resultDecode;
            DecodeCallback decodeCallback;
            Process.setThreadPriority(10);
            while (true) {
                Decoder.this.setState(State.IDLE);
                while (true) {
                    try {
                        synchronized (Decoder.this.mTaskLock) {
                            try {
                                decodeTask = Decoder.this.mTask;
                                if (decodeTask != null) {
                                    break;
                                }
                                try {
                                    Decoder.this.mTaskLock.wait();
                                } catch (InterruptedException unused) {
                                    Decoder.this.setState(State.STOPPED);
                                    return;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            continue;
                        }
                        Decoder.this.setState(State.DECODING);
                        resultDecode = decodeTask.decode(Decoder.this.mReader);
                        if (resultDecode != null) {
                            Decoder.this.mTask = null;
                            if (!Decoder.this.setState(State.DECODED) && (decodeCallback = Decoder.this.mCallback) != null) {
                                decodeCallback.onDecoded(resultDecode);
                            }
                        }
                    } catch (ReaderException unused2) {
                        continue;
                    }
                }
                Decoder.this.mTask = null;
                Decoder.this.setState(State.DECODING);
                resultDecode = decodeTask.decode(Decoder.this.mReader);
                if (resultDecode != null) {
                    Decoder.this.mTask = null;
                    if (!Decoder.this.setState(State.DECODED)) {
                    }
                }
            }
        }
    }
}
