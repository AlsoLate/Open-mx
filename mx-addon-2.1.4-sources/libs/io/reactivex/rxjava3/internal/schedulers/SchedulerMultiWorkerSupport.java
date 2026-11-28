package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Scheduler;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/schedulers/SchedulerMultiWorkerSupport.class */
public interface SchedulerMultiWorkerSupport {

    /* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/rxjava-3.1.8.jar:io/reactivex/rxjava3/internal/schedulers/SchedulerMultiWorkerSupport$WorkerCallback.class */
    public interface WorkerCallback {
        void onWorker(int index, @NonNull Scheduler.Worker worker);
    }

    void createWorkers(int number, @NonNull WorkerCallback callback);
}
