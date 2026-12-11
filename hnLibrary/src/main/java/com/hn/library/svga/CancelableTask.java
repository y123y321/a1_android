package com.hn.library.svga;

/** A small cancellation contract shared by SVGA loading callers. */
public interface CancelableTask {
    CancelableTask NONE = new CancelableTask() {
        @Override
        public void cancel() {
        }

        @Override
        public boolean isCanceled() {
            return false;
        }
    };

    void cancel();

    boolean isCanceled();
}
